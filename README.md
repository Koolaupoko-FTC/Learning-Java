> **Learning-Java:** learning resources for FTC-relevant Java coding. Drills are in [`drills/`](drills/).

# Coding Track: Java for FTC on the REV Control Hub

Back to [Home](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Home) · [Roadmap](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Roadmap) · Exercises: [Coding Drills](drills/)

📖 **Wiki:** [Coding Track in the team wiki](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Coding-Track) · [Wiki home](https://github.com/Koolaupoko-FTC/Learning-Java/wiki)

> Code below targets the current FTC SDK (`LinearOpMode`, universal `IMU` interface). **TBD:** confirm the team's SDK version and device names in the robot configuration.

## Unit plan
| Unit | Topic | Key ideas | Drills |
|---|---|---|---|
| 0 | Setup | Virtual Robot on laptops; OnBot Java via REV Hardware Client; later Android Studio + Git | L0 |
| 1 | Java basics through the robot | variables, types, `if`, loops, methods, return values | L1 |
| 2 | Anatomy of an OpMode | `@TeleOp`/`@Autonomous`, `hardwareMap`, `waitForStart()`, `opModeIsActive()`, telemetry | L1 |
| 3 | Gamepad → motors | stick axes (Y is inverted), deadband, scaling, tank / arcade / mecanum | L2 |
| 4 | Servos and buttons | `setPosition`, toggles, rising-edge detection | L2 |
| 5 | Classes | a `RobotHardware` class shared by every OpMode; constants in one place | L3 |
| 6 | Sensors | encoders, IMU heading, distance/color, `ElapsedTime` | L3 |
| 7 | Autonomous | drive-by-distance, turn-to-heading, sequencing | L4 |
| 8 | State machines | non-blocking TeleOp automation; autonomous as states | L4 |
| 9 | Control | P → PID → feedforward; tuning with telemetry/graphs | L5 |
| 10 | Team practices | Git branches, pull requests, code review, naming, comments | throughout |

Beyond (Owner level): odometry pods, Road Runner / Pedro Pathing, vision (AprilTags via VisionPortal), FTC Dashboard.

---

## Core building blocks (the "standard library" students write themselves)
Students should *write* these during drills, not copy them. Mentors keep this page as the answer key.

### 1. Skeleton OpMode
```java
@TeleOp(name = "Basic Drive", group = "Learn")
public class BasicDrive extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "leftDrive");
        DcMotor right = hardwareMap.get(DcMotor.class, "rightDrive");
        right.setDirection(DcMotorSimple.Direction.REVERSE);

        telemetry.addLine("Ready");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;   // stick up is negative
            double turn  =  gamepad1.right_stick_x;
            left.setPower(drive + turn);
            right.setPower(drive - turn);
            telemetry.addData("drive", drive);
            telemetry.update();
        }
    }
}
```
Teaching points: config names must match exactly, one side is reversed, why Y is negated, and the loop runs many times a second.

### 2. Small math helpers (a `Util` class)
```java
public static double clamp(double v, double min, double max) {
    return Math.max(min, Math.min(max, v));
}
public static double deadband(double v, double band) {
    return Math.abs(v) < band ? 0 : v;
}
public static double cubic(double v) {      // fine control near center
    return v * v * v;
}
public static double wrapDegrees(double a) { // keep in (-180, 180]
    while (a > 180)   a -= 360;
    while (a <= -180) a += 360;
    return a;
}
```

### 3. Drive mixing
**Arcade:** `left = drive + turn; right = drive - turn;` then normalize (below).

**Mecanum (robot-centric):**
```java
double y  = -gamepad1.left_stick_y;
double x  =  gamepad1.left_stick_x;
double rx =  gamepad1.right_stick_x;
double d  = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);
frontLeft.setPower((y + x + rx) / d);
backLeft.setPower((y - x + rx) / d);
frontRight.setPower((y - x - rx) / d);
backRight.setPower((y + x - rx) / d);
```
Teaching point: dividing by `d` keeps every power in [-1, 1] *and* keeps the ratios between wheels. Plain clamping would distort the direction of travel.

### 4. Button edge detection (toggle)
```java
boolean lastA = false, clawOpen = false;
// inside loop:
boolean a = gamepad1.a;
if (a && !lastA) clawOpen = !clawOpen;   // fires once per press
lastA = a;
claw.setPosition(clawOpen ? CLAW_OPEN : CLAW_CLOSED);
```
Newer SDKs may provide built-ins such as `gamepad1.aWasPressed()` (**TBD:** check the team's version). Have students write the manual version first so they understand it.

### 5. Hardware class
One `RobotHardware` class holds every motor, servo, sensor, and constant, and exposes methods like `drive(...)`, `openClaw()`, `getHeading()`. Every OpMode creates one. The FTC SDK sample `ConceptExternalHardwareClass` / `RobotHardware` is a good model.

Why it matters for this team: renaming a port or changing a constant happens in one file, which removes a big source of tech debt.

### 6. Encoders: inches to ticks, drive a distance
```java
static final double TICKS_PER_REV = 537.7;     // TBD: depends on motor/gearbox
static final double WHEEL_DIAM_IN = 3.78;      // TBD: 96 mm wheel
static final double TICKS_PER_IN  = TICKS_PER_REV / (WHEEL_DIAM_IN * Math.PI);

void driveInches(double inches, double power) {
    int target = (int) Math.round(inches * TICKS_PER_IN);
    for (DcMotor m : driveMotors) {
        m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        m.setTargetPosition(target);              // set target BEFORE run-to-position
        m.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        m.setPower(Math.abs(power));
    }
    while (opModeIsActive() && anyBusy()) { idle(); }
    for (DcMotor m : driveMotors) m.setPower(0);
}
```

### 7. Turn to heading with the IMU (P-control)
```java
double getHeading() {
    return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
}
void turnTo(double targetDeg) {
    final double kP = 0.02, TOL = 1.5;          // tune these
    double error = wrapDegrees(targetDeg - getHeading());
    while (opModeIsActive() && Math.abs(error) > TOL) {
        double p = clamp(error * kP, -0.5, 0.5);
        setDrive(-p, p);                         // TBD: sign depends on motor direction
        error = wrapDegrees(targetDeg - getHeading());
    }
    setDrive(0, 0);
}
```
Teaching points: why `wrapDegrees` matters (turning from 170° to -170° should be 20°, not 340°), and why a P-only controller stalls short of the target (leads into Unit 9).

### 8. Timers
`ElapsedTime t = new ElapsedTime();` then `t.reset()` and `t.seconds()`. Use it for timeouts on every `while` loop in autonomous so a stuck robot doesn't stall the whole routine.

### 9. State machine (non-blocking)
```java
enum Lift { IDLE, RAISING, HOLD, LOWERING }
Lift state = Lift.IDLE;
// in loop:
switch (state) {
    case IDLE:     if (gamepad2.y) { lift.setTargetPosition(HIGH); state = Lift.RAISING; } break;
    case RAISING:  if (!lift.isBusy()) state = Lift.HOLD; break;
    case HOLD:     if (gamepad2.a) { lift.setTargetPosition(0); state = Lift.LOWERING; } break;
    case LOWERING: if (!lift.isBusy()) state = Lift.IDLE; break;
}
// driving code keeps running every loop, because nothing above blocks
```
Key idea: `driveInches()` blocks, which is fine in autonomous but freezes driving in TeleOp. State machines let several things happen at once.

### 10. Telemetry as a debugging habit
Every subsystem method reports what it is doing: target vs actual, state name, loop time. Rule for the team: **no bug report without a telemetry screenshot.**

---

## Code standards (to reduce the tech debt)
- Constants in `ALL_CAPS` at the top of `RobotHardware`, with no magic numbers in OpModes.
- One feature per branch; pull request reviewed by a veteran or an Owner (≤ 15 min).
- Every `while` in autonomous has `opModeIsActive()` **and** a timeout.
- Comment the *why*, not the *what*.

**TBD:** link the team repo; add a PR template; collect existing tech-debt items as Contributor-level tasks for new students.

# Coding Drills

Back to [Home](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Home) · [Coding Track](../)

📖 **Wiki:** [Coding Drills in the team wiki](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Coding-Drills) · [Wiki home](https://github.com/Koolaupoko-FTC/Learning-Java/wiki)

**Format:** each drill is 20–45 min. Run it in the simulator first (Virtual Robot / vr_physics). The **🤖** drills then get a robot run once the sim version passes. Answer keys are the building blocks on [Coding Track](../).

**Check-off:** the student demos the drill and explains one line of code they chose to write. A mentor signs off; a veteran is only needed for the starred ⭐ gate drills.

## How to run the drill files
Each level folder has a `README.md` (instructions and worksheets), `starter/` (code with `TODO`s for students) and `answers/` (complete answer keys, ending in `_Key`). L4 and L5 also use the shared [`common/DrillBot.java`](common/DrillBot.java) hardware class.

- **Sim (Virtual Robot):** copy the `.java` files you need into `TeamCode/src/org/firstinspires/ftc/teamcode/`, run the sim, pick the robot named in the drill's "Sim config" column (Two Wheel Bot, Mecanum Bot or Arm Bot), then pick the OpMode. Drills are in the **Drills** group; keys are in **Drill Keys**.
- **Robot (OnBot Java):** upload the file through REV Hardware Client → OnBot Java, change the device-name constants to match the robot configuration (drill 0.3), and Build.
- Every file is in package `org.firstinspires.ftc.teamcode` and has a unique class name, so starters and keys can sit side by side.
- Device names default to Virtual Robot's (`left_motor`, `right_motor`, `imu`, `back_servo`, `front_distance`, `arm_motor`, ...).

> **Mentors:** the answer keys are in the same public repo, so students can see them (honor system). If that becomes a problem, move `answers/` folders to a private mentors-only repo.

## L0: Setup (Unit 0)
📁 Files: [`L0-setup/`](L0-setup): instructions, starter code, answer keys

| # | Drill | Done when |
|---|---|---|
| 0.1 | Install and run Virtual Robot; drive a sample bot with a gamepad/keyboard | Bot drives |
| 0.2 | Connect to the Control Hub with REV Hardware Client; open OnBot Java | Sample OpMode builds |
| 0.3 | Read the robot configuration; list every device name and port | List in the notebook |

## L1: Java through the robot (Units 1–2)
📁 Files: [`L1-java-basics/`](L1-java-basics): instructions, starter code, answer keys

| # | Drill | Concept |
|---|---|---|
| 1.1 | "Hello telemetry": print your name, then a counter that increases each loop | loop, variables |
| 1.2 | Show loop count and seconds elapsed; compute and display loops/sec | `ElapsedTime`, arithmetic |
| 1.3 | Show "LEFT"/"RIGHT"/"CENTER" depending on the left stick X | `if / else if` |
| 1.4 | Write `double square(double x)` and display the stick value squared | methods, return |
| 1.5 | **Bug hunt:** mentor hands over an OpMode with 3 planted bugs (wrong config name, missing `waitForStart`, unreversed motor) | reading errors |

## L2: Driving and buttons (Units 3–4)
📁 Files: [`L2-driving/`](L2-driving): instructions, starter code, answer keys

| # | Drill | Concept |
|---|---|---|
| 2.1 | Tank drive (two sticks) | gamepad → motors |
| 2.2 | Arcade drive on one stick, *with* normalization | mixing, `Math.max` |
| 2.3 | Add a deadband and cubic scaling; A/B test: drive a figure-8 both ways | helper methods |
| 2.4 | "Slow mode": hold right bumper for 30% speed | booleans |
| 2.5 | Claw toggle on A using edge detection, then explain why `if (gamepad1.a)` alone flickers | state across loops |
| 2.6 🤖 | Mecanum drive (if the robot has it), strafing a square without rotating | vector mixing |
| ⭐ 2.7 | **Gate:** drive an obstacle course in the sim under a time limit with your own TeleOp | earns robot time |

## L3: Structure and sensors (Units 5–6)
📁 Files: [`L3-structure-sensors/`](L3-structure-sensors): instructions, starter code, answer keys

| # | Drill | Concept |
|---|---|---|
| 3.1 | Refactor your TeleOp into `RobotHardware` + a thin OpMode | classes, objects |
| 3.2 | Move every magic number into named constants | maintainability |
| 3.3 | Display encoder ticks; push the robot 1 m by hand and compute ticks per inch | encoders, measurement |
| 3.4 | Display IMU heading; spin and watch the jump at ±180 | IMU, wrap-around |
| 3.5 🤖 | Read a distance sensor; slow down automatically under 30 cm | sensor feedback |
| 3.6 | **Code review swap:** review a classmate's 3.1 and leave 2 comments (one praise, one suggestion) | review practice |
| 3.7 🤖 | **Motor health test:** robot on blocks; measure each motor's free speed (corrected to 12 V) and current; log it and pair the closest motors. Links to [Program Management and HR Track](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Program-Management-and-HR-Track) | encoders, data, logging |

## L4: Autonomous (Units 7–8)
📁 Files: [`L4-autonomous/`](L4-autonomous): instructions, starter code, answer keys

| # | Drill | Concept |
|---|---|---|
| 4.1 | `driveInches(24)`: measure actual vs commanded over 5 runs; record error | encoders, data |
| 4.2 | `turnTo(90)` with P-control; try 3 values of kP and describe what changes | feedback |
| 4.3 | Add timeouts to 4.1/4.2; prove it by blocking the robot | robustness |
| 4.4 | Drive a square: 4× (drive, turn). How far off is the end point? | sequencing, error buildup |
| 4.5 | Rewrite 4.4 as an `enum` state machine | state machines |
| 4.6 | TeleOp automation: one button raises the lift to a preset while you keep driving | non-blocking |
| ⭐ 4.7 🤖 | **Gate:** a BIOBUZZ-relevant autonomous (**TBD**, e.g. leave the start zone and score one Pollen) passing 4/5 runs on the robot | Contributor level |

## L5: Control and beyond (Unit 9, Owner track)
📁 Files: [`L5-control/`](L5-control): instructions, starter code, answer keys

| # | Drill | Concept |
|---|---|---|
| 5.1 | Plot target vs actual for a lift (telemetry or FTC Dashboard) | tuning by data |
| 5.2 | Add I and D terms to `turnTo`; compare settle time to P-only | PID |
| 5.3 | Add gravity feedforward to an arm; it should hold position at power-off target | feedforward |
| 5.4 | Take one item from the tech-debt list; fix it with a PR and a test plan | real contribution |
| 5.5 | Teach drill 2.5 to a new student | Owner = teaches |

## Recurring formats (mix into any meeting)
- **Predict-then-run:** before running, write what you expect telemetry to show. Compare after.
- **Explain-the-line:** pick any line in the team codebase; explain it in one sentence.
- **Pair programming:** driver types, navigator thinks; swap every 10 min.
- **Mutation:** mentor changes one sign or constant in working code; students find it using telemetry only.

**TBD:** drill 4.7 specifics once the BIOBUZZ strategy is set; a progress tracker (one row per student, one column per drill).

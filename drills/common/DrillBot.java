package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

/**
 * DrillBot: the provided "robot" for the L4 and L5 drills.
 *
 * It is NOT the answer to drill 3.1 (you write your own RobotHardware there). It exists so the
 * autonomous drills can focus on the new idea (distance, turning, state machines) instead of setup.
 *
 * Sim: Virtual Robot, configuration "Two Wheel Bot".
 * Robot: change the device names and the wheel constants (measure them in drill 3.3).
 */
public class DrillBot {
    // ---- Device names (sim defaults; change to match the robot configuration) ----
    public static final String LEFT_NAME       = "left_motor";
    public static final String RIGHT_NAME      = "right_motor";
    public static final String IMU_NAME        = "imu";
    public static final String FRONT_DIST_NAME = "front_distance";

    // ---- Drivetrain constants (sim: goBILDA 19.2:1 motor = 537.6 ticks/rev, 4 in wheels) ----
    public static final double TICKS_PER_REV = 537.6;
    public static final double WHEEL_DIAM_IN = 4.0;
    public static final double TICKS_PER_IN  = TICKS_PER_REV / (WHEEL_DIAM_IN * Math.PI);

    public DcMotor left, right;
    public IMU imu;
    public DistanceSensor frontDistance;

    private final LinearOpMode opMode;

    public DrillBot(LinearOpMode opMode) {
        this.opMode = opMode;
    }

    /** Call once, before waitForStart(). */
    public void init() {
        HardwareMap hw = opMode.hardwareMap;
        left  = hw.get(DcMotor.class, LEFT_NAME);
        right = hw.get(DcMotor.class, RIGHT_NAME);
        left.setDirection(DcMotorSimple.Direction.REVERSE);   // one side is mirrored
        left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        resetEncoders();

        imu = hw.get(IMU.class, IMU_NAME);
        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,        // TBD: match how the hub is mounted
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD)));
        imu.resetYaw();

        frontDistance = hw.get(DistanceSensor.class, FRONT_DIST_NAME);
    }

    public void setDrive(double leftPower, double rightPower) {
        left.setPower(leftPower);
        right.setPower(rightPower);
    }

    public void stop() {
        setDrive(0, 0);
    }

    /** Zero both encoders and go back to normal driving mode. */
    public void resetEncoders() {
        for (DcMotor m : new DcMotor[]{left, right}) {
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }

    /** Heading in degrees, counter-clockwise positive, range (-180, 180]. */
    public double getHeading() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }

    public double leftInches()  { return left.getCurrentPosition()  / TICKS_PER_IN; }
    public double rightInches() { return right.getCurrentPosition() / TICKS_PER_IN; }

    public static double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }

    /** Keep an angle in (-180, 180]. */
    public static double wrapDegrees(double a) {
        while (a > 180)   a -= 360;
        while (a <= -180) a += 360;
        return a;
    }
}

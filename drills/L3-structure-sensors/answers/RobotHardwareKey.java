package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

/** Answer key, drills 3.1 + 3.2: all names and numbers are constants; OpModes never touch hardwareMap. */
public class RobotHardwareKey {
    // ---- Device names (sim: Two Wheel Bot) ----
    public static final String LEFT_NAME  = "left_motor";
    public static final String RIGHT_NAME = "right_motor";
    public static final String CLAW_NAME  = "back_servo";

    // ---- Tuning constants ----
    public static final double CLAW_OPEN   = 1.0;
    public static final double CLAW_CLOSED = 0.0;
    public static final double DEADBAND    = 0.05;

    public DcMotor left, right;
    public Servo claw;

    private final LinearOpMode opMode;

    public RobotHardwareKey(LinearOpMode opMode) {
        this.opMode = opMode;
    }

    public void init() {
        HardwareMap hw = opMode.hardwareMap;
        left  = hw.get(DcMotor.class, LEFT_NAME);
        right = hw.get(DcMotor.class, RIGHT_NAME);
        claw  = hw.get(Servo.class, CLAW_NAME);
        left.setDirection(DcMotorSimple.Direction.REVERSE);
        closeClaw();
    }

    public void drive(double drive, double turn) {
        drive = deadband(drive);
        turn  = deadband(turn);
        double l = drive + turn, r = drive - turn;
        double max = Math.max(1.0, Math.max(Math.abs(l), Math.abs(r)));
        left.setPower(l / max);
        right.setPower(r / max);
    }

    public void stop()      { left.setPower(0); right.setPower(0); }
    public void openClaw()  { claw.setPosition(CLAW_OPEN); }
    public void closeClaw() { claw.setPosition(CLAW_CLOSED); }

    private static double deadband(double v) {
        return Math.abs(v) < DEADBAND ? 0 : v;
    }
}

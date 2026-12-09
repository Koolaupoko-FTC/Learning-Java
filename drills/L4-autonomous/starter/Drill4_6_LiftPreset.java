package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Drill 4.6: gamepad2 Y sends the lift to HIGH, A sends it home, while gamepad1 keeps driving.
 * Sim: Virtual Robot "Arm Bot"; its extending arm stands in for a lift.
 */
@TeleOp(name = "4.6 Lift Preset", group = "Drills")
public class Drill4_6_LiftPreset extends LinearOpMode {
    static final int HOME = 0, HIGH = 2000;
    static final double LIFT_POWER = 0.8;
    enum Lift { IDLE, RAISING, HOLD, LOWERING }

    @Override
    public void runOpMode() {
        // Sim names: Virtual Robot "Arm Bot" (mecanum + arm_motor). Left side is reversed.
        DcMotor frontLeft  = hardwareMap.get(DcMotor.class, "front_left_motor");
        DcMotor backLeft   = hardwareMap.get(DcMotor.class, "back_left_motor");
        DcMotor frontRight = hardwareMap.get(DcMotor.class, "front_right_motor");
        DcMotor backRight  = hardwareMap.get(DcMotor.class, "back_right_motor");
        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        DcMotor lift = hardwareMap.get(DcMotor.class, "arm_motor");   // sim: extends 0..2240 ticks
        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        lift.setTargetPosition(0);
        lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        Lift state = Lift.IDLE;

        waitForStart();
        lift.setPower(LIFT_POWER);
        while (opModeIsActive()) {
            // Driving runs EVERY loop, no matter what the lift is doing.
            double y = -gamepad1.left_stick_y, x = gamepad1.left_stick_x, rx = gamepad1.right_stick_x;
            double d = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);
            frontLeft.setPower((y + x + rx) / d);
            backLeft.setPower((y - x + rx) / d);
            frontRight.setPower((y - x - rx) / d);
            backRight.setPower((y + x - rx) / d);

            // TODO: the lift state machine (see Coding Track, building block 9):
            //   IDLE:     if gamepad2.y -> setTargetPosition(HIGH), RAISING
            //   RAISING:  when !lift.isBusy() -> HOLD
            //   HOLD:     if gamepad2.a -> setTargetPosition(HOME), LOWERING
            //   LOWERING: when !lift.isBusy() -> IDLE
            // Never use a while loop or sleep() in here. Why not?

            telemetry.addData("lift state", state);
            telemetry.addData("lift ticks", lift.getCurrentPosition());
            telemetry.update();
        }
    }
}

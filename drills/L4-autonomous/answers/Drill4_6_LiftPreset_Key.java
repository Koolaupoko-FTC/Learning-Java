package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Answer key, drill 4.6. A blocking "raise the lift" (while (lift.isBusy()) ...) would freeze the
 * driving code until the lift arrives. The switch below only CHECKS and moves on, so both run together.
 */
@TeleOp(name = "4.6 Lift Preset (key)", group = "Drill Keys")
public class Drill4_6_LiftPreset_Key extends LinearOpMode {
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

            switch (state) {
                case IDLE:
                    if (gamepad2.y) { lift.setTargetPosition(HIGH); state = Lift.RAISING; }
                    break;
                case RAISING:
                    if (!lift.isBusy()) state = Lift.HOLD;
                    break;
                case HOLD:
                    if (gamepad2.a) { lift.setTargetPosition(HOME); state = Lift.LOWERING; }
                    break;
                case LOWERING:
                    if (!lift.isBusy()) state = Lift.IDLE;
                    break;
            }
            telemetry.addData("lift state", state);
            telemetry.addData("lift ticks", lift.getCurrentPosition());
            telemetry.update();
        }
    }
}

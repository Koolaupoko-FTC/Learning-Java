package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Drill 2.4: hold RIGHT BUMPER for 30% speed. */
@TeleOp(name = "2.4 Slow Mode", group = "Drills")
public class Drill2_4_SlowMode extends LinearOpMode {

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.left_stick_x;
            // TODO 1: make a boolean "slow" from gamepad1.right_bumper.
            // TODO 2: make a double "scale": 0.3 when slow, 1.0 otherwise (try the ? : operator).
            // TODO 3: arcade mix + normalize, multiply both powers by scale, set powers.
            // TODO 4: show "SLOW" or "FULL" on telemetry.
            telemetry.update();
        }
    }
}

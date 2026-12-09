package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Drill 3.3: show encoder ticks while you move the robot a known distance.
 * Robot: push it 1 m (39.37 in) by hand. Sim: drive slowly forward exactly one field tile (24 in).
 * Then compute ticks per inch = ticks / inches, and compare with the theory.
 */
@TeleOp(name = "3.3 Encoder Ticks", group = "Drills")
public class Drill3_3_EncoderTicks extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);
        // TODO 1: reset both encoders (STOP_AND_RESET_ENCODER, then RUN_USING_ENCODER).

        waitForStart();
        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y * 0.3;   // slow, for careful measuring
            left.setPower(drive);
            right.setPower(drive);
            // TODO 2: show left.getCurrentPosition() and right.getCurrentPosition().
            // TODO 3: press A to reset the encoders to 0 again.
            telemetry.update();
        }
    }
}

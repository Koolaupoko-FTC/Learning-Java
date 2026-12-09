package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Answer key, drill 2.4. Scale AFTER normalizing, otherwise slow mode stops being 30% at the corners. */
@TeleOp(name = "2.4 Slow Mode (key)", group = "Drill Keys")
public class Drill2_4_SlowMode_Key extends LinearOpMode {
    static final double SLOW_SCALE = 0.3;

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.left_stick_x;
            boolean slow = gamepad1.right_bumper;
            double scale = slow ? SLOW_SCALE : 1.0;

            double l = drive + turn, r = drive - turn;
            double max = Math.max(1.0, Math.max(Math.abs(l), Math.abs(r)));
            left.setPower(l / max * scale);
            right.setPower(r / max * scale);
            telemetry.addData("speed", slow ? "SLOW" : "FULL");
            telemetry.update();
        }
    }
}

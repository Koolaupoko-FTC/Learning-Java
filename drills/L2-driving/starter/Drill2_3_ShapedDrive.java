package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Drill 2.3: add a deadband and cubic scaling to arcade drive. Hold LEFT BUMPER to drive "raw" for the A/B test. */
@TeleOp(name = "2.3 Shaped Drive", group = "Drills")
public class Drill2_3_ShapedDrive extends LinearOpMode {
    // TODO 1: write   static double deadband(double v, double band)   -> 0 if |v| < band, else v
    // TODO 2: write   static double cubic(double v)                     -> v * v * v

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            boolean raw = gamepad1.left_bumper;
            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.left_stick_x;
            if (!raw) {
                // TODO 3: drive = cubic(deadband(drive, 0.05)); same for turn.
            }
            // TODO 4: arcade mix + normalize (copy from 2.2), set powers.
            telemetry.addData("mode", raw ? "RAW" : "SHAPED");
            telemetry.update();
        }
    }
}

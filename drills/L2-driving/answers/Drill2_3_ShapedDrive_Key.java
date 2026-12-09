package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Answer key, drill 2.3. Cubic keeps the sign (unlike square) and gives fine control near the center. */
@TeleOp(name = "2.3 Shaped Drive (key)", group = "Drill Keys")
public class Drill2_3_ShapedDrive_Key extends LinearOpMode {
    static final double DEADBAND = 0.05;

    static double deadband(double v, double band) {
        return Math.abs(v) < band ? 0 : v;
    }

    static double cubic(double v) {
        return v * v * v;
    }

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
                drive = cubic(deadband(drive, DEADBAND));
                turn  = cubic(deadband(turn, DEADBAND));
            }
            double l = drive + turn, r = drive - turn;
            double max = Math.max(1.0, Math.max(Math.abs(l), Math.abs(r)));
            left.setPower(l / max);
            right.setPower(r / max);
            telemetry.addData("mode", raw ? "RAW" : "SHAPED");
            telemetry.addData("drive/turn", "%.2f / %.2f", drive, turn);
            telemetry.update();
        }
    }
}

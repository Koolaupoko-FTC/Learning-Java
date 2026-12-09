package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Answer key, drill 2.6. Dividing by d keeps every power in [-1, 1] and keeps the wheel ratios. */
@TeleOp(name = "2.6 Mecanum Drive (key)", group = "Drill Keys")
public class Drill2_6_MecanumDrive_Key extends LinearOpMode {
    @Override
    public void runOpMode() {
        // Sim names: Virtual Robot "Mecanum Bot". Left side is reversed.
        DcMotor frontLeft  = hardwareMap.get(DcMotor.class, "front_left_motor");
        DcMotor backLeft   = hardwareMap.get(DcMotor.class, "back_left_motor");
        DcMotor frontRight = hardwareMap.get(DcMotor.class, "front_right_motor");
        DcMotor backRight  = hardwareMap.get(DcMotor.class, "back_right_motor");
        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            double y  = -gamepad1.left_stick_y;
            double x  =  gamepad1.left_stick_x;
            double rx =  gamepad1.right_stick_x;
            double d  = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);

            frontLeft.setPower((y + x + rx) / d);
            backLeft.setPower((y - x + rx) / d);
            frontRight.setPower((y - x - rx) / d);
            backRight.setPower((y + x - rx) / d);

            telemetry.addData("y / x / rx", "%.2f / %.2f / %.2f", y, x, rx);
            telemetry.update();
        }
    }
}

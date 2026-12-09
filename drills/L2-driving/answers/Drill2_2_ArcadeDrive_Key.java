package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Answer key, drill 2.2. Dividing both sides by the same number keeps the turn ratio; clamping each side alone would not. */
@TeleOp(name = "2.2 Arcade Drive (key)", group = "Drill Keys")
public class Drill2_2_ArcadeDrive_Key extends LinearOpMode {

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.left_stick_x;
            double leftPower  = drive + turn;
            double rightPower = drive - turn;

            double max = Math.max(1.0, Math.max(Math.abs(leftPower), Math.abs(rightPower)));
            telemetry.addData("raw", "L %.2f  R %.2f", leftPower, rightPower);
            leftPower  /= max;
            rightPower /= max;

            left.setPower(leftPower);
            right.setPower(rightPower);
            telemetry.addData("normalized", "L %.2f  R %.2f", leftPower, rightPower);
            telemetry.update();
        }
    }
}

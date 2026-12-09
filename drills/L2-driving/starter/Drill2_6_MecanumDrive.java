package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Drill 2.6: robot-centric mecanum drive. Left stick = move/strafe, right stick X = rotate. */
@TeleOp(name = "2.6 Mecanum Drive", group = "Drills")
public class Drill2_6_MecanumDrive extends LinearOpMode {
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
            double y  = -gamepad1.left_stick_y;   // forward
            double x  =  gamepad1.left_stick_x;   // strafe right
            double rx =  gamepad1.right_stick_x;  // rotate clockwise
            // TODO 1: compute the four wheel powers:
            //   frontLeft = y + x + rx    backLeft = y - x + rx
            //   frontRight = y - x - rx   backRight = y + x - rx
            // TODO 2: normalize by d = max(|y| + |x| + |rx|, 1) and set the powers.
            // TODO 3: drive a square by strafing only. Does the robot rotate? Why might it?
            telemetry.update();
        }
    }
}

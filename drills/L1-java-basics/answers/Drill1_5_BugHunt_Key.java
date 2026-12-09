package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Answer key, drill 1.5. The three planted bugs:
 *  1. Config name "leftmotor" should be "left_motor". Symptom: error at INIT naming the missing device.
 *  2. waitForStart() was missing. Symptom: opModeIsActive() is false during INIT, so the loop
 *     never runs and nothing happens after START.
 *  3. The left motor wasn't reversed. Symptom: pushing forward makes the robot spin in place.
 */
@TeleOp(name = "1.5 Bug Hunt (key)", group = "Drill Keys")
public class Drill1_5_BugHunt_Key extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");      // bug 1
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);                  // bug 3

        telemetry.addLine("Ready");
        telemetry.update();
        waitForStart();                                                      // bug 2

        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.right_stick_x;
            left.setPower(drive + turn);
            right.setPower(drive - turn);
            telemetry.addData("drive", drive);
            telemetry.addData("turn", turn);
            telemetry.update();
        }
    }
}

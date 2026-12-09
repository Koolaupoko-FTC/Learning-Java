package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

/**
 * Drill 1.5: Bug hunt.
 * This OpMode should drive the Two Wheel Bot with the left stick (forward/back) and
 * right stick (turn). It builds fine, but it does NOT work. Find and fix every bug.
 * Use the error messages, telemetry, and the robot's behaviour as clues. Write each bug
 * and its fix in your notebook.
 */
@TeleOp(name = "1.5 Bug Hunt", group = "Drills")
public class Drill1_5_BugHunt extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "leftmotor");
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");

        telemetry.addLine("Ready");
        telemetry.update();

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

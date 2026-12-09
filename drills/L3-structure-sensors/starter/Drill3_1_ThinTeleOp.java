package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Drill 3.1: a "thin" TeleOp. It reads the gamepad and calls RobotHardware. No hardwareMap here! */
@TeleOp(name = "3.1 Thin TeleOp", group = "Drills")
public class Drill3_1_ThinTeleOp extends LinearOpMode {
    @Override
    public void runOpMode() {
        RobotHardware robot = new RobotHardware(this);
        robot.init();

        waitForStart();
        while (opModeIsActive()) {
            // TODO: robot.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x);
            // TODO: A opens the claw, B closes it.
            telemetry.update();
        }
    }
}

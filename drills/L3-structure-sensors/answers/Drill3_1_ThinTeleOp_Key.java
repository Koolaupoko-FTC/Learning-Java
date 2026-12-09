package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Answer key, drill 3.1. */
@TeleOp(name = "3.1 Thin TeleOp (key)", group = "Drill Keys")
public class Drill3_1_ThinTeleOp_Key extends LinearOpMode {
    @Override
    public void runOpMode() {
        RobotHardwareKey robot = new RobotHardwareKey(this);
        robot.init();

        waitForStart();
        while (opModeIsActive()) {
            robot.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x);
            if (gamepad1.a) robot.openClaw();
            if (gamepad1.b) robot.closeClaw();
            telemetry.update();
        }
        robot.stop();
    }
}

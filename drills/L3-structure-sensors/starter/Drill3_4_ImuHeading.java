package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

/**
 * Drill 3.4: show the IMU heading, then spin the robot slowly all the way round.
 * Predict first: what number will you see just before and just after facing straight backwards?
 * (Sim: drag the robot with the right mouse button, or drive with the Two Wheel Bot.)
 */
@TeleOp(name = "3.4 IMU Heading", group = "Drills")
public class Drill3_4_ImuHeading extends LinearOpMode {
    @Override
    public void runOpMode() {
        IMU imu = hardwareMap.get(IMU.class, "imu");
        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,      // TBD: match how the hub is mounted
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD)));
        imu.resetYaw();

        waitForStart();
        while (opModeIsActive()) {
            // TODO 1: double heading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
            // TODO 2: show it. Which way is positive: clockwise or counter-clockwise?
            // TODO 3: press Y to call imu.resetYaw(). What does "0" mean after that?
            telemetry.update();
        }
    }
}

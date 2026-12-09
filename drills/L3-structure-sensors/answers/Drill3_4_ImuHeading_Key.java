package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

/**
 * Answer key, drill 3.4. Heading is counter-clockwise positive and jumps from +180 to -180.
 * That jump is why turnTo() needs wrapDegrees(): turning from 170 to -170 is 20 degrees, not 340.
 */
@TeleOp(name = "3.4 IMU Heading (key)", group = "Drill Keys")
public class Drill3_4_ImuHeading_Key extends LinearOpMode {
    @Override
    public void runOpMode() {
        IMU imu = hardwareMap.get(IMU.class, "imu");
        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,      // TBD: match how the hub is mounted
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD)));
        imu.resetYaw();
        double target = 170;   // demo target for the wrap-around lesson

        waitForStart();
        while (opModeIsActive()) {
            double heading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
            if (gamepad1.y) imu.resetYaw();

            telemetry.addData("heading", "%.1f", heading);
            telemetry.addData("naive error to 170", "%.1f", target - heading);
            telemetry.addData("wrapped error to 170", "%.1f", wrapDegrees(target - heading));
            telemetry.addLine("Y = reset yaw");
            telemetry.update();
        }
    }

    static double wrapDegrees(double a) {
        while (a > 180)   a -= 360;
        while (a <= -180) a += 360;
        return a;
    }
}

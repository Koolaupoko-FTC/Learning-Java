package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

/**
 * Answer key, drill 3.5. Only limit forward motion, so the driver can always back away.
 * Real sensors sometimes report a huge value when nothing is in range; that reads as "far", which is safe.
 */
@TeleOp(name = "3.5 Distance Slowdown (key)", group = "Drill Keys")
public class Drill3_5_DistanceSlowdown_Key extends LinearOpMode {
    static final double SLOW_ZONE_CM = 30;
    static final double SLOW_POWER   = 0.2;

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);
        DistanceSensor front = hardwareMap.get(DistanceSensor.class, "front_distance");

        waitForStart();
        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.left_stick_x;
            double cm = front.getDistance(DistanceUnit.CM);

            boolean limited = cm < SLOW_ZONE_CM && drive > SLOW_POWER;
            if (limited) drive = SLOW_POWER;

            double l = drive + turn, r = drive - turn;
            double max = Math.max(1.0, Math.max(Math.abs(l), Math.abs(r)));
            left.setPower(l / max);
            right.setPower(r / max);

            telemetry.addData("front cm", "%.0f", cm);
            telemetry.addData("limited", limited);
            telemetry.update();
        }
    }
}

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

/** Drill 3.5: arcade drive that slows down automatically when something is closer than 30 cm in front. */
@TeleOp(name = "3.5 Distance Slowdown", group = "Drills")
public class Drill3_5_DistanceSlowdown extends LinearOpMode {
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
            // TODO 1: double cm = front.getDistance(DistanceUnit.CM);
            // TODO 2: if cm < 30 AND drive > 0 (moving forward), limit drive to 0.2.
            //         Why only when moving forward?
            // TODO 3: arcade mix + normalize, set powers, show cm and whether you're limited.
            telemetry.update();
        }
    }
}

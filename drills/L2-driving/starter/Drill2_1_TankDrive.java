package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Drill 2.1: tank drive. Left stick Y drives the left side, right stick Y drives the right side. */
@TeleOp(name = "2.1 Tank Drive", group = "Drills")
public class Drill2_1_TankDrive extends LinearOpMode {

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            // TODO 1: read both stick Y values (remember: pushing up gives a NEGATIVE number).
            // TODO 2: set each motor's power.
            // TODO 3: show both powers on telemetry.
            telemetry.update();
        }
    }
}

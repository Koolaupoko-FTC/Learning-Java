package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Drill 1.4: write a method that squares a number, and show the stick value squared. */
@TeleOp(name = "1.4 Square Method", group = "Drills")
public class Drill1_4_SquareMethod extends LinearOpMode {

    // TODO 1: write   double square(double x)   that returns x times x.

    @Override
    public void runOpMode() {
        waitForStart();
        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y;   // pushed up = positive
            // TODO 2: call square(y) and show both y and the result.
            // Question: what happens to the sign when y is negative? Is that good for driving?
            telemetry.update();
        }
    }
}

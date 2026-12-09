package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Drill 1.3: show LEFT / RIGHT / CENTER depending on the left stick X. */
@TeleOp(name = "1.3 Stick Direction", group = "Drills")
public class Drill1_3_StickDirection extends LinearOpMode {
    @Override
    public void runOpMode() {
        waitForStart();
        while (opModeIsActive()) {
            double x = gamepad1.left_stick_x;   // -1 = full left, +1 = full right
            String direction = "?";

            // TODO: use if / else if / else to set direction.
            //       Hint: a stick never sits at exactly 0. Pick a threshold like 0.2.

            telemetry.addData("x", "%.2f", x);
            telemetry.addData("Direction", direction);
            telemetry.update();
        }
    }
}

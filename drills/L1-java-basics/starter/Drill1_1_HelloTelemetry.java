package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Drill 1.1: print your name, then a counter that goes up every loop. */
@TeleOp(name = "1.1 Hello Telemetry", group = "Drills")
public class Drill1_1_HelloTelemetry extends LinearOpMode {
    @Override
    public void runOpMode() {
        // TODO 1: make a String variable holding your name.
        // TODO 2: make an int variable for the loop counter, starting at 0.

        telemetry.addLine("Press START");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            // TODO 3: add 1 to the counter.
            // TODO 4: show your name and the counter with telemetry.addData(...).
            telemetry.update();
        }
    }
}

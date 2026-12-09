package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Answer key, drill 1.1. */
@TeleOp(name = "1.1 Hello Telemetry (key)", group = "Drill Keys")
public class Drill1_1_HelloTelemetry_Key extends LinearOpMode {
    @Override
    public void runOpMode() {
        String name = "Ada";
        int count = 0;

        telemetry.addLine("Press START");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            count++;                              // same as count = count + 1
            telemetry.addData("Name", name);
            telemetry.addData("Loop", count);
            telemetry.update();
        }
    }
}

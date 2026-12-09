package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

/** Answer key, drill 1.2. */
@TeleOp(name = "1.2 Loop Rate (key)", group = "Drill Keys")
public class Drill1_2_LoopRate_Key extends LinearOpMode {
    @Override
    public void runOpMode() {
        int loops = 0;
        ElapsedTime timer = new ElapsedTime();

        waitForStart();
        timer.reset();

        while (opModeIsActive()) {
            loops++;
            double seconds = timer.seconds();
            double loopsPerSec = seconds > 0 ? loops / seconds : 0;   // avoid dividing by zero

            telemetry.addData("Loops", loops);
            telemetry.addData("Seconds", "%.1f", seconds);
            telemetry.addData("Loops/sec", "%.0f", loopsPerSec);
            telemetry.update();
        }
    }
}

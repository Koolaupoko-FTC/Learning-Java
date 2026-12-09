package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

/** Drill 1.2: show loop count, seconds elapsed, and loops per second. */
@TeleOp(name = "1.2 Loop Rate", group = "Drills")
public class Drill1_2_LoopRate extends LinearOpMode {
    @Override
    public void runOpMode() {
        int loops = 0;
        ElapsedTime timer = new ElapsedTime();

        waitForStart();
        timer.reset();   // start timing from START, not from INIT

        while (opModeIsActive()) {
            loops++;
            // TODO 1: read the elapsed seconds from the timer.
            // TODO 2: compute loops per second (watch out: what happens at 0 seconds?).
            // TODO 3: show loops, seconds, and loops/sec.
            telemetry.update();
        }
    }
}

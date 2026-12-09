package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

/**
 * Drill 4.4: drive a 24 in square: 4 times (drive, turn left 90). Mark the start spot.
 * How far off is the end point? Run it twice: once turning by +90 each time (relative),
 * once turning to 90, 180, -90, 0 (absolute). Which ends closer? Why?
 */
@Autonomous(name = "4.4 Square", group = "Drills")
public class Drill4_4_Square extends LinearOpMode {
    DrillBot bot;

    @Override
    public void runOpMode() {
        bot = new DrillBot(this);
        bot.init();
        waitForStart();

        // TODO: a for-loop that runs 4 times: driveInches(24, ...) then turnTo(...).

        telemetry.addData("final heading", "%.1f", bot.getHeading());
        telemetry.update();
        while (opModeIsActive()) idle();
    }

    boolean driveInches(double inches, double power, double timeoutSec) {
        // TODO: paste your 4.3 version.
        return false;
    }

    boolean turnTo(double targetDeg, double timeoutSec) {
        // TODO: paste your 4.3 version.
        return false;
    }
}

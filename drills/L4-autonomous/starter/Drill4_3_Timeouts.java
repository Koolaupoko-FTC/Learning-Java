package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Drill 4.3: add a timeout to driveInches() and turnTo(). Prove it works by BLOCKING the robot:
 * robot = hold it; sim = start it facing a wall less than 24 in away.
 * Without a timeout the OpMode hangs forever. With one, it gives up and carries on.
 */
@Autonomous(name = "4.3 Timeouts", group = "Drills")
public class Drill4_3_Timeouts extends LinearOpMode {
    DrillBot bot;

    @Override
    public void runOpMode() {
        bot = new DrillBot(this);
        bot.init();
        waitForStart();

        boolean drove = driveInches(24, 0.5, 3.0);
        boolean turned = turnTo(90, 2.0);
        telemetry.addData("drive", drove ? "finished" : "TIMED OUT");
        telemetry.addData("turn", turned ? "finished" : "TIMED OUT");
        telemetry.update();
        while (opModeIsActive()) idle();
    }

    /** @return true if it reached the target, false if it timed out. */
    boolean driveInches(double inches, double power, double timeoutSec) {
        // TODO 1: paste your 4.1 driveInches here.
        // TODO 2: make an ElapsedTime when you start; add "&& t.seconds() < timeoutSec" to the while.
        // TODO 3: return whether you finished before the timeout.
        return false;
    }

    /** @return true if it reached the heading, false if it timed out. */
    boolean turnTo(double targetDeg, double timeoutSec) {
        // TODO 4: same idea for your 4.2 turnTo.
        return false;
    }
}

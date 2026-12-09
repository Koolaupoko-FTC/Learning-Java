package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Drill 4.2: turnTo(90) with P-control. Try three values of kP (e.g. 0.005, 0.02, 0.08)
 * and describe what changes: speed, overshoot, wobble, stopping short.
 */
@Autonomous(name = "4.2 Turn To", group = "Drills")
public class Drill4_2_TurnTo extends LinearOpMode {
    static final double TARGET_DEG = 90;
    static final double KP = 0.02;          // TODO: try 3 values
    static final double TOLERANCE_DEG = 1.5;
    DrillBot bot;

    @Override
    public void runOpMode() {
        bot = new DrillBot(this);
        bot.init();
        waitForStart();

        ElapsedTime t = new ElapsedTime();
        turnTo(TARGET_DEG);
        telemetry.addData("kP", KP);
        telemetry.addData("final heading", "%.1f", bot.getHeading());
        telemetry.addData("time (s)", "%.2f", t.seconds());
        telemetry.update();
        while (opModeIsActive()) idle();
    }

    void turnTo(double targetDeg) {
        // TODO 1: error = DrillBot.wrapDegrees(targetDeg - bot.getHeading())
        // TODO 2: while opModeIsActive() and |error| > TOLERANCE_DEG:
        //           power = clamp(error * KP, -0.5, 0.5)
        //           bot.setDrive(-power, power)       (positive error = turn left / CCW)
        //           recompute error; show it
        // TODO 3: stop.
    }
}

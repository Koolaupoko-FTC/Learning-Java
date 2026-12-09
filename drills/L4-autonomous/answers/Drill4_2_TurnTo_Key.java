package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Answer key, drill 4.2. Typical results: small kP = slow and may stall short of the target
 * (power too small to move); large kP = fast but overshoots/wobbles. That stall is the lead-in to PID (5.2).
 * D-pad up/down changes kP during INIT so you don't have to rebuild between tries.
 */
@Autonomous(name = "4.2 Turn To (key)", group = "Drill Keys")
public class Drill4_2_TurnTo_Key extends LinearOpMode {
    static final double TARGET_DEG = 90;
    static final double TOLERANCE_DEG = 1.5;
    static final double MAX_POWER = 0.5;
    double kP = 0.02;
    DrillBot bot;

    @Override
    public void runOpMode() {
        bot = new DrillBot(this);
        bot.init();

        boolean lastUp = false, lastDown = false;
        while (opModeInInit()) {
            if (gamepad1.dpad_up && !lastUp)     kP *= 2;
            if (gamepad1.dpad_down && !lastDown) kP /= 2;
            lastUp = gamepad1.dpad_up;
            lastDown = gamepad1.dpad_down;
            telemetry.addData("kP (dpad up/down)", "%.4f", kP);
            telemetry.update();
        }

        ElapsedTime t = new ElapsedTime();
        turnTo(TARGET_DEG);
        telemetry.addData("kP", "%.4f", kP);
        telemetry.addData("final heading", "%.1f", bot.getHeading());
        telemetry.addData("time (s)", "%.2f", t.seconds());
        telemetry.update();
        while (opModeIsActive()) idle();
    }

    void turnTo(double targetDeg) {
        double error = DrillBot.wrapDegrees(targetDeg - bot.getHeading());
        while (opModeIsActive() && Math.abs(error) > TOLERANCE_DEG) {
            double power = DrillBot.clamp(error * kP, -MAX_POWER, MAX_POWER);
            bot.setDrive(-power, power);
            error = DrillBot.wrapDegrees(targetDeg - bot.getHeading());
            telemetry.addData("error", "%.1f", error);
            telemetry.addData("power", "%.2f", power);
            telemetry.update();
        }
        bot.stop();
    }
}

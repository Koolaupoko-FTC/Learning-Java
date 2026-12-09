package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Answer key, drill 5.2. I removes the "stalls just short" error from P-only; D damps overshoot.
 * The integral is clamped and only builds up near the target ("anti-windup"), otherwise it
 * grows huge during the big early error and causes a large overshoot. Starting values are
 * guesses; tune in the sim, then again on the robot.
 */
@Autonomous(name = "5.2 PID Turn (key)", group = "Drill Keys")
public class Drill5_2_PidTurn_Key extends LinearOpMode {
    static final double KP = 0.02, KI = 0.02, KD = 0.002;
    static final double I_ZONE_DEG = 10, I_MAX = 10;
    static final double TOLERANCE_DEG = 1.0, SETTLE_SEC = 0.3, TIMEOUT_SEC = 5, MAX_POWER = 0.6;
    static final double TARGET_DEG = 90;

    @Override
    public void runOpMode() {
        DrillBot bot = new DrillBot(this);
        bot.init();
        boolean pOnly = false;
        while (opModeInInit()) {
            pOnly = gamepad1.x;
            telemetry.addData("mode (hold X = P only)", pOnly ? "P" : "PID");
            telemetry.update();
        }

        ElapsedTime t = new ElapsedTime(), dt = new ElapsedTime(), inside = new ElapsedTime();
        double integral = 0, lastError = DrillBot.wrapDegrees(TARGET_DEG - bot.getHeading());
        boolean settled = false;

        while (opModeIsActive() && t.seconds() < TIMEOUT_SEC) {
            double error = DrillBot.wrapDegrees(TARGET_DEG - bot.getHeading());
            double seconds = Math.max(dt.seconds(), 1e-3);
            dt.reset();

            if (Math.abs(error) < I_ZONE_DEG) integral += error * seconds;
            else integral = 0;
            integral = DrillBot.clamp(integral, -I_MAX, I_MAX);
            double derivative = (error - lastError) / seconds;
            lastError = error;

            double power = pOnly ? KP * error : KP * error + KI * integral + KD * derivative;
            bot.setDrive(-DrillBot.clamp(power, -MAX_POWER, MAX_POWER), DrillBot.clamp(power, -MAX_POWER, MAX_POWER));

            if (Math.abs(error) > TOLERANCE_DEG) inside.reset();
            else if (inside.seconds() >= SETTLE_SEC) { settled = true; break; }

            telemetry.addData("error", "%.2f", error);
            telemetry.addData("P / I / D", "%.3f / %.3f / %.3f", KP * error, KI * integral, KD * derivative);
            telemetry.update();
        }
        bot.stop();
        telemetry.addData("mode", pOnly ? "P" : "PID");
        telemetry.addData("result", settled ? "settled" : "did NOT settle");
        telemetry.addData("time (s)", "%.2f", t.seconds());
        telemetry.addData("final heading", "%.2f", bot.getHeading());
        telemetry.update();
        while (opModeIsActive()) idle();
    }
}

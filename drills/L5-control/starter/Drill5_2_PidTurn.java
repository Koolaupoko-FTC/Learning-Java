package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Drill 5.2: add I and D to your turnTo. Compare settle time (time until the heading stays inside
 * the tolerance) for P-only vs PID. Hold X during INIT for P-only.
 */
@Autonomous(name = "5.2 PID Turn", group = "Drills")
public class Drill5_2_PidTurn extends LinearOpMode {
    static final double KP = 0.02, KI = 0.0, KD = 0.0;   // TODO: tune KI and KD
    static final double TOLERANCE_DEG = 1.0, SETTLE_SEC = 0.3, TIMEOUT_SEC = 5;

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

        ElapsedTime t = new ElapsedTime(), dt = new ElapsedTime();
        double integral = 0, lastError = DrillBot.wrapDegrees(90 - bot.getHeading());
        // TODO: loop until settled (inside tolerance for SETTLE_SEC) or TIMEOUT_SEC:
        //   error = wrap(90 - heading)
        //   integral += error * dt;          derivative = (error - lastError) / dt
        //   power = KP*error + KI*integral + KD*derivative   (just KP*error if pOnly)
        //   setDrive(-power, power); lastError = error; dt.reset()
        bot.stop();
        telemetry.addData("settle time (s)", "%.2f", t.seconds());
        telemetry.update();
        while (opModeIsActive()) idle();
    }
}

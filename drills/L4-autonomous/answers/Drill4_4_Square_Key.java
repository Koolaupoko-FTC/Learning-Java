package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

/**
 * Answer key, drill 4.4. Absolute headings (90, 180, -90, 0) stop turn errors from adding up,
 * because each turn corrects the previous one. Relative turns (heading + 90) let errors build up.
 * Distance errors still build up either way, which is why teams add odometry later.
 * Hold X during INIT to use relative turns for the comparison.
 */
@Autonomous(name = "4.4 Square (key)", group = "Drill Keys")
public class Drill4_4_Square_Key extends LinearOpMode {
    static final double SIDE_IN = 24;

    @Override
    public void runOpMode() {
        DrillBot bot = new DrillBot(this);
        bot.init();
        AutoMovesKey moves = new AutoMovesKey(this, bot);

        boolean relative = false;
        while (opModeInInit()) {
            relative = gamepad1.x;
            telemetry.addData("turn mode (hold X = relative)", relative ? "RELATIVE" : "ABSOLUTE");
            telemetry.update();
        }

        for (int side = 1; side <= 4 && opModeIsActive(); side++) {
            moves.driveInches(SIDE_IN, 0.5, 4.0);
            double target = relative
                    ? DrillBot.wrapDegrees(bot.getHeading() + 90)
                    : DrillBot.wrapDegrees(side * 90);
            moves.turnTo(target, 3.0);
        }

        telemetry.addData("mode", relative ? "RELATIVE" : "ABSOLUTE");
        telemetry.addData("final heading (want 0)", "%.1f", bot.getHeading());
        telemetry.update();
        while (opModeIsActive()) idle();
    }
}

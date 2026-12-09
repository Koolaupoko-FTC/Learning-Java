package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

/** Answer key, drill 4.3. The timeout logic itself lives in AutoMovesKey. */
@Autonomous(name = "4.3 Timeouts (key)", group = "Drill Keys")
public class Drill4_3_Timeouts_Key extends LinearOpMode {
    @Override
    public void runOpMode() {
        DrillBot bot = new DrillBot(this);
        bot.init();
        AutoMovesKey moves = new AutoMovesKey(this, bot);
        waitForStart();

        boolean drove = moves.driveInches(24, 0.5, 3.0);
        boolean turned = moves.turnTo(90, 2.0);
        telemetry.addData("drive", drove ? "finished" : "TIMED OUT");
        telemetry.addData("turn", turned ? "finished" : "TIMED OUT");
        telemetry.update();
        while (opModeIsActive()) idle();
    }
}

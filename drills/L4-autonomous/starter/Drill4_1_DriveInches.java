package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Drill 4.1: write driveInches(), then measure commanded vs actual distance over 5 runs.
 * Uses the provided DrillBot (drills/common). Record each run's error in your notebook.
 */
@Autonomous(name = "4.1 Drive Inches", group = "Drills")
public class Drill4_1_DriveInches extends LinearOpMode {
    static final double DISTANCE_IN = 24;
    static final double POWER = 0.5;
    DrillBot bot;

    @Override
    public void runOpMode() {
        bot = new DrillBot(this);
        bot.init();
        telemetry.addLine("Line the robot up on a tile edge, then START");
        telemetry.update();
        waitForStart();

        driveInches(DISTANCE_IN, POWER);
        sleep(500);   // let the robot settle before measuring

        telemetry.addData("commanded (in)", DISTANCE_IN);
        telemetry.addData("actual L/R (in)", "%.2f / %.2f", bot.leftInches(), bot.rightInches());
        telemetry.update();
        while (opModeIsActive()) idle();   // keep the result on screen
    }

    void driveInches(double inches, double power) {
        // TODO 1: target ticks = inches * DrillBot.TICKS_PER_IN, rounded to an int.
        // TODO 2: for BOTH motors: STOP_AND_RESET_ENCODER, setTargetPosition(target),
        //         RUN_TO_POSITION, setPower(|power|). (Order matters: target BEFORE run mode.)
        // TODO 3: wait while opModeIsActive() and either motor isBusy(). Show progress.
        // TODO 4: stop the motors.
    }
}

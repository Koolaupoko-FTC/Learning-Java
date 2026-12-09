package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/** Answer key, drill 4.1. */
@Autonomous(name = "4.1 Drive Inches (key)", group = "Drill Keys")
public class Drill4_1_DriveInches_Key extends LinearOpMode {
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
        double stopL = bot.leftInches(), stopR = bot.rightInches();
        sleep(500);

        double l = bot.leftInches(), r = bot.rightInches();
        telemetry.addData("commanded (in)", DISTANCE_IN);
        telemetry.addData("at stop L/R (in)", "%.2f / %.2f", stopL, stopR);
        telemetry.addData("settled L/R (in)", "%.2f / %.2f", l, r);
        telemetry.addData("error (in)", "%.2f", (l + r) / 2 - DISTANCE_IN);
        telemetry.update();
        while (opModeIsActive()) idle();
    }

    void driveInches(double inches, double power) {
        int target = (int) Math.round(inches * DrillBot.TICKS_PER_IN);
        for (DcMotor m : new DcMotor[]{bot.left, bot.right}) {
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setTargetPosition(target);                 // target BEFORE run-to-position
            m.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            m.setPower(Math.abs(power));
        }
        while (opModeIsActive() && (bot.left.isBusy() || bot.right.isBusy())) {
            telemetry.addData("target", target);
            telemetry.addData("L/R ticks", "%d / %d", bot.left.getCurrentPosition(), bot.right.getCurrentPosition());
            telemetry.update();
        }
        bot.stop();
    }
}

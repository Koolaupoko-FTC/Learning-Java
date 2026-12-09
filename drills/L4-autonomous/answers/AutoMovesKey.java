package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Answer key, drill 4.3: driveInches() and turnTo() with timeouts. Used by the 4.4 and 5.2 keys.
 * Each returns true if it finished, false if it timed out, so the caller can decide what to do.
 */
public class AutoMovesKey {
    public static final double TURN_KP = 0.02;
    public static final double TURN_TOLERANCE_DEG = 1.5;
    public static final double TURN_MAX_POWER = 0.5;

    private final LinearOpMode op;
    private final DrillBot bot;

    public AutoMovesKey(LinearOpMode op, DrillBot bot) {
        this.op = op;
        this.bot = bot;
    }

    public boolean driveInches(double inches, double power, double timeoutSec) {
        int target = (int) Math.round(inches * DrillBot.TICKS_PER_IN);
        for (DcMotor m : new DcMotor[]{bot.left, bot.right}) {
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setTargetPosition(target);
            m.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            m.setPower(Math.abs(power));
        }
        ElapsedTime t = new ElapsedTime();
        while (op.opModeIsActive() && (bot.left.isBusy() || bot.right.isBusy())
                && t.seconds() < timeoutSec) {
            op.idle();
        }
        boolean finished = t.seconds() < timeoutSec;
        bot.stop();
        for (DcMotor m : new DcMotor[]{bot.left, bot.right}) m.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        return finished;
    }

    public boolean turnTo(double targetDeg, double timeoutSec) {
        ElapsedTime t = new ElapsedTime();
        double error = DrillBot.wrapDegrees(targetDeg - bot.getHeading());
        while (op.opModeIsActive() && Math.abs(error) > TURN_TOLERANCE_DEG && t.seconds() < timeoutSec) {
            double power = DrillBot.clamp(error * TURN_KP, -TURN_MAX_POWER, TURN_MAX_POWER);
            bot.setDrive(-power, power);
            error = DrillBot.wrapDegrees(targetDeg - bot.getHeading());
        }
        bot.stop();
        return Math.abs(error) <= TURN_TOLERANCE_DEG;
    }
}

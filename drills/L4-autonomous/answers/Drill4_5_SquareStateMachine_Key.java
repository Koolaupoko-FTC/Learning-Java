package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

/**
 * Answer key, drill 4.5. Same square as 4.4, but the loop never blocks, so you could add more
 * work each pass (update a lift, read a sensor, show telemetry) and it would keep running.
 */
@Autonomous(name = "4.5 Square State Machine (key)", group = "Drill Keys")
public class Drill4_5_SquareStateMachine_Key extends LinearOpMode {
    enum State { START_DRIVE, DRIVING, TURNING, DONE }

    static final double SIDE_IN = 24, DRIVE_POWER = 0.5;
    static final double KP = 0.02, TOLERANCE_DEG = 1.5, MAX_TURN = 0.5;

    @Override
    public void runOpMode() {
        DrillBot bot = new DrillBot(this);
        bot.init();
        DcMotor[] motors = {bot.left, bot.right};
        State state = State.START_DRIVE;
        int side = 1;
        waitForStart();

        while (opModeIsActive()) {
            switch (state) {
                case START_DRIVE: {
                    int target = (int) Math.round(SIDE_IN * DrillBot.TICKS_PER_IN);
                    for (DcMotor m : motors) {
                        m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                        m.setTargetPosition(target);
                        m.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                        m.setPower(DRIVE_POWER);
                    }
                    state = State.DRIVING;
                    break;
                }
                case DRIVING:
                    if (!bot.left.isBusy() && !bot.right.isBusy()) {
                        bot.stop();
                        for (DcMotor m : motors) m.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                        state = State.TURNING;
                    }
                    break;
                case TURNING: {
                    double error = DrillBot.wrapDegrees(side * 90 - bot.getHeading());
                    if (Math.abs(error) <= TOLERANCE_DEG) {
                        bot.stop();
                        side++;
                        state = side > 4 ? State.DONE : State.START_DRIVE;
                    } else {
                        double p = DrillBot.clamp(error * KP, -MAX_TURN, MAX_TURN);
                        bot.setDrive(-p, p);
                    }
                    break;
                }
                case DONE:
                    bot.stop();
                    break;
            }
            telemetry.addData("state", state);
            telemetry.addData("side", side);
            telemetry.addData("heading", "%.1f", bot.getHeading());
            telemetry.update();
        }
    }
}

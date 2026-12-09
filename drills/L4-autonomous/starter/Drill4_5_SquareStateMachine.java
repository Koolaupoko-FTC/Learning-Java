package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

/**
 * Drill 4.5: the 4.4 square as an enum state machine. Nothing inside the loop may wait:
 * every pass checks the current state, maybe starts something, maybe changes state, and moves on.
 */
@Autonomous(name = "4.5 Square State Machine", group = "Drills")
public class Drill4_5_SquareStateMachine extends LinearOpMode {
    enum State { START_DRIVE, DRIVING, TURNING, DONE }

    @Override
    public void runOpMode() {
        DrillBot bot = new DrillBot(this);
        bot.init();
        State state = State.START_DRIVE;
        int side = 1;
        waitForStart();

        while (opModeIsActive()) {
            switch (state) {
                case START_DRIVE:
                    // TODO: reset encoders, set target 24 in, RUN_TO_POSITION, set power -> DRIVING
                    break;
                case DRIVING:
                    // TODO: when neither motor isBusy(): stop, RUN_USING_ENCODER -> TURNING
                    break;
                case TURNING:
                    // TODO: ONE step of P-control toward side * 90 (no while loop!).
                    //       When within tolerance: stop; side++; side > 4 ? DONE : START_DRIVE
                    break;
                case DONE:
                    bot.stop();
                    break;
            }
            telemetry.addData("state", state);
            telemetry.addData("side", side);
            telemetry.update();
        }
    }
}

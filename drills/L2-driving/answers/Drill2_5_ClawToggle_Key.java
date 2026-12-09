package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

/**
 * Answer key, drill 2.5. Why "if (gamepad1.a)" flickers: the loop runs ~50+ times a second,
 * so one press lasts many loops and toggles the claw many times. Rising-edge detection fires
 * exactly once per press. (Newer SDKs also have gamepad1.aWasPressed(); learn this version first.)
 */
@TeleOp(name = "2.5 Claw Toggle (key)", group = "Drill Keys")
public class Drill2_5_ClawToggle_Key extends LinearOpMode {
    static final double CLAW_OPEN = 1.0, CLAW_CLOSED = 0.0;

    @Override
    public void runOpMode() {
        Servo claw = hardwareMap.get(Servo.class, "back_servo");
        boolean clawOpen = false;
        boolean lastA = false;
        int naiveToggles = 0, edgeToggles = 0;

        waitForStart();
        while (opModeIsActive()) {
            boolean a = gamepad1.a;
            if (a) naiveToggles++;

            if (a && !lastA) {          // rising edge: pressed now, not pressed before
                clawOpen = !clawOpen;
                edgeToggles++;
            }
            lastA = a;

            claw.setPosition(clawOpen ? CLAW_OPEN : CLAW_CLOSED);
            telemetry.addData("claw", clawOpen ? "OPEN" : "CLOSED");
            telemetry.addData("naive toggles", naiveToggles);
            telemetry.addData("edge toggles", edgeToggles);
            telemetry.update();
        }
    }
}

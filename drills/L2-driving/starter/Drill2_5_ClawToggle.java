package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

/**
 * Drill 2.5: press A once to open the claw, press A again to close it.
 * Sim: Two Wheel Bot's "back_servo" stands in for the claw.
 */
@TeleOp(name = "2.5 Claw Toggle", group = "Drills")
public class Drill2_5_ClawToggle extends LinearOpMode {
    static final double CLAW_OPEN = 1.0, CLAW_CLOSED = 0.0;

    @Override
    public void runOpMode() {
        Servo claw = hardwareMap.get(Servo.class, "back_servo");
        boolean clawOpen = false;
        int naiveToggles = 0;
        // TODO 1: add a boolean to remember whether A was pressed LAST loop.

        waitForStart();
        while (opModeIsActive()) {
            boolean a = gamepad1.a;

            // The naive version: count how often this fires during ONE press.
            if (a) naiveToggles++;

            // TODO 2: flip clawOpen only when A is pressed now AND was not pressed last loop.
            // TODO 3: remember A for next loop.

            claw.setPosition(clawOpen ? CLAW_OPEN : CLAW_CLOSED);
            telemetry.addData("claw", clawOpen ? "OPEN" : "CLOSED");
            telemetry.addData("naive toggles (if (a) ...)", naiveToggles);
            telemetry.update();
        }
    }
}

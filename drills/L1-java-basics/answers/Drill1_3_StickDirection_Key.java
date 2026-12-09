package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Answer key, drill 1.3. */
@TeleOp(name = "1.3 Stick Direction (key)", group = "Drill Keys")
public class Drill1_3_StickDirection_Key extends LinearOpMode {
    static final double THRESHOLD = 0.2;

    @Override
    public void runOpMode() {
        waitForStart();
        while (opModeIsActive()) {
            double x = gamepad1.left_stick_x;
            String direction;
            if (x < -THRESHOLD) {
                direction = "LEFT";
            } else if (x > THRESHOLD) {
                direction = "RIGHT";
            } else {
                direction = "CENTER";
            }
            telemetry.addData("x", "%.2f", x);
            telemetry.addData("Direction", direction);
            telemetry.update();
        }
    }
}

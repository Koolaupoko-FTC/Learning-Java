package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/** Answer key, drill 1.4. */
@TeleOp(name = "1.4 Square Method (key)", group = "Drill Keys")
public class Drill1_4_SquareMethod_Key extends LinearOpMode {

    double square(double x) {
        return x * x;
    }

    /** Bonus: keeps the sign, so pulling the stick back still means "backwards". */
    double signedSquare(double x) {
        return x * Math.abs(x);
    }

    @Override
    public void runOpMode() {
        waitForStart();
        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y;
            telemetry.addData("y", "%.2f", y);
            telemetry.addData("square(y)", "%.2f", square(y));
            telemetry.addData("signedSquare(y)", "%.2f", signedSquare(y));
            telemetry.update();
        }
    }
}

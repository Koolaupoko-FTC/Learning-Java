package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Answer key, drill 5.1. What to look for in the plot: rise time, overshoot, and steady-state error.
 * Too-small kP: slow and stops short. Too-large kP: overshoot and oscillation.
 * With FTC Dashboard installed (robot only), send the same values as dashboard telemetry to get live graphs.
 */
@TeleOp(name = "5.1 Lift Plot (key)", group = "Drill Keys")
public class Drill5_1_LiftPlot_Key extends LinearOpMode {
    static final int MIN = 0, MAX = 2200, STEP = 400;
    static final double KP = 0.005;

    @Override
    public void runOpMode() {
        DcMotor lift = hardwareMap.get(DcMotor.class, "arm_motor");
        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        lift.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        int target = 0;
        boolean lastUp = false, lastDown = false;
        ElapsedTime t = new ElapsedTime();
        waitForStart();
        t.reset();

        while (opModeIsActive()) {
            if (gamepad1.dpad_up && !lastUp)     target = Math.min(MAX, target + STEP);
            if (gamepad1.dpad_down && !lastDown) target = Math.max(MIN, target - STEP);
            lastUp = gamepad1.dpad_up;
            lastDown = gamepad1.dpad_down;

            int actual = lift.getCurrentPosition();
            int error = target - actual;
            double power = Math.max(-1, Math.min(1, KP * error));
            lift.setPower(power);

            telemetry.addData("t", "%.2f", t.seconds());
            telemetry.addData("target", target);
            telemetry.addData("actual", actual);
            telemetry.addData("error", error);
            telemetry.addData("power", "%.2f", power);
            telemetry.update();
        }
    }
}

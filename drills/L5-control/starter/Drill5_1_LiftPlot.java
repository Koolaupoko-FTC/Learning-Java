package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Drill 5.1: your OWN P-controller for the lift (no RUN_TO_POSITION), with target vs actual on telemetry.
 * D-pad up/down moves the target. Robot: graph target and actual in FTC Dashboard.
 * Sim: Virtual Robot "Arm Bot" (arm_motor, 0..2240 ticks). Copy the numbers into a spreadsheet to plot.
 */
@TeleOp(name = "5.1 Lift Plot", group = "Drills")
public class Drill5_1_LiftPlot extends LinearOpMode {
    static final int MIN = 0, MAX = 2200, STEP = 400;
    static final double KP = 0.005;   // TODO: tune using the numbers you see

    @Override
    public void runOpMode() {
        DcMotor lift = hardwareMap.get(DcMotor.class, "arm_motor");
        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        lift.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);   // we do the control ourselves
        int target = 0;
        ElapsedTime t = new ElapsedTime();
        waitForStart();
        t.reset();

        while (opModeIsActive()) {
            // TODO 1: rising-edge dpad_up / dpad_down changes target by STEP, clamped to MIN..MAX.
            // TODO 2: error = target - lift.getCurrentPosition(); power = clamp(KP * error, -1, 1).
            // TODO 3: show time, target, actual, error, power (one line per value).
            telemetry.update();
        }
    }
}

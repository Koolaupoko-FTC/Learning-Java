package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

/**
 * Answer key, drill 5.3 (robot only). cos(angle) is 1 when the arm is level (gravity pulls hardest)
 * and 0 when it is straight up (no holding power needed). With good kG, kP only has to fix small errors,
 * so it can stay small and the arm doesn't bounce. All constants are TBD for the team's arm.
 */
@TeleOp(name = "5.3 Arm Feedforward (key)", group = "Drill Keys")
public class Drill5_3_ArmFeedforward_Key extends LinearOpMode {
    static final String ARM_NAME = "arm_motor";
    static final double TICKS_PER_DEG = 1.0;      // TBD
    static final double START_ANGLE_DEG = -45;    // TBD
    static final double KP = 0.01, KG = 0.15;     // TBD: example magnitudes only
    static final double MIN_DEG = -45, MAX_DEG = 90, STEP_DEG = 15;

    @Override
    public void runOpMode() {
        DcMotor arm = hardwareMap.get(DcMotor.class, ARM_NAME);
        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        arm.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        double targetDeg = 0;
        boolean lastUp = false, lastDown = false;
        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.dpad_up && !lastUp)     targetDeg = Math.min(MAX_DEG, targetDeg + STEP_DEG);
            if (gamepad1.dpad_down && !lastDown) targetDeg = Math.max(MIN_DEG, targetDeg - STEP_DEG);
            lastUp = gamepad1.dpad_up;
            lastDown = gamepad1.dpad_down;

            double angleDeg = START_ANGLE_DEG + arm.getCurrentPosition() / TICKS_PER_DEG;
            double feedforward = KG * Math.cos(Math.toRadians(angleDeg));
            double feedback = KP * (targetDeg - angleDeg);
            double power = Math.max(-1, Math.min(1, feedforward + feedback));
            arm.setPower(power);

            telemetry.addData("angle / target", "%.1f / %.1f", angleDeg, targetDeg);
            telemetry.addData("ff / fb / power", "%.2f / %.2f / %.2f", feedforward, feedback, power);
            telemetry.update();
        }
    }
}

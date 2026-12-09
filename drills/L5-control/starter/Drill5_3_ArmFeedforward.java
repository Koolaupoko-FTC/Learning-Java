package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

/**
 * Drill 5.3 (ROBOT ONLY: the 2D sim has no gravity). A pivoting arm needs more power to hold
 * level than straight up. Feedforward adds that holding power BEFORE any error appears:
 *     power = kP * error + kG * cos(armAngle)
 * Step 1: with kP = 0, raise kG until the arm just holds itself level. Step 2: add kP back.
 */
@TeleOp(name = "5.3 Arm Feedforward", group = "Drills")
public class Drill5_3_ArmFeedforward extends LinearOpMode {
    static final String ARM_NAME = "arm_motor";   // TBD: robot config name
    static final double TICKS_PER_DEG = 1.0;      // TBD: measure (ticks for a known angle change)
    static final double START_ANGLE_DEG = -45;    // TBD: arm angle at power-on (0 = level)
    static final double KP = 0.0, KG = 0.0;       // TODO: tune KG first, then KP

    @Override
    public void runOpMode() {
        DcMotor arm = hardwareMap.get(DcMotor.class, ARM_NAME);
        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        arm.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        double targetDeg = 0;   // level
        waitForStart();

        while (opModeIsActive()) {
            // TODO 1: angleDeg = START_ANGLE_DEG + arm.getCurrentPosition() / TICKS_PER_DEG
            // TODO 2: power = KP * (targetDeg - angleDeg) + KG * Math.cos(Math.toRadians(angleDeg))
            // TODO 3: dpad up/down move targetDeg by 15; show angle, target, power.
            telemetry.update();
        }
    }
}

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

/**
 * Drill 3.1 / 3.2: YOUR hardware class. Every OpMode creates one of these instead of calling
 * hardwareMap itself. Then a renamed port or a changed constant is fixed in ONE place.
 */
public class RobotHardware {
    // TODO (3.2): every device name and magic number becomes a named constant up here, e.g.
    // public static final String LEFT_NAME = "left_motor";

    public DcMotor left, right;
    // TODO: add the claw servo ("back_servo" in the sim).

    private final LinearOpMode opMode;

    public RobotHardware(LinearOpMode opMode) {
        this.opMode = opMode;
    }

    /** Find every device and set directions. Call once before waitForStart(). */
    public void init() {
        // TODO: move the hardwareMap.get(...) and setDirection(...) lines from your 2.x TeleOp here.
        //       (use opMode.hardwareMap)
    }

    /** Arcade drive with normalization. */
    public void drive(double drive, double turn) {
        // TODO: move your 2.2 mixing code here.
    }

    // TODO: public void openClaw() / closeClaw()
}

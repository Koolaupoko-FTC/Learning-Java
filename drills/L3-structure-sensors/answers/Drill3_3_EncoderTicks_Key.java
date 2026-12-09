package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Answer key, drill 3.3.
 * Theory (sim): 537.6 ticks/rev / (4 in * pi) = about 42.8 ticks per inch.
 * The measured number is the one to trust; put it in RobotHardware as a constant.
 */
@TeleOp(name = "3.3 Encoder Ticks (key)", group = "Drill Keys")
public class Drill3_3_EncoderTicks_Key extends LinearOpMode {
    static final double TICKS_PER_REV = 537.6;   // TBD on the real robot (motor + gearbox)
    static final double WHEEL_DIAM_IN = 4.0;     // TBD on the real robot
    static final double THEORY_TICKS_PER_IN = TICKS_PER_REV / (WHEEL_DIAM_IN * Math.PI);

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);
        resetEncoders(left, right);

        waitForStart();
        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y * 0.3;
            left.setPower(drive);
            right.setPower(drive);
            if (gamepad1.a) resetEncoders(left, right);

            int l = left.getCurrentPosition(), r = right.getCurrentPosition();
            telemetry.addData("ticks", "L %d  R %d", l, r);
            telemetry.addData("inches (theory)", "L %.1f  R %.1f", l / THEORY_TICKS_PER_IN, r / THEORY_TICKS_PER_IN);
            telemetry.addData("theory ticks/in", "%.1f", THEORY_TICKS_PER_IN);
            telemetry.addLine("A = reset encoders");
            telemetry.update();
        }
    }

    static void resetEncoders(DcMotor... motors) {
        for (DcMotor m : motors) {
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }
}

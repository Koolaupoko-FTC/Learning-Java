package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Drill 2.2: arcade drive on ONE stick (left stick: Y = drive, X = turn), with normalization. */
@TeleOp(name = "2.2 Arcade Drive", group = "Drills")
public class Drill2_2_ArcadeDrive extends LinearOpMode {

    @Override
    public void runOpMode() {
        DcMotor left  = hardwareMap.get(DcMotor.class, "left_motor");    // sim names (Two Wheel Bot)
        DcMotor right = hardwareMap.get(DcMotor.class, "right_motor");
        left.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn  =  gamepad1.left_stick_x;
            // TODO 1: mix: leftPower = drive + turn, rightPower = drive - turn.
            // TODO 2: push the stick to a corner. What is leftPower? Motors only accept -1..1!
            // TODO 3: normalize: find the bigger of |leftPower|, |rightPower| and 1.0 (Math.max),
            //         then divide BOTH powers by it.
            // TODO 4: set powers; show raw and normalized values.
            telemetry.update();
        }
    }
}

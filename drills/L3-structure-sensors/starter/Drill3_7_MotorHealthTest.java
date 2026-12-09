package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

/**
 * Drill 3.7: motor health test. PUT THE ROBOT ON BLOCKS: wheels must spin freely.
 *
 * Spin one motor at full power, wait for it to reach speed, then measure:
 *   - speed (RPM) from the encoder, corrected to 12 V (a fuller battery spins motors faster)
 *   - current (amps) the motor draws while spinning with no load
 * A worn or damaged motor usually runs slower and draws more current than its siblings.
 * Write the results in the motor test log (Learning-Program-Management/templates/motor-tests.csv).
 *
 * Sim: Mecanum Bot (current reads may be 0 in the sim; speed still works).
 */
@TeleOp(name = "3.7 Motor Health Test", group = "Drills")
public class Drill3_7_MotorHealthTest extends LinearOpMode {
    static final String MOTOR_NAME = "front_left_motor";   // sim default; change for robot
    static final double TICKS_PER_REV = 537.6;             // TBD: your motor's encoder ticks per output rev
    static final double SPIN_UP_SEC = 1.0, MEASURE_SEC = 2.0;

    @Override
    public void runOpMode() {
        DcMotorEx motor = hardwareMap.get(DcMotorEx.class, MOTOR_NAME);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);   // raw power, no speed control
        telemetry.addLine("Robot on blocks? Then START.");
        telemetry.update();
        waitForStart();

        motor.setPower(1.0);
        sleep((long) (SPIN_UP_SEC * 1000));

        // TODO 1: record the encoder position and reset an ElapsedTime.
        // TODO 2: for MEASURE_SEC: add up motor.getCurrent(CurrentUnit.AMPS) each loop and count samples.
        // TODO 3: stop the motor. ticks/sec = (end - start) / seconds;  RPM = ticks/sec * 60 / TICKS_PER_REV
        // TODO 4: read battery volts: hardwareMap.voltageSensor.iterator().next().getVoltage()
        //         RPM at 12 V = RPM * 12 / volts.  Why is this fair when batteries differ?
        // TODO 5: show RPM, RPM@12V, average amps, volts. Hold the result on screen.
    }
}

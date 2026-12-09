package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Answer key, drill 3.7: tests every motor in MOTOR_NAMES, then suggests matched pairs.
 * PUT THE ROBOT ON BLOCKS.
 *
 * What it measures: no-load ("free") speed, corrected to 12 V, and no-load current. That's a quick
 * health check, not true power output: power needs a load. Motors that are slow AND draw extra current
 * are suspects (worn gearbox, damaged brushes, binding). For matching, put the two closest free speeds
 * on the same side (or left/right pair) of the drivetrain so it drives straighter.
 *
 * Telemetry ends with CSV lines to copy into motor-tests.csv. Add the date and each motor's ID label.
 * Sim: Mecanum Bot. The sim may report 0 A; speeds still work.
 */
@TeleOp(name = "3.7 Motor Health Test (key)", group = "Drill Keys")
public class Drill3_7_MotorHealthTest_Key extends LinearOpMode {
    // sim defaults (Mecanum Bot); change for robot
    static final String[] MOTOR_NAMES = {"front_left_motor", "front_right_motor", "back_left_motor", "back_right_motor"};
    static final double TICKS_PER_REV = 537.6;   // TBD: per motor type
    static final double POWER = 1.0;
    static final double SPIN_UP_SEC = 1.0, MEASURE_SEC = 2.0, REST_SEC = 0.5;
    static final double NOMINAL_VOLTS = 12.0;

    static class Result {
        String name; double rpm12, amps, volts;
        Result(String name, double rpm12, double amps, double volts) {
            this.name = name; this.rpm12 = rpm12; this.amps = amps; this.volts = volts;
        }
    }

    @Override
    public void runOpMode() {
        telemetry.addLine("Robot ON BLOCKS, wheels free. Then START.");
        telemetry.update();
        waitForStart();

        List<Result> results = new ArrayList<>();
        for (String name : MOTOR_NAMES) {
            if (!opModeIsActive()) return;
            telemetry.addData("Testing", name);
            telemetry.update();
            results.add(testMotor(hardwareMap.get(DcMotorEx.class, name)));
            results.get(results.size() - 1).name = name;
            sleep((long) (REST_SEC * 1000));
        }

        // Matching: sort by speed, then neighbours are the closest pairs.
        results.sort((a, b) -> Double.compare(b.rpm12, a.rpm12));

        while (opModeIsActive()) {
            telemetry.addLine("motor | RPM@12V | amps | volts");
            for (Result r : results) {
                telemetry.addLine(String.format("%s | %.0f | %.2f | %.2f", r.name, r.rpm12, r.amps, r.volts));
            }
            telemetry.addLine("Suggested pairs (closest speeds):");
            for (int i = 0; i + 1 < results.size(); i += 2) {
                Result a = results.get(i), b = results.get(i + 1);
                double diffPct = 100.0 * Math.abs(a.rpm12 - b.rpm12) / Math.max(a.rpm12, 1);
                telemetry.addLine(String.format("  %s + %s  (%.1f%% apart)", a.name, b.name, diffPct));
            }
            telemetry.addLine("CSV: config_name,rpm_at_12v,free_amps,battery_volts");
            for (Result r : results) {
                telemetry.addLine(String.format("%s,%.0f,%.2f,%.2f", r.name, r.rpm12, r.amps, r.volts));
            }
            telemetry.update();
        }
    }

    Result testMotor(DcMotorEx motor) {
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor.setPower(POWER);
        sleep((long) (SPIN_UP_SEC * 1000));

        int startTicks = motor.getCurrentPosition();
        double ampSum = 0, voltSum = 0;
        int samples = 0;
        ElapsedTime t = new ElapsedTime();
        while (opModeIsActive() && t.seconds() < MEASURE_SEC) {
            ampSum += motor.getCurrent(CurrentUnit.AMPS);
            voltSum += batteryVolts();
            samples++;
        }
        double seconds = t.seconds();
        int ticks = Math.abs(motor.getCurrentPosition() - startTicks);
        motor.setPower(0);

        double volts = samples > 0 ? voltSum / samples : NOMINAL_VOLTS;
        double rpm = ticks / seconds * 60.0 / TICKS_PER_REV;
        double rpm12 = volts > 1 ? rpm * NOMINAL_VOLTS / volts : rpm;   // motor speed scales ~with voltage
        return new Result("", rpm12, samples > 0 ? ampSum / samples : 0, volts);
    }

    /** Lowest reading across voltage sensors, or 12 V if there is none (e.g. some sim setups). */
    double batteryVolts() {
        double v = Double.POSITIVE_INFINITY;
        for (VoltageSensor s : hardwareMap.voltageSensor) {
            double r = s.getVoltage();
            if (r > 0) v = Math.min(v, r);
        }
        return Double.isInfinite(v) ? NOMINAL_VOLTS : v;
    }
}

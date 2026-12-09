# L3: Structure and sensors (Units 5–6)

[← All drills](../) · [How to run the drill files](../#how-to-run-the-drill-files) · [Coding Drills in the wiki](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Coding-Drills)

| # | Drill | Sim config | Starter | Answer key |
|---|---|---|---|---|
| 3.1 | `RobotHardware` + a thin TeleOp | Two Wheel Bot | [`RobotHardware.java`](starter/RobotHardware.java), [`Drill3_1_ThinTeleOp.java`](starter/Drill3_1_ThinTeleOp.java) | [`RobotHardwareKey.java`](answers/RobotHardwareKey.java), [`Drill3_1_ThinTeleOp_Key.java`](answers/Drill3_1_ThinTeleOp_Key.java) |
| 3.2 | Every magic number becomes a named constant | Two Wheel Bot | same file as 3.1 | [`RobotHardwareKey.java`](answers/RobotHardwareKey.java) |
| 3.3 | Encoder ticks; measure ticks per inch | Two Wheel Bot | [`Drill3_3_EncoderTicks.java`](starter/Drill3_3_EncoderTicks.java) | [`Drill3_3_EncoderTicks_Key.java`](answers/Drill3_3_EncoderTicks_Key.java) |
| 3.4 | IMU heading and the ±180 jump | Two Wheel Bot | [`Drill3_4_ImuHeading.java`](starter/Drill3_4_ImuHeading.java) | [`Drill3_4_ImuHeading_Key.java`](answers/Drill3_4_ImuHeading_Key.java) |
| 3.5 🤖 | Slow down automatically under 30 cm | Two Wheel Bot | [`Drill3_5_DistanceSlowdown.java`](starter/Drill3_5_DistanceSlowdown.java) | [`Drill3_5_DistanceSlowdown_Key.java`](answers/Drill3_5_DistanceSlowdown_Key.java) |
| 3.6 | **Code review swap** | — | — | — |
| 3.7 🤖 | **Motor health test**: free speed @ 12 V + current; suggest matched pairs | Mecanum Bot (robot on blocks for 🤖) | [`Drill3_7_MotorHealthTest.java`](starter/Drill3_7_MotorHealthTest.java) | [`Drill3_7_MotorHealthTest_Key.java`](answers/Drill3_7_MotorHealthTest_Key.java) |

## 3.3 Measuring ticks per inch
- **Robot:** reset (A), push the robot 1 m (39.37 in) by hand along a tape measure, read the ticks. Ticks per inch = ticks ÷ 39.37.
- **Sim:** field tiles are 24 in. Reset (A), drive slowly forward exactly one tile, read the ticks. Ticks per inch = ticks ÷ 24.
- Compare with the theory shown on screen (sim: ≈ 42.8). Record your measured number as a constant in `RobotHardware`.

## 3.6 Code review swap
Swap your 3.1 code with a classmate. Leave exactly **two comments**: one specific praise ("putting the names at the top made it easy to change ports") and one specific suggestion. If the code is on GitHub, do it as a pull-request review.

## 3.7 Motor health test
- **Safety:** robot on blocks, wheels and mechanisms free to spin, hands clear.
- The key tests every motor in `MOTOR_NAMES`, then shows a table, suggested pairs, and CSV lines.
- Copy the CSV lines into the team's motor test log ([`motor-tests.csv`](https://github.com/Koolaupoko-FTC/Learning-Program-Management/blob/main/templates/motor-tests.csv)) with the **date** and each motor's **ID label** (e.g. `MOT-007`). Re-test every few weeks; a motor whose speed drops or current rises over time is wearing out.
- **What it is and isn't:** no-load speed and current are a quick health check. True power output needs a load (an Owner-level extension: time how long each motor takes to lift the same weight on the same spool).
- Why a 12 V correction: motor speed rises roughly in proportion to battery voltage, so raw RPM from a full and a tired battery can't be compared.
- In the sim, speeds work but current may read 0 A.
- **Background:** watch [Intro to Motors: Speed-Torque Curve](https://www.youtube.com/watch?v=lIy8C_yAZ3A) (This is Automation) before running the test; Owners can read the [CTR Electronics testing methodology](https://motors.ctr-electronics.com/dyno/) to see how a pro dyno does it.

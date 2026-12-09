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

## 3.3 Measuring ticks per inch
- **Robot:** reset (A), push the robot 1 m (39.37 in) by hand along a tape measure, read the ticks. Ticks per inch = ticks ÷ 39.37.
- **Sim:** field tiles are 24 in. Reset (A), drive slowly forward exactly one tile, read the ticks. Ticks per inch = ticks ÷ 24.
- Compare with the theory shown on screen (sim: ≈ 42.8). Record your measured number as a constant in `RobotHardware`.

## 3.6 Code review swap
Swap your 3.1 code with a classmate. Leave exactly **two comments**: one specific praise ("putting the names at the top made it easy to change ports") and one specific suggestion. If the code is on GitHub, do it as a pull-request review.

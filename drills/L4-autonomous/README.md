# L4: Autonomous (Units 7–8)

[← All drills](../) · [How to run the drill files](../#how-to-run-the-drill-files) · [Coding Drills in the wiki](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Coding-Drills)

4.1–4.5 use the provided [`DrillBot`](../common/DrillBot.java) hardware class (copy it in too). 4.6 uses Arm Bot.

| # | Drill | Sim config | Starter | Answer key |
|---|---|---|---|---|
| 4.1 | `driveInches(24)`: commanded vs actual, 5 runs | Two Wheel Bot | [`Drill4_1_DriveInches.java`](starter/Drill4_1_DriveInches.java) | [`Drill4_1_DriveInches_Key.java`](answers/Drill4_1_DriveInches_Key.java) |
| 4.2 | `turnTo(90)` with P-control; try 3 kP values | Two Wheel Bot | [`Drill4_2_TurnTo.java`](starter/Drill4_2_TurnTo.java) | [`Drill4_2_TurnTo_Key.java`](answers/Drill4_2_TurnTo_Key.java) |
| 4.3 | Timeouts; prove them by blocking the robot | Two Wheel Bot | [`Drill4_3_Timeouts.java`](starter/Drill4_3_Timeouts.java) | [`Drill4_3_Timeouts_Key.java`](answers/Drill4_3_Timeouts_Key.java) + [`AutoMovesKey.java`](answers/AutoMovesKey.java) |
| 4.4 | Drive a square; how far off is the end? | Two Wheel Bot | [`Drill4_4_Square.java`](starter/Drill4_4_Square.java) | [`Drill4_4_Square_Key.java`](answers/Drill4_4_Square_Key.java) |
| 4.5 | The square as an `enum` state machine | Two Wheel Bot | [`Drill4_5_SquareStateMachine.java`](starter/Drill4_5_SquareStateMachine.java) | [`Drill4_5_SquareStateMachine_Key.java`](answers/Drill4_5_SquareStateMachine_Key.java) |
| 4.6 | Lift preset while you keep driving | Arm Bot | [`Drill4_6_LiftPreset.java`](starter/Drill4_6_LiftPreset.java) | [`Drill4_6_LiftPreset_Key.java`](answers/Drill4_6_LiftPreset_Key.java) |
| ⭐ 4.7 🤖 | **Gate:** BIOBUZZ autonomous, 4/5 runs on the robot | — | — | — |

## 4.1 Data sheet
| Run | Commanded (in) | Actual L (in) | Actual R (in) | Error (in) |
|---|---|---|---|---|
| 1 | 24 | | | |
| 2 | 24 | | | |
| 3 | 24 | | | |
| 4 | 24 | | | |
| 5 | 24 | | | |

Is the error the same every time (fix it with a constant) or random (it can't be fixed that way)?

## 4.2 kP comparison
| kP | Time to finish (s) | Overshoot? | Stopped short? | Wobble? |
|---|---|---|---|---|
| | | | | |

## ⭐ 4.7 Gate
**TBD** once the BIOBUZZ strategy is set (e.g. leave the start zone and score one Pollen). Must pass 4 of 5 runs on the robot. This is the Contributor check-off.

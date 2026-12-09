# L5: Control and beyond (Unit 9, Owner track)

[← All drills](../) · [How to run the drill files](../#how-to-run-the-drill-files) · [Coding Drills in the wiki](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Coding-Drills)

| # | Drill | Sim config | Starter | Answer key |
|---|---|---|---|---|
| 5.1 | Lift P-control; plot target vs actual | Arm Bot | [`Drill5_1_LiftPlot.java`](starter/Drill5_1_LiftPlot.java) | [`Drill5_1_LiftPlot_Key.java`](answers/Drill5_1_LiftPlot_Key.java) |
| 5.2 | Add I and D to `turnTo`; compare settle time | Two Wheel Bot (+ DrillBot) | [`Drill5_2_PidTurn.java`](starter/Drill5_2_PidTurn.java) | [`Drill5_2_PidTurn_Key.java`](answers/Drill5_2_PidTurn_Key.java) |
| 5.3 🤖 | Gravity feedforward on an arm | **Robot only** (sim has no gravity) | [`Drill5_3_ArmFeedforward.java`](starter/Drill5_3_ArmFeedforward.java) | [`Drill5_3_ArmFeedforward_Key.java`](answers/Drill5_3_ArmFeedforward_Key.java) |
| 5.4 | Fix one tech-debt item: PR + test plan | — | — | — |
| 5.5 | Teach drill 2.5 to a new student | — | — | — |

## 5.1 Plotting
- **Sim:** copy target/actual from telemetry every half second into a spreadsheet (or screenshot several frames) and chart them.
- **Robot:** install FTC Dashboard and send the same values to its graph. **TBD:** confirm the team's Dashboard setup.
- Label rise time, overshoot, and steady-state error on your chart.

## 5.3 Constants to measure first
`TICKS_PER_DEG`, `START_ANGLE_DEG` (angle at power-on, 0 = level), and the robot's arm motor name. Then tune `KG` with `KP = 0`, then add `KP`.

## 5.4 Test plan template
```
What I changed:
Why (which tech-debt item):
How I tested it (sim / robot, steps):
What could break:
Reviewer:
```

## 5.5 Teaching check-off
The new student passes drill 2.5 and can explain edge detection in their own words. You didn't touch the keyboard.

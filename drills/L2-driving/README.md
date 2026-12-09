# L2: Driving and buttons (Units 3–4)

[← All drills](../) · [How to run the drill files](../#how-to-run-the-drill-files) · [Coding Drills in the wiki](https://github.com/Koolaupoko-FTC/Learning-Java/wiki/Coding-Drills)

| # | Drill | Sim config | Starter | Answer key |
|---|---|---|---|---|
| 2.1 | Tank drive (two sticks) | Two Wheel Bot | [`Drill2_1_TankDrive.java`](starter/Drill2_1_TankDrive.java) | [`Drill2_1_TankDrive_Key.java`](answers/Drill2_1_TankDrive_Key.java) |
| 2.2 | Arcade drive with normalization | Two Wheel Bot | [`Drill2_2_ArcadeDrive.java`](starter/Drill2_2_ArcadeDrive.java) | [`Drill2_2_ArcadeDrive_Key.java`](answers/Drill2_2_ArcadeDrive_Key.java) |
| 2.3 | Deadband + cubic scaling; A/B test | Two Wheel Bot | [`Drill2_3_ShapedDrive.java`](starter/Drill2_3_ShapedDrive.java) | [`Drill2_3_ShapedDrive_Key.java`](answers/Drill2_3_ShapedDrive_Key.java) |
| 2.4 | Slow mode on right bumper | Two Wheel Bot | [`Drill2_4_SlowMode.java`](starter/Drill2_4_SlowMode.java) | [`Drill2_4_SlowMode_Key.java`](answers/Drill2_4_SlowMode_Key.java) |
| 2.5 | Claw toggle with edge detection | Two Wheel Bot (`back_servo` = claw) | [`Drill2_5_ClawToggle.java`](starter/Drill2_5_ClawToggle.java) | [`Drill2_5_ClawToggle_Key.java`](answers/Drill2_5_ClawToggle_Key.java) |
| 2.6 🤖 | Mecanum drive; strafe a square | Mecanum Bot | [`Drill2_6_MecanumDrive.java`](starter/Drill2_6_MecanumDrive.java) | [`Drill2_6_MecanumDrive_Key.java`](answers/Drill2_6_MecanumDrive_Key.java) |
| ⭐ 2.7 | **Gate:** timed obstacle course with your own TeleOp | Two Wheel Bot | — | — |

## 2.3 A/B test
Drive a figure-8 around two marks, three times **raw** (hold left bumper) and three times **shaped**. Time each lap and count wall touches. Which is better for fine positioning? Which is faster?

## ⭐ 2.7 Gate: obstacle course
- **Course (sim):** start in one corner tile, touch the far wall, come back, and park fully inside the start tile. Place 3 obstacles with the mentor (in the sim, use the field's edges and tile lines as "lanes").
- **Rules:** your own TeleOp from 2.2–2.5, no keys. Time limit: **TBD by mentor** (suggest 45 s). Two attempts.
- **Done when:** finished within the limit, and you explain one design choice in your code. **Earns robot time.**

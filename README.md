# Syrup Pathing · 0.14 beta

**Start here: [complete self-guided tuning guide](docs/TUNING.md)** — exact steps, buttons, expected values, troubleshooting and deployment instructions. The same guide is available offline at `http://192.168.43.1:8080/syrup-guide` and linked from Pilot and Live.

Syrup Pathing includes a Java path follower, a field editor, and supervised calibration tools for FTC mecanum robots. New to Syrup? Start with [Syrup Quickstart](https://github.com/TeamWafflesJordan/SyrupQuickstart), the complete Android Studio project. This is an experimental beta: Android builds, simulations and an initial real Pinpoint mecanum hardware session have succeeded; repeated independent field trials and broader hardware/fault validation are still required.

[Visualizer](https://syruppathing.com/editor) · [Tutorial](https://syruppathing.com/editor.html#tutorial) · [Setup](https://syruppathing.com/setup.html) · [Tuning](https://syruppathing.com/tuning.html) · [Downloads](https://syruppathing.com/downloads.html)

## Clone the complete Android Studio project

Choose **File → New → Project from Version Control** and paste the [Quickstart](https://github.com/TeamWafflesJordan/SyrupQuickstart) URL below into the Git URL field.

```text
https://github.com/TeamWafflesJordan/SyrupQuickstart.git
```

Or run this in a terminal, then open the cloned folder in Android Studio.

```sh
git clone https://github.com/TeamWafflesJordan/SyrupQuickstart.git
```

The Quickstart includes the FTC SDK and Gradle wrapper. The instructions below are for teams adding the library to their own SDK checkout.

## Install the TeamCode overlay

1. Start with a separate copy of the official [FTC Robot Controller SDK 12.0](https://github.com/FIRST-Tech-Challenge/FtcRobotController/tree/v12.0). This repository contains the TeamCode overlay. The complete Android Studio starter is on the downloads page.
2. Merge TeamCode/src/main/java and TeamCode/src/main/assets into the corresponding folders. Avoid duplicates from the local JAR distribution. Use JDK 17 or 21, SDK Platform 30 and the SDK Gradle wrapper.
3. Set your hardware names, directions and pod offsets in RobotConfig.java. Leave CHECKED false. Build with `./gradlew :TeamCode:assembleDebug`. Back up the robot before installing the app.
4. Check the signs and scale of forward, left and counterclockwise motion manually using Pose check. Verify wheel directions on stands: Wheel check with encoders, Powered wheel check without encoders. Resolve all discrepancies before enabling powered tests. Clear the area and have a spotter and an operator ready to stop.
5. The example FirstAuto is disabled. Review its power limits, starting pose and mechanisms before enabling. The editor exports AutoPlans.java into the syrup package. Implement mechanism markers before running. The default Pinpoint examples assume a mecanum drivetrain with X rollers.

## Layout

- TeamCode/src/main/java/syrup contains the follower, motion profile, plans and odometry adapters. Poses use inches and CCW degrees from positive X.
- TeamCode/src/main/java/org/firstinspires/ftc/teamcode/syrup contains OpModes, calibration and hub web handlers.
- TeamCode/src/main/assets contains the robot-hosted dashboard. Connect only on your trusted hub network. A driver must approve proposed trial gains and hold the corresponding controls.
- web contains the standalone visualizer and simulated replay viewer. Serve this folder as the web root with `python3 -m http.server 8000 --directory web`. Full docs and downloads are on the public site.
- tests contains simulations and generated plan fixtures. Run `bash tests/check.sh` with JAVA_HOME set and the FTC RobotCore classes.jar as ROBOTCORE_JAR.

## Test plan

Record battery voltage, hardware revision, tuning values and repeated endpoint errors. Compare a straight, left strafe and curved route under the same limits. Test release, stop, sensor failure and pose recovery before combining actions. The editor models geometry, not traction. Do not assume a clear preview guarantees clearance.

## Feedback

Use Issues for reproducible bugs or feature requests. Remove team-specific routes, personal information, credentials and network details from attachments. The FIRST SDK retains its own terms in FIRST-SDK-LICENSE.txt. No separate distribution license has been chosen for the original Syrup code.


## Pilot beta

Read [Pilot instructions](https://syruppathing.com/tuning.html#pilot) before testing. Use the separate Hand pivot and Path tests TeleOps. Open http://192.168.43.1:8080/pilot on the default hub network. Results are saved locally for review and never automatically applied. Validate each change before enabling. The new cubic editor export requires this release or later. Initial hardware validation is complete; repeated field validation is pending.

## 0.12 tools with the 0.11 core

- [Pilot](https://syruppathing.com/pilot.html) generates RobotConfig, MotionLimits and optional PilotGains for a two-pod Pinpoint mecanum robot. Use the Hub /pilot page for saved tuner readings. Keep the generated safeguards in place until hardware verification.
- [Composer](https://syruppathing.com/editor.html#compose) exports ComposedAuto.java to TeamCode/src/main/java/org/firstinspires/ftc/teamcode/syrup. Each step combines one optional drive route with concurrent timed DC motors and a minimum wait. Shoot uses a flywheel motor and delayed feeder motor. Check motor directions, available space, shot timing and power. No velocity sensor interlock is provided. The example is disabled.
- [Replay](https://syruppathing.com/live.html#replay) opens a saved run. Use Save run at http://192.168.43.1:8080/syrup on the default Hub network before starting another auto. Recording covers follower samples only. During stationary-only steps no samples are added. Review error peaks against independent field measurements.

## 0.13 beta · development and practice

Use a clean FTC SDK 12 project. The core, examples and both web assets should match this release. Back up team code first. Initial real-robot testing succeeded; rigorous repeatability and head-to-head measurements are pending.

### Optional Sloth and Slothboard

Quickstart defaults to the normal Robot Controller build. For an isolated practice project add `syrupSloth=true` to the project gradle.properties. Sync and do a normal full install first. Do not add standard FTC Dashboard alongside Slothboard. With the robot stopped, use `./gradlew :TeamCode:deploySloth` for TeamCode changes. Run `./gradlew :TeamCode:removeSlothRemote` before a normal install while the option is enabled. Changes to dependencies or assets require a full build. Disable the option and install a normal build for a clean baseline. Check Hub pages and OpMode registration after reloading. No hot reload or robot commands are performed by the website.

- [Sloth setup and compatibility](https://github.com/Dairy-Foundation/Sloth)
- [Pilot calibration](https://syruppathing.com/pilot.html?v=130)
- [Examples and API](https://syruppathing.com/docs.html?v=130#api13)
- [Practice protocol](https://syruppathing.com/tuning.html?v=130#bench13)

Start with the disabled FirstAuto example. SensorAuto illustrates alternative tracking. Verify mounting and direction. AssistExample uses a pre-cleared lane and a held gamepad control. MarkerAuto shows nonblocking subsystem hooks. These examples must be adapted before use.

The stall cutoff detects little measured movement under sustained commands. It cannot detect a sliding wheel or all collisions. The optional replan uses a caller-provided planner, with no built-in obstacle sensing. AprilTag corrections require a known field transform and calibrated camera. Keep an operator ready to stop.

## 0.14 beta — hardware validation update
- Pinpoint hand-pivot calibration now exposes both signed offset estimates, turn angle, average and disagreement; rejected sets are saved as diagnostics, never applied.
- Encoderless stand-only motor verification uses one 15% pulse for at most 0.5 s and driver-held controls.
- Drive tuning exposes per-axis speed, acceleration and braking values with 40% spread PASS/FAIL checks, selective retries and saved trial reports.
- Pilot path tests use reviewed translation PID and conservative 6 in/s, 12 in/s² caps; FirstAuto is still disabled by default and adds a practice time/pose cutoff.
- First hardware session: six accepted drive trials and translation trials, straight/strafe/curve tracking, six curve comparison runs, and a completed 12-inch autonomous (0.11 in reported endpoint error, 2.73 s). One robot only; repeat independently before competition.

package org.firstinspires.ftc.teamcode.lib;

public class RobotConstants {
    public static final String
            lf = "LF",
            rf = "RF",
            lr = "LR",
            rr = "RR",
            pinpoint = "pinpoint",
            intake = "intake",
            leftShooterMotor = "left_flywheel",
            rightShooterMotor = "right_flywheel",
            flipperServo = "flipper",
            pollinatorServo = "pollinator",
            blockerServo = "blocker";

    public static final int
            DRIVE_MOTOR_TPS = 538,
            SHOOT_MOTOR_TPS = 2800;


    public static final double
            DRIVE_SPEED = 1,
            STRAFE_SPEED = 1,
            TURN_SPEED = 1,
            INTAKE_SPEED = 1,
            flipperDownPos = 0.7,
            flipperUpPos = 0.425,
            pollinatorInitPos = 0,
            pollinatorUpPos = 0.2,
            pollinatorDownPos = 0.40,
            flipperDownDownPos = 0.8,

            blockerUpPos = 0.0,
            blockerDownPos = 0.5,
            SHOOTER_SPEED = 0.32, // WORKS: 0.35 (V1) //Works (reasonable starting pt): 0.40 (V2)
            //TODO: Fine Tune This Speed
            SHOOTER_TARGET_VELOCITY = 2600/SHOOTER_SPEED - 100;

    private RobotConstants() {}

}
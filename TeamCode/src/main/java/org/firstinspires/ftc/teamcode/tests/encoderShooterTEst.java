package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.lib.RobotConstants;

@TeleOp(name = "Shooter_Test_Enc", group = "Tests")
public class encoderShooterTEst extends LinearOpMode {

    // 6000 RPM motor = 100 Rev/sec. 100 RPS * 28 ticks/rev = 2800 ticks/sec max.
    public static final double MAX_TICKS_PER_SECOND = 2800.0;

    @Override
    public void runOpMode() {
        // Hardware Setup
        DcMotorEx left = hardwareMap.get(DcMotorEx.class, RobotConstants.leftShooterMotor);
        DcMotorEx right = hardwareMap.get(DcMotorEx.class, RobotConstants.rightShooterMotor);

        // Reverse one motor if they counter-rotate to shoot the ball/element in the same direction
        left.setDirection(DcMotorEx.Direction.REVERSE);
        right.setDirection(DcMotorEx.Direction.FORWARD);

        // Reset and enable velocity control using encoder feedback
        left.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        right.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        left.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        right.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        // Servo Setup
        Servo flipper = hardwareMap.get(Servo.class, RobotConstants.flipperServo);
        flipper.setDirection(Servo.Direction.FORWARD);
        flipper.setPosition(RobotConstants.flipperDownPos);

        boolean isFlipUp = false;
        boolean yPreviousState = false;

        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {
            // Variable trigger input (0.0 to 1.0) multiplied by maximum motor velocity
            double targetVelocity = gamepad1.left_trigger * MAX_TICKS_PER_SECOND;

            // Set targeted motor velocity in ticks per second
            left.setVelocity(targetVelocity);
            right.setVelocity(targetVelocity);

            // Toggle logic for flipper servo with rising-edge button detection
            if (gamepad1.y && !yPreviousState) {
                isFlipUp = !isFlipUp;
                flipper.setPosition(isFlipUp ? RobotConstants.flipperUpPos : RobotConstants.flipperDownPos);
            }
            yPreviousState = gamepad1.y;

            // Telemetry diagnostics
            telemetry.addData("Target Velocity (Ticks/s)", targetVelocity);
            telemetry.addData("Left Velocity", left.getVelocity());
            telemetry.addData("Right Velocity", right.getVelocity());
            telemetry.addData("Velocity Difference", Math.abs(left.getVelocity() - right.getVelocity()));
            telemetry.addData("Servo Pos", flipper.getPosition());
            telemetry.update();
        }
    }
}
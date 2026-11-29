package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.lib.RobotConstants;


@TeleOp(name = "Shooter_Test", group = "Tests")
public class ShooterTest extends LinearOpMode {
    public void runOpMode() {
        // Shooter
        DcMotorEx left = hardwareMap.get(DcMotorEx.class, RobotConstants.leftShooterMotor);
        DcMotorEx right = hardwareMap.get(DcMotorEx.class, RobotConstants.rightShooterMotor);
        left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        //Shooter Servo
        Servo flipper = hardwareMap.get(Servo.class, RobotConstants.flipperServo);
        flipper.setDirection(Servo.Direction.FORWARD);

        //Variables
        double servoPos;

        //Initialize
        flipper.setPosition(RobotConstants.flipperDownPos);
        boolean isFlipUp = false;

        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {
            servoPos = flipper.getPosition();

            //Velocity
            left.setPower(RobotConstants.SHOOTER_SPEED * gamepad1.left_trigger);
            right.setPower((-RobotConstants.SHOOTER_SPEED) * gamepad1.left_trigger);

            if (gamepad1.yWasPressed()) {
                if (isFlipUp) {
                    flipper.setPosition(RobotConstants.flipperDownPos);
                    isFlipUp = !isFlipUp;
                } else {
                    flipper.setPosition(RobotConstants.flipperUpPos);
                    isFlipUp = !isFlipUp;
                }
            }

            telemetry.addData("Shooting Velo Diff", Math.abs(left.getVelocity() - right.getVelocity())); // This will display "Drive Speed_Shoot: 1" on the telemetry
            telemetry.addData("Servo Pos", servoPos);
            telemetry.addData("Left_Flywheel PWR", left.getVelocity());
            telemetry.addData("Right_Flywheel PWR", right.getVelocity());
            telemetry.update();
        }
    }
}
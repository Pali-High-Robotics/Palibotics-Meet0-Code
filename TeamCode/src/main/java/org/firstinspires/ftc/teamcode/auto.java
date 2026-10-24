package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime; // Import the timer class

import org.firstinspires.ftc.teamcode.lib.RobotConstants;

@Autonomous(name = "AutoShoot", group = "Autonomous")
public class auto extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Shooter
        DcMotorEx left = hardwareMap.get(DcMotorEx.class, RobotConstants.leftShooterMotor);
        DcMotorEx right = hardwareMap.get(DcMotorEx.class, RobotConstants.rightShooterMotor);


        // Intake
        DcMotorEx intake = hardwareMap.get(DcMotorEx.class, RobotConstants.intake);

        // Chassis
        DcMotorEx leftFront = hardwareMap.get(DcMotorEx.class, RobotConstants.lf);
        DcMotorEx rightFront = hardwareMap.get(DcMotorEx.class, RobotConstants.rf);
        DcMotorEx leftRear = hardwareMap.get(DcMotorEx.class, RobotConstants.lr);
        DcMotorEx rightRear = hardwareMap.get(DcMotorEx.class, RobotConstants.rr);

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftRear.setDirection(DcMotorSimple.Direction.REVERSE);

        // Shooter Servo
        Servo flipper = hardwareMap.get(Servo.class, RobotConstants.flipperServo);
        flipper.setDirection(Servo.Direction.FORWARD);

        // Initialize timer object
        ElapsedTime timer = new ElapsedTime();

        // Initialize servo position
        flipper.setPosition(RobotConstants.flipperDownPos);

        waitForStart();

        if (opModeIsActive()) {
            // 1. Spin up shooter motors to target velocity
            left.setPower(-RobotConstants.SHOOTER_SPEED);
            right.setPower(RobotConstants.SHOOTER_SPEED);

            // Non-blocking initial spin-up wait (1 second)
            timer.reset();
            while (opModeIsActive() && timer.seconds() < 4) {
                idle();
            }

            // 2. Repeat the 4-shot sequence (Shoot 4 times)
            for (int i = 0; i < 4; i++) {
                flipper.setPosition(RobotConstants.flipperUpPos);

                timer.reset();
                while (opModeIsActive() && timer.seconds() < 0.25) {
                    idle();
                }

                flipper.setPosition(RobotConstants.flipperDownPos);

                timer.reset();
                while (opModeIsActive() &&  timer.seconds() < 5) {
                    idle(); // Keeps the opmode responsive while waiting
                }
            }

            // 3. Spin shooter motors down
            left.setPower(0);
            right.setPower(0);

            // 4. Move chassis forwards for 1 second (using timer instead of sleep)
            leftFront.setPower(-0.5);
            rightFront.setPower(-0.5);
            leftRear.setPower(-0.5);
            rightRear.setPower(-0.5);

            timer.reset();
            while (opModeIsActive() && timer.seconds() < 0.5) {
                idle();
            }

            // 5. Stop chassis motors
            leftFront.setPower(0.0);
            rightFront.setPower(0.0);
            leftRear.setPower(0.0);
            rightRear.setPower(0.0);
        }
    }
}
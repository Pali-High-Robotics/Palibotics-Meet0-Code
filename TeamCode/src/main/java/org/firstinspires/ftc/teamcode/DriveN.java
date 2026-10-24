package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.lib.RobotConstants ;


@TeleOp(name = "DriveNoEncoder")
public class DriveN extends LinearOpMode {
    public void runOpMode() {
        // Shooter
        DcMotor left = hardwareMap.get(DcMotor.class, RobotConstants.leftShooterMotor);
        DcMotor right = hardwareMap.get(DcMotor.class, RobotConstants.rightShooterMotor);

        //Intake
        DcMotor intake = hardwareMap.get(DcMotor.class, RobotConstants.intake);

        //Chassis
        DcMotor leftFront = hardwareMap.get(DcMotor.class, RobotConstants.lf);
        DcMotor rightFront = hardwareMap.get(DcMotor.class, RobotConstants.rf);
        DcMotor leftRear = hardwareMap.get(DcMotor.class, RobotConstants.lr);
        DcMotor rightRear = hardwareMap.get(DcMotor.class, RobotConstants.rr);

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftRear.setDirection(DcMotorSimple.Direction.REVERSE);

        //Shooter Servo
        Servo flipper = hardwareMap.get(Servo.class, RobotConstants.flipperServo);
        flipper.setDirection(Servo.Direction.FORWARD);

        //Variables
        double servoPos;

        //Initialize
        flipper.setPosition(RobotConstants.flipperDownPos);
        
        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {
            servoPos = flipper.getPosition();

            //Velocity
            left.setPower(-RobotConstants.SHOOTER_SPEED * gamepad1.left_trigger);
            right.setPower(RobotConstants.SHOOTER_SPEED * gamepad1.left_trigger);

            intake.setPower(RobotConstants.INTAKE_SPEED * -gamepad1.right_trigger);

            //Setting power to wheels
            double drive = -gamepad1.left_stick_y * RobotConstants.DRIVE_SPEED;
            double strafe = gamepad1.left_stick_x * RobotConstants.STRAFE_SPEED;
            double turn = gamepad1.right_stick_x * RobotConstants.TURN_SPEED;

            //Setting power to wheels
            leftFront.setPower(drive + strafe + turn);
            rightFront.setPower(drive - strafe - turn);
            leftRear.setPower(drive - strafe + turn);
            rightRear.setPower(drive + strafe - turn);

            if (gamepad2.yWasPressed()) {
                if (servoPos == RobotConstants.flipperDownPos) {
                    flipper.setPosition(RobotConstants.flipperUpPos);
                } else {
                    flipper.setPosition(RobotConstants.flipperDownPos);
                }
            }

            telemetry.addData("Shooting Velo Diff", Math.abs(left.getPower() - right.getPower())); // This will display "Drive Speed_Shoot: 1" on the telemetry
            telemetry.addData("Servo Pos", servoPos);
            telemetry.addData("Left_Flywheel PWR", left.getPower());
            telemetry.addData("Right_Flywheel PWR", right.getPower());
            telemetry.addData("RobotVelo", (drive+strafe+turn));
            telemetry.update();
        }
    }
}
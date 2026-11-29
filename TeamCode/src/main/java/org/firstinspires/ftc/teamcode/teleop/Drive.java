package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.lib.RobotConstants ;


@TeleOp(name = "Drive")
public class Drive extends LinearOpMode {
    public void runOpMode() {
        // Shooter
        DcMotorEx left = hardwareMap.get(DcMotorEx.class, RobotConstants.leftShooterMotor);
        DcMotorEx right = hardwareMap.get(DcMotorEx.class, RobotConstants.rightShooterMotor);

        //Intake
        DcMotorEx intake = hardwareMap.get(DcMotorEx.class, RobotConstants.intake);

        //Chassis
        DcMotorEx leftFront = hardwareMap.get(DcMotorEx.class, RobotConstants.lf);
        DcMotorEx rightFront = hardwareMap.get(DcMotorEx.class, RobotConstants.rf);
        DcMotorEx leftRear = hardwareMap.get(DcMotorEx.class, RobotConstants.lr);
        DcMotorEx rightRear = hardwareMap.get(DcMotorEx.class, RobotConstants.rr);

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftRear.setDirection(DcMotorSimple.Direction.REVERSE);

        //Shooter Servo
        Servo flipper = hardwareMap.get(Servo.class, RobotConstants.flipperServo);
        flipper.setDirection(Servo.Direction.FORWARD);

        //pollinator
        Servo pollinator = hardwareMap.get(Servo.class, RobotConstants.pollinatorServo);
        pollinator.setDirection(Servo.Direction.FORWARD);

        //blocker
        Servo blocker = hardwareMap.get(Servo.class, RobotConstants.blockerServo);

        //Variables
        double servoPos;
        double drive = 0;
        double strafe = 0;
        double turn = 0;
        ElapsedTime timer = new ElapsedTime();

        //Initialize
        flipper.setPosition(RobotConstants.flipperDownPos);
        boolean isFlipUp = false;

        pollinator.setPosition(RobotConstants.pollinatorInitPos);
        boolean isPollinating = false;

        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {
            servoPos = flipper.getPosition();

            //Velocity
            left.setPower(RobotConstants.SHOOTER_SPEED * gamepad1.left_trigger);
            right.setPower(-RobotConstants.SHOOTER_SPEED * gamepad1.left_trigger);


            if (gamepad1.right_bumper) {
                intake.setPower(RobotConstants.INTAKE_SPEED * gamepad1.right_trigger);
            } else {
                intake.setPower(RobotConstants.INTAKE_SPEED * -gamepad1.right_trigger);
            }

            if((gamepad1.right_trigger >= 0.05) || (gamepad1.right_trigger <= -0.05)){
                blocker.setPosition(RobotConstants.blockerUpPos);
            } else {
                blocker.setPosition(RobotConstants.blockerDownPos);
            }

            //Setting Velocity to wheels
            drive = -gamepad1.left_stick_y * RobotConstants.DRIVE_SPEED;
            strafe = gamepad1.left_stick_x * RobotConstants.STRAFE_SPEED;
            turn = gamepad1.right_stick_x * RobotConstants.TURN_SPEED;

            //Setting Power to wheels
            leftFront.setPower(drive + strafe + turn);
            rightFront.setPower(drive - strafe - turn);
            leftRear.setPower(drive - strafe + turn);
            rightRear.setPower(drive + strafe - turn);

            if (gamepad1.yWasPressed()) {
                if (isFlipUp) {
                    flipper.setPosition(RobotConstants.flipperDownPos);
                    isFlipUp = !isFlipUp;
                } else {

                    flipper.setPosition(RobotConstants.flipperUpPos);
                    isFlipUp = !isFlipUp;
                }
            }
            if (gamepad1.xWasPressed()){
                if(isPollinating){
                    pollinator.setPosition(RobotConstants.pollinatorUpPos);
                    isPollinating = !isPollinating;
                } else {
                    pollinator.setPosition(RobotConstants.pollinatorDownPos);
                    isPollinating = !isPollinating;
                }
            }

            telemetry.addData("Shooting Velo Diff", Math.abs(left.getVelocity() - right.getVelocity())); // This will display "Drive Speed_Shoot: 1" on the telemetry
            telemetry.addData("Servo Pos", servoPos);
            telemetry.addData("Left_Flywheel PWR", left.getVelocity());
            telemetry.addData("Right_Flywheel PWR", right.getVelocity());
            telemetry.addData("RobotVelo", (drive+strafe+turn));
            telemetry.update();
        }
    }
}
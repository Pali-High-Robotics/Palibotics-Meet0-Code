package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.lib.RobotConstants;


@TeleOp(name = "Intake_Test", group = "Tests")
public class IntakeTest extends LinearOpMode {
    public void runOpMode() {

        //Intake
        DcMotorEx intake = hardwareMap.get(DcMotorEx.class, RobotConstants.intake);

        //pollenator
        Servo pollinator = hardwareMap.get(Servo.class, RobotConstants.pollinatorServo);
        pollinator.setDirection(Servo.Direction.FORWARD);

        //blocker
        Servo blocker = hardwareMap.get(Servo.class, RobotConstants.blockerServo);

        pollinator.setPosition(RobotConstants.pollinatorInitPos);
        boolean isPollinating = false;


        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {
            if (gamepad1.right_bumper) {
                intake.setPower(RobotConstants.INTAKE_SPEED * gamepad1.right_trigger);
            } else {
                intake.setPower(RobotConstants.INTAKE_SPEED * -gamepad1.right_trigger);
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
            if((gamepad1.right_trigger >= 0.05) || (gamepad1.right_trigger <= -0.05)){
                blocker.setPosition(RobotConstants.blockerUpPos);
            } else {
                blocker.setPosition(RobotConstants.blockerDownPos);
            }
        }
    }
}
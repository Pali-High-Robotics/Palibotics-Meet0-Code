package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime; // Import the timer class

import org.firstinspires.ftc.teamcode.lib.RobotConstants;

@Autonomous(name = "AutoDrive", group = "Autonomous")
public class Auto2 extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Shooter

        // Intake


        // Chassis
        DcMotorEx leftFront = hardwareMap.get(DcMotorEx.class, RobotConstants.lf);
        DcMotorEx rightFront = hardwareMap.get(DcMotorEx.class, RobotConstants.rf);
        DcMotorEx leftRear = hardwareMap.get(DcMotorEx.class, RobotConstants.lr);
        DcMotorEx rightRear = hardwareMap.get(DcMotorEx.class, RobotConstants.rr);

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftRear.setDirection(DcMotorSimple.Direction.REVERSE);


        ElapsedTime timer = new ElapsedTime();


        waitForStart();

        if (opModeIsActive()) {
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
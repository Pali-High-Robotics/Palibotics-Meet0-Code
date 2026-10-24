package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.lib.RobotConstants ;
@TeleOp(name = "WheelTest")
public class WheelTest extends LinearOpMode {
    public void runOpMode() {
        DcMotorEx lf = hardwareMap.get(DcMotorEx.class, RobotConstants.lf);
        DcMotorEx rf = hardwareMap.get(DcMotorEx.class, RobotConstants.rf);
        DcMotorEx lr = hardwareMap.get(DcMotorEx.class, RobotConstants.lr);
        DcMotorEx rr = hardwareMap.get(DcMotorEx.class, RobotConstants.rr);
        waitForStart();
        while (opModeIsActive()) {
            lf.setPower(gamepad1.x ? 0.3 : 0);  // X = left front
            rf.setPower(gamepad1.y ? 0.3 : 0);  // Y = right front
            lr.setPower(gamepad1.a ? 0.3 : 0);  // A = left rear
            rr.setPower(gamepad1.b ? 0.3 : 0);  // B = right rear
        }
    }
}
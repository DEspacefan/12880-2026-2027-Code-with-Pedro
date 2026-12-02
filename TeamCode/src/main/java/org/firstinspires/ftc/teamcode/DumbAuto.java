package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;


@Autonomous(name ="DumbAuto",group = "Linear OpMode")
public class DumbAuto extends LinearOpMode {
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;
    @Override
    public void runOpMode(){
        frontLeftDrive = hardwareMap.get(DcMotor.class, "FL/LO");
        backLeftDrive = hardwareMap.get(DcMotor.class, "RL");
        frontRightDrive = hardwareMap.get(DcMotor.class, "FR/RO");
        backRightDrive = hardwareMap.get(DcMotor.class, "RR/BO");
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
        waitForStart();
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(1);
        backLeftDrive.setPower(1);
        backRightDrive.setPower(1);
        sleep(250);
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backLeftDrive.setPower(0);
        backRightDrive.setPower(0);





    }
}

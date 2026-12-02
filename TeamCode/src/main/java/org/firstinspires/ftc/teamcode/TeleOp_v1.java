package org.firstinspires.ftc.teamcode;


import com.pedropathing.algorithm.Algorithm;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.drivetrain.Drivetrain;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.localization.Localizer;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.pedropathing.tuning.autotune.DisplayName;
import com.pedropathing.tuning.autotune.Inputs;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.TuningOpMode;
import com.pedropathing.utils.Angle;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.function.Function;

@TeleOp(name = "TeleOp_v1",group = "Linear OpMode")
public class TeleOp_v1 extends OpMode {
    private Follower follower;
    private DcMotor Intake;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        Intake=hardwareMap.get(DcMotor.class,"Intake");
    }

    @Override
    public void loop() {
      follower.manual(
              -gamepad1.left_stick_y,
              -gamepad1.left_stick_x,
              gamepad1.right_stick_x
      );
      follower.update();

        Intake.setPower(gamepad2.right_stick_y);
    }
}

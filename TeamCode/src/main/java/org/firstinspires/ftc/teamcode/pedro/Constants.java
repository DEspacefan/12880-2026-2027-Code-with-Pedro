package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.pedropathing.revhub.localizers.ThreeWheelIMUConfig;
import com.pedropathing.revhub.localizers.ThreeWheelIMULocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new ThreeWheelIMULocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("FL/LO");
        c.frontRightName.set("FR/RO");
        c.backLeftName.set("RL");
        c.backRightName.set("RR/BO");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
    public static ThreeWheelIMUConfig localizerConfig = new ThreeWheelIMUConfig(c -> {
        c.leftEncoderName.set("FL/LO");
        c.rightEncoderName.set("FR/RO");
        c.strafeEncoderName.set("RR/BO");
        c.imuName.set("imu");
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.BACKWARD,
                RevHubOrientationOnRobot.UsbFacingDirection.LEFT
        )));
        c.leftPodY.set(4.600818724495033);
        c.rightPodY.set(-4.801916601750335);
        c.strafePodX.set(-4.172601280280947);
        c.forwardTicksToInches.set(0.001968123407594222);
        c.strafeTicksToInches.set(0.0019983821702773174);
        c.turnTicksToRadians.set(0.0021262957872651917);
        c.leftEncoderDirection.set(Encoder.FORWARD);
        c.rightEncoderDirection.set(Encoder.FORWARD);
        c.strafeEncoderDirection.set(Encoder.FORWARD);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.1908206657351305);
                Controller secondaryTranslationalForward = Controller.proportional(0.07050313716703593);
                Controller primaryTranslationalLateral = Controller.proportional(0.2590774073691799);
                Controller secondaryTranslationalLateral = Controller.proportional(0.09572217934709032);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.016402921958666074));
                c.brake.set(Controller.proportionalFeedforward(0.013942483664866162));

                c.headingFeedback.set(Controller.proportional(4.224796949521692));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.03599305915941067, 0.006876443782836233));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06791963248626048, 0.08063578187217403));
                c.quadraticBrakeCoefficients.set(Matrix.diag(9.10406487928688E-4, 9.021798163304421E-4));

                c.maxAchievableForwardVelocity.set(64.0340308779632);
                c.maxAchievableStrafeVelocity.set(54.632934761818944);
                c.naturalForwardDeceleration.set(43.5900454103009);
                c.naturalStrafeDeceleration.set(65.45626226702834);
            }
    );
}
package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.pedro.Constants;
@Disabled
@Autonomous(name = "Autov_Far", group = "Autonomous")
public class Autov1_Far extends LinearOpMode {


    private Follower follower;
    private DcMotor Intak = null;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(131.732, 57.4659, 90);
    private final Pose point1 = poseFactory.of(131.7491, 119.9192, 90);
    private final Pose point1Control1 = poseFactory.of(102.3891, 81.2827, 0);
    private final Pose path1Start = poseFactory.of(131.7491, 119.9192, 90);
    private final Pose path1 = poseFactory.of(132, 132, 90);
    private final Pose point3 = poseFactory.of(132, 20, 90);
    private final Pose point3Control1 = poseFactory.of(92.7254, 38.083, 0);
    Command intakeon=Command.build()
            .setEnd(endCondition->{
                Intak.setPower(1);
            });


    Command intakeoff=Command.build()
            .setEnd(endCondition->{
                Intak.setPower(0);
            });
    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                intakeon,
                follow(follower, path1_2()),
                follow(follower, path3()),
                intakeoff
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        Intak=hardwareMap.get(DcMotor.class,"Intake");

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.curve(start, point1Control1, point1).constant(point1);
    }

    public Path path1_2() {
        return Paths.line(path1Start, path1).linear(path1Start, path1);
    }

    public Path path3() {
        return Paths.curve(path1, point3Control1, point3).constant(point3);
    }
}

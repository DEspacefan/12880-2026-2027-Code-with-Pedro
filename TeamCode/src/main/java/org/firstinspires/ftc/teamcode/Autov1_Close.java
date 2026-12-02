package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.pedro.Constants;
@Disabled
@Autonomous(name = "Autov1_close", group = "Autonomous")
public class Autov1_Close extends LinearOpMode {

    private Follower follower;
    private DcMotor Intak = null;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(132, 125, 90);
    private final Pose path1 = poseFactory.of(132, 132, 90);
    private final Pose point2 = poseFactory.of(132, 20, 90);
    private final Pose point2Control1 = poseFactory.of(92.7254, 38.083, 0);
    Command intakeon=Command.build()
            .setExecute(()->{
                Intak.setPower(1);
            })
            .setDone(()-> Intak.getPower()>0)
            .setEnd(endCondition->{
                Intak.setPower(1);
            });


    Command intakeoff=Command.build()
            .setExecute(()->{
                Intak.setPower(0);
            })
            .setDone(() ->Intak.getPower()<0.5)
            .setEnd(endCondition->{
                Intak.setPower(0);
            });
    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                intakeon,
                follow(follower, path1()),
                follow(follower, path2()),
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
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(path1, point2Control1, point2).constant(point2);
    }
}

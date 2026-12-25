package org.firstinspires.ftc.teamcode.Auton.lm2.pedro;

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
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.util.pedro.Constants;

@Autonomous
public class ThreeTipClose extends LinearOpMode {

    public static boolean blue = true;
    private Follower follower;


    private Pose start;
    private Pose path1;
    private Pose point2;
    private Pose point3;
    private Pose point3Control1;
    private Pose point3Control2;
    private Pose point4Start;
    private Pose point4;
    private Pose point4Control1;
    private Pose point5Start;
    private Pose point5;
    private Pose point5Control1;
    private Pose point6;
    private Pose point6Control1;
    private Pose point6Control2;
    private Pose point7;
    private Pose point8Start;
    private Pose point8;
    private Pose point9;
    private Pose point10;
    private Pose point11;
    private Pose point12;
    private Pose point13;

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6()),
                follow(follower, path7()),
                follow(follower, path8()),
                follow(follower, path9()),
                follow(follower, path10()),
                follow(follower, path11()),
                follow(follower, path12()),
                follow(follower, path13())
        );
    }

    @Override
    public void runOpMode() {


        while (opModeInInit()) {

            PoseFactory poseFactory;
            if (gamepad1.aWasPressed()) {
                blue = !blue;
            }
            if (!blue)
                poseFactory = PoseFactory.degrees().mirrorY(70.75).mirrorX(70.75);
            else
                poseFactory = PoseFactory.degrees();


            telemetry.addLine("Press Gamepad 1 A/Cross in order to change alliance");

            telemetry.addData("Current Alliance", blue ? "Blue" : "Red");


            start = poseFactory.of(83.3052, 133.2933, 270);
            path1 = poseFactory.of(135.2594, 122.5934, 90);
            point2 = poseFactory.of(136.9859, 130.7591, 90);
            point3 = poseFactory.of(83.4549, 12.6939, 90);
            point3Control1 = poseFactory.of(59.4449, 107.9446, 0);
            point3Control2 = poseFactory.of(73.1669, 120.7195, 0);
            point4Start = poseFactory.of(83.4549, 12.6939, 90);
            point4 = poseFactory.of(92.3583, 11.7728, 270);
            point4Control1 = poseFactory.of(88.2726, 27.6373, 0);
            point5Start = poseFactory.of(92.3583, 11.7728, 270);
            point5 = poseFactory.of(83.3094, 12.5387, 90);
            point5Control1 = poseFactory.of(88.4855, 28.1833, 0);
            point6 = poseFactory.of(128.5068, 95.0839, -10.3263);
            point6Control1 = poseFactory.of(130.3523, 23.6389, 0);
            point6Control2 = poseFactory.of(84.2138, 103.1542, 0);
            point7 = poseFactory.of(120.6985, 95.2491, 0);
            point8Start = poseFactory.of(120.6985, 95.2491, 0);
            point8 = poseFactory.of(83.0616, 128.9612, 270);
            point9 = poseFactory.of(83.1028, 128.6721, 270);
            point10 = poseFactory.of(132.7208, 81.9874, 270);
            point11 = poseFactory.of(82.855, 129.2091, 270);
            point12 = poseFactory.of(132.4316, 82.2352, 270);
            point13 = poseFactory.of(133.7949, 39.5993, 270);


            Scheduler.reset();
            follower = Constants.create(hardwareMap);
            follower.setPose(start);
            follower.update();
            telemetry.update();
        }
        waitForStart();
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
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
        return Paths.line(path1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3Control2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.curve(point5, point6Control1, point6Control2, point6).tangent();
    }

    public Path path7() {
        return Paths.line(point6, point7).constant(point7);
    }

    public Path path8() {
        return Paths.line(point8Start, point8).linear(point8Start, point8);
    }

    public Path path9() {
        return Paths.line(point8, point9).constant(point9);
    }

    public Path path10() {
        return Paths.line(point9, point10).constant(point10);
    }

    public Path path11() {
        return Paths.line(point10, point11).constant(point11);
    }

    public Path path12() {
        return Paths.line(point11, point12).constant(point12);
    }

    public Path path13() {
        return Paths.line(point12, point13).constant(point13);
    }
}
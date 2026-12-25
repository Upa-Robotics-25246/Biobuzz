package org.firstinspires.ftc.teamcode.Auton.lm2.pedro;
import static com.pedropathing.api.Paths.*;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.util.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.subsystems.Blocker;
import org.firstinspires.ftc.teamcode.util.subsystems.Intake;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenBlocker;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenShooter;
import org.firstinspires.ftc.teamcode.util.subsystems.children.TransferGroup;

@Autonomous
public class TwoTipFirstTwice extends OpMode {

        private Follower follower;


     Pose start;
     Pose path1;
     Pose point2;
     Pose point3Start;
     Pose point3;
     Pose point3Control1;
     Pose point4;
     Pose point4Control1;
     Pose point5;
     Pose point6;
     Pose point6Control1;
     Pose point6Control2;
     Pose point7Start;
     Pose point7;
     Pose point7Control1;
     Pose point7Control2;
     Pose point8Start;
     Pose point8;
     Pose point8Control1;
     Pose point8Control2;
     Pose point9;
     Pose point9Control1;



    PollenShooter pollenShooter;


    public static int target = 800;

    public static double kP = 0.0017,kI = 0, kD = 0.1;
    public static double kS = 0.04, kV = 0.00038;

    DcMotorEx counterRoller;

    PollenBlocker blocker;

    public static double fUp = 0.55, fDown = 0.1;


    Servo flower;




    TransferGroup transferGroup;

     boolean blue = true;
        // Autonomous routine
        public Command autoRoutine() {
            return
            parallel(
                sequential(
                    instant(()->flower.setPosition(0.4)),
                    waitMs(500),
                    shootSequence(),
                    follow(follower, path1()),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                    instant(()->flower(false)),
                    follow(follower, path2()),
                    waitMs(500),
                    follow(follower, path3()),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                    shootSequence(),
                    instant(()->flower(true)),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                    follow(follower, path4()),
                    waitMs(750),
                    follow(follower, path5()),
                    instant(()->flower(false)),
                    follow(follower, path6()),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                    waitMs(250),
                    shootSequence(),
                    instant(()->flower(true)),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                    follow(follower, path7()),
                    waitMs(750),
                    follow(follower, path8()),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                    shootSequence(),
                    follow(follower, path9())
                ),
                infinite(()->pollenShooter.setSpeed()),
                infinite(()->counterRoller.setPower(0.725))
            );
        }

    public void flower(boolean flowerDown){
        if(flowerDown){
            flower.setPosition(fDown);
        }else{
            flower.setPosition(fUp);
        }
    }

    public Command shootSequence(){
        return sequential(
                waitMs(1000),
                instant(()->flower(true)),
                instant(()->blocker.setState(Blocker.BlockerPosition.OPEN)),
                instant(()-> transferGroup.setTransferState(Intake.IntakeState.FORWARD)),
                waitMs(500),
                instant(()-> transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                waitMs(1000),
                instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                instant(()->flower(false)),
                instant(()->blocker.setState(Blocker.BlockerPosition.CLOSED))

        );
    }

        @Override
        public void init() {
            Scheduler.reset();
            follower = Constants.create(hardwareMap);

            telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
            pollenShooter = new PollenShooter(hardwareMap,kP,kD,kS,kV,target);
            blocker = new PollenBlocker(hardwareMap);
            flower = hardwareMap.get(Servo.class,"flower");
            transferGroup = new TransferGroup(hardwareMap);
            counterRoller = hardwareMap.get(DcMotorEx.class,"counterRoller");
        }

        public void init_loop() {

            PoseFactory poseFactory;
            if(gamepad1.aWasPressed()){
                blue = !blue;
            }


            if(!blue)
                poseFactory = PoseFactory.degrees().mirrorY(70.75).mirrorX(70.75);
            else
                poseFactory = PoseFactory.degrees();

            telemetry.addLine("Press Gamepad 1 A/Cross in order to change alliance");

            telemetry.addData("Current Alliance", blue ? "Blue" : "Red");


            start = poseFactory.of(81.2841, 132.4374, 270);
            path1 = poseFactory.of(135.9837, 124.5769, 90);
            point2 = poseFactory.of(137.1827, 129.2091, 90);
            point3Start = poseFactory.of(137.1827, 129.2091, 90);
            point3 = poseFactory.of(80.8719, 129.3744, 270);
            point3Control1 = poseFactory.of(121.135, 122.007, 0);
            point4 = poseFactory.of(131.6054, 93.39, 1.9088);
            point4Control1 = poseFactory.of(76.6975, 91.5601, 0);
            point5 = poseFactory.of(122.4231, 93.1147, 0);
            point6 = poseFactory.of(80.5827, 10.8036, 90);
            point6Control1 = poseFactory.of(130.5809, 26.5497, 0);
            point6Control2 = poseFactory.of(78.0196, 36.2204, 0);
            point7Start = poseFactory.of(80.5827, 10.8036, 90);
            point7 = poseFactory.of(93.8031, 13.1998, 270);
            point7Control1 = poseFactory.of(70.4583, 25.3111, 0);
            point7Control2 = poseFactory.of(91.652, 30.6532, 0);
            point8Start = poseFactory.of(93.8031, 13.1998, 270);
            point8 = poseFactory.of(80.5001, 11.0102, 90);
            point8Control1 = poseFactory.of(92.5474, 30.3443, 0);
            point8Control2 = poseFactory.of(70.4301, 25.1622, 0);
            point9 = poseFactory.of(132.0598, 43.9786, 90);
            point9Control1 = poseFactory.of(90.907, 45.3004, 0);




            Scheduler.reset();
            follower = Constants.create(hardwareMap);
            follower.setPose(start);
            follower.update();
        }

        public void start() {
            schedule(autoRoutine());
        }

            public void loop() {
                pollenShooter.shooterLoop();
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


        public Path path1() {
            return Paths.line(start, path1).linear(start, path1);
        }

        public Path path2() {
            return Paths.line(path1, point2).constant(point2);
        }

        public Path path3() {
            return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
        }

        public Path path4() {
            return Paths.curve(point3, point4Control1, point4).tangent();
        }

        public Path path5() {
            return Paths.line(point4, point5).constant(point5);
        }

        public Path path6() {
            return Paths.curve(point5, point6Control1, point6Control2, point6).constant(point6);
        }

        public Path path7() {
            return Paths.curve(point7Start, point7Control1, point7Control2, point7).linear(point7Start, point7);
        }

        public Path path8() {
            return Paths.curve(point8Start, point8Control1, point8Control2, point8).linear(point8Start, point8);
        }

    public Path path9() {
        return Paths.curve(point8, point9Control1, point9).constant(point9);
    }
}

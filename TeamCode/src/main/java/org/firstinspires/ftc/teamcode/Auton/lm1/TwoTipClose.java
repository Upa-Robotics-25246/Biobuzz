package org.firstinspires.ftc.teamcode.Auton.lm1;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.util.lib.PathOptions;
import org.firstinspires.ftc.teamcode.util.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.subsystems.Blocker;
import org.firstinspires.ftc.teamcode.util.subsystems.Intake;
import org.firstinspires.ftc.teamcode.util.subsystems.children.NectarShooter;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenBlocker;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenShooter;
import org.firstinspires.ftc.teamcode.util.subsystems.children.TransferGroup;

import java.util.List;

@Config
@Autonomous(group = "Autonomous")
public class TwoTipClose extends OpMode {



    private Follower follower;


    private  Pose start;
    private  Pose path1;
    private  Pose point2;
    private  Pose point3;
    private  Pose point3Control1;
    private  Pose point3Control2;
    private  Pose point4Start;
    private  Pose point4;
    private  Pose point4Control1;
    private  Pose point5Start;
    private  Pose point5;
    private  Pose point5Control1;
    private  Pose point6;
    private  Pose point6Control1;
    private  Pose point6Control2;
    private  Pose point7Start;
    private  Pose point7;
    private  Pose point8Start;
    private  Pose point8;
    private  Pose point9;
    private Pose point4Control2;
    private Pose point5Control2;


    PollenShooter pollenShooter;

    boolean blue = true;


    public static int target = 800;

    public static double kP = 0.0017,kI = 0, kD = 0.1;
    public static double kS = 0.04, kV = 0.00038;

    DcMotorEx counterRoller;

    PollenBlocker blocker;

    public static double fUp = 0.55, fDown = 0.1;


    Servo flower;




    TransferGroup transferGroup;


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

    public Command autoRoutine() {
        return parallel(
                sequential(
                    instant(()->flower.setPosition(0.4)),
                    shootSequence(),
                    waitMs(1000),
                    follow(follower, path1()),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                    instant(()->flower(false)),
                    follow(follower, path2()),
                    waitMs(500),
                    follow(follower, path3()),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                    waitMs(250),
                    shootSequence(),
                    instant(()->flower(true)),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                    follow(follower, path4()),
                    waitMs(500),
                    follow(follower, path5()),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                    waitMs(250),
                    shootSequence(),
                    instant(()->flower(true)),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                    follow(follower, path6()),
                    waitMs(500),
                    follow(follower, path7()),
                    instant(()->flower(false)),
                    instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                    follow(follower, path8()),
                    follow(follower, path9())
                ),
                infinite(()->pollenShooter.setSpeed()),
                infinite(()->counterRoller.setPower(0.725))
        );
    }

    @Override
    public void init() {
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

        telemetry.addLine("\n Click gamepad 1 dpad up/down to adjust velocity");

        telemetry.addData("Velocity",pollenShooter.getMotorVelocity());

         start = poseFactory.of(81, 132, 270);
         path1 = poseFactory.of(137.6357, 123.4455, 90);
         point2 = poseFactory.of(138.0916, 130.118, 90);
         point3 = poseFactory.of(80.8719, 9.1923, 90);
         point3Control1 = poseFactory.of(58.1519, 124.2392, 0);
         point3Control2 = poseFactory.of(83.6291, 81.5218, 0);
         point4Start = poseFactory.of(80.8719, 9.1923, 90);
         point4 = poseFactory.of(93.4726, 11.6298, 270);
         point4Control1 = poseFactory.of(69.7543, 26.0103, 0);
         point4Control2 = poseFactory.of(95.5941, 26.2368, 0);
         point5Start = poseFactory.of(93.4726, 11.6298, 270);
         point5 = poseFactory.of(80.6653, 8.8205, 90);
         point5Control1 = poseFactory.of(95.6265, 26.2107, 0);
         point5Control2 = poseFactory.of(69.9031, 26.1108, 0);
         point6 = poseFactory.of(129.0852, 91.6234, -3.9166);
         point6Control1 = poseFactory.of(133.9178, 33.59, 0);
         point6Control2 = poseFactory.of(99.5268, 93.6471, 0);
         point7 = poseFactory.of(122.1031, 95.7862, 0);
         point8Start = poseFactory.of(122.1031, 95.7862, -63);
         point8 = poseFactory.of(132.3077, 77.4428, 270);
         point9 = poseFactory.of(133.7123, 32.9478, -88.1919);


        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        telemetry.update();
    }

    public void start() {

        schedule(autoRoutine());
    }

       public void loop(){
            pollenShooter.shooterLoop();
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            telemetry.addData("Flywheel Current Velo",pollenShooter.getMotorVelocity());
            telemetry.addData("Target",target);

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
        return Paths.curve(point2, point3Control1, point3Control2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4Control2, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5Control2, point5).linear(point5Start, point5);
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
        return Paths.line(point8, point9).tangent();
    }

}

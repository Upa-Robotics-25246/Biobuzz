package org.firstinspires.ftc.teamcode.Auton.scrim;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.util.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.subsystems.Blocker;
import org.firstinspires.ftc.teamcode.util.subsystems.Intake;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenBlocker;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenShooter;
import org.firstinspires.ftc.teamcode.util.subsystems.children.TransferGroup;

import java.util.List;

import dev.nextftc.control.feedback.PIDController;
import dev.nextftc.control.feedforward.SimpleFeedforward;


@Autonomous
public class shootPreloadsAndPark extends OpMode {

    Follower follower;

    PoseFactory p = PoseFactory.degrees();

    Pose start , cp1 , end;


    TransferGroup transferGroup;

    public static int target = 800;


    public static boolean red = false, far = false;

    ElapsedTime shootTimer = new ElapsedTime();
    public Path path1(){
        return curve(start,cp1,end).constant(start);
    };

    public Command autonFar(){
        return follow(follower,path1());
    }

    public Command autonClose(){
        return sequential(
                infinite(()->shoot(false)).until(()->shootTimer.seconds() > 1.5),
                instant(()-> transferGroup.setTransferState(Intake.IntakeState.FORWARD)),
                waitMs(500),
                instant(()-> transferGroup.setCumulativeState(Intake.IntakeState.FORWARD)),
                waitMs(1000),
                instant(()->transferGroup.setCumulativeState(Intake.IntakeState.STOPPED)),
                instant(()->shoot(true)),
                follow(follower,path1())
        );
    }

    public static double kP = 0.0017,kI = 0, kD = 0.1;
    public static double kS = 0.04, kV = 0.00038;
    PollenShooter pollenShooter;
    DcMotorEx counterRoller;
    PollenBlocker blocker;

    public void shoot(boolean stopped){

        if(stopped){
            pollenShooter.setSpeed(0.0);
            blocker.setState(Blocker.BlockerPosition.CLOSED);
            counterRoller.setPower(0);
        }else{

            pollenShooter.setSpeed();
            blocker.setState(Blocker.BlockerPosition.OPEN);
            counterRoller.setPower(0.725);
        }

    }




    List<LynxModule> hubs;


    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.update();
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : hubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        transferGroup = new TransferGroup(hardwareMap);
        blocker = new PollenBlocker(hardwareMap);
    }

    public void init_loop(){
        Scheduler.reset();
        if(gamepad1.aWasPressed()){
            red = !red;
        }
        if(gamepad1.bWasPressed()){
            far = !far;
        }

        int heading = 270;
        if(red){
            if(!far) heading = 90; // if close
        }
        else{
            if(far) heading = 90;
        }



        if(red){
            if(far){
                start = p.of(141.5 - 81, 132, heading);
                cp1 = p.of(141.5 - 101, 141.5 - 39, heading);
                end = p.of(141.5 - 135, 141.5 - 47, heading);
            }else{
                start = p.of(141.5 - 81, 141.5 - 132, heading);
                cp1 = p.of(141.5 - 119, 141.5 - 132, heading);
                end = p.of(141.5 - 134, 141.5 - 39, heading);
            }
        }else {
            if(far){
                start = p.of(81, 141.5 - 132, heading);
                cp1 = p.of(101, 39, heading);
                end = p.of(135, 47, heading);
            }else {
                start = p.of( 81, 132, heading);
                cp1 = p.of(119, 132, heading);
                end = p.of(134, 39, heading);
            }
        }

        follower.setPose(start);
        follower.update();


        telemetry.addLine("Press A to toggle alliance color.");
        telemetry.addLine("Press B to toggle side. Side thats starts tipped upward is \"Close\"");
        telemetry.addLine("\n\n\n\n");
        telemetry.addData("Current Alliance Color", red ?  "Red" : "Blue");
        telemetry.addData("Current Side", far ?  "Far" : "Close");
    }

    public void start(){

        if(far) schedule(autonFar());
        else schedule(autonClose());

        shootTimer.reset();
    }
    @Override
    public void loop() {

        pollenShooter = new PollenShooter(hardwareMap,kP,kD,kS,kV,target);

        pollenShooter.shooterLoop();
        follower.update();
        Scheduler.execute();


        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));

    }
}
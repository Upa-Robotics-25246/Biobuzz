package org.firstinspires.ftc.teamcode.TeleOp.LM2;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.util.subsystems.Blocker;
import org.firstinspires.ftc.teamcode.util.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.subsystems.Intake;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenBlocker;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenShooter;
import org.firstinspires.ftc.teamcode.util.subsystems.children.TransferGroup;

import java.util.List;

public class BLM2TeleOp extends OpMode {


    //drivetrain
    Drivetrain dt;

    //flower
//    FlowerIntake flowerIntake;
//
//    FlowerIntake.FlowerIntakeState flowerState = FlowerIntake.FlowerIntakeState.UP;

    public static double fUp = 0.4, fDown = 0.1,fRest = 0.55;
    double flowerPos = fUp;
    Servo flower;

    //intake

    TransferGroup transferGroup;

    Intake.IntakeState intakeState = Intake.IntakeState.STOPPED;
    Intake.IntakeState transferState = Intake.IntakeState.STOPPED;

    //blockers


    PollenBlocker pollenBlocker;

    //shooters

    PollenShooter pollenShooter;

    DcMotorEx counterRoller;
    public double rollerSpeed = 0;
    public static double configRollerSpeed = 0.725;

    boolean shooting = false;

    List<LynxModule> hubs;

    //shortcut ig
    ElapsedTime intakeTimer = new ElapsedTime();


    //blocker states

    Blocker.BlockerPosition blockerPosition = Blocker.BlockerPosition.CLOSED;

    //loop time
    double looptime;

    boolean finger = false;

    ElapsedTime looptimer = new ElapsedTime();

    public static double kP = 0.0017,kI = 0, kD = 0.1;
    public static double kS = 0.04, kV = 0.00038;




    public static int fullTarget = 800;


    VoltageSensor sensor;

    @Override
    public void init() {

        sensor = hardwareMap.voltageSensor.get("Control Hub");


        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        dt = new Drivetrain(hardwareMap);

        flower = hardwareMap.get(Servo.class,"flower");

        transferGroup = new TransferGroup(hardwareMap);

        pollenBlocker = new PollenBlocker(hardwareMap);

        counterRoller = hardwareMap.get(DcMotorEx.class,"counterRoller");

        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : hubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }


    }

    @Override
    public void  loop() {

        pollenShooter = new PollenShooter(hardwareMap,kP,kD,kS,kV,fullTarget);
        looptime = looptimer.milliseconds();
        looptimer.reset();

        for (LynxModule hub : hubs) {
            hub.clearBulkCache();
        }



        //pid error loop
        pollenShooter.shooterLoop();
        //drivetrain

        if(gamepad1.psWasPressed()){
            finger = !finger;
        }

        if(finger)
            dt.fingerDrive(gamepad1);
        else
            dt.drive(gamepad1);

        //flower
        if(gamepad2.crossWasPressed()){
            if(flowerPos == fUp || flowerPos == fRest){
                flowerPos = fDown;
            }else{
                flowerPos = fRest;
            }
        }

        flower.setPosition(flowerPos);


        //intake
        if(gamepad2.dpadUpWasPressed()){
            switch(intakeState){
                case STOPPED:
                    intakeState = Intake.IntakeState.FORWARD;
                    transferState = Intake.IntakeState.FORWARD;
                    break;
                case REVERSE:
                    intakeState = Intake.IntakeState.FORWARD;
                    transferState = Intake.IntakeState.FORWARD;
                    break;
                case FORWARD:
                    intakeState = Intake.IntakeState.STOPPED;
                    transferState = Intake.IntakeState.STOPPED;
                    break;
            }
        }

        if(gamepad2.dpadDownWasPressed()){
            switch(intakeState){
                case STOPPED:
                    intakeState = Intake.IntakeState.REVERSE;
                    transferState = Intake.IntakeState.REVERSE;
                    flowerPos = fRest;
                    break;
                case REVERSE:
                    intakeState = Intake.IntakeState.STOPPED;
                    transferState = Intake.IntakeState.STOPPED;
                    break;
                case FORWARD:
                    intakeState = Intake.IntakeState.REVERSE;
                    transferState = Intake.IntakeState.REVERSE;
                    flowerPos = fRest;
                    break;
            }
        }

        if(gamepad2.leftBumperWasPressed()){
            switch(intakeState){
                case STOPPED:
                    intakeState = Intake.IntakeState.REVERSE;
                    flowerPos = fRest;
                    break;
                case REVERSE:
                    intakeState = Intake.IntakeState.STOPPED;
                    break;
                case FORWARD:
                    intakeState = Intake.IntakeState.REVERSE;
                    flowerPos = fRest;
                    break;
            }
        }
        if(gamepad2.rightBumperWasPressed()){
            switch(intakeState){


                case STOPPED:
                    intakeState = Intake.IntakeState.FORWARD;
                    break;
                case REVERSE:
                    intakeState = Intake.IntakeState.FORWARD;
                    break;
                case FORWARD:
                    intakeState = Intake.IntakeState.STOPPED;
                    break;
            }
        }


        if(gamepad2.rightTriggerWasPressed()) {
            switch (transferState) {
                case STOPPED:
                    transferState = Intake.IntakeState.FORWARD;
                    break;
                case REVERSE:
                    transferState = Intake.IntakeState.FORWARD;
                    break;
                case FORWARD:
                    transferState = Intake.IntakeState.STOPPED;
                    break;
            }
        }

        if(gamepad2.leftTriggerWasPressed()){
            switch(transferState){
                case STOPPED:
                    transferState = Intake.IntakeState.REVERSE;
                    break;
                case REVERSE:
                    transferState = Intake.IntakeState.STOPPED;
                    break;
                case FORWARD:
                    transferState = Intake.IntakeState.REVERSE;
                    break;
            }
        }
        transferGroup.setTransferState(transferState);
        transferGroup.setIntakeState(intakeState);

        //blockers

        if(gamepad2.circleWasPressed()){
            switch (blockerPosition){
                case CLOSED:
                    blockerPosition = Blocker.BlockerPosition.OPEN;
                    flowerPos = fUp;
                    break;
                case OPEN:
                    blockerPosition = Blocker.BlockerPosition.CLOSED;
                    flowerPos = fRest;
                    break;
            }
        }

        pollenShooter.setTarget(fullTarget);



        if(gamepad2.squareWasPressed()){
            shooting = !shooting;
            blockerPosition = Blocker.BlockerPosition.CLOSED;
        }
        pollenBlocker.setState(blockerPosition);

        if(shooting){
            rollerSpeed = configRollerSpeed;
            pollenShooter.setSpeed();
        }else{
            rollerSpeed = 0;
            pollenShooter.setSpeed(0.0);
            blockerPosition = Blocker.BlockerPosition.CLOSED;
        }


        if(gamepad1.dpadUpWasPressed()){
            fullTarget += 20;
        }
        if(gamepad1.dpadDownWasPressed()){
            fullTarget -= 20;
        }

        counterRoller.setPower(rollerSpeed);


        telemetry.addLine("\n~~~~~~~ FLYWHEEL ~~~~~~~\n");

        telemetry.addData("Flywheel Target",fullTarget);
        telemetry.addData("Flywheel Current",pollenShooter.getMotorVelocity());
        telemetry.addData("Flywheel Power",pollenShooter.getMotorPower());
        telemetry.addData("Looptime",looptime);

        telemetry.addLine("\n~~~~~~~~ INTAKE ~~~~~~~~\n");
        telemetry.addData("Intake State",transferGroup.getAsIntake().getState());
        telemetry.addData("Transfer State",transferGroup.getAsTransfer().getState());

        telemetry.addLine("\n~~~~~~~ BLOCKERS ~~~~~~~\n");
        telemetry.addData("Pollen State",pollenBlocker.getState());

        telemetry.addLine("\n~~~~~~ DRIVETRAIN ~~~~~~\n");
        telemetry.addData("Finger Drive",finger ? "On" : "Off");

        telemetry.addLine("\n~~~~~~~ VOLTAGE ~~~~~~~\n");
        telemetry.addData("Voltage",sensor.getVoltage());
    }
}

package org.firstinspires.ftc.teamcode.util.test.LM3;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.seattlesolvers.solverslib.geometry.Translation2d;

import org.firstinspires.ftc.teamcode.util.lib.DistanceLUT;
import org.firstinspires.ftc.teamcode.util.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.util.subsystems.children.PollenShooter;

import dev.nextftc.control.feedback.PIDController;

public class velocityCompensation extends OpMode {

    PoseFactory p = PoseFactory.degrees();

    AnalogInput turretLAnalog;

    double ppr = 28;
    double wheelDiameter = 2.835;

    double shooterGearRatio = 3;

    double releaseAngle = 73;



    //for blue
    Pose trackpointClose;
    Pose trackpointFar;

    boolean currentClose = true;

    boolean blue = true;

    Pose currentTrack;

    CRServo turretL,turretR;


    double gearRatio = 1.2455;


    Follower follower;

    public static double kP = 0, kD = 0;



    public double getDegrees() {
        return ( volts/3.3 * 360)/gearRatio - 180;
    }

    double volts;
    Drivetrain dt;

    PollenShooter shooter;


    public static double kPs = 0, kSs = 0, kVs = 0, kDs = 0;

    public void init_loop(){


        if(gamepad1.aWasPressed()){
            blue = !blue;
        }

        telemetry.addLine("Press Gamepad 1 A/Cross to toggle alliances\n");

        telemetry.addData("Current Alliance", blue ? "Blue" : "Far");

        if(blue){
            p = PoseFactory.degrees();
        }else{
            p = PoseFactory.degrees().mirrorY(70.75).mirrorX(70.75);
        }

        trackpointClose = p.of(85,85,0);
        trackpointFar = p.of(85,55,0);

        Pose start = p.of(81, 132, 270);
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
    }



    @Override
    public void init() {

        dt = new Drivetrain(hardwareMap);
        turretL = hardwareMap.get(CRServo.class,"turretL");
        turretR = hardwareMap.get(CRServo.class,"turretR");

        turretLAnalog = hardwareMap.get(AnalogInput.class,"turretL");

    }

    @Override
    public void loop() {

        volts = turretLAnalog.getVoltage();

        dt.drive(gamepad1);
        PIDController controller = new PIDController(kP,0,kD);

        if(gamepad1.circleWasPressed()){
            currentClose = !currentClose;
        }

        if(blue){
            if(follower.pose().y() >= 70.75){
                currentClose = true;
            }else{
                currentClose = false;
            }
        }else{
            if(follower.pose().y() >= 70.75){
                currentClose = false;
            }else{
                currentClose = true;
            }
        }



        if(currentClose){
            currentTrack = trackpointClose;
        }else{
            currentTrack = trackpointFar;
        }


        Translation2d targetPosition =
                new Translation2d(currentTrack.x() - follower.pose().x(), currentTrack.y() - follower.pose().y());

        double distance = targetPosition.getNorm();
        double idealSpeed = DistanceLUT.get(distance);

        double totalInS = toInchesPerSecond(idealSpeed);

        double cosAngle = Math.cos(Math.toRadians(releaseAngle));
        double horizontalInS = totalInS * cosAngle;

        Translation2d targetVector = targetPosition.div(distance).times(horizontalInS);
        Translation2d velocityVector = new Translation2d(follower.velocity().vx, follower.velocity().vy);
        Translation2d shotVector = targetVector.minus(velocityVector);

        double correctedHorizontalInS = shotVector.getNorm();
        double correctedTotalInS = correctedHorizontalInS / cosAngle;

        int correctedSpeed = (int)toTPS(correctedTotalInS);

        shooter = new PollenShooter(hardwareMap,kPs,kDs,kSs,kVs,correctedSpeed);

        shooter.shooterLoop();

        double setpoint = Math.atan2(shotVector.getY(), shotVector.getX());

        if(setpoint > 180){
            setpoint = 180;
        }else if(setpoint < -180){
            setpoint = -180;
        }


        shooter.setSpeed();


        double error = setpoint - getDegrees();
        double power = controller.calculate(error);


        turretL.setPower(power);
        turretR.setPower(power);



        telemetry.addData("x", follower.pose().x());
        telemetry.addData("y", follower.pose().y());
        follower.update();

    }


    public double toInchesPerSecond(double tpsVelocity){
        return (tpsVelocity/ppr) * shooterGearRatio * (Math.PI * wheelDiameter);
    }

    public double toTPS(double inSVelocity){
        return (inSVelocity/(Math.PI * wheelDiameter)) * ppr * shooterGearRatio;
    }
}

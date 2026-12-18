package org.firstinspires.ftc.teamcode.util.test.LM2;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.util.pedro.Constants;

import dev.nextftc.control.feedback.PIDController;

public class TurretTracking extends OpMode {


    PoseFactory p = PoseFactory.degrees();


    //for blue
    Pose trackpointClose = p.of(85,85,0);
    Pose trackpointFar = p.of(85,85,0);// TODO tune ts

    boolean currentClose = true;

    Pose currentTrack;


    Follower follower;

    public static double kP = 0, kD = 0;

    public double getDegrees(){
        return 1;
    }



    @Override
    public void init() {
        follower = Constants.create(hardwareMap);

    }

    @Override
    public void loop() {

        PIDController controller = new PIDController(kP,0,kD);

        if(gamepad1.circleWasPressed()){
            currentClose = !currentClose;
        }

        if(currentClose){
            currentTrack = trackpointClose;
        }else{
            currentTrack = trackpointFar;
        }




    }
}

package org.firstinspires.ftc.teamcode.util.test.LM2;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.util.pedro.Constants;

public class TurretTracking extends OpMode {


    PoseFactory p = PoseFactory.degrees();


    //for blue
    Pose trackpointClose = p.of(85,85,0);
    Pose trackpointFar = p.of(85,85,0);


    Follower follower;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);

    }

    @Override
    public void loop() {

    }
}

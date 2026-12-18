//package org.firstinspires.ftc.teamcode.Auton.lm2.apex;
//
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//
//import org.firstinspires.ftc.teamcode.util.apex.Constants;
//
//import apexpathing.followers.P2PFollower;
//import apexpathing.geometry.Pose;
//import apexpathing.util.AngleUnit;
//import apexpathing.util.DistUnit;
//import apexpathing.util.PoseFactory;
//
//public class ThreeTipClose extends OpMode {
//
//    PoseFactory p = new PoseFactory(DistUnit.IN, AngleUnit.DEG);
//
//    Pose[] poses = {
//            p.of(-60,10,0), //start pose / shootClosePose
//            p.of(-57,62,180), // driveToGarden
//            p.of(-64,64,180), // forwardToGarden or intake garden balls
//            p.of(23,47,0), // gardenToFar, intermediate step to get to far shooting place
//            p.of(56,10,180),// shootFar
//            p.of(52,23,0), //flowerAlignFar align to far flower
//            p.of(60,23,0), //forwardFlower to intake
//            p.of(52,23,180), // backUpFlower in order to retract the flower intake
//            p.of(56,10,180), // back to shoot close
//            p.of(59,51,90), // get balls from alliance, make it so that it checks how many balls or waits
//            p.of(59,45,90),//back up a lil
//            p.of(-29,54,0), // farToClose, intermediate step to get to close shooting place
//            p.of(-60,10,0),
//            p.of(-24,54,90), //flowerCloseAlign
//            p.of(-24,61,90), //intake flower
//            p.of(-24,54,90),
//            p.of(-60,10,0) // shoot third tip
//    };
//
//
//
//    int iterator = 0;
//
//    P2PFollower follower;
//    @Override
//    public void init() {
//        follower = (P2PFollower) new Constants().build(hardwareMap,poses[0]);
//
//
//
//    }
//
//    @Override
//    public void loop() {
//        follower.update();
//        if (iterator < poses.length - 1) {
//            if (!follower.isBusy()) {
//                iterator++;
//                follower.setPose(poses[iterator]);
//            }
//        } else {
//            follower.stop();
//            telemetry.addLine("Auto Complete!");
//        }
//    }
//
//
//}

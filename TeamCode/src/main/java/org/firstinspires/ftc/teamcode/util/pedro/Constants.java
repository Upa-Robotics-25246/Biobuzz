package org.firstinspires.ftc.teamcode.util.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {


        return new Follower(
                new PinpointLocalizer(h,localizerConfig),
                new Mecanum(h,drivetrainConfig),
                new Foresight(foresightConfig)
        );

    }


    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("fr");
        c.backLeftName.set("bl");
        c.backRightName.set("br");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(1.3516011576014242);
        c.yPodOffset.set(-5.588402335099348);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });


    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.29881357387639607);
                Controller secondaryTranslationalForward = Controller.proportional(0.11040363110158272);
                Controller primaryTranslationalLateral = Controller.proportional(0.3543133998320534);
                Controller secondaryTranslationalLateral = Controller.proportional(0.1309093338095361);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013671344261238892));
                c.brake.set(Controller.proportionalFeedforward(0.011620642622053057));

                c.headingFeedback.set(Controller.proportional(4.771634443766286));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05335128639175513, 0.0057333226689356065));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08817310232993095, 0.046273369526401466));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0016026358370886977, 0.0020989877211954238));

                c.maxAchievableForwardVelocity.set(74.0744335804246);
                c.maxAchievableStrafeVelocity.set(58.801500119166896);
                c.naturalForwardDeceleration.set(43.81800174771847);
                c.naturalStrafeDeceleration.set(71.48680675453897);
            }
    );


}
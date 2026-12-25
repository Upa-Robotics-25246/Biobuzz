package org.firstinspires.ftc.teamcode.util.test.LM3;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class turretMountingAlign extends OpMode {


    Servo turretL,turretR;


    @Override
    public void init() {
        turretL =  hardwareMap.get(Servo.class,"turretL");
        turretR =  hardwareMap.get(Servo.class,"turretR");
    }

    @Override
    public void loop() {
        //180 degrees is like 2.055v

        double pos = 2.055/3.3;

        turretL.setPosition(pos);
        turretR.setPosition(pos);

    }
}

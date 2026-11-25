package org.firstinspires.ftc.teamcode.util.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerIntake {
    private Servo left,right;

    //              ~0.93             0.05
    private double leftUp = 0.93, rightUp = 0.05;

    //              ~0.43           ~0.55
    private double leftDown = 0.43,rightDown = 0.55;


    public enum FlowerIntakeState{
        UP,
        DOWN
    }

    private FlowerIntakeState state = FlowerIntakeState.UP;
    public FlowerIntake(HardwareMap hardwareMap){
        left = hardwareMap.get(Servo.class,"flowerL");
        right = hardwareMap.get(Servo.class,"flowerR");
    }



    public void setPosition(){
        switch(state){
            case UP:
                setLeft(leftUp);
                setRight(rightUp);
                break;
            case DOWN:
                setLeft(leftDown);
                setRight(rightDown);
                break;
        }
    }

    public void setLeft(double pos){
        left.setPosition(pos);
    }
    public void setRight(double pos){
        left.setPosition(pos);
    }

    public void setState(FlowerIntakeState state){
        this.state = state;
        setPosition();
    }

    public FlowerIntakeState getState(){
        return state;
    }
    public double getLeftPos(){
        return left.getPosition();
    }
    public double getRightPos(){
        return right.getPosition();
    }

    public Servo getLeft(){
        return left;
    }

    public Servo getRight(){
        return right;
    }
}

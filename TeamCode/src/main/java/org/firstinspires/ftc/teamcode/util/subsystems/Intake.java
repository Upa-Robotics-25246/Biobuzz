package org.firstinspires.ftc.teamcode.util.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    public enum IntakeState{
        REVERSE,
        STOPPED,
        FORWARD
    }

    private double testedSpeed = 1; // TODO change after testing

    private DcMotorEx intake;

    private IntakeState state = IntakeState.STOPPED;
    public Intake(HardwareMap hardwareMap){
        intake = hardwareMap.get(DcMotorEx.class,"intake");
        setIntakePower();
    }
    public Intake(HardwareMap hardwareMap,String extendName){
        intake = hardwareMap.get(DcMotorEx.class,extendName);
        setIntakePower();
    }

    public void setReversed(boolean reversed){
        intake.setDirection(reversed ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
    }

    public void setTestedSpeed(double speed){
        this.testedSpeed = speed;
    }

    public void setIntakePower(double speed){
        intake.setPower(speed);
    }
    private void setIntakePower(){
        switch(state){
            case REVERSE:
                setIntakePower(-testedSpeed);
                break;
            case STOPPED:
                setIntakePower(0);
                break;
            case FORWARD:
                setIntakePower(testedSpeed);
                break;
        }
    }

    public void setState(IntakeState state){
        this.state = state;
        setIntakePower();
    }

    public boolean isMoving(){
        return state != IntakeState.STOPPED;
    }

    public double getPosition(){
        return intake.getCurrentPosition();
    }

    public double getVelocity(){
        return intake.getVelocity();
    }
    public IntakeState getState(){
        return state;
    }

    public DcMotorEx getIntake(){
        return intake;
    }
}

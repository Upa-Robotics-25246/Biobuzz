package org.firstinspires.ftc.teamcode.util.subsystems.children;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.util.subsystems.Intake;

public class TransferGroup {

    Transfer transfer;
    Intake intake;

    public TransferGroup(HardwareMap hardwareMap){
        transfer = new Transfer(hardwareMap);
        transfer.setReversed(true);
        intake = new Intake(hardwareMap);
        intake.setReversed(true);
        intake.setTestedSpeed(1);
    }

    public void setCumulativeState(Intake.IntakeState state){
        transfer.setState(state);
        intake.setState(state);
    }

    public void setTransferState(Intake.IntakeState state){
        transfer.setState(state);
    }

    public void setIntakeState(Intake.IntakeState state){
        intake.setState(state);
    }

    public DcMotorEx getIntake(){
        return intake.getIntake();
    }

    public Intake getAsIntake(){
        return intake;
    }
    public DcMotorEx getTransfer(){
        return transfer.getIntake();
    }

    public Transfer getAsTransfer(){
        return transfer;
    }

}

package org.firstinspires.ftc.teamcode.util.test;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

// hi
@TeleOp()
public class BoringFlywheel extends OpMode {
    DcMotor boring;
    DcMotor boreding;
    DcMotor boreing;
    DcMotor boarding;
    CRServo one;
    CRServo two;
    CRServo three;
    CRServo four;
int mode= 0;
//these are for changing the motors
int EVILmode = 0;

            // these are configuratorieror
             double configurationOne = 0;
            double confgurationTwo = 0;
           double configurationThree = 0;
          double configurationFour = 0;
         double configurationFeyeve = 0;
        double configurationSicks = 0;
       double configurationSven = 0;
      double configurationAite = 0;
       double cOnfigurationOne = 0;
      double cOnfgurationTwo = 0;
     double cOnfigurationThree = 0;
    double cOnfigurationFour = 0;
   double cOnfigurationFeyeve = 0;
  double cOnfigurationSicks = 0;
 double cOnfigurationSven = 0;
double cOnfigurationAite = 0;
boolean annoyingPopups;
int configurerNumberer;
    @Override
    public void init() {
        // nothing interesting here
                   boring = hardwareMap.get(DcMotor.class, "down_right_drive");
                  boring.setDirection(DcMotor.Direction.FORWARD);
                 boreding = hardwareMap.get(DcMotor.class, "up_right_drive");
                boreding.setDirection(DcMotor.Direction.FORWARD);
               boreing = hardwareMap.get(DcMotor.class, "boreading");
              boreding.setDirection(DcMotor.Direction.FORWARD);
             boarding = hardwareMap.get(DcMotor.class, "elevator");
            boarding.setDirection(DcMotor.Direction.FORWARD);
           boring.setPower(0);
            one = hardwareMap.get(CRServo.class, "one");
             one.setPower(0);
              two = hardwareMap.get(CRServo.class, "two");
               two.setPower(0);
                three = hardwareMap.get(CRServo.class, "red");
                 three.setPower(0);
                  four = hardwareMap.get(CRServo.class, "blue");
                   four.setPower(0);
    }

    public void loop() {
        //specific motor/object 4 telemetry
        String modename = null;
        // general object four telemetry
        String modeName = null;
        String config = null;
        if (configurerNumberer == 0) {
            config = "Config 1";
        } if (configurerNumberer ==1) {
            config = "Config 2";
        }



        if (gamepad1.right_trigger_pressed) configurerNumberer = configurerNumberer +1;
        if (configurerNumberer ==2) configurerNumberer = 0;
        if (gamepad1.aWasPressed()) mode = mode + 1;
        if (gamepad1.bWasPressed()) {
            EVILmode = EVILmode + 1;
            mode = 0;
        }
        if (EVILmode == 2) EVILmode = 0;
        if (mode == 4) mode = 0;
        if (EVILmode ==0) {
            modeName = "Motor";
            if (mode == 0) {
                if (gamepad1.dpadUpWasPressed()) {
                    boring.setPower(boring.getPower() + 0.1);
                } else if (gamepad1.dpadDownWasPressed()) {
                    boring.setPower(boring.getPower() - 0.1);
                } else if (gamepad1.dpadLeftWasPressed()) {
                    boring.setPower(0.5);
                } else if (gamepad1.dpadRightWasPressed()) {
                    boring.setPower(0);
                }
                if (boring.getPower() > 1) {
                    boreing.setPower(1);
                }
                if (boring.getPower() < -1) {
                    boring.setPower(-1);
                }
                modename = "Motor 1";
            }
            if (mode == 1) {
                if (gamepad1.dpadUpWasPressed()) {
                    boreing.setPower(boreing.getPower() + 0.1);
                } else if (gamepad1.dpadDownWasPressed()) {
                    boreing.setPower(boreing.getPower() - 0.1);
                } else if (gamepad1.dpadLeftWasPressed()) {
                    boreing.setPower(0.5);
                } else if (gamepad1.dpadRightWasPressed()) {
                    boreing.setPower(0);
                }
                if (boreing.getPower() > 1) {
                    boreing.setPower(1);
                }
                if (boreing.getPower() < -1) {
                    boreing.setPower(-1);
                }
                modename = "Motor 2";
            }
            if (mode == 2) {
                if (gamepad1.dpadUpWasPressed()) {
                    boreding.setPower(boreding.getPower() + 0.1);
                } else if (gamepad1.dpadDownWasPressed()) {
                    boreding.setPower(boreding.getPower() - 0.1);
                } else if (gamepad1.dpadLeftWasPressed()) {
                    boreding.setPower(0.5);
                } else if (gamepad1.dpadRightWasPressed()) {
                    boreding.setPower(0);
                }
                if (boreding.getPower() > 1) {
                    boreding.setPower(1);
                }
                if (boreding.getPower() < -1) {
                    boreding.setPower(-1);
                }
                modename = "Motor 3";
            }
            if (mode == 3) {
                if (gamepad1.dpadUpWasPressed()) {
                    boarding.setPower(boarding.getPower() + 0.1);
                } else if (gamepad1.dpadDownWasPressed()) {
                    boarding.setPower(boarding.getPower() - 0.1);
                } else if (gamepad1.dpadLeftWasPressed()) {
                    boarding.setPower(0.5);
                } else if (gamepad1.dpadRightWasPressed()) {
                    boarding.setPower(0);
                }
                if (boarding.getPower() > 1) {
                    boarding.setPower(1);
                }
                if (boarding.getPower() < -1) {
                    boarding.setPower(-1);
                }
                modename = "Motor 4";
            }
            if(gamepad1.xWasPressed()) {
                if (configurerNumberer ==0) {
                    configurationOne = boring.getPower();
                    confgurationTwo = boreing.getPower();
                    configurationThree = boreding.getPower();
                    configurationFour = boarding.getPower();
                } else {
                    cOnfigurationOne = boring.getPower();
                    cOnfgurationTwo = boreing.getPower();
                    cOnfigurationThree = boreding.getPower();
                    cOnfigurationFour = boarding.getPower();
                }
            }
            if (gamepad1.yWasPressed()) {
                if (gamepad1.left_trigger_pressed ) {
                    boring.setPower(0);
                    boreing.setPower(0);
                    boreding.setPower(0);
                    boarding.setPower(0);
                }
                if ( configurerNumberer == 0) {
                boring.setPower(configurationOne);
                boreing.setPower(confgurationTwo);
                boreding.setPower(configurationThree);
                boarding.setPower(configurationFour);
            } else {
                    boring.setPower(cOnfigurationOne);
                    boreing.setPower(cOnfgurationTwo);
                    boreding.setPower(cOnfigurationThree);
                    boarding.setPower(cOnfigurationFour);
            }
        } if (EVILmode == 1) {
                modeName = "Servo";
                if (mode == 0) {
                    if (gamepad1.dpadUpWasPressed()) {
                        one.setPower(one.getPower() + 0.1);
                    } else if (gamepad1.dpadDownWasPressed()) {
                        one.setPower(one.getPower() - 0.1);
                    } else if (gamepad1.dpadLeftWasPressed()) {
                        one.setPower(0.5);
                    } else if (gamepad1.dpadRightWasPressed()) {
                        one.setPower(0);
                    }
                    if (one.getPower() > 1) {
                        one.setPower(1);
                    }
                    if (one.getPower() < -1) {
                        one.setPower(-1);
                    }
                    modename = "Servo 1";
                }
                if (mode == 1) {
                    if (gamepad1.dpadUpWasPressed()) {
                        two.setPower(two.getPower() + 0.1);
                    } else if (gamepad1.dpadDownWasPressed()) {
                        two.setPower(two.getPower() - 0.1);
                    } else if (gamepad1.dpadLeftWasPressed()) {
                        two.setPower(0.5);
                    } else if (gamepad1.dpadRightWasPressed()) {
                        two.setPower(0);
                    }
                    if (two.getPower() > 1) {
                        two.setPower(1);
                    }
                    if (two.getPower() < -1) {
                        two.setPower(-1);
                    }
                    modename = "Servo 2";
                }
                if (mode == 2) {
                    if (gamepad1.dpadUpWasPressed()) {
                        three.setPower(three.getPower() + 0.1);
                    } else if (gamepad1.dpadDownWasPressed()) {
                        three.setPower(three.getPower() - 0.1);
                    } else if (gamepad1.dpadLeftWasPressed()) {
                        three.setPower(0.5);
                    } else if (gamepad1.dpadRightWasPressed()) {
                        three.setPower(0);
                    }
                    if (three.getPower() > 1) {
                        three.setPower(1);
                    }
                    if (three.getPower() < -1) {
                        three.setPower(-1);
                    }
                    modename = "Servo 3";
                }
                if (mode == 3) {
                    if (gamepad1.dpadUpWasPressed()) {
                        four.setPower(four.getPower() + 0.1);
                    } else if (gamepad1.dpadDownWasPressed()) {
                        four.setPower(four.getPower() - 0.1);
                    } else if (gamepad1.dpadLeftWasPressed()) {
                        four.setPower(0.5);
                    } else if (gamepad1.dpadRightWasPressed()) {
                        four.setPower(0);
                    }
                    if (four.getPower() > 1) {
                        four.setPower(1);
                    }
                    if (four.getPower() < -1) {
                        four.setPower(-1);
                    }
                    modename = "Servo 4";
                }

                if (gamepad1.xWasPressed()) {
                    if (configurerNumberer == 0) {
                        configurationFeyeve = one.getPower();
                        configurationSicks = two.getPower();
                        configurationSven = three.getPower();
                        configurationAite = four.getPower();
                    } else {
                        cOnfigurationFeyeve = one.getPower();
                        cOnfigurationSicks = two.getPower();
                        cOnfigurationSven = three.getPower();
                        cOnfigurationAite = four.getPower();
                    }
                }
                if (gamepad1.yWasPressed()) {
                    if (gamepad1.left_trigger_pressed) {
                        one.setPower(0);
                        two.setPower(0);
                        three.setPower(0);
                        four.setPower(0);
                    } else if (configurerNumberer == 0) {
                        one.setPower(configurationOne);
                        two.setPower(confgurationTwo);
                        three.setPower(configurationThree);
                        four.setPower(configurationFour);
                    } else {
                        one.setPower(cOnfigurationOne);
                        two.setPower(cOnfgurationTwo);
                        three.setPower(cOnfigurationThree);
                        four.setPower(cOnfigurationFour);
                    }
                }
            }

            if (gamepad1.startWasPressed()) {
                annoyingPopups = !annoyingPopups;
            }
            if(!annoyingPopups) {
                //these take up SO MUCH SPACE oh my god
                telemetry.addLine(" Press the START button to toggle the button guide.");
                telemetry.addLine("Use DPad up/down to change object speed!");
                telemetry.addLine("DPad right sets the power to 0.5, while DPad left sets the power to 0.");
                telemetry.addLine("Press X to save your current motor/servo configuration, and press Y to load it.");
                telemetry.addLine("If you hold the left trigger, Y resets all objects in the current mode.");
                telemetry.addLine("Pressing the right trigger changes the configuration slot.");
                telemetry.addLine("Use the LeftBumper to check the motor configuration, and RightBumper to check the servo configuration.");
                telemetry.addLine("Press A to change the object number, and B to change the object type!");
            }
                    telemetry.addData("Mode", modeName);
                    telemetry.addData("Object Being Changed", modename);
                    if(!gamepad1.left_bumper) {
                        if (gamepad1.right_bumper) {
                            telemetry.addData("Current Servo Config", config);
                            if (configurerNumberer == 0) {
                                telemetry.addData("Servo 1", configurationFeyeve);
                                telemetry.addData("Servo 2", configurationSicks);
                                telemetry.addData("Servo 3", configurationSven);
                                telemetry.addData("Servo 4", configurationAite);
                            } else if(configurerNumberer == 1){
                                telemetry.addData("Servo 1", cOnfigurationFeyeve);
                                telemetry.addData("Servo 2", cOnfigurationSicks);
                                telemetry.addData("Servo 3", cOnfigurationSven);
                                telemetry.addData("Servo 4", cOnfigurationAite);
                            }
                        } } else if(!gamepad1.right_bumper) {
                        if (gamepad1.left_bumper) {
                            telemetry.addData("Current Motor Config", config);
                            if (configurerNumberer == 0) {
                                telemetry.addData("Motor 1", configurationOne);
                                telemetry.addData("Motor 2", confgurationTwo);
                                telemetry.addData("Motor 3", configurationThree);
                                telemetry.addData("Motor 4", configurationFour);
                            } else if (configurerNumberer == 1) {
                                telemetry.addData("Motor 1", cOnfigurationOne);
                                telemetry.addData("Motor 2", cOnfgurationTwo);
                                telemetry.addData("Motor 3", cOnfigurationThree);
                                telemetry.addData("Motor 4", cOnfigurationFour);
                            }
                        }
                    }

                        }
                        if (EVILmode == 0) {
                            telemetry.addData("Motor 1 Speed", boring.getPower());
                            telemetry.addData("Motor 2 Speed", boreing.getPower());
                            telemetry.addData("Motor 3 Speed", boreding.getPower());
                            telemetry.addData("Motor 4 Speed", boarding.getPower());
                        }
                        if (EVILmode == 1) {
                            telemetry.addData("Servo 1 Speed", one.getPower());
                            telemetry.addData("Servo 2 Speed", two.getPower());
                            telemetry.addData("Servo 3 Speed", three.getPower());
                            telemetry.addData("Servo 4 Speed", four.getPower());

                        } }

                    }



// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import org.wpilib.command2.*;
import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class TestSubsystem extends SubsystemBase {

    // setup a motor
    private final TalonFX motor = new TalonFX(1, new CANBus(CANPort.CAN_S0));

    // This is the request we will use.
    // We will first use PositionVoltage, which you request position and the motor
    // adjusts the voltage accordingly using PID.
    private PositionVoltage request = new PositionVoltage(0.0);

    // Task 2: try explaining why this variable is declared here. Comment it on the right.
    // In java its standard to declare variables before functions in a class, and because it starts at a constant integer it can js be set here instead of needing to be init'd in the constructor
    private double setpointPosition = 0.0;

    public TestSubsystem() {
        configureMotors();
    }

    private void configureMotors() {
        // Let's not touch here for safety. The motor is intentionally slow.
        var configuration = new TalonFXConfiguration();
        configuration.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        configuration.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
        configuration.CurrentLimits.StatorCurrentLimit = 20;
        configuration.CurrentLimits.StatorCurrentLimitEnable = true;
        configuration.CurrentLimits.SupplyCurrentLimit = 20;
        configuration.CurrentLimits.SupplyCurrentLimitEnable = true;
        configuration.Voltage.PeakForwardVoltage = 4.0;
        configuration.Voltage.PeakReverseVoltage = -4.0;

        // Use PID here!
        configuration.Feedback.SensorToMechanismRatio = 1.0; // Use 1.0 because this the motor doesn't have a gearbox
        configuration.ClosedLoopGeneral.ContinuousWrap = false; // It's more fun to see the rotor spinning more than 360.


        // Task 1: try uncommenting below to see actually set the PIDs.

        configuration.Slot0.kP = 3.0;
        configuration.Slot0.kI = 0.0;
        configuration.Slot0.kD = 0.05;

        // They are all set to something for now, and play around with it until you are satisfied with the response!
        // You can probably also use these numbers without tuning, however it will be janky.
        // Maybe tune these for Task 8, optional.
        // Refer to https://v6.docs.ctr-electronics.com/en/stable/docs/api-reference/device-specific/talonfx/basic-pid-control.html for more detail

        motor.getConfigurator().apply(configuration);
    }

    // Task 3: try explaining what this is doing, and comment it on the right.
    // This is a setter which lets the caller change the setpoint
    public void setPosition(double setpoint) {
        setpointPosition = setpoint;
    }

    // Task 4: What does this do? (Why private? answer this if you have time) Comment on right.
    // private because we dont want the owner to update motor directly (its js not how OOP works, motor is a child of the testsubsystem, but if this was a public function we would have the owner of test subsystem taking ownership of a child class, it would js be a mess)
    // this tells the rotary encoder to move to a specific position
    private void updateMotor() {
        motor.setControl(request.withPosition(setpointPosition));
    }


    // This periodic method is called every loop. Similar to void loop() in arduinos.
    // Task 5: Again, explain why it calls updateMotor. Why only this method? comment on right.
    // bc we are using OOP, the motor is a child of the testsubsystem, so the testsubsystem must take ownership of it internally, thus the owner of testsubsystem calls setters to control the setpoint, and the periodidc makes sure that setpoint is passed on to the motor
    // why only this method is cuz there is only one child which has to be updated (the motor) 
    @Override
    public void periodic() {
        updateMotor();
    }

    public Command goToZero() {
        // Can you also explain this? This seems fairly self explanatory.
        // this is a wrapper for the setposition func
        return this.runOnce(() -> { this.setPosition(0.0); });
    }

    // Should rotate once....?????? hopefully.
    public Command goToOne() {
        return this.runOnce(() -> { this.setPosition(1.0); });
    }

    public Command goToTwo() {
        return this.runOnce(() -> { this.setPosition(2.0); });
    }

    // Task 6: Notice how this is super redundant and stupid? try generalizing it!

    // Hint: maybe start with this line below.
    // public Command goToPoint (double setpoint) {
    // trick question, u already have public void setPosition(double setpoint) {
    //     setpointPosition = setpoint;
    // }, so all the wrappers aren't needed at all. if u rly wanted to wrap setposition in the WPI scheduler and are absolutely opposed to baking the wrapper into setposition, however you could write
    public Command goTo(double setpoint) {
        return this.runOnce(() -> { this.setPosition(setpoint); });
    }




    // Task 7: Bind any button of your choice that makes the motor go to three!
    // The if you first press the button to go to 0.0, then you press the new button, the rotor should rotate 3 times... I think....
    // go to first.robot.RobotContainer and refer to method configureBindings.
    // you can jump by CMD + clicking to the comment above.
    // you will be able to see other button bindings, and follow how they configure bindings.
    
}

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.button.CommandGamepad;
import first.robot.Constants.OperatorConstants;
import first.robot.subsystems.TestSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final TestSubsystem testSubsystem = new TestSubsystem();

  private final CommandGamepad driverController =
      new CommandGamepad(OperatorConstants.DRIVER_CONTROLLER_PORT);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }


  // Touch here and only here! Touching other lines could potentially ruin the code.
  private void configureBindings() {

    driverController.dpadUp().onTrue(testSubsystem.goToZero());
    driverController.dpadLeft().onTrue(testSubsystem.goToOne());
    driverController.dpadRight().onTrue(testSubsystem.goTo(3));
    driverController.dpadDown().onTrue(testSubsystem.goToTwo());

    // write code that goes to three. Maybe swap the other three to the generalized method if you can.
  
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return Commands.none();
  }
}

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.fasterxml.jackson.databind.ext.SqlBlobSerializer;
import com.pathplanner.lib.path.IdealStartingState;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.flywheel;

public class superstructure extends SubsystemBase {
  /** Creates a new superstructure. */

  Indexer indexer = new Indexer();
  wheels wheels = new wheels();
  wrist wrist = new wrist();
  flywheel flywheel = new flywheel();
  DriveTrain DriveTrain = new DriveTrain();

  public enum states {
    SHOOT,
    FEED,
    INATKE,
    FEEDING,
    IDLE,
    REV_SCORE,
    REV_FEED,
    PATH_FOLLOW
  }

  private states currentRobotState = states.IDLE;
  public states requestedRobotState = states.IDLE;

  public superstructure() {
  }

  public void inistate() {
    switch (currentRobotState) {
      case INATKE:
        wrist.setSetpoint(0);
        wheels.spin(1);
        break;
      case REV_SCORE:
      case REV_FEED:
        flywheel.setTargetRPM(3600);
        break;
      case IDLE:
        flywheel.setTargetRPM(0);
        wheels.spin(0);
        break;
      case FEED:
      case SHOOT:
        flywheel.setTargetRPM(3600);
        break;
      case PATH_FOLLOW:
        wrist.setSetpoint(90);
        break;
    }

  }

  public void runState() {
    switch (currentRobotState) {
      case IDLE:
        break;
      case REV_FEED:
      case REV_SCORE:
        flywheel.setTargetRPM(3600);
        break;
      case INATKE:
        wheels.spin(1);
        break;
      case SHOOT:
      case FEED:
        flywheel.setTargetRPM(3600);
        indexer.spin(1);
        break;

      case PATH_FOLLOW:
        break;

    }
  }

  public void endstate() {
    switch (currentRobotState) {
      case IDLE:
        break;
      case REV_FEED:
      case REV_SCORE:
        flywheel.spin(0);
        indexer.spin(0);
        break;
      case INATKE:
        wheels.spin(0);
        break;

      case PATH_FOLLOW:
        break;
    }
  }

  @Override
  public void periodic() {
    if (requestedRobotState != currentRobotState) {
      endstate();
      currentRobotState = requestedRobotState;
      inistate();

    }

    // This method will be called once per scheduler run

  }
}

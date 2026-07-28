// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import static edu.wpi.first.units.Units.RPM;

import com.ctre.phoenix6.controls.TorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class flywheel extends SubsystemBase {
  /** Creates a new flywheel. */

  TalonFX left = new TalonFX(2);
  TalonFX right = new TalonFX(2);
  private double setpoint;

  public flywheel() {
  }

  public void flywheels (double speed){
    left.set(speed);
    right.set(speed);
  }

  public void setTargetRPM(double RPM) {
    left.setControl(new TorqueCurrentFOC(RPM));
    right.setControl(new TorqueCurrentFOC(RPM));

  }

  public boolean isAtSetpoint() {
    return left.getRotorVelocity().isNear(setpoint, 100);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

public void spin(int i) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'spin'");
}
}

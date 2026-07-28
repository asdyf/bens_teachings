// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class wheels extends SubsystemBase {
  /** Creates a new wheels. */
  
  TalonFX left = new TalonFX(3);
  TalonFX right = new TalonFX(2);
  
  public wheels() {}


  /**
   * 
   * @param speed
   */

 public void spin(double speed){
  left.set (speed);
  right.set (speed);


  }





}

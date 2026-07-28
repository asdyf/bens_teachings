// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import javax.tools.JavaFileManager.Location;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class wrist extends SubsystemBase {
  /** Creates a new wrist. */
  SparkMax left = new SparkMax(4, MotorType.kBrushless);
  SparkMax right = new SparkMax(4, MotorType.kBrushless);
  double setSetpoint;
  
  public wrist() {}

  public void moveWrist(double speed){
    left.set(speed);
    right.set(speed);


  }
  
  
  
  public void setSetpoint(double setSetpoint){
    left.getClosedLoopController().setSetpoint(setSetpoint, ControlType.kPosition);
    right.getClosedLoopController().setSetpoint(setSetpoint, ControlType.kPosition);
  }
  



}
 
 
 
 
  
  


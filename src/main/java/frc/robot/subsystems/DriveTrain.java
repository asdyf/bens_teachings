// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;


import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

import javax.lang.model.util.ElementScanner14;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.config.RobotConfig;
import com.pathplanner.lib.controllers.PPHolonomicDriveController;
import com.pathplanner.lib.path.PathConstraints;
import com.pathplanner.lib.path.PathPlannerPath;
import com.studica.frc.AHRS;
import com.studica.frc.AHRS.NavXComType;


import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveDriveOdometry;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.SPI;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.PrintCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command.InterruptionBehavior;
import frc.robot.Constants.CANIDConstants;
import frc.robot.Constants.SwerveConstants;

public class Drivetrain extends SubsystemBase {
  /** Creates a new Drivetrain. */
  public SwerveDriveOdometry swerveOdometry;
  public SwerveModule[] swerveMods;
  public AHRS gyro;
  public SwerveDrivePoseEstimator poseEstimate = new SwerveDrivePoseEstimator(SwerveConstants.swerveKinematics, getGyroYaw(), getModulePositions(), getPose());
  

  public Drivetrain() {

    gyro = new AHRS(NavXComType.kMXP_SPI);
    gyro.reset();
   

   

    swerveMods = new SwerveModule[]{
      new SwerveModule(CANIDConstants.frontLeftDrive, CANIDConstants.frontLeftTurn, CANIDConstants.frontLeftCanCoder, Rotation2d.fromDegrees(191.95308)),
      new SwerveModule(CANIDConstants.backLeftDrive, CANIDConstants.backLeftTurn, CANIDConstants.backLeftCanCoder, Rotation2d.fromDegrees(131.83596)),
      new SwerveModule(CANIDConstants.frontRightDrive, CANIDConstants.frontRightTurn, CANIDConstants.frontRightCanCoder, Rotation2d.fromDegrees(97.82244)),
      new SwerveModule(CANIDConstants.backRightDrive, CANIDConstants.backRightTurn, CANIDConstants.backRightCancoder, Rotation2d.fromDegrees(23.46696))
    };

    swerveOdometry = new SwerveDriveOdometry(SwerveConstants.swerveKinematics, getGyroYaw(), getModulePositions());
  }

  
  public void drive(Translation2d translation, double rotation, boolean fieldRelative, boolean isOpenLoop){
    SwerveModuleState[] swerveModuleStates = 
      SwerveConstants.swerveKinematics.toSwerveModuleStates(
        fieldRelative ? ChassisSpeeds.fromFieldRelativeSpeeds(
          translation.getX(), 
          translation.getY(),
          rotation,
          getHeading()
          ) 
          : new ChassisSpeeds(
            translation.getX(),
            translation.getY(),
            rotation)
          );
    SwerveDriveKinematics.desaturateWheelSpeeds(swerveModuleStates, 4.5);

      
      setModuleStates(swerveModuleStates);
      
  }


  public void drive(double xSpeed, double ySpeed, double rot, boolean fieldRelative, boolean isOpenLoop){
    SwerveModuleState[] swerveModuleStates = 
      SwerveConstants.swerveKinematics.toSwerveModuleStates(
        new ChassisSpeeds(
          ySpeed,
          xSpeed,
          rot
        )
      );

      SwerveDriveKinematics.desaturateWheelSpeeds(swerveModuleStates, 4.5);

      
      setModuleStates(swerveModuleStates);
      }

  

  public void drive(ChassisSpeeds speeds){
    SwerveModuleState[] states = 
      SwerveConstants.swerveKinematics.toSwerveModuleStates(speeds);
    SwerveDriveKinematics.desaturateWheelSpeeds(states, 4.5);
    setModuleStates(states);
  }

  public void setModuleStates(SwerveModuleState[] desiredStates){
    SwerveDriveKinematics.desaturateWheelSpeeds(desiredStates, 4.5);
    int i = 0;
    for(SwerveModule mod : swerveMods){
     
      mod.setDesiredState(desiredStates[i], false);
       i++;
    }
  }


  public SwerveModuleState[] getModuleStates(){
    SwerveModuleState[] states = new SwerveModuleState[4];

    
    int i = 0;
    for(SwerveModule mod : swerveMods){
    
      states[i] = mod.getState();
        i++;
    }
    
    return states;
  }


  public SwerveModulePosition[] getModulePositions(){
    SwerveModulePosition[] positions = new SwerveModulePosition[4];

    
    int i = 0;
    for(SwerveModule mod : swerveMods){
      
      positions[i] = mod.getPosition();
      i++;
    }
    

    return positions;
  }


  public Pose2d getPose(){
    return poseEstimate.getEstimatedPosition();
  }


  public void setPose(Pose2d pose){
    swerveOdometry.resetPosition(getGyroYaw(), getModulePositions(), pose);
  }


  public Rotation2d getHeading(){
    return getPose().getRotation();
  }


  public void setHeading(Rotation2d heading){
    swerveOdometry.resetPosition(getGyroYaw(), getModulePositions(), new Pose2d(getPose().getTranslation(), heading));
  }


  public void zeroHeading(){
    swerveOdometry.resetPosition(getGyroYaw(), getModulePositions(), new Pose2d(getPose().getTranslation(), new Rotation2d()));
  }


  public Rotation2d getGyroYaw(){
    return Rotation2d.fromDegrees(gyro.getAngle());
  }

  public ChassisSpeeds getRobotRelativeSpeeds(){
    return SwerveConstants.swerveKinematics.toChassisSpeeds(getModuleStates());
  }


  public void resetModulesToAbsolute(){
    for(SwerveModule mod :swerveMods){ 
      mod.resetToAbsolute();
    }  
  }

  @Override
  public void periodic() {
    poseEstimate.update(getGyroYaw(), getModulePositions());
  }


  @Override
  public void initSendable(SendableBuilder builder) {
    builder.setSmartDashboardType("SwerveDrive");

    builder.addDoubleProperty("Front Left Angle", () -> swerveMods[0].getCANcoder().getRadians(), null);
    builder.addDoubleProperty("Front Left Velocity", () -> swerveMods[0].getState().speedMetersPerSecond, null);

    builder.addDoubleProperty("Back Left Angle", () -> swerveMods[1].getCANcoder().getRadians(), null);
    builder.addDoubleProperty("Back Left Velocity", () -> swerveMods[1].getState().speedMetersPerSecond, null);

    builder.addDoubleProperty("Front Right Angle", () -> swerveMods[2].getCANcoder().getRadians(), null);
    builder.addDoubleProperty("Front Right Velocity", () -> swerveMods[2].getState().speedMetersPerSecond, null);

    builder.addDoubleProperty("Back Right Angle", () -> swerveMods[3].getCANcoder().getRadians(), null);
    builder.addDoubleProperty("Back Right Velocity", () -> swerveMods[3].getState().speedMetersPerSecond, null);

    builder.addDoubleProperty("Robot Angle", () -> swerveOdometry.getPoseMeters().getRotation().getRadians(), null);
  }
}
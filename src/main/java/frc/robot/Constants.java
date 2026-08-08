// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean
 * constants. This class should not be used for any other purpose. All constants
 * should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class SwerveConstants {

    public static final double driveKS = 0.32;
    public static final double driveKV = 1.51;
    public static final double driveKA = 0.27;

    public static final double driveKP = 0.12;
    public static final double driveKI = 0.0;
    public static final double driveKD = 0.0;
    public static final double driveKFF = 0.0;

    public static final double turnKP = 0.3;
    public static final double turnKI = 0.0;
    public static final double turnKD = 0.0;

    public static double driveGearRatio = 6.03;
    public static double turnGearRatio = 26.09;
    public static double wheelDiameter = 4.0;
    public static double wheelCircumference = 2 * Math.PI * (wheelDiameter / 2);

    public static final double LRWheelBase = 24.75;
    public static final double FBWheelBase = 19.75;
    public static final SwerveDriveKinematics swerveKinematics = new SwerveDriveKinematics(
        new Translation2d(LRWheelBase / 2.0, FBWheelBase / 2.0), // left front
        new Translation2d(LRWheelBase / 2.0, -FBWheelBase / 2.0), // left back
        new Translation2d(-LRWheelBase / 2.0, FBWheelBase / 2.0), // right front
        new Translation2d(-LRWheelBase / 2.0, -FBWheelBase / 2.0) // right back
    );

  }

  public static class CANIDConstants {
    public static final int FRONTLEFTDRIVE = 1;
    public static final int FRONTLEFTTURN = 2;
    public static final int BACKLEFTDRIVE = 3;
    public static final int BACKLEFTTURN = 4;
    public static final int BACKRIGHTDRIVE = 5;
    public static final int BACKRIGHTTURN = 6;
    public static final int FRONTRIGHTDRIVE = 7;
    public static final int FRONTRIGHTTURN = 8;
    public static final int FRONTLEFTCANCODER = 9;
    public static final int BACKLEFTCANCODER = 10;
    public static final int BACKRIGHTCANCODER = 11;
    public static final int FRONTRIGHTCANCODER = 12;

    public static final int LEFTINTAKEWRIST = 20;
    public static final int RIGHTINTAKEWRIST = 21;
    public static final int LEFTINTAKEWHEELS = 22;
    public static final int RIGHTINTAKEWHEELS = 23;

    public static final int LEFTSHOOTER = 30;
    public static final int RIGHTSHOOTER = 31;
    public static final int INDEXER = 32;

  }

  public static class Poseconstants {

    public static final Pose2d REDHUB = new Pose2d(12.155394, 4.0345360, new Rotation2d(0));
    public static final Pose2d BLUEHUB = new Pose2d(4.625594, 4.034536, new Rotation2d(0));
    public static final Pose2d REDLEFTFEED = new Pose2d(12.0, 2.0, new Rotation2d(0));
    public static final Pose2d REDRIGHTFEED = new Pose2d(12.0, 6.0, new Rotation2d(0));
    public static final Pose2d BLUELEFTFEED = new Pose2d(2.0, 6.0, new Rotation2d(0));
    public static final Pose2d BLUERIGHTFEED = new Pose2d(2.0, 2.0, new Rotation2d(0));
  
  
  
  }

}

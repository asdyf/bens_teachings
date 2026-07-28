// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.SensorDirectionValue;
import com.revrobotics.spark.config.SparkMaxConfig;

import frc.robot.Constants.SwerveConstants;

import com.revrobotics.spark.config.MAXMotionConfig.MAXMotionPositionMode;

/** Add your docs here. */
public class MotorConfigs {

    public static SparkMaxConfig getIntakeWrist(){
        SparkMaxConfig config = new SparkMaxConfig();
        config.closedLoop.maxMotion.allowedProfileError(0.1);
        config.closedLoop.maxMotion.cruiseVelocity(60);
        config.closedLoop.maxMotion.maxAcceleration(1);
        config.closedLoop.feedForward.kCos(0.5);
        config.closedLoop.feedForward.kA(1);
        config.closedLoop.feedForward.kS(0);
        config.closedLoop.pid(0.1, 0, 0.1);
        config.smartCurrentLimit(30);
        return config;
    }

    public static TalonFXConfiguration flyWheelConfig(){
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        config.Slot0.kP = 0.1;
        config.Slot0.kD = 0.1;
        config.Slot0.kA = 0.1;
        config.Slot0.kS = 0.0;
        return config;
    }

    public static TalonFXConfiguration driveConfig(){
        TalonFXConfiguration swerveDriveFXConfig = new TalonFXConfiguration();
        swerveDriveFXConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
        swerveDriveFXConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        swerveDriveFXConfig.Feedback.SensorToMechanismRatio = 6.03; // drive gear ratio
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLimit = 40;
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLowerLimit = 60;
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLowerTime = 0.1;
        swerveDriveFXConfig.Slot0.kP = SwerveConstants.driveKP;
        swerveDriveFXConfig.Slot0.kI = SwerveConstants.driveKI;
        swerveDriveFXConfig.Slot0.kD = SwerveConstants.driveKD;
        swerveDriveFXConfig.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = 0.25;
        swerveDriveFXConfig.OpenLoopRamps.VoltageOpenLoopRampPeriod = 0.0;
        swerveDriveFXConfig.ClosedLoopRamps.DutyCycleClosedLoopRampPeriod = 0.0;
        swerveDriveFXConfig.ClosedLoopRamps.VoltageClosedLoopRampPeriod = 0.0;
        return swerveDriveFXConfig;
    }

    public static TalonFXConfiguration turnConfig(){
         TalonFXConfiguration swerveAngleFXConfig = new TalonFXConfiguration();
        swerveAngleFXConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        swerveAngleFXConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        swerveAngleFXConfig.Feedback.SensorToMechanismRatio = 26.09; // angle gear ratio
        swerveAngleFXConfig.ClosedLoopGeneral.ContinuousWrap = true;
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLimit = 30;
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLowerLimit = 40;
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLowerTime = 0.1;
        swerveAngleFXConfig.Slot0.kP = SwerveConstants.turnKP;
        swerveAngleFXConfig.Slot0.kI = SwerveConstants.turnKI;
        swerveAngleFXConfig.Slot0.kD = SwerveConstants.turnKD;
        return swerveAngleFXConfig;
    }

    public static CANcoderConfiguration cancoderConfig(){
        CANcoderConfiguration swerveCANcoderConfig = new CANcoderConfiguration();
        swerveCANcoderConfig.MagnetSensor.SensorDirection = SensorDirectionValue.CounterClockwise_Positive;
        return swerveCANcoderConfig;
    }
}

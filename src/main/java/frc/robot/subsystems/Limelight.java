// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.LimelightHelpers;
import frc.robot.LimelightHelpers.PoseEstimate;

public class Limelight extends SubsystemBase {
  /** Creates a new Limelight. */
  private final Field2d field2d = new Field2d();
  public Limelight() {}

  @Override
  public void periodic() {
    PoseEstimate mT2Estimate2 = LimelightHelpers.getBotPoseEstimate_wpiBlue(null);    
    if(mT2Estimate2 != null && mT2Estimate2.pose !=null){
      Pose2d robotPose = mT2Estimate2.pose;
      field2d.setRobotPose(robotPose);
  }
        else{
            SmartDashboard.putBoolean("Field", false);
            System.out.println("LM False");
          } 
        SmartDashboard.putData("Field", field2d);
        
    }
}

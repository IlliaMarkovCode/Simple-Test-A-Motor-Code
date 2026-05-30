package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

public class TestAMotorSubsytem extends SubsystemBase {
    private final SparkMax shooterMotor;

    // Constructor
    public TestAMotorSubsytem() {
        shooterMotor = new SparkMax(5, MotorType.kBrushless);
    }


    public void stopMotor() {
        shooterMotor.set(0.0);
    }

    // Run the motor at a specified speed
    public void runMotor(double speed) {
        shooterMotor.set(speed);
    }
}
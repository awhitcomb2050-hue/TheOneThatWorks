package org.firstinspires.ftc.teamcode.functions;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotor;

@Config
public class shootingMath {

    public static DcMotorEx flywheel1;
    public static DcMotorEx flywheel2;


    public static double coeffA = -0.05;
    public static double coeffB = 12.5;
    public static double velocityInterceptC = 800.0;


    public static double velocityTolerance = 50.0;

    public static double targetVelocity = 0.0;
    private double lastTargetVelocity = 0.0;

    public shootingMath(HardwareMap hardwareMap) {
        flywheel1 = hardwareMap.get(DcMotorEx.class, "flywheel1");
        flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");


        flywheel1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        flywheel2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public double calculateTargetVelocity(double distanceInches) {
        lastTargetVelocity = (coeffA * Math.pow(distanceInches, 2)) + (coeffB * distanceInches) + velocityInterceptC;
        targetVelocity = lastTargetVelocity;
        return targetVelocity;
    }

    public static double calculateVelocity(double distanceInches) {
        return (coeffA * Math.pow(distanceInches, 2)) + (coeffB * distanceInches) + velocityInterceptC;
    }
// is it at target velocity
    public boolean isAtTargetVelocity() {
        if (flywheel1 == null || flywheel2 == null) return false;
        double currentVelocity1 = flywheel1.getVelocity();
        double currentVelocity2 = flywheel2.getVelocity();
        double averageVelocity = (currentVelocity1 + currentVelocity2) / 2.0;

        return Math.abs(lastTargetVelocity - averageVelocity) <= velocityTolerance;
    }
}

package org.firstinspires.ftc.teamcode.teleop;

import static org.firstinspires.ftc.teamcode.functions.shootingMath.coeffA;
import static org.firstinspires.ftc.teamcode.functions.shootingMath.coeffB;
import static org.firstinspires.ftc.teamcode.functions.shootingMath.targetVelocity;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import org.firstinspires.ftc.teamcode.functions.LimelightVision;

@TeleOp(name="flywheelTuning", group="TeleOP")
public class flywheelTuning extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx flywheel1 = hardwareMap.get(DcMotorEx.class, "flywheel1");
        DcMotorEx flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");
        Limelight3A limelightVision = hardwareMap.get(Limelight3A.class, "limelight");
        LimelightVision limelightVisionSystem = new LimelightVision(limelightVision, telemetry);
        limelightVisionSystem.init();
        waitForStart();
        if(gamepad1.a) {
            flywheel1.setVelocity(targetVelocity);
            flywheel2.setVelocity(targetVelocity);
        }else{
            flywheel1.setVelocity(0);
            flywheel2.setVelocity(0);
        }
        if(gamepad1.dpad_up) {
            coeffA += .5;
        } else if (gamepad1.dpad_down) {
            coeffA -= .5;
        }
        telemetry.addData("coeffA =", coeffA);
        if(gamepad1.dpad_right) {
            coeffB += .5;
        } else if(gamepad1.dpad_left) {
            coeffB -= .5;
        }
        telemetry.addData("coeffB =", coeffB);
    }
}

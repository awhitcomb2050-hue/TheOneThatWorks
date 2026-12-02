//package org.firstinspires.ftc.teamcode.functions;
//
//import com.acmerobotics.dashboard.config.Config;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//@Config
//public class shooting {
//
//    public enum shootingState {
//        START,
//        INTAKE,         // intake on
//        VELOCITY,       // flywheel to correct speed
//        TRANSFER_SHOOT  // shoot by turning on transfer
//    }
//
//    private shootingState currentShootingState = shootingState.START;
//    private LimelightVision limelightVisionSystem;
//
//    private DcMotor intakeMotor;
//    public DcMotor transfer;
//    private shootingMath shooterMathSystem;
//    public ElapsedTime stateTimer = new ElapsedTime();
//
//    public static double idleVelocity = 0;
//
//    public shooting(HardwareMap hardwareMap) {
//        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
//        transfer = hardwareMap.get(DcMotor.class, "transfer");
//        shooterMathSystem = new shootingMath(hardwareMap);
//    }
//
//    public void startSequence() {
//        if (currentShootingState == shootingState.START) {
//            stateTimer.reset();
//            currentShootingState = shootingState.INTAKE;
//        }
//    }
//    public void update(double distanceInches) {
//
//        switch (currentShootingState) {
//            case START:
//
//                intakeMotor.setPower(0);
//                transfer.setPower(0);
//
//
//                shootingMath.flywheel1.setVelocity(idleVelocity);
//                shootingMath.flywheel2.setVelocity(idleVelocity);
//                break;
//
//            case INTAKE:
//
//                intakeMotor.setPower(1.0);
//                transfer.setPower(0);
//
//                shootingMath.flywheel1.setVelocity(idleVelocity);
//                shootingMath.flywheel2.setVelocity(idleVelocity);
//
//                if (stateTimer.seconds() > 1.5) {
//                    intakeMotor.setPower(0);
//                    stateTimer.reset();
//                    currentShootingState = shootingState.VELOCITY;
//                }
//                break;
//
//            case VELOCITY:
//                intakeMotor.setPower(0);
//                transfer.setPower(0);
//
//
//                shootingMath.flywheel1.setVelocity(targetVelocity);
//                shootingMath.flywheel2.setVelocity(targetVelocity);
//
//
//                if (shooterMathSystem.isAtTargetVelocity() || stateTimer.seconds() >= 2.0) {
//                    stateTimer.reset();
//                    currentShootingState = shootingState.TRANSFER_SHOOT;
//                }
//                break;
//
//
//            case TRANSFER_SHOOT:
//                stateTimer.reset();
//
//
//
//
//                transfer.setPower(-1.0);
//
//                shootingMath.flywheel1.setVelocity(targetVelocity);
//                shootingMath.flywheel2.setVelocity(targetVelocity);
//                if (stateTimer.seconds() >= 1.5) {
//                    transfer.setPower(0);
//                    currentShootingState = shootingState.START; // Reset to safe slow idle
//                }
//                break;
//        }
//    }
//
//    public shootingState getCurrentState() {
//        return currentShootingState;
//    }
//}
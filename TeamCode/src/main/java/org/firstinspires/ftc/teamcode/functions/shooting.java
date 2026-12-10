package org.firstinspires.ftc.teamcode.functions;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;


@Config
public class shooting {

    public enum shootingState {
        START,
        INTAKE,         // intake on
        VELOCITY,       // flywheel to correct speed
        TRANSFER_SHOOT  // shoot by turning on transfer
    }

    private shootingState currentShootingState = shootingState.START;

    private final DcMotor intakeMotor;
    public DcMotor transfer;
    private final shootingMath shooterMathSystem;
    public ElapsedTime stateTimer = new ElapsedTime();

    public static double idleVelocity = 50;

    public shooting(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        shooterMathSystem = new shootingMath(hardwareMap);
    }

    public void startSequence() {
        if (currentShootingState == shootingState.START) {
            stateTimer.reset();
            currentShootingState = shootingState.INTAKE;
        }
    }

    public void update(double distanceInches) {
        double targetVelocity = (distanceInches > 0)
                ? shooterMathSystem.calculateTargetVelocity(distanceInches)
                : idleVelocity;

        switch (currentShootingState) {
            case START:
                intakeMotor.setPower(0);
                transfer.setPower(0);

                if (shootingMath.flywheel1 != null) shootingMath.flywheel1.setVelocity(idleVelocity);
                if (shootingMath.flywheel2 != null) shootingMath.flywheel2.setVelocity(idleVelocity);
                break;

            case INTAKE:
                intakeMotor.setPower(1.0);
                transfer.setPower(0);

                if (shootingMath.flywheel1 != null) shootingMath.flywheel1.setVelocity(idleVelocity);
                if (shootingMath.flywheel2 != null) shootingMath.flywheel2.setVelocity(idleVelocity);

                if (stateTimer.seconds() > 1.5) {
                    intakeMotor.setPower(0);
                    stateTimer.reset();
                    currentShootingState = shootingState.VELOCITY;
                }
                break;

            case VELOCITY:
                intakeMotor.setPower(0);
                transfer.setPower(0);

                if (shootingMath.flywheel1 != null) shootingMath.flywheel1.setVelocity(shootingMath.targetVelocity);
                if (shootingMath.flywheel2 != null) shootingMath.flywheel2.setVelocity(shootingMath.targetVelocity);

                if (shooterMathSystem.isAtTargetVelocity() || stateTimer.seconds() >= 2.0) {
                    stateTimer.reset();
                    currentShootingState = shootingState.TRANSFER_SHOOT;
                }
                break;

            case TRANSFER_SHOOT:
                transfer.setPower(-1.0);
                if (shootingMath.flywheel1 != null) shootingMath.flywheel1.setVelocity(shootingMath.targetVelocity);
                if (shootingMath.flywheel2 != null) shootingMath.flywheel2.setVelocity(shootingMath.targetVelocity);

                if (stateTimer.seconds() >= 1.5) {
                    transfer.setPower(0);
                    currentShootingState = shootingState.START;
                }
                break;
        }
    }

    public shootingState getCurrentState() {
        return currentShootingState;
    }
}

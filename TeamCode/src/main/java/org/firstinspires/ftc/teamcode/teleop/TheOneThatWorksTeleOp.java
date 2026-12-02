package org.firstinspires.ftc.teamcode.teleop;


import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.functions.Mecanum;
import org.firstinspires.ftc.teamcode.functions.shootingMath;
import org.firstinspires.ftc.teamcode.functions.LimelightVision;

@TeleOp(name="TheOneThatWorksTeleOp")
public class TheOneThatWorksTeleOp extends LinearOpMode {
    private LimelightVision limelightVisionSystem;
    private shootingMath shooterControl;
    private boolean lastDpadUp = false;
    private boolean lastDpadDown = false;
    private double velocityOffset = 0.0;
    public static DcMotorEx flywheel1;
    public static DcMotorEx flywheel2;
    private DcMotor intakeMotor;
    public DcMotor transfer;

    @Override
    public void runOpMode() throws InterruptedException {
        Mecanum drive = new Mecanum(hardwareMap);
//        follower = Constants.createFollower(hardwareMap);
//        follower.setPose(new Pose(0, 0, 0)); // pedro 3 uses setPose()
        Limelight3A limelightVision = hardwareMap.get(Limelight3A.class, "limelight");
        limelightVisionSystem = new LimelightVision(limelightVision, telemetry);
        limelightVisionSystem.init();
        shootingMath shooterTuning = new shootingMath(hardwareMap);
       //shooting shooter = new shooting(hardwareMap);
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        flywheel1 = hardwareMap.get(DcMotorEx.class, "flywheel1");
        flywheel2 = hardwareMap.get(DcMotorEx.class,"flywheel2");


        waitForStart();

        while (opModeIsActive()) {
//            if (gamepad2.a) {
//                shooter.startSequence();
//            }
            if(gamepad2.a) {
                transfer.setPower(-1);
            }else{
                transfer.setPower(0);
            }
            if(gamepad2.b){
                intakeMotor.setPower(1);
            }else{
                intakeMotor.setPower(0);
            }
            if(gamepad2.x) {
                flywheel1.setVelocity(shootingMath.targetVelocity);
                flywheel2.setVelocity(shootingMath.targetVelocity);
            }else{
                flywheel1.setVelocity(0);
                flywheel2.setVelocity(0);

            }


            telemetry.addLine("---- TUNING CONTROLS ---");
            telemetry.addData("D-pad Up/Down", "Adjusts Velocity Offset");
            telemetry.addData("distance", limelightVisionSystem.getDistance());
            telemetry.addData("Manual Speed Offset", "%.1f ticks/sec", velocityOffset);
           // telemetry.addData("Current State", shooter.getCurrentState());

            telemetry.addLine("---- Shooter ---");
            //telemetry.addData("Shooter State", shooter.getCurrentState());
            telemetry.addData("Target Velocity", "%.1f ticks/sec", shootingMath.targetVelocity);
            telemetry.addData("Current Velocity", "%.1f ticks/sec", shootingMath.flywheel1.getVelocity());
            //telemetry.addData("State Timer", "%.1f seconds", shooter.stateTimer.seconds());
            telemetry.update();
            limelightVisionSystem.updateTelemetry();


            // Drive inputs
            double y = gamepad1.left_stick_y;
            double x = -gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            drive.drive(y, x, rx);
            //shooter.update(limelightVisionSystem.getDistance());

            telemetry.update();

            if (gamepad2.dpad_up && !lastDpadUp) {
                velocityOffset += 25.0;
            if (gamepad2.dpad_down && !lastDpadDown) {
                velocityOffset -= 25.0; //Decrease speed if shots are overshooting
            }

                lastDpadUp = gamepad2.dpad_up;
                lastDpadDown = gamepad2.dpad_down;


            telemetry.update();

            }
        }
    }
}

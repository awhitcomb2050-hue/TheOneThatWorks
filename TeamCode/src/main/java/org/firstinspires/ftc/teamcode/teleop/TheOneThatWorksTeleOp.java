package org.firstinspires.ftc.teamcode.teleop;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.functions.Mecanum;
import org.firstinspires.ftc.teamcode.functions.shooting;
import org.firstinspires.ftc.teamcode.functions.shootingMath;
import org.firstinspires.ftc.teamcode.functions.LimelightVision;

@TeleOp(name="TheOneThatWorksTeleOp")
public class TheOneThatWorksTeleOp extends LinearOpMode {
    private LimelightVision limelightVisionSystem;
    private shootingMath shooterControl;
    public static DcMotorEx flywheel1;
    public static DcMotorEx flywheel2;
    private DcMotor intakeMotor;
    public DcMotor transfer;

    @Override
    public void runOpMode() throws InterruptedException {
        Mecanum drive = new Mecanum(hardwareMap);
        Limelight3A limelightVision = hardwareMap.get(Limelight3A.class, "limelight");
        limelightVisionSystem = new LimelightVision(limelightVision, telemetry);
        limelightVisionSystem.init();
        shootingMath shooterTuning = new shootingMath(hardwareMap);
        shooting startSequence = new shooting(hardwareMap);
        shooterControl = new shootingMath(hardwareMap);
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        flywheel1 = hardwareMap.get(DcMotorEx.class, "flywheel1");
        flywheel2 = hardwareMap.get(DcMotorEx.class,"flywheel2");


        waitForStart();

        while (opModeIsActive()) {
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
                startSequence.startSequence();
            }else{
                flywheel1.setVelocity(0);
                flywheel2.setVelocity(0);

            }
            // Drive inputs
            double y = gamepad1.left_stick_y;
            double x = -gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            drive.drive(y, x, rx);

            }
        }
    }


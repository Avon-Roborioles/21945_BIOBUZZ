package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;


@Config
@Autonomous
public class hive_upperside_red_alliancebroken extends LinearOpMode {

private Follower follower;
    public Path path1, path2, path3, path4, path5, path6;

    public static Pose startpos = new Pose(56, 8, Math.toRadians(270));
    public static Pose shootposebelow = new Pose(56, 36, Math.toRadians(90));
    public static Pose collectball = new Pose(5.94, 6.55, Math.toRadians(180));
    public static Pose CPointcollectball = new Pose(36.19, 10.57);
    public static  Pose  collectball2 = new Pose(3.86,46.25, Math.toRadians(180));
    public static Pose travelshootplace = new Pose(42.54,119.9,Math.toRadians(90));
    public static Pose shootposeupper = new Pose(55.72,111.95, Math.toRadians(270));

    public static double maxpower = 1.0;

    public void buildPaths() {
        path1 = line(startpos, shootposebelow)
                .linear(startpos, shootposebelow);

        path2 = curve(shootposebelow, CPointcollectball,collectball )
                .linear(collectball, shootposebelow);

        path3 = line(collectball,shootposebelow)
                .linear(collectball,shootposebelow);

        path4 = line(shootposebelow,collectball2)
                .linear(shootposebelow,collectball2);

        path5 = line(collectball2, travelshootplace)
                .linear(collectball2, travelshootplace);

        path6 = line(travelshootplace,shootposeupper)
                .linear(travelshootplace,shootposeupper);




    }

    @Override
    public void runOpMode() throws InterruptedException {


        follower.setPose(startpos);
        buildPaths();
        follower.follow(path1);
        wait(2500);
        follower.follow(path2);
        wait(1000);
        follower.follow(path3);
        wait(2500);
        follower.follow(path4);
        wait(1000);
        follower.follow(path5);
        follower.follow(path6);
        wait(2500);

        waitForStart();

        if (isStopRequested()) return;



        while (opModeIsActive()) {
        }
    }
}

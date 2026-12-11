package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.line;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@Config
@Autonomous
public class hive_downside__red_allianceworking extends LinearOpMode {
    private Follower follower;
    public Path Upperstartpath, collectballupper,shootball, parkpath;
    public static Pose upperstartpos = new Pose(62.8, 132.4, Math.toRadians(270));
    public static Pose uppershootpos = new Pose(62.8, 114.82,Math.toRadians(270));
    public static Pose uppershootpos2 = new Pose(62.8, 114.82,Math.toRadians(90));
    public static Pose collectballpos = new Pose(46.94, 132.81, Math.toRadians(90));
    public static Pose gobackupshoot = new Pose(49.07, 114.68, Math.toRadians(270) );
    public static Pose parkpos = new Pose(10.39, 107.63, Math.toRadians(270));

    public void Buildpaths() {
        Upperstartpath = line(upperstartpos, uppershootpos)
                .linear(upperstartpos, uppershootpos);
        collectballupper = line(uppershootpos2,collectballpos)
                .linear(uppershootpos2, collectballpos);
        shootball = line(collectballpos,gobackupshoot)
                .linear(collectballpos,gobackupshoot);
        parkpath = line(uppershootpos,parkpos)
                .linear(uppershootpos2,parkpos);

    }

    @Override
    public void runOpMode() throws InterruptedException {
        follower.setPose(upperstartpos);
        Buildpaths();
        follower.follow(Upperstartpath);
        wait(2500);
        follower.follow(collectballupper);
        wait(1000);
        follower.follow(shootball);
        wait(2500);
        follower.follow(parkpath);

    }
}

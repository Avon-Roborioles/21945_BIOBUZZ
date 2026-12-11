package org.firstinspires.ftc.teamcode;


import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class test_autopedro {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose startposshootballbelow = poseFactory.of(56, 36, 90);
    private final Pose shootballbelowcollectballStart = poseFactory.of(56, 36, 180);
    private final Pose shootballbelowcollectball = poseFactory.of(5.9378, 6.5513, 180);
    private final Pose shootballbelowcollectballControl1 = poseFactory.of(36.1932, 10.571, 0);
    private final Pose collectballshootballbelowStart = poseFactory.of(5.9378, 6.5513, 0);
    private final Pose collectballshootballbelow = poseFactory.of(56, 36, 90);
    private final Pose point4Start = poseFactory.of(56, 36, 180);
    private final Pose point4 = poseFactory.of(3.8605, 46.2465, 180);
    private final Pose point5Start = poseFactory.of(3.8605, 46.2465, 90);
    private final Pose point5 = poseFactory.of(42.5448, 119.8969, 90);
    private final Pose point6Start = poseFactory.of(42.5448, 119.8969, 90);
    private final Pose point6 = poseFactory.of(55.7206, 111.9546, 270);

    public Path startposshootballbelow() {
        return Paths.line(start, startposshootballbelow).linear(start, startposshootballbelow);
    }

    public Path shootballbelowcollectball() {
        return Paths.curve(shootballbelowcollectballStart, shootballbelowcollectballControl1, shootballbelowcollectball).linear(shootballbelowcollectballStart, shootballbelowcollectball);
    }

    public Path collectballshootballbelow() {
        return Paths.line(collectballshootballbelowStart, collectballshootballbelow).linear(collectballshootballbelowStart, collectballshootballbelow);
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }
}

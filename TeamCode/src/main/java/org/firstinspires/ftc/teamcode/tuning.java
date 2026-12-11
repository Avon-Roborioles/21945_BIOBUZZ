package org.firstinspires.ftc.teamcode;

import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

public class tuning {
    @Tuner
    public static Procedure tests() {
        return new Tests (hardwareMap -> new Mecanum(hardwareMap, constants.drivetrainConfig), null, null);
    }
}

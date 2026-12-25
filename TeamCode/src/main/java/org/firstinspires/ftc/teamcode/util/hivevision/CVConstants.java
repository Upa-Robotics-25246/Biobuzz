package org.firstinspires.ftc.teamcode.util.hivevision;

import com.pedropathing.math.Matrix;

public class CVConstants {
    // Measured height from floor to camera lens (inches) minus 1.4" object calibration offset
    public static double CAMERA_HEIGHT = 5.52;

    // Measured downward angle (in radians). Convert degrees using Math.toRadians()
    public static double CAMERA_PITCH = Math.toRadians(0);

    // Distance forward from center of robot rotation to camera lens (inches)
    public static double FORWARD_OFFSET = 6.5;

    public static final Matrix xyzConverter = new Matrix(
            new double[][] {
                    {1, 0, 0},
                    {0, 0, 1},
                    {0, 1, 0},
            });

    public static Matrix createRotationX(double angle) {
        double c = Math.cos(angle);
        double s = Math.sin(angle);
        return new Matrix(
                new double[][] {
                        {1, 0,  0},
                        {0, c, -s},
                        {0, s,  c},
                }
        );
    }
}
package itamio.alwayssprint;

/** Pure movement/sprint rules — no Minecraft dependencies. */
public final class AlwaysSprintLogic {
    private AlwaysSprintLogic() {}

    public static final double POSITION_EPSILON = 0.0005;
    public static final double VELOCITY_EPSILON = 0.01;

    /** True when the player actually moved since the previous server tick. */
    public static boolean isMoving(double dx, double dz, double vx, double vz) {
        return Math.abs(dx) + Math.abs(dz) > POSITION_EPSILON
                || Math.abs(vx) + Math.abs(vz) > VELOCITY_EPSILON;
    }

    /** Sprint only when moving and when vanilla says sprinting is allowed. */
    public static boolean shouldSprint(boolean moving, boolean canSprint) {
        return moving && canSprint;
    }
}

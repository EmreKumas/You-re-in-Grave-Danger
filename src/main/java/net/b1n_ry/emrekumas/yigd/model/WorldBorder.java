package net.b1n_ry.emrekumas.yigd.model;

public enum WorldBorder {
    MIN_X(-30000000L),
    MAX_X(30000000),
    MIN_Y(0),
    MAX_Y(256),
    MIN_Z(-30000000),
    MAX_Z(30000000);

    private final long num;

    WorldBorder(long num) {
        this.num = num;
    }

    public long getNum() {
        return num;
    }

    public static boolean isInWorldBorder(Position pos) {
        return isInWorldBorder(pos.x(), pos.y(), pos.z());
    }

    public static boolean isInWorldBorder(int x, int y, int z) {
        return x >= MIN_X.num && x < MAX_X.num && y >= MIN_Y.num && y < MAX_Y.num && z >= MIN_Z.num && z < MAX_Z.num;
    }
}

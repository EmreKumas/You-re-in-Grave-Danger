package net.b1n_ry.emrekumas.yigd.model;

public record Position(int x, int y, int z) {
    public Position add(int x, int y, int z) {
        return new Position(this.x + x, this.y + y, this.z + z);
    }
}

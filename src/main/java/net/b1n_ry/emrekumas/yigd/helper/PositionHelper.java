package net.b1n_ry.emrekumas.yigd.helper;

import com.google.common.collect.AbstractIterator;
import net.b1n_ry.emrekumas.yigd.model.Position;
import net.minecraft.src.IPosition;
import net.minecraft.src.PositionImpl;

public class PositionHelper {
    public static IPosition add(IPosition original, int x, int y, int z) {
        return new PositionImpl(original.getX() + x, original.getY() + y, original.getZ() + z);
    }

    public static Iterable<Position> iterateOutwards(IPosition center, final int rangeX, final int rangeY, final int rangeZ) {
        final int maxManhattanDistance = rangeX + rangeY + rangeZ;
        final int centerX = (int) Math.floor(center.getX());
        final int centerY = (int) Math.floor(center.getY());
        final int centerZ = (int) Math.floor(center.getZ());

        return () -> new AbstractIterator<>() {
            private Position currentPos;
            private int currentManhattanDistance;
            private int maxOffsetX;
            private int maxOffsetY;
            private int offsetX;
            private int offsetY;
            private boolean mirrorZ;

            @Override
            protected Position computeNext() {
                if (mirrorZ) {
                    mirrorZ = false;
                    currentPos = new Position(currentPos.x(), currentPos.y(), (centerZ - (currentPos.z() - centerZ)));
                    return currentPos;
                }

                Position nextPos = null;

                while (nextPos == null) {
                    if (offsetY > maxOffsetY) {
                        ++offsetX;
                        if (offsetX > maxOffsetX) {
                            ++currentManhattanDistance;
                            if (currentManhattanDistance > maxManhattanDistance) {
                                return endOfData();
                            }
                            maxOffsetX = Math.min(rangeX, currentManhattanDistance);
                            offsetX = -maxOffsetX;
                        }
                        maxOffsetY = Math.min(rangeY, currentManhattanDistance - Math.abs(offsetX));
                        offsetY = -maxOffsetY;
                    }

                    int x = offsetX;
                    int y = offsetY;
                    int z = currentManhattanDistance - Math.abs(x) - Math.abs(y);

                    if (z <= rangeZ) {
                        mirrorZ = z != 0;
                        currentPos = new Position(centerX + x, centerY + y, centerZ + z);
                        nextPos = currentPos;
                    }

                    ++offsetY;
                }

                return nextPos;
            }
        };
    }
}

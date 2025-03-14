package net.b1n_ry.emrekumas.yigd.controller;

public final class SingletonController {

    private static GraveController graveControllerInstance;

    public static GraveController getGraveControllerInstance() {
        if (graveControllerInstance == null) {
            graveControllerInstance = new GraveController();
        }

        return graveControllerInstance;
    }
}

package com.chikmet.client.module;

public class FrameState extends Module {
    public FrameState() {
        super("FrameState", Module.Kind.jb6475520);
    }

    public static class State {
        public static float j6d6f8a6 = Float.NaN; // targetYaw
        public static float jde77f937 = 0.0f;     // targetPitch
        public static float j88852c7d = 0.0f;     // deltaYaw
        public static boolean j1aa3d920 = false;  // enabled
        public static float j6b5232ce = 0.0f;     // pitchSpeed
        public static float jcbe86454 = 0.0f;     // ticks
        public static boolean ja631f4bd = false;  // isFalling
        public static float j7e54ce91 = 0.0f;

        public static boolean db425f566() {
            return !Float.isNaN(j6d6f8a6);
        }
    }
}

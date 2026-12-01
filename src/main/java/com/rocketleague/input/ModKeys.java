package com.rocketleague.input;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class ModKeys {
    public static final String CATEGORY = "key.categories.rocketleague";

    public static final KeyMapping ACCELERATE = new KeyMapping("key.rocketleague.accelerate",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_W, CATEGORY);
    public static final KeyMapping STEER_LEFT = new KeyMapping("key.rocketleague.steer_left",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_A, CATEGORY);
    public static final KeyMapping STEER_RIGHT = new KeyMapping("key.rocketleague.steer_right",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_D, CATEGORY);
    public static final KeyMapping BOOST = new KeyMapping("key.rocketleague.boost",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_SHIFT, CATEGORY);
    public static final KeyMapping ROLL = new KeyMapping("key.rocketleague.roll",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_Q, CATEGORY);
}

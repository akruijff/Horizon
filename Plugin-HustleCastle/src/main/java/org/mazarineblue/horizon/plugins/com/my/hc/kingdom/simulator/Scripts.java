package org.mazarineblue.horizon.plugins.com.my.hc.kingdom.simulator;

import org.mazarineblue.horizon.lib.instruction.*;
import org.mazarineblue.horizon.lib.screenshot.*;

class Scripts {
    private final Device device;
    private final Images images;

    public Scripts(Device device, Images images) {
        this.device = device;
        this.images = images;
    }

    public Instruction[] waitForLoading() {
        if (device.isOn(images.get("initialisation")))
            return new Instruction[0];
        if (device.isOn(images.get("loading")))
            return new Instruction[0];
        return null;
    }

    public Instruction[] playTournament(Instruction[] instructions) {
        if (instructions != null)
            return instructions;

        Screenshot template = null;
        if (device.isOn(template)) // if home
            return device.clickOn(template); // goto world
        if (device.isOn(template)) // if world
            return device.clickOn(template); // goto tournament
        return null;
    }

    public Instruction[] playPortal(Instruction[] instructions) {
        if (instructions != null)
            return instructions;

        Screenshot template = null;
        if (device.isOn(template)) // if home
            return device.clickOn(template); // goto world
        if (device.isOn(template)) // if world
            return device.clickOn(template); // goto portal
        return null;
    }
}

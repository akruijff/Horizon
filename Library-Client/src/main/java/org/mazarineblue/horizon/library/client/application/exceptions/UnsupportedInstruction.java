package org.mazarineblue.horizon.library.client.application.exceptions;

import org.mazarineblue.horizon.library.client.application.entities.*;

public class UnsupportedInstruction extends Exception {
    public UnsupportedInstruction(Instruction instruction) {
        super("The instruction " + instruction.keyword() + " is not supported");
    }
}

package com.yupi.yuaiagent.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TerminalOperationToolTest {

    @Test
    void executeCommand() {
        TerminalOperationTool tool = new TerminalOperationTool();
        String output = tool.executeCommand("dir");
        Assertions.assertNotNull( output);
    }
}
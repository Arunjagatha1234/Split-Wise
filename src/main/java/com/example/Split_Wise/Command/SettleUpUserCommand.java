package com.example.Split_Wise.Command;

import org.springframework.stereotype.Component;

@Component
public class SettleUpUserCommand implements Command{
    @Override
    public boolean matches(String input) {
        return false;
    }

    @Override
    public void execute(String input) {

    }
}

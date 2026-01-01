package com.example.Split_Wise.strategy;

import com.example.Split_Wise.models.Expense;

import java.util.List;

public interface SettleUpStrategy {

    List<Expense> settleUp(List<Expense> expenses);
}

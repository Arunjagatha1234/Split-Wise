package com.example.Split_Wise.dtos;

import com.example.Split_Wise.models.Expense;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SettleUpGroupResponseDTO {
    private List<Expense> transactionsList;
}

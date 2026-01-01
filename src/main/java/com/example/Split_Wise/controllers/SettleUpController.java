package com.example.Split_Wise.controllers;

import com.example.Split_Wise.dtos.SettleUpGroupRequestDTO;
import com.example.Split_Wise.dtos.SettleUpGroupResponseDTO;
import com.example.Split_Wise.dtos.SettleUpUserRequestDTO;
import com.example.Split_Wise.dtos.SettleUpUserResponseDTO;
import com.example.Split_Wise.models.Expense;
import com.example.Split_Wise.services.SettleUpService;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class SettleUpController {
    private SettleUpService settleUpService;

    public SettleUpController (SettleUpService settleUpService){
        this.settleUpService = settleUpService;
    }
    public SettleUpUserResponseDTO settleUp (SettleUpUserRequestDTO settleUpUserRequestDTO){
        SettleUpUserResponseDTO settleUpUserResponseDTO = new SettleUpUserResponseDTO();
        List<Expense> expenseList = settleUpService.settleUpUser(settleUpUserRequestDTO.getUserId());
        settleUpUserResponseDTO.setTransactionList(expenseList);
        return settleUpUserResponseDTO;


    }
}

package com.example.Split_Wise.services;

import com.example.Split_Wise.models.Expense;
import com.example.Split_Wise.models.ExpenseUser;
import com.example.Split_Wise.models.Group;
import com.example.Split_Wise.models.User;
import com.example.Split_Wise.repositories.ExpenseRepository;
import com.example.Split_Wise.repositories.ExpenseUserRepository;
import com.example.Split_Wise.repositories.GroupRepository;
import com.example.Split_Wise.repositories.UserRepository;
import com.example.Split_Wise.strategy.SettleUpStrategy;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SettleUpService {
    private UserRepository userRepository;
    private GroupRepository groupRepository;
    private ExpenseRepository expenseRepository;
    private ExpenseUserRepository expenseUserRepository;
    private SettleUpStrategy settleUpStrategy;

    public SettleUpService(UserRepository userRepository,GroupRepository groupRepository,ExpenseRepository expenseRepository,ExpenseUserRepository expenseUserRepository,SettleUpStrategy settleUpStrategy){
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
        this.expenseRepository = expenseRepository;
        this.expenseUserRepository = expenseUserRepository;
        this.settleUpStrategy = settleUpStrategy;
    }

    public List<Expense> settleUpUser(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if(optionalUser.isEmpty()){
            throw new RuntimeException("User not found");
        }
        User user = optionalUser.get();
        List<ExpenseUser> expenseUserList = expenseUserRepository.findAllByUser(user);
        Set<Expense> expenses = new HashSet<>();
        for(ExpenseUser expenseUser:expenseUserList){
            expenses.add(expenseUser.getExpense());
        }

        List<Expense> transactionsToBeDone = settleUpStrategy.settleUp(expenses.stream().toList());

        List<Expense> expensesToReturn = new ArrayList<>();

        for(Expense expense:transactionsToBeDone){
            for(ExpenseUser expenseUser:expense.getExpenseUsers()){
                if(expenseUser.getUser().equals(user)){
                    expensesToReturn.add(expenseUser.getExpense());
                }
            }
        }
        return expensesToReturn;
    }
    public List<Expense> settleUpGroup(Long groupId){
        Optional<Group> optionalGroup = groupRepository.findById(groupId);

        if(optionalGroup.isEmpty()){
            throw new RuntimeException("Group is invalid " + groupId);
        }

        Group group = optionalGroup.get();

        List<Expense> expenses = expenseRepository.findAllByGroup(group);

        return settleUpStrategy.settleUp(expenses);
    }
}

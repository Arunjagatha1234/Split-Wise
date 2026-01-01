package com.example.Split_Wise.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel {

    private int amount;

    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;

    @Enumerated(EnumType.STRING)
    private ExpenseType expenseType;

    @OneToMany(mappedBy = "expense",cascade = CascadeType.ALL)
    private List<ExpenseUser> expenseUsers;




}

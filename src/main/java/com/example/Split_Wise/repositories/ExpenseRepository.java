package com.example.Split_Wise.repositories;

import com.example.Split_Wise.models.Expense;
import com.example.Split_Wise.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {

    List<Expense> findAllByGroup(Group group);
}

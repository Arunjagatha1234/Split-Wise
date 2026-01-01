package com.example.Split_Wise.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Group extends BaseModel {

    private String name;

    private String description;

    @ManyToMany
    @JoinTable(name = "group_users", joinColumns = @JoinColumn(name = "group_id"), inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> memberList;

    @OneToMany(mappedBy = "group")
    private List<Expense> expenses;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;


}

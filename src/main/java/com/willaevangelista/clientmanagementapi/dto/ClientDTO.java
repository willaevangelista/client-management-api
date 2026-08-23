package com.willaevangelista.clientmanagementapi.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.willaevangelista.clientmanagementapi.entities.Client;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

@JsonPropertyOrder({"id", "name", "cpf", "income", "birthDate", "children"})
public class ClientDTO {

    private Long id;
    @NotBlank(message = "Field name is required")
    private String name;
    private String cpf;
    private Double income;
    @PastOrPresent(message = "Field birthDate cannot be a future date")
    private LocalDate birthDate;
    private Integer children;

    public ClientDTO() {}

    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDTO(Client entity) {
        id = entity.getId();
        name = entity.getName();
        cpf = entity.getCpf();
        income = entity.getIncome();
        birthDate = entity.getBirthDate();
        children = entity.getChildren();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}

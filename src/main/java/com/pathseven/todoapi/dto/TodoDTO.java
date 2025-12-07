package com.pathseven.todoapi.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class TodoDTO {

    @NotBlank(message = "Title cant be empty")
    @Size(min = 3,max = 200,message = "Title between 3 and 200 char ")
    private String title;


    @Size(max = 1000,message =  "Description must be 1000 char")
    private String description;

    private Boolean completed;
}

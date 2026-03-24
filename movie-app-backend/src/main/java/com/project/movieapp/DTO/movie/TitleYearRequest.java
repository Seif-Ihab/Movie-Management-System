package com.project.movieapp.DTO.movie;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TitleYearRequest {

    @NotBlank(message = "Title is required")
    private String title;
    @NotBlank(message = "Title is required")
    private String year;

}

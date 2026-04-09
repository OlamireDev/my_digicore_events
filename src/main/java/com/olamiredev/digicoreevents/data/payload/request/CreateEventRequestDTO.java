package com.olamiredev.digicoreevents.data.payload.request;

import com.olamiredev.digicoreevents.data.exception.BadRequestException;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class CreateEventRequestDTO {

    @NotEmpty
    private String title;

    @NotEmpty
    private String description;

    @NotNull
    private LocalDate date;

    @NotEmpty
    private String venue;

    @Min(1)
    private int totalSeats;

    public void extraValidation(){
        if(date.equals(LocalDate.now()) ||date.isBefore(LocalDate.now())) throw new BadRequestException("Invalid Date provided");
    }

}

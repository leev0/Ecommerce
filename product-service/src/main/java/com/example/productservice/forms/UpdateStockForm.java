package com.example.productservice.forms;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStockForm {

    @NotNull
    @Min(0)
    private Integer stock;
}

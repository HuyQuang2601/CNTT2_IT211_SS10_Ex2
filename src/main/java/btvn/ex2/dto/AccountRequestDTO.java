package btvn.ex2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "balance không được null")
    @Min(value = 0, message = "balance phải >= 0")
    private Double balance;
}
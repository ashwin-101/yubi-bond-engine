package com.yubi.bond.dto;
import com.yubi.bond.model.*; import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.LocalDate;
public record BondRequest(
 @NotBlank @Size(max=64) String bondId,
 @NotNull @DecimalMin(value="0.0000001") @Digits(integer=18,fraction=8) BigDecimal faceValue,
 @NotNull @DecimalMin(value="0.0") @DecimalMax(value="1.0") BigDecimal couponRate,
 @NotNull LocalDate issueDate, @NotNull LocalDate settlementDate, @NotNull LocalDate maturityDate,
 @NotNull Frequency frequency, @NotNull DayCount dayCount,
 @NotNull @DecimalMin(value="-0.95") @DecimalMax(value="100.0") BigDecimal yield,
 @Size(min=3,max=3) String currency, @DecimalMin(value="0.0000001") BigDecimal redemptionAmount,
 LocalDate firstCouponDate, LocalDate lastCouponDate) { }

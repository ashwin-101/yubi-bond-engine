package com.yubi.bond.dto;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import java.math.BigDecimal;
public record DemandRequest(@Valid @NotNull BondRequest bond, @NotNull @DecimalMin("0.0000001") BigDecimal referencePrice, @NotNull @DecimalMin("0.0") BigDecimal referenceDemand, @NotNull @DecimalMin("0.0000001") BigDecimal elasticity) { }

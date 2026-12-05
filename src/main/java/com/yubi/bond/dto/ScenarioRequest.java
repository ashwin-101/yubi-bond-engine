package com.yubi.bond.dto;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.util.List;
public record ScenarioRequest(@Valid @NotNull BondRequest bond, @NotEmpty @Size(max=50) List<@NotNull @DecimalMin("-10000") @DecimalMax("10000") BigDecimal> shocksBasisPoints) { }

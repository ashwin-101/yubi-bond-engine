package com.yubi.bond.pricing;
import com.yubi.bond.model.CashFlow; import java.math.BigDecimal; import java.util.List;
public record PricingResult(BigDecimal dirtyPrice, BigDecimal cleanPrice, BigDecimal accruedInterest, BigDecimal yield, List<PresentValue> presentValues) { public record PresentValue(CashFlow cashFlow, BigDecimal periods, BigDecimal presentValue){} }

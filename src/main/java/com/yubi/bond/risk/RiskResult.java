package com.yubi.bond.risk;
import java.math.BigDecimal;
public record RiskResult(BigDecimal macaulayDurationYears, BigDecimal modifiedDurationYears, BigDecimal convexity, BigDecimal dv01){}

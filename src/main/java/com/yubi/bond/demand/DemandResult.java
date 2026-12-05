package com.yubi.bond.demand;
import java.math.BigDecimal;
public record DemandResult(BigDecimal price,BigDecimal estimatedDemand,BigDecimal elasticity,String disclaimer){}

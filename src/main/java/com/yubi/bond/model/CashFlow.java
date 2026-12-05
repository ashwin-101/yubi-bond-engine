package com.yubi.bond.model;
import java.math.BigDecimal; import java.time.LocalDate;
public record CashFlow(LocalDate paymentDate, BigDecimal coupon, BigDecimal principal) { public BigDecimal total(){return coupon.add(principal);} }

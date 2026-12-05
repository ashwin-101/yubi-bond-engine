package com.yubi.bond.daycount;
import com.yubi.bond.model.DayCount; import java.math.*; import java.time.*; import java.time.temporal.ChronoUnit;
public final class DayCountCalculator {
 private DayCountCalculator(){} private static final MathContext MC=new MathContext(24,RoundingMode.HALF_EVEN);
 public static BigDecimal yearFraction(LocalDate start, LocalDate end, DayCount c){ if(end.isBefore(start)) throw new IllegalArgumentException("end date precedes start date"); if(start.equals(end)) return BigDecimal.ZERO;
  return switch(c){case ACT_365F->days(start,end,365); case ACT_360->days(start,end,360); case ACT_ACT_ISDA->actAct(start,end); case THIRTY_E_360->thirtyE(start,end); case THIRTY_360_US->thirtyUs(start,end);}; }
 private static BigDecimal days(LocalDate a,LocalDate b,int d){return BigDecimal.valueOf(ChronoUnit.DAYS.between(a,b)).divide(BigDecimal.valueOf(d),MC);}
 private static BigDecimal actAct(LocalDate a,LocalDate b){BigDecimal r=BigDecimal.ZERO; LocalDate p=a; while(p.isBefore(b)){LocalDate boundary=LocalDate.of(p.getYear()+1,1,1); LocalDate q=b.isBefore(boundary)?b:boundary; r=r.add(days(p,q,Year.isLeap(p.getYear())?366:365),MC);p=q;}return r;}
 private static BigDecimal thirtyE(LocalDate a,LocalDate b){int d1=Math.min(a.getDayOfMonth(),30),d2=Math.min(b.getDayOfMonth(),30);return BigDecimal.valueOf(360L*(b.getYear()-a.getYear())+30L*(b.getMonthValue()-a.getMonthValue())+d2-d1).divide(BigDecimal.valueOf(360),MC);}
 private static BigDecimal thirtyUs(LocalDate a,LocalDate b){int d1=a.getDayOfMonth(),d2=b.getDayOfMonth(); if(d1==31)d1=30; if(d2==31&&d1>=30)d2=30; return BigDecimal.valueOf(360L*(b.getYear()-a.getYear())+30L*(b.getMonthValue()-a.getMonthValue())+d2-d1).divide(BigDecimal.valueOf(360),MC);}
}

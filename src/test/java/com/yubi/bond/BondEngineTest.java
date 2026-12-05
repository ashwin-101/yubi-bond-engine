package com.yubi.bond;
import com.yubi.bond.daycount.DayCountCalculator; import com.yubi.bond.dto.BondRequest; import com.yubi.bond.model.*; import com.yubi.bond.pricing.*; import com.yubi.bond.risk.*; import org.junit.jupiter.api.Test; import java.math.*; import java.time.*; import static org.junit.jupiter.api.Assertions.*;
class BondEngineTest {
 private BondRequest bond(BigDecimal coupon,BigDecimal yield){return new BondRequest("T",new BigDecimal("1000"),coupon,LocalDate.of(2024,1,1),LocalDate.of(2025,1,1),LocalDate.of(2030,1,1),Frequency.SEMI_ANNUAL,DayCount.ACT_365F,yield,"INR",null,null,null);}
 @Test void zeroCouponMatchesClosedForm(){var b=bond(BigDecimal.ZERO,new BigDecimal("0.05"));var p=BondPricer.price(b);assertEquals(781, p.dirtyPrice().setScale(0,RoundingMode.HALF_UP).intValue());}
 @Test void dirtyEqualsCleanPlusAccrued(){var p=BondPricer.price(bond(new BigDecimal("0.06"),new BigDecimal("0.05")));assertEquals(0,p.dirtyPrice().compareTo(p.cleanPrice().add(p.accruedInterest())));}
 @Test void higherYieldLowersPrice(){var low=BondPricer.price(bond(new BigDecimal("0.05"),new BigDecimal("0.03")));var high=BondPricer.price(bond(new BigDecimal("0.05"),new BigDecimal("0.08")));assertTrue(low.dirtyPrice().compareTo(high.dirtyPrice())>0);}
 @Test void yieldInvertsPrice(){var b=bond(new BigDecimal("0.06"),new BigDecimal("0.0525"));var y=BondPricer.yieldForPrice(b,BondPricer.price(b).dirtyPrice());assertTrue(y.subtract(b.yield()).abs().compareTo(new BigDecimal("0.000001")) <= 0);}
 @Test void actActSplitsLeapYear(){var x=DayCountCalculator.yearFraction(LocalDate.of(2019,12,31),LocalDate.of(2020,1,2),DayCount.ACT_ACT_ISDA);assertTrue(x.compareTo(new BigDecimal("0.005"))>0);}
 @Test void riskIsPositive(){var r=RiskAnalytics.calculate(bond(new BigDecimal("0.05"),new BigDecimal("0.04")));assertTrue(r.modifiedDurationYears().signum()>0);assertTrue(r.convexity().signum()>0);}
}

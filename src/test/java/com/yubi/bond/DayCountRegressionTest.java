package com.yubi.bond;
import com.yubi.bond.daycount.DayCountCalculator; import com.yubi.bond.model.DayCount; import org.junit.jupiter.api.Test; import java.math.*; import java.time.*; import static org.junit.jupiter.api.Assertions.*;
class DayCountRegressionTest {
 @Test void thirtyUsNormalizesStartThenEndDay(){var value=DayCountCalculator.yearFraction(LocalDate.of(2024,1,31),LocalDate.of(2024,3,31),DayCount.THIRTY_360_US);assertEquals(0,value.compareTo(new BigDecimal("0.166666666666666666666667")));}
 @Test void thirtyEUsesThirtyForBothMonthEnds(){var value=DayCountCalculator.yearFraction(LocalDate.of(2024,1,31),LocalDate.of(2024,2,29),DayCount.THIRTY_E_360);assertEquals(0,value.compareTo(new BigDecimal("0.0805555555555555555555556")));}
}

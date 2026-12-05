package com.yubi.bond.controller;
import com.yubi.bond.cashflow.CashFlowSchedule; import com.yubi.bond.demand.*; import com.yubi.bond.dto.*; import com.yubi.bond.pricing.*; import com.yubi.bond.risk.*; import jakarta.validation.*; import jakarta.validation.constraints.DecimalMin; import org.springframework.http.*; import org.springframework.validation.annotation.Validated; import org.springframework.web.bind.annotation.*; import java.math.*; import java.util.*;
@RestController @RequestMapping("/api/v1") @Validated
public class BondController {
 @PostMapping("/bonds/price") public PricingResult price(@Valid @RequestBody BondRequest r){return BondPricer.price(r);}
 @PostMapping("/bonds/cashflows") public Object cashflows(@Valid @RequestBody BondRequest r){return CashFlowSchedule.generate(r);}
 @PostMapping("/bonds/ytm") public Map<String,BigDecimal> ytm(@Valid @RequestBody BondRequest r,@RequestParam @DecimalMin("0.0000001") BigDecimal dirtyPrice){return Map.of("yield",BondPricer.yieldForPrice(r,dirtyPrice));}
 @PostMapping("/bonds/risk") public RiskResult risk(@Valid @RequestBody BondRequest r){return RiskAnalytics.calculate(r);}
 @PostMapping("/bonds/price/batch") public List<PricingResult> batch(@Valid @RequestBody List<@Valid BondRequest> r){if(r.size()>1000)throw new IllegalArgumentException("batch size may not exceed 1000");return r.stream().map(BondPricer::price).toList();}
 @PostMapping("/bonds/scenario-analysis") public List<Map<String,BigDecimal>> scenario(@Valid @RequestBody ScenarioRequest r){return r.shocksBasisPoints().stream().map(s->{BigDecimal y=r.bond().yield().add(s.movePointLeft(4));PricingResult p=BondPricer.withYield(r.bond(),y);return Map.of("shockBasisPoints",s,"yield",y,"dirtyPrice",p.dirtyPrice(),"cleanPrice",p.cleanPrice());}).toList();}
 @PostMapping("/bonds/demand-analysis") public DemandResult demand(@Valid @RequestBody DemandRequest r){return DemandAnalytics.analyze(r);}
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP","service","yubi-bond-engine");}
}

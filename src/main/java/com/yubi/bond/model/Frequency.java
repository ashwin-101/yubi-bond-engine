package com.yubi.bond.model;
public enum Frequency { ANNUAL(1,12), SEMI_ANNUAL(2,6), QUARTERLY(4,3), MONTHLY(12,1); public final int periods; public final int months; Frequency(int periods,int months){this.periods=periods;this.months=months;} }

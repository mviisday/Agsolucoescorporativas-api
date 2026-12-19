package br.com.agsolucoescorporativas.core.money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class MoneyRules {
    public static final int SCALE = 2;
    public static final RoundingMode ROUNDING = RoundingMode.HALF_EVEN;
    public static final BigDecimal ZERO = BigDecimal.ZERO.setScale(SCALE);

    private MoneyRules() {}

    public static BigDecimal round(BigDecimal v) { return v.setScale(SCALE, ROUNDING); }

    public static BigDecimal percentOf(BigDecimal base, BigDecimal percent) {
        return round(base.multiply(percent).divide(BigDecimal.valueOf(100), 10, ROUNDING));
    }
}
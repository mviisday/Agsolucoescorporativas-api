package br.com.agsolucoescorporativas.core.money;

import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

import java.math.BigDecimal;

@JacksonComponent
class MoneySerializer extends ValueSerializer<BigDecimal> {
    @Override
    public void serialize(BigDecimal value, JsonGenerator gen, SerializationContext ctx) {
        gen.writeString(MoneyRules.round(value).toPlainString());
    }
}
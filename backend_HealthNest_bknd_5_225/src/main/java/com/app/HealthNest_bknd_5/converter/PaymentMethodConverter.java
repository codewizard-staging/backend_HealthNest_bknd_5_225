package com.app.HealthNest_bknd_5.converter;

import com.app.HealthNest_bknd_5.enums.PaymentMethod;
import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = false)
public class PaymentMethodConverter implements AttributeConverter<PaymentMethod, Integer> {

    @Override
    public Integer convertToDatabaseColumn(PaymentMethod paymentMethod) {
        return paymentMethod != null ? paymentMethod.ordinal() : null;
    }

    @Override
    public PaymentMethod convertToEntityAttribute(Integer dbData) {
      if (dbData == null) {
        return null;
      }
		  return PaymentMethod.getPaymentMethod(dbData);
    }
}

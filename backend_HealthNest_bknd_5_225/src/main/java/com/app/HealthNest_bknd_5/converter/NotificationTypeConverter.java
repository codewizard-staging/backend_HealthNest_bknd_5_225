package com.app.HealthNest_bknd_5.converter;

import com.app.HealthNest_bknd_5.enums.NotificationType;
import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = false)
public class NotificationTypeConverter implements AttributeConverter<NotificationType, Integer> {

    @Override
    public Integer convertToDatabaseColumn(NotificationType notificationType) {
        return notificationType != null ? notificationType.ordinal() : null;
    }

    @Override
    public NotificationType convertToEntityAttribute(Integer dbData) {
      if (dbData == null) {
        return null;
      }
		  return NotificationType.getNotificationType(dbData);
    }
}

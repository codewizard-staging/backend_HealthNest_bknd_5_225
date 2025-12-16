package com.app.HealthNest_bknd_5.function;

import com.app.HealthNest_bknd_5.model.Notification;
import com.app.HealthNest_bknd_5.model.Qualification;
import com.app.HealthNest_bknd_5.model.Slot;
import com.app.HealthNest_bknd_5.model.Doctor;
import com.app.HealthNest_bknd_5.model.Weekday;
import com.app.HealthNest_bknd_5.model.Specialty;
import com.app.HealthNest_bknd_5.model.Prescription;
import com.app.HealthNest_bknd_5.model.Medication;
import com.app.HealthNest_bknd_5.model.Reminder;
import com.app.HealthNest_bknd_5.model.SpecialtyCategory;
import com.app.HealthNest_bknd_5.model.Document;
import com.app.HealthNest_bknd_5.model.Availability;
import com.app.HealthNest_bknd_5.model.Chatroom;
import com.app.HealthNest_bknd_5.model.Patient;
import com.app.HealthNest_bknd_5.model.Review;
import com.app.HealthNest_bknd_5.model.ChatMessage;
import com.app.HealthNest_bknd_5.model.Clinic;
import com.app.HealthNest_bknd_5.model.Appointment;
import com.app.HealthNest_bknd_5.model.Payment;




import com.app.HealthNest_bknd_5.model.complex.Vitals;
import com.app.HealthNest_bknd_5.model.complex.MedicalInformation;
import com.app.HealthNest_bknd_5.model.complex.Address;
import com.app.HealthNest_bknd_5.enums.Gender;
import com.app.HealthNest_bknd_5.enums.DoctorType;
import com.app.HealthNest_bknd_5.enums.AppointmentStatus;
import com.app.HealthNest_bknd_5.enums.PaymentStatus;
import com.app.HealthNest_bknd_5.enums.NotificationType;
import com.app.HealthNest_bknd_5.enums.PrescribedItemType;
import com.app.HealthNest_bknd_5.enums.BookingStatus;
import com.app.HealthNest_bknd_5.enums.BeforeOrAfter;
import com.app.HealthNest_bknd_5.enums.ReminderType;
import com.app.HealthNest_bknd_5.enums.Day;
import com.app.HealthNest_bknd_5.enums.BookingType;
import com.app.HealthNest_bknd_5.enums.PaymentMethod;
import com.app.HealthNest_bknd_5.converter.BookingStatusConverter;
import com.app.HealthNest_bknd_5.converter.PrescribedItemTypeConverter;
import com.app.HealthNest_bknd_5.converter.PaymentMethodConverter;
import com.app.HealthNest_bknd_5.converter.AppointmentStatusConverter;
import com.app.HealthNest_bknd_5.converter.DayConverter;
import com.app.HealthNest_bknd_5.converter.BookingTypeConverter;
import com.app.HealthNest_bknd_5.converter.BeforeOrAfterConverter;
import com.app.HealthNest_bknd_5.converter.ReminderTypeConverter;
import com.app.HealthNest_bknd_5.converter.PaymentStatusConverter;
import com.app.HealthNest_bknd_5.converter.GenderConverter;
import com.app.HealthNest_bknd_5.converter.NotificationTypeConverter;
import com.app.HealthNest_bknd_5.converter.DoctorTypeConverter;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmAction;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmParameter;
import com.sap.olingo.jpa.metadata.core.edm.mapper.extension.ODataAction;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.transaction.Transactional;

@Component
public class JavaActions implements ODataAction {
    private final EntityManager entityManager;

    public JavaActions(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

	
	
}
  
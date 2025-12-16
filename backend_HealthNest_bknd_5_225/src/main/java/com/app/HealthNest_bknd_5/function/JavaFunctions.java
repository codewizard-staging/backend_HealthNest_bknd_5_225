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
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmParameter;
import com.sap.olingo.jpa.metadata.core.edm.mapper.extension.ODataFunction;
import com.app.HealthNest_bknd_5.repository.PrescriptionRepository;
import com.app.HealthNest_bknd_5.repository.AvailabilityRepository;
import com.app.HealthNest_bknd_5.repository.AppointmentRepository;
import com.app.HealthNest_bknd_5.repository.ReminderRepository;
import com.app.HealthNest_bknd_5.repository.SpecialtyCategoryRepository;
import com.app.HealthNest_bknd_5.repository.ChatMessageRepository;
import com.app.HealthNest_bknd_5.repository.ChatroomRepository;
import com.app.HealthNest_bknd_5.repository.PatientRepository;
import com.app.HealthNest_bknd_5.repository.DoctorRepository;
import com.app.HealthNest_bknd_5.repository.ReviewRepository;
import com.app.HealthNest_bknd_5.repository.DocumentRepository;
import com.app.HealthNest_bknd_5.repository.NotificationRepository;
import com.app.HealthNest_bknd_5.repository.SpecialtyRepository;
import com.app.HealthNest_bknd_5.repository.ClinicRepository;
import com.app.HealthNest_bknd_5.repository.WeekdayRepository;
import com.app.HealthNest_bknd_5.repository.QualificationRepository;
import com.app.HealthNest_bknd_5.repository.PaymentRepository;
import com.app.HealthNest_bknd_5.repository.MedicationRepository;
import com.app.HealthNest_bknd_5.repository.SlotRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

@Component
public class JavaFunctions implements ODataFunction {


    
    
}
   

package com.app.HealthNest_bknd_5.model;


import lombok.Data;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;


 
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
import com.app.HealthNest_bknd_5.converter.DurationConverter;
import com.app.HealthNest_bknd_5.converter.UUIDToByteConverter;
import com.app.HealthNest_bknd_5.converter.UUIDToStringConverter;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Date;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.List;
import java.util.Objects;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
import javax.persistence.CascadeType;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.DiscriminatorValue;
import javax.persistence.ElementCollection;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Lob;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmMediaStream;

@Entity(name = "Appointment")
@Table(name = "\"Appointment\"", schema =  "\"healthnest_bknd_5_600\"")
@Data
                        
public class Appointment {
	public Appointment () {   
  }
	  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "\"AppointmentId\"", nullable = true )
  private Long appointmentId;
	  
  @Column(name = "\"Date\"", nullable = true )
  private LocalDate date;  
  
	  
  @Column(name = "\"Notes\"", nullable = true )
  private String notes;
  
	  
  @Column(name = "\"StartTime\"", nullable = true )
  private Time startTime;
  
	  
  @Column(name = "\"Status\"", nullable = true)
  @Enumerated(value = EnumType.ORDINAL)
  @Convert(converter = AppointmentStatusConverter.class)
  private AppointmentStatus status;
  
	  
  @Column(name = "\"Complaints\"", nullable = true )
  private String complaints;
  
	  
  @Column(name = "\"EndTime\"", nullable = true )
  private Time endTime;
  
  
  
  
	
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentBookedBy\"", referencedColumnName = "\"PatientId\"", insertable = false, updatable = false)
	private Patient bookedBy;
	
	@Column(name = "\"AppointmentBookedBy\"")
	private Long appointmentBookedBy;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentConsultedDoctor\"", referencedColumnName = "\"DoctorId\"", insertable = false, updatable = false)
	private Doctor consultedDoctor;
	
	@Column(name = "\"AppointmentConsultedDoctor\"")
	private Long appointmentConsultedDoctor;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentAppointmentReview\"", referencedColumnName = "\"ReviewId\"", insertable = false, updatable = false)
	private Review appointmentReview;
	
	@Column(name = "\"AppointmentAppointmentReview\"")
	private Long appointmentAppointmentReview;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentIssuedPrescription\"", referencedColumnName = "\"PrescriptionId\"", insertable = false, updatable = false)
	private Prescription issuedPrescription;
	
	@Column(name = "\"AppointmentIssuedPrescription\"")
	private Long appointmentIssuedPrescription;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentPaymentDetails\"", referencedColumnName = "\"PaymentId\"", insertable = false, updatable = false)
	private Payment paymentDetails;
	
	@Column(name = "\"AppointmentPaymentDetails\"")
	private Long appointmentPaymentDetails;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentAppointmentChatroom\"", referencedColumnName = "\"ChatroomId\"", insertable = false, updatable = false)
	private Chatroom appointmentChatroom;
	
	@Column(name = "\"AppointmentAppointmentChatroom\"")
	private Long appointmentAppointmentChatroom;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentReferToOtherDoctor\"", referencedColumnName = "\"DoctorId\"", insertable = false, updatable = false)
	private Doctor referToOtherDoctor;
	
	@Column(name = "\"AppointmentReferToOtherDoctor\"")
	private Long appointmentReferToOtherDoctor;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"AppointmentAllotedSlot\"", referencedColumnName = "\"SlotId\"", insertable = false, updatable = false)
	private Slot allotedSlot;
	
	@Column(name = "\"AppointmentAllotedSlot\"")
	private Long appointmentAllotedSlot;
   
	
@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"AppointmentDocuments\"",
            joinColumns = @JoinColumn( name="\"AppointmentId\""),
            inverseJoinColumns = @JoinColumn( name="\"DocId\""), schema = "\"healthnest_bknd_5_600\"")
private List<Document> documents = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"AppointmentReminders\"",
            joinColumns = @JoinColumn( name="\"AppointmentId\""),
            inverseJoinColumns = @JoinColumn( name="\"ReminderId\""), schema = "\"healthnest_bknd_5_600\"")
private List<Reminder> reminders = new ArrayList<>();
  
  
  
  
  
  
  
  
  
  @Override
  public String toString() {
	return "Appointment [" 
  + "AppointmentId= " + appointmentId  + ", " 
  + "Date= " + date  + ", " 
  + "Notes= " + notes  + ", " 
  + "StartTime= " + startTime  + ", " 
  + "Status= " + status  + ", " 
  + "Complaints= " + complaints  + ", " 
  + "EndTime= " + endTime 
 + "]";
	}
	
}

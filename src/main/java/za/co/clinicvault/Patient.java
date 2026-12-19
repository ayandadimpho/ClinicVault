package za.co.clinicvault;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Patient{
    private Long id;
    private String nationalId;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String contactNumber;

    public Patient(String nationalId, LocalDate dateOfBirth){
        this.nationalId = nationalId;
        this.dateOfBirth = dateOfBirth;
    }
}

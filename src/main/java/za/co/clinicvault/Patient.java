package za.co.clinicvault;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Table(name = "patients")
@Entity
public class Patient{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String nationalId;
    private String firstName;
    private String lastName;
    @Column(nullable = false)
    private LocalDate dateOfBirth;
    private String contactNumber;

    public Patient(String nationalId, LocalDate dateOfBirth){
        this.nationalId = nationalId;
        this.dateOfBirth = dateOfBirth;
    }

    protected Patient() {
    }
    
    public Long getId(){
        return idd;
    }

    public String getNationalId(){
        return nationalId;
    }

    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }

    
}

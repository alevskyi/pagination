package com.example.pagination;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "phone_numbers")
@Data
public class PhoneNumber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @ToString.Exclude
    private User user;
    private String countryCode;
    private String phoneNumber;
    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "varchar(255)")
    private PhoneType phoneType;
}

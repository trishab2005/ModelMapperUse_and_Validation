package com.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString

@Entity
@Table(name="studentdata", uniqueConstraints = {
        // Constraint 1: single column (Single unique key)
        @UniqueConstraint(name="uname",columnNames={"sname"}),

        // Constraint 2: multiple columns (Composite unique key)
        @UniqueConstraint(name="u2",columnNames={"scollege","semail"})
})
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="sroll")
    private Long roll;
    @Column(name="sname")
    private String name;
    @Column(name="scollege")
    private String college;
    @Column(name="semail")
    private String email;
    @Column(name="smobile", length =10)
    private String mobile;

    public Student(String name, String college, String email, String mobile) {
        this.name = name;
        this.college = college;
        this.email = email;
        this.mobile = mobile;
    }
}

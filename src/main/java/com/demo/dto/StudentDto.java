package com.demo.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString

public class StudentDto {
    private Long roll;
    private String name;
    private String college;
    private String email;
    private String mobile;
}

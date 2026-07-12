package com.mapping.dto;

import com.mapping.enums.Gender;
import lombok.Data;

import java.util.List;

@Data
public class StudentDTO {
    private int id;
    private String firstname;
    private String lastname;
    private Gender Gender;
    private String city;
    private String state;
    private String mobileNumber;
    private String emailId;
    private List<CourseDTO> courseDTOList;

}

package com.tasksubmissionservice.submissionModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDTO {

    private String id;
    private String fullName;
    private String email;
    //private String password;
    private String role;
    private String mobile;

}

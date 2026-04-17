package com.tasksubmissionservice.submissionModel;


import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "taskSubmission")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TaskSubmission {


    @Id
    private String id;

    private String taskId;

    private String githubLink;

    private String userId;

    private String status = "PENDING";

    private LocalDateTime submissionTime;


}
package com.tasksubmissionservice.service;
import java.util.List;

import com.tasksubmissionservice.submissionModel.TaskSubmission;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Component
public interface SubmissionService {

    TaskSubmission submitTask(String taskId, String githubLink, String userId, String jwt) throws Exception;

    TaskSubmission getTaskSubmissionById(String submissionId) throws Exception;

    List<TaskSubmission> getAllTaskSubmissions();

    List<TaskSubmission> getTaskSubmissionByTaskId(String taskId) ;

    TaskSubmission acceptDeclineSubmission(String id, String status) throws Exception;
}
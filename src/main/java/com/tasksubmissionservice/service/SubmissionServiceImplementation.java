package com.tasksubmissionservice.service;

import java.time.LocalDateTime;
import java.util.List;

import com.tasksubmissionservice.repository.SubRepository;
import com.tasksubmissionservice.submissionModel.TaskSubmission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class SubmissionServiceImplementation implements SubmissionService {

    @Autowired
    private SubRepository subRepository;

    @Autowired
    private TaskService taskService; // Feign client (calls Task microservice)

    @Autowired
    private UserService userService; // Feign client (calls User microservice)

    // ✅ 1. Submit Task
    @Override
    public TaskSubmission submitTask(String taskId, String githubLink, String userId, String jwt) throws Exception {

        // 🔹 Validate user (from User microservice)
        userService.getUserProfileHandler(jwt);

        // 🔹 Validate task exists (from Task microservice)
        taskService.getTaskById(taskId, jwt);

        // 🔹 Create new submission
        TaskSubmission submission = new TaskSubmission();
        submission.setTaskId(taskId);
        submission.setGithubLink(githubLink);
        submission.setUserId(userId);
        submission.setStatus("PENDING");
        submission.setSubmissionTime(LocalDateTime.now());

        // 🔹 Save to DB
        return subRepository.save(submission);
    }

    // ✅ 2. Get submission by ID
    @Override
    public TaskSubmission getTaskSubmissionById(String submissionId) throws Exception {

        return subRepository.findById(submissionId)
                .orElseThrow(() -> new Exception("Submission not found with id: " + submissionId));
    }

    // ✅ 3. Get all submissions
    @Override
    public List<TaskSubmission> getAllTaskSubmissions() {

        return subRepository.findAll();
    }

    // ✅ 4. Get submissions by taskId
    @Override
    public List<TaskSubmission> getTaskSubmissionByTaskId(String taskId) {

        // ❗ You didn’t define this method in repo, so either:
        // Option 1: create it in repo
        // List<TaskSubmission> findByTaskId(String taskId);

        // For now we filter manually:

        List<TaskSubmission> all = subRepository.findAll();

        return all.stream()
                .filter(sub -> sub.getTaskId().equals(taskId))
                .toList();
    }

    // ✅ 5. Accept / Decline submission (MOST IMPORTANT)
    @Override
    public TaskSubmission acceptDeclineSubmission(String id, String status) throws Exception {

        // 🔹 Step 1: Fetch submission
        TaskSubmission submission = subRepository.findById(id)
                .orElseThrow(() -> new Exception("Submission not found"));

        // 🔹 Step 2: Validate status
        if (!status.equalsIgnoreCase("COMPLETE") &&
                !status.equalsIgnoreCase("DECLINED")) {

            throw new Exception("Invalid status. Use COMPLETE or DECLINED");
        }

        // 🔹 Step 3: Update status
        submission.setStatus(status.toUpperCase());

        // 🔹 Step 4: Save updated submission
        TaskSubmission updatedSubmission = subRepository.save(submission);

        // 🔥 Step 5: If accepted → complete task (MICROSERVICE CALL)
//        if (status.equalsIgnoreCase("COMPLETE")) {
//            taskService.completeTask(submission.getTaskId());
//        }

        return updatedSubmission;
    }
}

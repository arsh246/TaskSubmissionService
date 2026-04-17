package com.tasksubmissionservice.repository;


import java.util.List;

import com.tasksubmissionservice.submissionModel.TaskSubmission;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubRepository extends MongoRepository<TaskSubmission,String>{
    //List<TaskSubmission> findByTaskId(String taskId);
}

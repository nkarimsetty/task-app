package com.nikhitha.tasks.mappers;

import com.nikhitha.tasks.domain.dto.TaskDto;
import com.nikhitha.tasks.domain.entities.Task;


public interface TaskMapper {

       Task fromDto(TaskDto taskDto);
        TaskDto toDto(Task task);

}

package com.nikhitha.tasks.mappers;
import com.nikhitha.tasks.domain.dto.TaskListDto;
import com.nikhitha.tasks.domain.entities.TaskList;
public interface TaskListMapper {
    TaskList fromDto(TaskListDto dto);
    TaskListDto toDto(TaskList taskList);
}
package com.portfolio.project.repository;

import com.portfolio.project.model.Project;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository {
    List<Project> findAll();
    Optional<Project> findById(String id);
    Project save(Project project);
}

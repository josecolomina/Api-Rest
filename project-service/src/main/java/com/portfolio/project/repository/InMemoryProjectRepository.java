package com.portfolio.project.repository;

import com.portfolio.project.model.Project;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryProjectRepository implements ProjectRepository {

    private final ConcurrentHashMap<String, Project> storage = new ConcurrentHashMap<>();

    public InMemoryProjectRepository() {
        // Initial seed data
        save(new Project(UUID.randomUUID().toString(), "Portfolio Website", "Personal microservices portfolio", "Completed"));
        save(new Project(UUID.randomUUID().toString(), "E-commerce API", "Spring Boot e-commerce backend", "In Progress"));
        save(new Project(UUID.randomUUID().toString(), "Task Manager", "React + Node.js Task App", "Planned"));
    }

    @Override
    public List<Project> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Project> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Project save(Project project) {
        if (project.getId() == null) {
            project.setId(UUID.randomUUID().toString());
        }
        storage.put(project.getId(), project);
        return project;
    }
}

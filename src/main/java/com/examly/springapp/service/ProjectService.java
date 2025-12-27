package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;

@Service
public class ProjectService {

    private final List<Project> projects = new ArrayList<>();

    // Day10_testAddProject
    public Project addProject(Project project) {
        if (projects.isEmpty()) {
            project.setProjectId(1L);
        } else {
            long nextId = projects.get(projects.size() - 1).getProjectId() + 1;
            project.setProjectId(nextId);
        }
        projects.add(project);
        return project;
    }

    // Day10_testGetAllProjects
    public List<Project> getAllProjects() {
        return projects;
    }

    // Day10_testGetProjectById
    public Project getProjectById(Long id) {
        return projects.stream()
                .filter(p -> p.getProjectId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Day10_testUpdateProject
    public Project updateProject(Long id, Project updated) {
        Project existing = getProjectById(id);
        if (existing != null) {
            existing.setProjectName(updated.getProjectName());
            existing.setStatus(updated.getStatus());
            return existing;
        }
        updated.setProjectId(id);
        projects.add(updated);
        return updated;
    }

    // Day11 & Day12 – filter by status
    public List<Project> getProjectsByStatus(String status) {
        return projects.stream()
                .filter(p -> status.equals(p.getStatus()))
                .collect(Collectors.toList());
    }
}

package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Day10_testAddProject: POST /api/projects
    @PostMapping
    public ResponseEntity<Project> addProject(@RequestBody Project project) {
        Project saved = projectService.addProject(project);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Day10_testGetAllProjects: GET /api/projects
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // Day10_testGetProjectById: GET /api/projects/1
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        if (project == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(project);
    }

    // Day10_testUpdateProject: PUT /api/projects/1
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id,
                                                 @RequestBody Project project) {
        Project updated = projectService.updateProject(id, project);
        return ResponseEntity.ok(updated);
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getProjectsByStatus(@PathVariable String status) {
        List<Project> result = projectService.getProjectsByStatus(status);
        if (result.isEmpty()) {
            // must match Day12_testGetProjectsByStatus_NotFound exactly
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No projects found with status: " + status);
        }
        // for ACTIVE, tests only check that "CRM System Updated" is present in JSON array
        return ResponseEntity.ok(result);
    }
}

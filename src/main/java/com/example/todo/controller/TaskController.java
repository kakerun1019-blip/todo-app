package com.example.todo.controller;

import com.example.todo.entity.Task;
import com.example.todo.entity.User;
import com.example.todo.service.TaskService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(HttpSession session) {
        if (session.getAttribute("loginUser") != null) {
            return "redirect:/tasks";
        }
        return "task/homePage";
    }

    @GetMapping("/tasks")
    public String list(HttpSession session, Model model,
                       @RequestParam(defaultValue = "0") int page) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        int size = 10;
        List<Task> tasks = taskService.findAll(page, size);
        long total = taskService.count();

        model.addAttribute("tasks", tasks);
        model.addAttribute("loginUser", loginUser);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", (int) Math.ceil((double) total / size));

        return "task/list";
    }

    @GetMapping("/tasks/new")
    public String newForm(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") == null) {
            return "redirect:/login";
        }
        model.addAttribute("task", new Task());
        return "task/form";
    }

    @GetMapping("/tasks/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        Task task = taskService.findByIdAndUsername(id, loginUser.getUsername());
        if (task == null) {
            return "redirect:/tasks";
        }

        model.addAttribute("task", task);
        return "task/form";
    }

    @PostMapping("/tasks")
    public String createOrUpdate(@ModelAttribute Task task, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        task.setUsername(loginUser.getUsername());
        taskService.save(task);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/delete/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        taskService.deleteByIdAndUsername(id, loginUser.getUsername());
        return "redirect:/tasks";
    }
}
package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import sample.common.dao.entity.Task;
import sample.service.TaskService;
import jakarta.servlet.http.HttpSession;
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
    public String list(HttpSession session, 
                      @RequestParam(defaultValue = "1") int page, 
                      Model model) {
        
        var loginUser = (sample.common.dao.entity.User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        int pageSize = 10;
        List<Task> tasks = taskService.findByUsername(loginUser.getUsername(), page, pageSize);
        
        int totalTasks = taskService.countByUsername(loginUser.getUsername());
        int totalPages = (int) Math.ceil((double) totalTasks / pageSize);

        model.addAttribute("tasks", tasks);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("pageSize", pageSize);

        return "task/list";
    }

    @GetMapping("/tasks/new")
    public String newForm(HttpSession session, Model model) {
        var loginUser = (sample.common.dao.entity.User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("task", new Task());
        return "task/form";
    }

    @PostMapping("/tasks")
    public String create(HttpSession session, @ModelAttribute Task task) {
        var loginUser = (sample.common.dao.entity.User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        task.setUsername(loginUser.getUsername());
        taskService.save(task);
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/edit/{id}")
    public String editForm(@PathVariable Integer id, HttpSession session, Model model) {
        var loginUser = (sample.common.dao.entity.User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        Task task = taskService.findById(id);
        model.addAttribute("task", task);
        return "task/form";
    }

    @PostMapping("/tasks/update/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute Task task, HttpSession session) {
        var loginUser = (sample.common.dao.entity.User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        task.setId(id);
        task.setUsername(loginUser.getUsername());
        taskService.save(task);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/delete/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        var loginUser = (sample.common.dao.entity.User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }
        taskService.delete(id);
        return "redirect:/tasks";
    }
}
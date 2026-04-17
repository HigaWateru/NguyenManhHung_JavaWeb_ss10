package demo.exam.controller;

import demo.exam.model.TaskItem;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping
public class TaskController {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    List<TaskItem> taskList = new ArrayList<>(Arrays.asList(
            new TaskItem("t001", "Cấu hình gradle", LocalDate.parse("02-02-2026", formatter), "HIGH"),
            new TaskItem("t002", "Cấu hình dự án", LocalDate.parse("03-03-2026", formatter), "HIGH"),
            new TaskItem("t003", "Tạo thư mục", LocalDate.parse("04-04-2026", formatter), "MEDIUM"),
            new TaskItem("t004", "Viết model, controller", LocalDate.parse("05-05-2026", formatter), "LOW")
    ));

    @GetMapping
    public String viewAllTask(Model model) {
        model.addAttribute("taskList", taskList);
        return "task-list";
    }

    @GetMapping("/add-task")
    public String showForm(Model model) {
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }

    @PostMapping("/add-task")
    public String createTask(@ModelAttribute("task") TaskItem taskItem, Model model) {
        taskList.add(taskItem);
        return "redirect:/";
    }
}

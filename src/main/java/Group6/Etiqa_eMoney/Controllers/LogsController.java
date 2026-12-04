package Group6.Etiqa_eMoney.Controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import Group6.Etiqa_eMoney.Domain.Security.MockSecurityLog;
import Group6.Etiqa_eMoney.Domain.Security.SecurityEventType;
import Group6.Etiqa_eMoney.Domain.Security.SecurityLog;


@Controller
public class LogsController {


    @GetMapping("/admin/logs")
    public String showSecurityLogs(Model model, 
                                @RequestParam(required = false) String keyword,
                                @RequestParam(required = false) String eventType,
                                @RequestParam(required = false) String status,
                                @RequestParam(required = false) String from,
                                @RequestParam(required = false) String to) 
    {
        // Filter dummy logs in memory so the UI filter works without a database
        List<SecurityLog> filteredLogs = MockSecurityLog.getLogs().stream()
        .filter(log -> keyword == null || keyword.isBlank()
                || log.getActorEmail().toLowerCase().contains(keyword.toLowerCase())
                || log.getDescription().toLowerCase().contains(keyword.toLowerCase()))
        .filter(log -> eventType == null || eventType.isBlank()
                || log.getEventType().name().equals(eventType))
        .filter(log -> status == null || status.isBlank()
                || log.getStatus().equalsIgnoreCase(status))
        .filter(log -> from == null || from.isBlank()
                || log.getTimestamp().substring(0, 10).compareTo(from) >= 0)
        .filter(log -> to == null || to.isBlank()
                || log.getTimestamp().substring(0, 10).compareTo(to) <= 0)
        .toList();

        model.addAttribute("logs", filteredLogs);
        model.addAttribute("eventTypes", SecurityEventType.values());
        model.addAttribute("statuses", List.of("SUCCESS", "WARNING", "ALERT"));

        // Send back selected values so inputs stay populated
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedEventType", eventType);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("from", from);
        model.addAttribute("to", to);

        return "admin/logs";
    }

    @GetMapping("/admin")
    public String reDirect() {
        return "redirect:/admin/logs";
    }
    
}

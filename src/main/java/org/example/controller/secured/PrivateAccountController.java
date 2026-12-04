package org.example.controller.secured;

import org.example.entity.RecordStatus;
import org.example.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/account")
public class PrivateAccountController {
    private final RecordService recordService;

    @Autowired
    public PrivateAccountController(RecordService recordService) {
        this.recordService = recordService;
    }

    @GetMapping
    public String getMainPage(Model model, @RequestParam(name = "filter", required = false) String filterMode) {
        var records = recordService.findAllRecords(filterMode);
        model.addAttribute("countActive", records.getCountActiveRecords());
        model.addAttribute("countNotActive", records.getCountNotActiveRecords());
        model.addAttribute("records", records.getRecords());
        return "account-page";
    }

    @PostMapping(value = "/add-record")
    public String addRecord(@RequestParam String title) {
        recordService.saveRecord(title);
        return "redirect:/account";
    }

    @PostMapping(value = "/make-record-done")
    public String makeRecordDone(@RequestParam int id,
                                 @RequestParam(name = "filter", required = false) String filterMode) {
        recordService.updateRecordStatus(id, RecordStatus.DONE);
        return "redirect:/account" + ((filterMode != null && filterMode.isBlank()) ? "?filter=" + filterMode : "");
    }

    @PostMapping(value = "/delete-record")
    public String deleteRecord(QueryParameters parameters) {
        recordService.deleteRecord(parameters.getId());
        return "redirect:/account" + ((parameters.getFilter() != null && parameters.getFilter().isBlank()) ? "?filter=" + parameters.getFilter() : "");
    }
}

class QueryParameters {
    private int id;
    private String filter;

    public QueryParameters(String filter, int id) {
        this.filter = filter;
        this.id = id;
    }

    public String getFilter() {
        return filter;
    }

    public int getId() {
        return id;
    }
}

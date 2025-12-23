package com.example.demo.web;

import com.example.demo.domain.Applicant;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProcessStartController {

    private final RuntimeService runtimeService;

    public ProcessStartController(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @PostMapping("/start-approval")
    public ResponseEntity<?> start(@RequestBody StartApprovalRequest req) {

        // --- Build Applicant fact ---
        Applicant applicant = new Applicant();
        applicant.setAge(req.getAge());
        applicant.setIncomeMonthly(req.getIncomeMonthly());
        applicant.setCountry(req.getCountry());
        applicant.setApproved(false);

        // --- Variables passed to Camunda ---
        Map<String, Object> vars = new HashMap<>();
        vars.put("applicant", applicant);
        vars.put("transactions", req.getTransactions());

        var pi = runtimeService.startProcessInstanceByKey("approval", vars);

        Map<String, Object> resp = new HashMap<>();
        resp.put("processInstanceId", pi.getId());
        resp.put("definitionId", pi.getProcessDefinitionId());

        return ResponseEntity.ok(resp);
    }
}

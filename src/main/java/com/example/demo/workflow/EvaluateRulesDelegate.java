package com.example.demo.workflow;

import com.example.demo.domain.Applicant;
import com.example.demo.domain.Transaction;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.drools.core.event.DefaultAgendaEventListener;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component("evaluateRules")
public class EvaluateRulesDelegate implements JavaDelegate {

    private static final Logger log = LoggerFactory.getLogger(EvaluateRulesDelegate.class);
    private final KieContainer kieContainer;

  public EvaluateRulesDelegate(KieContainer kieContainer) {
    this.kieContainer = kieContainer;
  }

  @Override
  public void execute(DelegateExecution execution) {
      Applicant applicant =
              (Applicant) execution.getVariable("applicant");

      List<Transaction> txs =
              (List<Transaction>) execution.getVariable("transactions");

      KieSession session = kieContainer.newKieSession();
      List<String> firedRules = new ArrayList<>();

      session.addEventListener(new DefaultAgendaEventListener() {
          @Override
          public void afterMatchFired(AfterMatchFiredEvent event) {
              String ruleName = event.getMatch().getRule().getName();
              firedRules.add(ruleName);
              System.out.println("Rule fired: " + ruleName);
          }
      });

      session.insert(applicant);

      for (Transaction tx : txs) {
          session.insert(tx);
      }

      session.fireAllRules();
      session.dispose();


      System.out.println("========================================");
      System.out.println(applicant.toString());
      System.out.println("Approval result:" + applicant.isApproved());
      System.out.println("Reason:" + applicant.getReason());
      System.out.println("=========================================");
      System.out.println("\n");

// write back result
      execution.setVariable("approved", applicant.isApproved());
      execution.setVariable("reason", applicant.getReason());
  }
}

package com.example.demo.drools;

import java.io.IOException;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.Message;
import org.kie.api.runtime.KieContainer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

@Configuration
public class DroolsConfig {

  @Bean
  public KieContainer kieContainer() {
    KieServices ks = KieServices.Factory.get();
    var kfs = ks.newKieFileSystem();

    var resolver = new PathMatchingResourcePatternResolver();
    try {
      for (Resource r : resolver.getResources("classpath*:rules/*.drl")) {
        // Write each DRL into the in-memory KieFileSystem
        kfs.write("src/main/resources/rules/" + r.getFilename(),
            ks.getResources().newInputStreamResource(r.getInputStream()));
      }
    } catch (IOException e) {
      throw new RuntimeException("Failed to load DRL files from classpath:rules/*.drl", e);
    }

    KieBuilder kb = ks.newKieBuilder(kfs).buildAll();
    if (kb.getResults().hasMessages(Message.Level.ERROR)) {
      throw new IllegalStateException("Drools build errors: " + kb.getResults());
    }

    return ks.newKieContainer(ks.getRepository().getDefaultReleaseId());
  }
}

package br.com.zubcovsoft.zubia.in.config;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

@Component
public class ReminderJob implements Job {

    @Override
    public void execute(JobExecutionContext context) {

        String title =
                context.getMergedJobDataMap()
                        .getString("title");

        System.out.println(
                "Lembrete: " + title
        );
    }
}
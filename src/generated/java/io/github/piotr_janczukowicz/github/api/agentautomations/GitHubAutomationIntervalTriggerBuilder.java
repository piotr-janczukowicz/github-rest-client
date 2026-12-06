package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationIntervalTriggerBuilder {

    private List<GitHubAutomationIntervalCadence> cadence;
    private Integer hourUtc;
    private Integer dayOfWeek;
    private GitHubAutomationMinuteUtc minuteUtc;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIntervalTriggerBuilder() {}

    public static GitHubAutomationIntervalTriggerBuilder builder() {
        return new GitHubAutomationIntervalTriggerBuilder();
    }

    public static GitHubAutomationIntervalTriggerBuilder builder(final GitHubAutomationIntervalTrigger from) {
        return new GitHubAutomationIntervalTriggerBuilder()
                .cadence(from.cadence())
                .hourUtc(from.hourUtc())
                .dayOfWeek(from.dayOfWeek())
                .minuteUtc(from.minuteUtc())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIntervalTriggerBuilder cadence(final List<GitHubAutomationIntervalCadence> cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitHubAutomationIntervalTriggerBuilder hourUtc(final Integer hourUtc) {
        this.hourUtc = hourUtc;
        return this;
    }

    public GitHubAutomationIntervalTriggerBuilder dayOfWeek(final Integer dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
        return this;
    }

    public GitHubAutomationIntervalTriggerBuilder minuteUtc(final GitHubAutomationMinuteUtc minuteUtc) {
        this.minuteUtc = minuteUtc;
        return this;
    }

    public GitHubAutomationIntervalTriggerBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIntervalTriggerBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIntervalTrigger build() {
        return new GitHubAutomationIntervalTrigger(cadence, hourUtc, dayOfWeek, minuteUtc, writeScope, allowCopilotTriggers);
    }
}

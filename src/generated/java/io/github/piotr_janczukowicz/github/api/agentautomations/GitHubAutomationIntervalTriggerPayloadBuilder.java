package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAutomationIntervalTriggerPayloadBuilder {

    private List<GitHubAutomationIntervalCadenceInput> cadence;
    private Integer hourUtc;
    private Integer dayOfWeek;
    private GitHubAutomationMinuteUtc minuteUtc;
    private GitHubAutomationWriteScope writeScope;
    private Boolean allowCopilotTriggers;

    private GitHubAutomationIntervalTriggerPayloadBuilder() {}

    public static GitHubAutomationIntervalTriggerPayloadBuilder builder() {
        return new GitHubAutomationIntervalTriggerPayloadBuilder();
    }

    public static GitHubAutomationIntervalTriggerPayloadBuilder builder(final GitHubAutomationIntervalTriggerPayload from) {
        return new GitHubAutomationIntervalTriggerPayloadBuilder()
                .cadence(from.cadence())
                .hourUtc(from.hourUtc())
                .dayOfWeek(from.dayOfWeek())
                .minuteUtc(from.minuteUtc())
                .writeScope(from.writeScope())
                .allowCopilotTriggers(from.allowCopilotTriggers());
    }

    public GitHubAutomationIntervalTriggerPayloadBuilder cadence(final List<GitHubAutomationIntervalCadenceInput> cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitHubAutomationIntervalTriggerPayloadBuilder hourUtc(final Integer hourUtc) {
        this.hourUtc = hourUtc;
        return this;
    }

    public GitHubAutomationIntervalTriggerPayloadBuilder dayOfWeek(final Integer dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
        return this;
    }

    public GitHubAutomationIntervalTriggerPayloadBuilder minuteUtc(final GitHubAutomationMinuteUtc minuteUtc) {
        this.minuteUtc = minuteUtc;
        return this;
    }

    public GitHubAutomationIntervalTriggerPayloadBuilder writeScope(final GitHubAutomationWriteScope writeScope) {
        this.writeScope = writeScope;
        return this;
    }

    public GitHubAutomationIntervalTriggerPayloadBuilder allowCopilotTriggers(final Boolean allowCopilotTriggers) {
        this.allowCopilotTriggers = allowCopilotTriggers;
        return this;
    }

    public GitHubAutomationIntervalTriggerPayload build() {
        return new GitHubAutomationIntervalTriggerPayload(cadence, hourUtc, dayOfWeek, minuteUtc, writeScope, allowCopilotTriggers);
    }
}

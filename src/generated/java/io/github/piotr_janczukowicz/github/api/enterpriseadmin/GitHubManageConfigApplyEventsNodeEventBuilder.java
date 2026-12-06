package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubManageConfigApplyEventsNodeEventBuilder {

    private Instant timestamp;
    private String severityText;
    private String body;
    private String eventName;
    private String topology;
    private String hostname;
    private String configRunId;
    private String traceId;
    private String spanId;
    private String spanParentId;
    private Integer spanDepth;

    private GitHubManageConfigApplyEventsNodeEventBuilder() {}

    public static GitHubManageConfigApplyEventsNodeEventBuilder builder() {
        return new GitHubManageConfigApplyEventsNodeEventBuilder();
    }

    public static GitHubManageConfigApplyEventsNodeEventBuilder builder(final GitHubManageConfigApplyEventsNodeEvent from) {
        return new GitHubManageConfigApplyEventsNodeEventBuilder()
                .timestamp(from.timestamp())
                .severityText(from.severityText())
                .body(from.body())
                .eventName(from.eventName())
                .topology(from.topology())
                .hostname(from.hostname())
                .configRunId(from.configRunId())
                .traceId(from.traceId())
                .spanId(from.spanId())
                .spanParentId(from.spanParentId())
                .spanDepth(from.spanDepth());
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder severityText(final String severityText) {
        this.severityText = severityText;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder eventName(final String eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder topology(final String topology) {
        this.topology = topology;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder configRunId(final String configRunId) {
        this.configRunId = configRunId;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder traceId(final String traceId) {
        this.traceId = traceId;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder spanId(final String spanId) {
        this.spanId = spanId;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder spanParentId(final String spanParentId) {
        this.spanParentId = spanParentId;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEventBuilder spanDepth(final Integer spanDepth) {
        this.spanDepth = spanDepth;
        return this;
    }

    public GitHubManageConfigApplyEventsNodeEvent build() {
        return new GitHubManageConfigApplyEventsNodeEvent(timestamp, severityText, body, eventName, topology, hostname, configRunId, traceId, spanId, spanParentId, spanDepth);
    }
}

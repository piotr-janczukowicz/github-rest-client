package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubHookDeliveryBuilder {

    private long id;
    private String guid;
    private Instant deliveredAt;
    private boolean redelivery;
    private double duration;
    private String status;
    private int statusCode;
    private String event;
    private String action;
    private Long installationId;
    private Long repositoryId;
    private Instant throttledAt;
    private String url;
    private GitHubHookDeliveryMessage request;
    private GitHubHookDeliveryResponseMessage response;

    private GitHubHookDeliveryBuilder() {}

    public static GitHubHookDeliveryBuilder builder() {
        return new GitHubHookDeliveryBuilder();
    }

    public static GitHubHookDeliveryBuilder builder(final GitHubHookDelivery from) {
        return new GitHubHookDeliveryBuilder()
                .id(from.id())
                .guid(from.guid())
                .deliveredAt(from.deliveredAt())
                .redelivery(from.redelivery())
                .duration(from.duration())
                .status(from.status())
                .statusCode(from.statusCode())
                .event(from.event())
                .action(from.action())
                .installationId(from.installationId())
                .repositoryId(from.repositoryId())
                .throttledAt(from.throttledAt())
                .url(from.url())
                .request(from.request())
                .response(from.response());
    }

    public GitHubHookDeliveryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubHookDeliveryBuilder guid(final String guid) {
        this.guid = guid;
        return this;
    }

    public GitHubHookDeliveryBuilder deliveredAt(final Instant deliveredAt) {
        this.deliveredAt = deliveredAt;
        return this;
    }

    public GitHubHookDeliveryBuilder redelivery(final boolean redelivery) {
        this.redelivery = redelivery;
        return this;
    }

    public GitHubHookDeliveryBuilder duration(final double duration) {
        this.duration = duration;
        return this;
    }

    public GitHubHookDeliveryBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubHookDeliveryBuilder statusCode(final int statusCode) {
        this.statusCode = statusCode;
        return this;
    }

    public GitHubHookDeliveryBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubHookDeliveryBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubHookDeliveryBuilder installationId(final Long installationId) {
        this.installationId = installationId;
        return this;
    }

    public GitHubHookDeliveryBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubHookDeliveryBuilder throttledAt(final Instant throttledAt) {
        this.throttledAt = throttledAt;
        return this;
    }

    public GitHubHookDeliveryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubHookDeliveryBuilder request(final GitHubHookDeliveryMessage request) {
        this.request = request;
        return this;
    }

    public GitHubHookDeliveryBuilder response(final GitHubHookDeliveryResponseMessage response) {
        this.response = response;
        return this;
    }

    public GitHubHookDelivery build() {
        return new GitHubHookDelivery(id, guid, deliveredAt, redelivery, duration, status, statusCode, event, action, installationId, repositoryId, throttledAt, url, request, response);
    }
}

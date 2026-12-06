package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubHookDeliveryItemBuilder {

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

    private GitHubHookDeliveryItemBuilder() {}

    public static GitHubHookDeliveryItemBuilder builder() {
        return new GitHubHookDeliveryItemBuilder();
    }

    public static GitHubHookDeliveryItemBuilder builder(final GitHubHookDeliveryItem from) {
        return new GitHubHookDeliveryItemBuilder()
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
                .throttledAt(from.throttledAt());
    }

    public GitHubHookDeliveryItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubHookDeliveryItemBuilder guid(final String guid) {
        this.guid = guid;
        return this;
    }

    public GitHubHookDeliveryItemBuilder deliveredAt(final Instant deliveredAt) {
        this.deliveredAt = deliveredAt;
        return this;
    }

    public GitHubHookDeliveryItemBuilder redelivery(final boolean redelivery) {
        this.redelivery = redelivery;
        return this;
    }

    public GitHubHookDeliveryItemBuilder duration(final double duration) {
        this.duration = duration;
        return this;
    }

    public GitHubHookDeliveryItemBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubHookDeliveryItemBuilder statusCode(final int statusCode) {
        this.statusCode = statusCode;
        return this;
    }

    public GitHubHookDeliveryItemBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitHubHookDeliveryItemBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubHookDeliveryItemBuilder installationId(final Long installationId) {
        this.installationId = installationId;
        return this;
    }

    public GitHubHookDeliveryItemBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubHookDeliveryItemBuilder throttledAt(final Instant throttledAt) {
        this.throttledAt = throttledAt;
        return this;
    }

    public GitHubHookDeliveryItem build() {
        return new GitHubHookDeliveryItem(id, guid, deliveredAt, redelivery, duration, status, statusCode, event, action, installationId, repositoryId, throttledAt);
    }
}

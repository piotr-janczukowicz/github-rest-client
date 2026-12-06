package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubAuditLogEventBuilder {

    private Instant timestamp;
    private String action;
    private Boolean active;
    private Boolean activeWas;
    private String actor;
    private Long actorId;
    private GitHubAuditLogEventActorLocation actorLocation;
    private Map<String, Object> data;
    private Long orgId;
    private Long userId;
    private Long businessId;
    private String blockedUser;
    private String business;
    private List<Map<String, Object>> config;
    private List<Map<String, Object>> configWas;
    private String contentType;
    private String operationType;
    private Long createdAt;
    private String deployKeyFingerprint;
    private String documentId;
    private String emoji;
    private List<Map<String, Object>> events;
    private List<Map<String, Object>> eventsWere;
    private String explanation;
    private String fingerprint;
    private Long hookId;
    private Boolean limitedAvailability;
    private String message;
    private String name;
    private String oldUser;
    private String opensshPublicKey;
    private String org;
    private String previousVisibility;
    private Boolean readOnly;
    private String repo;
    private String repository;
    private Boolean repositoryPublic;
    private String targetLogin;
    private String team;
    private Integer transportProtocol;
    private String transportProtocolName;
    private String user;
    private String visibility;

    private GitHubAuditLogEventBuilder() {}

    public static GitHubAuditLogEventBuilder builder() {
        return new GitHubAuditLogEventBuilder();
    }

    public static GitHubAuditLogEventBuilder builder(final GitHubAuditLogEvent from) {
        return new GitHubAuditLogEventBuilder()
                .timestamp(from.timestamp())
                .action(from.action())
                .active(from.active())
                .activeWas(from.activeWas())
                .actor(from.actor())
                .actorId(from.actorId())
                .actorLocation(from.actorLocation())
                .data(from.data())
                .orgId(from.orgId())
                .userId(from.userId())
                .businessId(from.businessId())
                .blockedUser(from.blockedUser())
                .business(from.business())
                .config(from.config())
                .configWas(from.configWas())
                .contentType(from.contentType())
                .operationType(from.operationType())
                .createdAt(from.createdAt())
                .deployKeyFingerprint(from.deployKeyFingerprint())
                .documentId(from.documentId())
                .emoji(from.emoji())
                .events(from.events())
                .eventsWere(from.eventsWere())
                .explanation(from.explanation())
                .fingerprint(from.fingerprint())
                .hookId(from.hookId())
                .limitedAvailability(from.limitedAvailability())
                .message(from.message())
                .name(from.name())
                .oldUser(from.oldUser())
                .opensshPublicKey(from.opensshPublicKey())
                .org(from.org())
                .previousVisibility(from.previousVisibility())
                .readOnly(from.readOnly())
                .repo(from.repo())
                .repository(from.repository())
                .repositoryPublic(from.repositoryPublic())
                .targetLogin(from.targetLogin())
                .team(from.team())
                .transportProtocol(from.transportProtocol())
                .transportProtocolName(from.transportProtocolName())
                .user(from.user())
                .visibility(from.visibility());
    }

    public GitHubAuditLogEventBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubAuditLogEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubAuditLogEventBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubAuditLogEventBuilder activeWas(final Boolean activeWas) {
        this.activeWas = activeWas;
        return this;
    }

    public GitHubAuditLogEventBuilder actor(final String actor) {
        this.actor = actor;
        return this;
    }

    public GitHubAuditLogEventBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubAuditLogEventBuilder actorLocation(final GitHubAuditLogEventActorLocation actorLocation) {
        this.actorLocation = actorLocation;
        return this;
    }

    public GitHubAuditLogEventBuilder data(final Map<String, Object> data) {
        this.data = data;
        return this;
    }

    public GitHubAuditLogEventBuilder orgId(final Long orgId) {
        this.orgId = orgId;
        return this;
    }

    public GitHubAuditLogEventBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitHubAuditLogEventBuilder businessId(final Long businessId) {
        this.businessId = businessId;
        return this;
    }

    public GitHubAuditLogEventBuilder blockedUser(final String blockedUser) {
        this.blockedUser = blockedUser;
        return this;
    }

    public GitHubAuditLogEventBuilder business(final String business) {
        this.business = business;
        return this;
    }

    public GitHubAuditLogEventBuilder config(final List<Map<String, Object>> config) {
        this.config = config;
        return this;
    }

    public GitHubAuditLogEventBuilder configWas(final List<Map<String, Object>> configWas) {
        this.configWas = configWas;
        return this;
    }

    public GitHubAuditLogEventBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubAuditLogEventBuilder operationType(final String operationType) {
        this.operationType = operationType;
        return this;
    }

    public GitHubAuditLogEventBuilder createdAt(final Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubAuditLogEventBuilder deployKeyFingerprint(final String deployKeyFingerprint) {
        this.deployKeyFingerprint = deployKeyFingerprint;
        return this;
    }

    public GitHubAuditLogEventBuilder documentId(final String documentId) {
        this.documentId = documentId;
        return this;
    }

    public GitHubAuditLogEventBuilder emoji(final String emoji) {
        this.emoji = emoji;
        return this;
    }

    public GitHubAuditLogEventBuilder events(final List<Map<String, Object>> events) {
        this.events = events;
        return this;
    }

    public GitHubAuditLogEventBuilder eventsWere(final List<Map<String, Object>> eventsWere) {
        this.eventsWere = eventsWere;
        return this;
    }

    public GitHubAuditLogEventBuilder explanation(final String explanation) {
        this.explanation = explanation;
        return this;
    }

    public GitHubAuditLogEventBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubAuditLogEventBuilder hookId(final Long hookId) {
        this.hookId = hookId;
        return this;
    }

    public GitHubAuditLogEventBuilder limitedAvailability(final Boolean limitedAvailability) {
        this.limitedAvailability = limitedAvailability;
        return this;
    }

    public GitHubAuditLogEventBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubAuditLogEventBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAuditLogEventBuilder oldUser(final String oldUser) {
        this.oldUser = oldUser;
        return this;
    }

    public GitHubAuditLogEventBuilder opensshPublicKey(final String opensshPublicKey) {
        this.opensshPublicKey = opensshPublicKey;
        return this;
    }

    public GitHubAuditLogEventBuilder org(final String org) {
        this.org = org;
        return this;
    }

    public GitHubAuditLogEventBuilder previousVisibility(final String previousVisibility) {
        this.previousVisibility = previousVisibility;
        return this;
    }

    public GitHubAuditLogEventBuilder readOnly(final Boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    public GitHubAuditLogEventBuilder repo(final String repo) {
        this.repo = repo;
        return this;
    }

    public GitHubAuditLogEventBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubAuditLogEventBuilder repositoryPublic(final Boolean repositoryPublic) {
        this.repositoryPublic = repositoryPublic;
        return this;
    }

    public GitHubAuditLogEventBuilder targetLogin(final String targetLogin) {
        this.targetLogin = targetLogin;
        return this;
    }

    public GitHubAuditLogEventBuilder team(final String team) {
        this.team = team;
        return this;
    }

    public GitHubAuditLogEventBuilder transportProtocol(final Integer transportProtocol) {
        this.transportProtocol = transportProtocol;
        return this;
    }

    public GitHubAuditLogEventBuilder transportProtocolName(final String transportProtocolName) {
        this.transportProtocolName = transportProtocolName;
        return this;
    }

    public GitHubAuditLogEventBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubAuditLogEventBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubAuditLogEvent build() {
        return new GitHubAuditLogEvent(timestamp, action, active, activeWas, actor, actorId, actorLocation, data, orgId, userId, businessId, blockedUser, business, config, configWas, contentType, operationType, createdAt, deployKeyFingerprint, documentId, emoji, events, eventsWere, explanation, fingerprint, hookId, limitedAvailability, message, name, oldUser, opensshPublicKey, org, previousVisibility, readOnly, repo, repository, repositoryPublic, targetLogin, team, transportProtocol, transportProtocolName, user, visibility);
    }
}

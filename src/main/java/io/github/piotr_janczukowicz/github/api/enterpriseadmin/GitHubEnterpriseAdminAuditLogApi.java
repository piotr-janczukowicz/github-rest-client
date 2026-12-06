package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuditLogEvent;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class GitHubEnterpriseAdminAuditLogApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate GET_AUDIT_LOG = PathTemplate.of("/enterprises/{enterprise}/audit-log");
    private static final PathTemplate GET_AUDIT_LOG_STREAM_KEY =
            PathTemplate.of("/enterprises/{enterprise}/audit-log/stream-key");
    private static final PathTemplate GET_AUDIT_LOG_STREAMS =
            PathTemplate.of("/enterprises/{enterprise}/audit-log/streams");
    private static final PathTemplate GET_ONE_AUDIT_LOG_STREAM =
            PathTemplate.of("/enterprises/{enterprise}/audit-log/streams/{stream_id}");
    private static final JsonType<List<GitHubAuditLogEvent>> AUDIT_LOG_EVENT_LIST_TYPE =
            JsonTypes.listOf(GitHubAuditLogEvent.class);
    private static final JsonType<List<GitHubGetAuditLogStreamConfigsItem>>
            GET_AUDIT_LOG_STREAM_CONFIGS_ITEM_LIST_TYPE = JsonTypes.listOf(GitHubGetAuditLogStreamConfigsItem.class);
    private static final GitHubListSpec<GitHubAuditLogEvent> AUDIT_LOG_EVENT_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), AUDIT_LOG_EVENT_LIST_TYPE);

    public GitHubEnterpriseAdminAuditLogApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get audit log ({@code GET /enterprises/{enterprise}/audit-log}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(final String enterprise) throws IOException {
        return getAuditLog(enterprise, GitHubGetAuditLogFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * Get audit log ({@code GET /enterprises/{enterprise}/audit-log}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(final String enterprise, final GitHubPageRequest request)
            throws IOException {
        return getAuditLog(enterprise, GitHubGetAuditLogFilter.empty(), request);
    }

    /**
     * Get audit log ({@code GET /enterprises/{enterprise}/audit-log}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(final String enterprise, final GitHubGetAuditLogFilter filter)
            throws IOException {
        return getAuditLog(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * Get audit log ({@code GET /enterprises/{enterprise}/audit-log}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(
            final String enterprise, final GitHubGetAuditLogFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/get-audit-log", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(GET_AUDIT_LOG, filter.toQueryParameters(), request, AUDIT_LOG_EVENT_CURSOR_SPEC, enterprise);
    }

    /**
     * Get audit log stream key ({@code GET /enterprises/{enterprise}/audit-log/stream-key}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAuditLogStreamKey getAuditLogStreamKey(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/get-audit-log-stream-key", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(GET_AUDIT_LOG_STREAM_KEY, enterprise), GitHubAuditLogStreamKey.class);
    }

    /**
     * Get audit log streams ({@code GET /enterprises/{enterprise}/audit-log/streams}).
     *
     * @param enterprise the enterprise
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubGetAuditLogStreamConfigsItem> getAuditLogStreams(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/get-audit-log-streams", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(GET_AUDIT_LOG_STREAMS, enterprise), GET_AUDIT_LOG_STREAM_CONFIGS_ITEM_LIST_TYPE);
    }

    /**
     * Create audit log stream ({@code POST /enterprises/{enterprise}/audit-log/streams}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubGetAuditLogStreamConfig createAuditLogStream(
            final String enterprise, final GitHubCreateAuditLogStreamPayload payload) throws IOException {
        requireFlavor("enterprise-admin/create-audit-log-stream", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(GET_AUDIT_LOG_STREAMS, enterprise), payload), GitHubGetAuditLogStreamConfig.class);
    }

    /**
     * Get one audit log stream ({@code GET /enterprises/{enterprise}/audit-log/streams/{stream_id}}).
     *
     * @param enterprise the enterprise
     * @param streamId the stream id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubGetAuditLogStreamConfig> getOneAuditLogStream(final String enterprise, final long streamId)
            throws IOException {
        requireFlavor("enterprise-admin/get-one-audit-log-stream", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(get(GET_ONE_AUDIT_LOG_STREAM, enterprise, streamId), GitHubGetAuditLogStreamConfig.class);
    }

    /**
     * Update audit log stream ({@code PUT /enterprises/{enterprise}/audit-log/streams/{stream_id}}).
     *
     * @param enterprise the enterprise
     * @param streamId the stream id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubGetAuditLogStreamConfig updateAuditLogStream(
            final String enterprise, final long streamId, final GitHubUpdateAuditLogStreamPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-audit-log-stream", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_ONE_AUDIT_LOG_STREAM, enterprise, streamId), payload),
                GitHubGetAuditLogStreamConfig.class);
    }

    /**
     * Delete audit log stream ({@code DELETE /enterprises/{enterprise}/audit-log/streams/{stream_id}}).
     *
     * @param enterprise the enterprise
     * @param streamId the stream id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void deleteAuditLogStream(final String enterprise, final long streamId) throws IOException {
        requireFlavor("enterprise-admin/delete-audit-log-stream", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_ONE_AUDIT_LOG_STREAM, enterprise, streamId));
    }
}

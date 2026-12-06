package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class GitHubEnterpriseAdminSecurityAdvisoriesApi extends GitHubResourceApi {
    private static final PathTemplate SYNC_ENTERPRISE_INNERSOURCE_VULNERABILIT =
            PathTemplate.of("/enterprises/{enterprise}/innersource-vulnerabilities/sync");
    private static final PathTemplate GET_ENTERPRISE_INNERSOURCE_VULNERABILITY =
            PathTemplate.of("/enterprises/{enterprise}/innersource-vulnerabilities/sync/status/{job_id}");

    public GitHubEnterpriseAdminSecurityAdvisoriesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Sync enterprise innersource vulnerabilities ({@code POST
     * /enterprises/{enterprise}/innersource-vulnerabilities/sync}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubExternalVulnerabilitySyncAccepted syncEnterpriseInnersourceVulnerabilities(
            final String enterprise, final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/sync-enterprise-innersource-vulnerabilities", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(SYNC_ENTERPRISE_INNERSOURCE_VULNERABILIT, enterprise), payload),
                GitHubExternalVulnerabilitySyncAccepted.class);
    }

    /**
     * Get enterprise innersource vulnerability sync status ({@code GET
     * /enterprises/{enterprise}/innersource-vulnerabilities/sync/status/{job_id}}).
     *
     * @param enterprise the enterprise
     * @param jobId the job id
     * @return the answer, one record per success status, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code jobId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult>
            getEnterpriseInnersourceVulnerabilitySyncStatus(final String enterprise, final String jobId)
                    throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-innersource-vulnerability-sync-status", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        requireNotBlank(jobId, "jobId");
        return caller.fetchByStatus(
                get(GET_ENTERPRISE_INNERSOURCE_VULNERABILITY, enterprise, jobId),
                answer -> Optional.of(new GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult.Ok(
                        answer.as(GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponse.class))),
                Map.of(
                        HttpStatus.ACCEPTED,
                                answer -> Optional.of(
                                        new GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult.Accepted(
                                                answer.as(GitHubExternalVulnerabilitySyncStatus.class))),
                        HttpStatus.NOT_FOUND, answer -> Optional.empty()));
    }
}

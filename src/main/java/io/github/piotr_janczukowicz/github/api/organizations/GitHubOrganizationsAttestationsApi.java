package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestations;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestationsBulk;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeleteAttestationsBulkPayload;
import io.github.piotr_janczukowicz.github.api.common.GitHubListAttestationsBulkPayload;
import io.github.piotr_janczukowicz.github.api.common.GitHubListAttestationsFilter;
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
import java.util.Set;

public final class GitHubOrganizationsAttestationsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_ATTESTATIONS_BULK = PathTemplate.of("/orgs/{org}/attestations/bulk-list");
    private static final PathTemplate DELETE_ATTESTATIONS_BULK =
            PathTemplate.of("/orgs/{org}/attestations/delete-request");
    private static final PathTemplate DELETE_ATTESTATIONS_BY_SUBJECT_DIGEST =
            PathTemplate.of("/orgs/{org}/attestations/digest/{+subject_digest}");
    private static final PathTemplate LIST_ATTESTATION_REPOSITORIES =
            PathTemplate.of("/orgs/{org}/attestations/repositories");
    private static final PathTemplate DELETE_ATTESTATIONS_BY_ID =
            PathTemplate.of("/orgs/{org}/attestations/{attestation_id}");
    private static final PathTemplate LIST_ATTESTATIONS = PathTemplate.of("/orgs/{org}/attestations/{+subject_digest}");
    private static final JsonType<List<GitHubAttestationRepository>> ATTESTATION_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubAttestationRepository.class);
    private static final GitHubListSpec<GitHubAttestationRepository> ATTESTATION_REPOSITORY_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), ATTESTATION_REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubAttestation> ATTESTATIONS_CURSOR_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.CURSOR), GitHubAttestations.class, GitHubAttestations::attestations, null);

    public GitHubOrganizationsAttestationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List attestations bulk ({@code POST /orgs/{org}/attestations/bulk-list}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubAttestationsBulk listAttestationsBulk(
            final String org, final GitHubListAttestationsBulkPayload payload) throws IOException {
        return listAttestationsBulk(org, payload, GitHubPageRequest.none());
    }

    /**
     * List attestations bulk ({@code POST /orgs/{org}/attestations/bulk-list}).
     *
     * @param org the org
     * @param payload the request body
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubAttestationsBulk listAttestationsBulk(
            final String org, final GitHubListAttestationsBulkPayload payload, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/list-attestations-bulk", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        requireNonNull(request, PARAM_REQUEST);
        return caller.fetch(
                caller.json(
                        caller.pageParameters(
                                post(LIST_ATTESTATIONS_BULK, org), request, Set.of(GitHubPageRequestKind.CURSOR)),
                        payload),
                GitHubAttestationsBulk.class);
    }

    /**
     * Delete attestations bulk ({@code POST /orgs/{org}/attestations/delete-request}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteAttestationsBulk(final String org, final GitHubDeleteAttestationsBulkPayload payload)
            throws IOException {
        requireFlavor("orgs/delete-attestations-bulk", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(DELETE_ATTESTATIONS_BULK, org), payload));
    }

    /**
     * Delete attestations by subject digest ({@code DELETE /orgs/{org}/attestations/digest/{subject_digest}}).
     *
     * @param org the org
     * @param subjectDigest the subject digest
     * @throws IllegalArgumentException if {@code org} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteAttestationsBySubjectDigest(final String org, final String subjectDigest) throws IOException {
        requireFlavor("orgs/delete-attestations-by-subject-digest", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(subjectDigest, "subjectDigest");
        caller.send(delete(DELETE_ATTESTATIONS_BY_SUBJECT_DIGEST, org, subjectDigest));
    }

    /**
     * List attestation repositories ({@code GET /orgs/{org}/attestations/repositories}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestationRepository> listAttestationRepositories(final String org) throws IOException {
        return listAttestationRepositories(org, GitHubListAttestationsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List attestation repositories ({@code GET /orgs/{org}/attestations/repositories}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestationRepository> listAttestationRepositories(
            final String org, final GitHubPageRequest request) throws IOException {
        return listAttestationRepositories(org, GitHubListAttestationsFilter.empty(), request);
    }

    /**
     * List attestation repositories ({@code GET /orgs/{org}/attestations/repositories}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestationRepository> listAttestationRepositories(
            final String org, final GitHubListAttestationsFilter filter) throws IOException {
        return listAttestationRepositories(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List attestation repositories ({@code GET /orgs/{org}/attestations/repositories}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestationRepository> listAttestationRepositories(
            final String org, final GitHubListAttestationsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/list-attestation-repositories", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ATTESTATION_REPOSITORIES,
                filter.toQueryParameters(),
                request,
                ATTESTATION_REPOSITORY_CURSOR_SPEC,
                org);
    }

    /**
     * Delete attestations by id ({@code DELETE /orgs/{org}/attestations/{attestation_id}}).
     *
     * @param org the org
     * @param attestationId the attestation id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteAttestationsById(final String org, final long attestationId) throws IOException {
        requireFlavor("orgs/delete-attestations-by-id", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(DELETE_ATTESTATIONS_BY_ID, org, attestationId));
    }

    /**
     * List attestations ({@code GET /orgs/{org}/attestations/{subject_digest}}).
     *
     * @param org the org
     * @param subjectDigest the subject digest
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(final String org, final String subjectDigest)
            throws IOException {
        return listAttestations(org, subjectDigest, GitHubListAttestationsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List attestations ({@code GET /orgs/{org}/attestations/{subject_digest}}).
     *
     * @param org the org
     * @param subjectDigest the subject digest
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String org, final String subjectDigest, final GitHubPageRequest request) throws IOException {
        return listAttestations(org, subjectDigest, GitHubListAttestationsFilter.empty(), request);
    }

    /**
     * List attestations ({@code GET /orgs/{org}/attestations/{subject_digest}}).
     *
     * @param org the org
     * @param subjectDigest the subject digest
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String org, final String subjectDigest, final GitHubListAttestationsFilter filter)
            throws IOException {
        return listAttestations(org, subjectDigest, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List attestations ({@code GET /orgs/{org}/attestations/{subject_digest}}).
     *
     * @param org the org
     * @param subjectDigest the subject digest
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String org,
            final String subjectDigest,
            final GitHubListAttestationsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/list-attestations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(subjectDigest, "subjectDigest");
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ATTESTATIONS, filter.toQueryParameters(), request, ATTESTATIONS_CURSOR_SPEC, org, subjectDigest);
    }
}

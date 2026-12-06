package io.github.piotr_janczukowicz.github.api.users;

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
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Set;

public final class GitHubUsersAttestationsApi extends GitHubResourceApi {
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_ATTESTATIONS_BULK =
            PathTemplate.of("/users/{username}/attestations/bulk-list");
    private static final PathTemplate DELETE_ATTESTATIONS_BULK =
            PathTemplate.of("/users/{username}/attestations/delete-request");
    private static final PathTemplate DELETE_ATTESTATIONS_BY_SUBJECT_DIGEST =
            PathTemplate.of("/users/{username}/attestations/digest/{+subject_digest}");
    private static final PathTemplate DELETE_ATTESTATIONS_BY_ID =
            PathTemplate.of("/users/{username}/attestations/{attestation_id}");
    private static final PathTemplate LIST_ATTESTATIONS =
            PathTemplate.of("/users/{username}/attestations/{+subject_digest}");
    private static final GitHubListSpec<GitHubAttestation> ATTESTATIONS_CURSOR_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.CURSOR), GitHubAttestations.class, GitHubAttestations::attestations, null);

    public GitHubUsersAttestationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List attestations bulk ({@code POST /users/{username}/attestations/bulk-list}).
     *
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubAttestationsBulk listAttestationsBulk(
            final String username, final GitHubListAttestationsBulkPayload payload) throws IOException {
        return listAttestationsBulk(username, payload, GitHubPageRequest.none());
    }

    /**
     * List attestations bulk ({@code POST /users/{username}/attestations/bulk-list}).
     *
     * @param username the username
     * @param payload the request body
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubAttestationsBulk listAttestationsBulk(
            final String username, final GitHubListAttestationsBulkPayload payload, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("users/list-attestations-bulk", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, "payload");
        requireNonNull(request, "request");
        return caller.fetch(
                caller.json(
                        caller.pageParameters(
                                post(LIST_ATTESTATIONS_BULK, username), request, Set.of(GitHubPageRequestKind.CURSOR)),
                        payload),
                GitHubAttestationsBulk.class);
    }

    /**
     * Delete attestations bulk ({@code POST /users/{username}/attestations/delete-request}).
     *
     * @param username the username
     * @param payload the request body
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteAttestationsBulk(final String username, final GitHubDeleteAttestationsBulkPayload payload)
            throws IOException {
        requireFlavor("users/delete-attestations-bulk", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(DELETE_ATTESTATIONS_BULK, username), payload));
    }

    /**
     * Delete attestations by subject digest ({@code DELETE /users/{username}/attestations/digest/{subject_digest}}).
     *
     * @param username the username
     * @param subjectDigest the subject digest
     * @throws IllegalArgumentException if {@code username} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteAttestationsBySubjectDigest(final String username, final String subjectDigest)
            throws IOException {
        requireFlavor("users/delete-attestations-by-subject-digest", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(subjectDigest, "subjectDigest");
        caller.send(delete(DELETE_ATTESTATIONS_BY_SUBJECT_DIGEST, username, subjectDigest));
    }

    /**
     * Delete attestations by id ({@code DELETE /users/{username}/attestations/{attestation_id}}).
     *
     * @param username the username
     * @param attestationId the attestation id
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteAttestationsById(final String username, final long attestationId) throws IOException {
        requireFlavor("users/delete-attestations-by-id", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(DELETE_ATTESTATIONS_BY_ID, username, attestationId));
    }

    /**
     * List attestations ({@code GET /users/{username}/attestations/{subject_digest}}).
     *
     * @param username the username
     * @param subjectDigest the subject digest
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(final String username, final String subjectDigest)
            throws IOException {
        return listAttestations(
                username, subjectDigest, GitHubListAttestationsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List attestations ({@code GET /users/{username}/attestations/{subject_digest}}).
     *
     * @param username the username
     * @param subjectDigest the subject digest
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String username, final String subjectDigest, final GitHubPageRequest request) throws IOException {
        return listAttestations(username, subjectDigest, GitHubListAttestationsFilter.empty(), request);
    }

    /**
     * List attestations ({@code GET /users/{username}/attestations/{subject_digest}}).
     *
     * @param username the username
     * @param subjectDigest the subject digest
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String username, final String subjectDigest, final GitHubListAttestationsFilter filter)
            throws IOException {
        return listAttestations(username, subjectDigest, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List attestations ({@code GET /users/{username}/attestations/{subject_digest}}).
     *
     * @param username the username
     * @param subjectDigest the subject digest
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String username,
            final String subjectDigest,
            final GitHubListAttestationsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("users/list-attestations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(subjectDigest, "subjectDigest");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_ATTESTATIONS,
                filter.toQueryParameters(),
                request,
                ATTESTATIONS_CURSOR_SPEC,
                username,
                subjectDigest);
    }
}

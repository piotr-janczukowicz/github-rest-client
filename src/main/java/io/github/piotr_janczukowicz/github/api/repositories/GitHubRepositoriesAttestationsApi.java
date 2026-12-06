package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestation;
import io.github.piotr_janczukowicz.github.api.common.GitHubAttestations;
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

public final class GitHubRepositoriesAttestationsApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_ATTESTATION = PathTemplate.of("/repos/{owner}/{repo}/attestations");
    private static final PathTemplate LIST_ATTESTATIONS =
            PathTemplate.of("/repos/{owner}/{repo}/attestations/{+subject_digest}");
    private static final GitHubListSpec<GitHubAttestation> ATTESTATIONS_CURSOR_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.CURSOR), GitHubAttestations.class, GitHubAttestations::attestations, null);

    public GitHubRepositoriesAttestationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create attestation ({@code POST /repos/{owner}/{repo}/attestations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCreatedAttestation createAttestation(
            final String owner, final String repo, final GitHubCreateAttestationPayload payload) throws IOException {
        requireFlavor("repos/create-attestation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_ATTESTATION, owner, repo), payload), GitHubCreatedAttestation.class);
    }

    /**
     * List attestations ({@code GET /repos/{owner}/{repo}/attestations/{subject_digest}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param subjectDigest the subject digest
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String owner, final String repo, final String subjectDigest) throws IOException {
        return listAttestations(
                owner, repo, subjectDigest, GitHubListAttestationsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List attestations ({@code GET /repos/{owner}/{repo}/attestations/{subject_digest}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param subjectDigest the subject digest
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String owner, final String repo, final String subjectDigest, final GitHubPageRequest request)
            throws IOException {
        return listAttestations(owner, repo, subjectDigest, GitHubListAttestationsFilter.empty(), request);
    }

    /**
     * List attestations ({@code GET /repos/{owner}/{repo}/attestations/{subject_digest}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param subjectDigest the subject digest
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String owner,
            final String repo,
            final String subjectDigest,
            final GitHubListAttestationsFilter filter)
            throws IOException {
        return listAttestations(owner, repo, subjectDigest, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List attestations ({@code GET /repos/{owner}/{repo}/attestations/{subject_digest}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param subjectDigest the subject digest
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code subjectDigest} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubAttestation> listAttestations(
            final String owner,
            final String repo,
            final String subjectDigest,
            final GitHubListAttestationsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("repos/list-attestations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNotBlank(subjectDigest, "subjectDigest");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_ATTESTATIONS,
                filter.toQueryParameters(),
                request,
                ATTESTATIONS_CURSOR_SPEC,
                owner,
                repo,
                subjectDigest);
    }
}

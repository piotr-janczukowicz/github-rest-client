package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubInteractionsOrgsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate GET_RESTRICTIONS_FOR_ORG = PathTemplate.of("/orgs/{org}/interaction-limits");
    private static final PathTemplate GET_PULL_REQUEST_CREATION_CAP_FOR_ORG =
            PathTemplate.of("/orgs/{org}/interaction-limits/pulls/creation-cap");

    public GitHubInteractionsOrgsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get restrictions for org ({@code GET /orgs/{org}/interaction-limits}).
     *
     * @param org the org
     * @return the resource, or empty when GitHub answers with the empty object
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubInteractionLimitResponse> getRestrictionsForOrg(final String org) throws IOException {
        requireFlavor("interactions/get-restrictions-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetchExcept(get(GET_RESTRICTIONS_FOR_ORG, org), GitHubInteractionLimitResponse.class);
    }

    /**
     * Set restrictions for org ({@code PUT /orgs/{org}/interaction-limits}).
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
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubInteractionLimitResponse setRestrictionsForOrg(final String org, final GitHubInteractionLimit payload)
            throws IOException {
        requireFlavor("interactions/set-restrictions-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_RESTRICTIONS_FOR_ORG, org), payload), GitHubInteractionLimitResponse.class);
    }

    /**
     * Remove restrictions for org ({@code DELETE /orgs/{org}/interaction-limits}).
     *
     * @param org the org
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeRestrictionsForOrg(final String org) throws IOException {
        requireFlavor("interactions/remove-restrictions-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_RESTRICTIONS_FOR_ORG, org));
    }

    /**
     * Get pull request creation cap for org ({@code GET /orgs/{org}/interaction-limits/pulls/creation-cap}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPullRequestCreationCap getPullRequestCreationCapForOrg(final String org) throws IOException {
        requireFlavor("interactions/get-pull-request-creation-cap-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_PULL_REQUEST_CREATION_CAP_FOR_ORG, org), GitHubPullRequestCreationCap.class);
    }

    /**
     * Update pull request creation cap for org ({@code PATCH /orgs/{org}/interaction-limits/pulls/creation-cap}).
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
    public GitHubPullRequestCreationCap updatePullRequestCreationCapForOrg(
            final String org, final GitHubUpdatePullRequestCreationCapForOrgPayload payload) throws IOException {
        requireFlavor("interactions/update-pull-request-creation-cap-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_PULL_REQUEST_CREATION_CAP_FOR_ORG, org), payload),
                GitHubPullRequestCreationCap.class);
    }
}

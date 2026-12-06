package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubInteractionsUserApi extends GitHubResourceApi {
    private static final PathTemplate GET_RESTRICTIONS_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/interaction-limits");

    public GitHubInteractionsUserApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get restrictions for authenticated user ({@code GET /user/interaction-limits}).
     *
     * @return the resource, or empty when GitHub answers with the empty object
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubInteractionLimitResponse> getRestrictionsForAuthenticatedUser() throws IOException {
        requireFlavor("interactions/get-restrictions-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        return caller.fetchExcept(get(GET_RESTRICTIONS_FOR_AUTHENTICATED_USER), GitHubInteractionLimitResponse.class);
    }

    /**
     * Set restrictions for authenticated user ({@code PUT /user/interaction-limits}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubInteractionLimitResponse setRestrictionsForAuthenticatedUser(final GitHubInteractionLimit payload)
            throws IOException {
        requireFlavor("interactions/set-restrictions-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_RESTRICTIONS_FOR_AUTHENTICATED_USER), payload),
                GitHubInteractionLimitResponse.class);
    }

    /**
     * Remove restrictions for authenticated user ({@code DELETE /user/interaction-limits}).
     *
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeRestrictionsForAuthenticatedUser() throws IOException {
        requireFlavor("interactions/remove-restrictions-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        caller.send(delete(GET_RESTRICTIONS_FOR_AUTHENTICATED_USER));
    }
}

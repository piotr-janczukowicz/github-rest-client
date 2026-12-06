package io.github.piotr_janczukowicz.github.api.credentials;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubCredentialsApi extends GitHubResourceApi {
    private static final PathTemplate REVOKE = PathTemplate.of("/credentials/revoke");

    public GitHubCredentialsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Revoke ({@code POST /credentials/revoke}).
     *
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void revoke(final GitHubRevokeCredentialsPayload payload) throws IOException {
        requireFlavor("credentials/revoke", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(REVOKE), payload));
    }
}

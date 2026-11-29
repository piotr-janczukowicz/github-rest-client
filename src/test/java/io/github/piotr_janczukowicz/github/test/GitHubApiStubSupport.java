package io.github.piotr_janczukowicz.github.test;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.CONTENT_TYPE;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubClientConfiguration;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.internal.DefaultGitHubClient;
import io.github.piotr_janczukowicz.github.json.GitHubJsonCodecs;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.http.transport.HttpTransports;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import java.nio.charset.StandardCharsets;

/** Clients and canned answers for the generated {@code *ApiIntegrationTest} classes, over a {@link StubHttpServer}. */
public final class GitHubApiStubSupport {

    private GitHubApiStubSupport() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * The JSON that the client sends for {@code value}, to compare with the body the server received.
     *
     * @param value the object that was sent
     * @return its JSON text
     */
    public static String json(final Object value) {
        return new String(GitHubJsonCodecs.defaults().encode(value), StandardCharsets.UTF_8);
    }

    /**
     * A client that talks to {@code server}, for the API and for uploads.
     *
     * @param server the stub server
     * @return the client; close it when the test is done
     */
    public static GitHubClient client(final StubHttpServer server) {
        return DefaultGitHubClient.builder(
                        HttpTransports.create(),
                        GitHubClientConfiguration.builder()
                                .baseUri(server.baseUri())
                                .uploadsUri(server.baseUri())
                                .build(),
                        AuthenticationProviders.bearer("token"))
                .userAgent("github-test/1.0")
                .build();
    }

    /**
     * A GitHub Enterprise Server client of release 3.22 whose API base is {@code /api/v3/} of {@code server}, which
     * also has the management console.
     *
     * @param server the stub server
     * @return the client; close it when the test is done
     */
    public static GitHubClient ghesClient(final StubHttpServer server) {
        return DefaultGitHubClient.builder(
                        HttpTransports.create(),
                        GitHubClientConfiguration.builder()
                                .baseUri(server.uri("/api/v3/"))
                                .flavor(GitHubFlavor.GHES)
                                .ghesVersion(new GhesVersion(3, 22))
                                .build(),
                        AuthenticationProviders.bearer("token"))
                .userAgent("github-test/1.0")
                .build();
    }

    /**
     * The base URL of {@code server} without a trailing slash, to build absolute links such as a {@code Link} header.
     *
     * @param server the stub server
     * @return the base URL
     */
    public static String baseUrl(final StubHttpServer server) {
        final String base = server.baseUri().toString();
        return base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
    }

    /**
     * A {@code 200} answer with a JSON body.
     *
     * @param body the JSON text
     * @return the answer
     */
    public static StubHttpServer.StubResponse okJson(final String body) {
        return status(200).header(CONTENT_TYPE, "application/json").body(body.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * A {@code 204} answer.
     *
     * @return the answer
     */
    public static StubHttpServer.StubResponse noContent() {
        return status(204);
    }

    /**
     * A {@code 404} answer.
     *
     * @return the answer
     */
    public static StubHttpServer.StubResponse notFound() {
        return status(404);
    }
}

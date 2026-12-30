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

public final class GitHubApiStubSupport {

    private GitHubApiStubSupport() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static String json(final Object value) {
        return new String(GitHubJsonCodecs.defaults().encode(value), StandardCharsets.UTF_8);
    }

    public static GitHubClient client(final StubHttpServer server) {
        return DefaultGitHubClient.builder(
                        HttpTransports.create(),
                        GitHubClientConfiguration.builder()
                                .settings(s -> s.baseUri(server.baseUri()))
                                .uploadsUri(server.baseUri())
                                .build(),
                        AuthenticationProviders.bearer("token"))
                .userAgent("github-test/1.0")
                .build();
    }

    public static GitHubClient ghesClient(final StubHttpServer server) {
        return DefaultGitHubClient.builder(
                        HttpTransports.create(),
                        GitHubClientConfiguration.builder()
                                .settings(s -> s.baseUri(server.uri("/api/v3/")))
                                .flavor(GitHubFlavor.GHES)
                                .ghesVersion(new GhesVersion(3, 22))
                                .build(),
                        AuthenticationProviders.bearer("token"))
                .userAgent("github-test/1.0")
                .build();
    }

    public static String baseUrl(final StubHttpServer server) {
        final String base = server.baseUri().toString();
        return base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
    }

    public static StubHttpServer.StubResponse okJson(final String body) {
        return status(200).header(CONTENT_TYPE, "application/json").body(body.getBytes(StandardCharsets.UTF_8));
    }

    public static StubHttpServer.StubResponse noContent() {
        return status(204);
    }

    public static StubHttpServer.StubResponse notFound() {
        return status(404);
    }
}

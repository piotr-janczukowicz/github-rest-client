package io.github.piotr_janczukowicz.test;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubClientConfiguration;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.internal.DefaultGitHubClient;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProvider;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.pagination.PaginationConfiguration;

public final class TestGitHubClients {

    private TestGitHubClients() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubClient raw(final HttpTransport transport) {
        return raw(transport, TestClients.configuration(TestClients.GITHUB_BASE));
    }

    public static GitHubClient flavored(final HttpTransport transport, final GitHubFlavor flavor) {
        if (flavor == GitHubFlavor.GHES) {
            return ghes(transport, GhesVersion.supported().getLast());
        }
        return raw(
                transport,
                TestClients.configurationBuilder(TestClients.GITHUB_BASE)
                        .flavor(flavor)
                        .build());
    }

    public static GitHubClient ghes(final HttpTransport transport, final GhesVersion version) {
        return ghes(transport, TestClients.configuration(TestHosts.GHES), version);
    }

    public static GitHubClient ghes(
            final HttpTransport transport, final GitHubClientConfiguration configuration, final GhesVersion version) {
        return raw(
                transport,
                copyOf(configuration)
                        .flavor(GitHubFlavor.GHES)
                        .ghesVersion(version)
                        .build());
    }

    public static GitHubClient raw(final HttpTransport transport, final GitHubClientConfiguration configuration) {
        return raw(transport, configuration, TestClients.auth());
    }

    public static GitHubClient raw(
            final HttpTransport transport,
            final GitHubClientConfiguration configuration,
            final AuthenticationProvider auth) {
        return DefaultGitHubClient.builder(transport, configuration, auth)
                .userAgent(TestClients.USER_AGENT)
                .build();
    }

    public static GitHubClient raw(
            final HttpTransport transport,
            final GitHubClientConfiguration configuration,
            final PaginationConfiguration pagination) {
        return raw(transport, copyOf(configuration).pagination(pagination).build());
    }

    private static GitHubClientConfiguration.Builder copyOf(final GitHubClientConfiguration configuration) {
        return GitHubClientConfiguration.builder()
                .baseUri(configuration.baseUri())
                .defaultHeaders(configuration.defaultHeaders())
                .transport(seed -> configuration.transport().toBuilder())
                .retry(configuration.retry())
                .mutationInterval(configuration.mutationInterval())
                .conditionalCache(configuration.conditionalCache())
                .rateLimitListener(configuration.rateLimitListener())
                .callObserver(configuration.callObserver())
                .allowInsecureHttp(configuration.allowInsecureHttp())
                .flavor(configuration.flavor().orElse(null))
                .ghesVersion(configuration.ghesVersion().orElse(null))
                .pagination(configuration.pagination())
                .uploadsUri(configuration.uploadsUri().orElse(null));
    }
}

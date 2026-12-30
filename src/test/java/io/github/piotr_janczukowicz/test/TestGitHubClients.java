package io.github.piotr_janczukowicz.test;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubClientConfiguration;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.internal.DefaultGitHubClient;
import io.github.piotr_janczukowicz.http.client.ServiceClientSettings;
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
                new GitHubClientConfiguration(
                        configuration.settings(),
                        configuration.rateLimitListener(),
                        GitHubFlavor.GHES,
                        version,
                        configuration.uploadsUri()));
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
        final ServiceClientSettings settings = configuration.settings();
        return raw(
                transport,
                new GitHubClientConfiguration(
                        new ServiceClientSettings(
                                settings.baseUri(),
                                settings.defaultHeaders(),
                                settings.transport(),
                                settings.retry(),
                                settings.mutationInterval(),
                                settings.conditionalCache(),
                                settings.callObserver(),
                                settings.allowInsecureHttp(),
                                pagination),
                        configuration.rateLimitListener(),
                        configuration.flavor(),
                        configuration.ghesVersion(),
                        configuration.uploadsUri()));
    }
}

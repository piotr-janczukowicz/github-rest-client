package io.github.piotr_janczukowicz.github.test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.TestClients;
import io.github.piotr_janczukowicz.test.TestGitHubClients;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.mockito.ArgumentCaptor;

public final class GitHubApiTestClients {

    private GitHubApiTestClients() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCaller caller(final HttpTransport transport) {
        return GitHubCaller.of(TestGitHubClients.raw(transport));
    }

    public static GitHubCaller caller(final HttpTransport transport, final GitHubFlavor flavor) {
        return GitHubCaller.of(TestGitHubClients.flavored(transport, flavor));
    }

    public static GitHubCaller caller(final HttpTransport transport, final GhesVersion version) {
        return GitHubCaller.of(TestGitHubClients.ghes(transport, version));
    }

    public static GitHubCaller consoleCaller(final HttpTransport transport) {
        return GitHubCaller.of(TestGitHubClients.ghes(
                transport,
                TestClients.configuration(URI.create("https://ghes.example.test/api/v3/")),
                new GhesVersion(3, 22)));
    }

    public static HttpRequest singleRequest(final HttpTransport transport) throws IOException {
        final ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).execute(captor.capture());
        return captor.getValue();
    }

    public static String line(final HttpRequest request) {
        return request.method() + " " + request.uri().getRawPath();
    }

    public static String bodyText(final HttpRequest request) {
        return request.mapBody(bytes -> new String(bytes, StandardCharsets.UTF_8), () -> "");
    }

    public static void verifyNoRequest(final HttpTransport transport) throws IOException {
        verify(transport, never()).execute(any());
    }
}

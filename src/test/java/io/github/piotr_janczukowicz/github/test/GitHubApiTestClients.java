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

/**
 * Callers over a mocked {@link HttpTransport} for the generated {@code *ApiTest} classes. The client talks to
 * {@code https://api.github.com/}, has no retry and no flavor unless one is given.
 */
public final class GitHubApiTestClients {

    private GitHubApiTestClients() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * A caller over {@code transport} whose client allows every operation.
     *
     * @param transport the transport that answers
     * @return the caller
     */
    public static GitHubCaller caller(final HttpTransport transport) {
        return GitHubCaller.of(TestGitHubClients.raw(transport));
    }

    /**
     * A caller over {@code transport} whose client is limited to the operations of {@code flavor}.
     *
     * @param transport the transport that answers
     * @param flavor the flavor of the client
     * @return the caller
     */
    public static GitHubCaller caller(final HttpTransport transport, final GitHubFlavor flavor) {
        return GitHubCaller.of(TestGitHubClients.flavored(transport, flavor));
    }

    /**
     * A caller over {@code transport} whose client is a GitHub Enterprise Server client of {@code version}.
     *
     * @param transport the transport that answers
     * @param version the release of the server
     * @return the caller
     */
    public static GitHubCaller caller(final HttpTransport transport, final GhesVersion version) {
        return GitHubCaller.of(TestGitHubClients.ghes(transport, version));
    }

    /**
     * A caller over {@code transport} whose client is a GitHub Enterprise Server 3.22 client of
     * {@code https://ghes.example.test/api/v3/}, the one that has a management console.
     *
     * @param transport the transport that answers
     * @return the caller
     */
    public static GitHubCaller consoleCaller(final HttpTransport transport) {
        return GitHubCaller.of(TestGitHubClients.ghes(
                transport,
                TestClients.configuration(URI.create("https://ghes.example.test/api/v3/")),
                new GhesVersion(3, 22)));
    }

    /**
     * The one request that the transport received.
     *
     * @param transport the mocked transport
     * @return the request
     * @throws IOException never; the signature follows {@code HttpTransport.execute}
     */
    public static HttpRequest singleRequest(final HttpTransport transport) throws IOException {
        final ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).execute(captor.capture());
        return captor.getValue();
    }

    /**
     * The method and the encoded path of a request, for example {@code GET /repos/octo/hello/issues}.
     *
     * @param request the request
     * @return the line
     */
    public static String line(final HttpRequest request) {
        return request.method() + " " + request.uri().getRawPath();
    }

    /**
     * The body of a request as text, or an empty text when it has none.
     *
     * @param request the request
     * @return the text
     */
    public static String bodyText(final HttpRequest request) {
        return request.mapBody(bytes -> new String(bytes, StandardCharsets.UTF_8), () -> "");
    }

    /**
     * Verifies that the transport was never asked to send anything.
     *
     * @param transport the mocked transport
     * @throws IOException never; the signature follows {@code HttpTransport.execute}
     */
    public static void verifyNoRequest(final HttpTransport transport) throws IOException {
        verify(transport, never()).execute(any());
    }
}

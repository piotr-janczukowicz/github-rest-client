package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubUsersBlockingApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubUsersBlockingApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubUsersBlockingApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubUsersBlockingApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubUsersBlockingApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listBlockedByAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/blocks",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/user/blocks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listBlockedByAuthenticatedUser().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/user/blocks", 2);
    }

    @Test
    void checkBlocked_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/user/blocks/username", 200);

        final boolean exists = call(api -> api.checkBlocked("username"));

        assertThat(exists).isTrue();
    }

    @Test
    void block_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/user/blocks/username", GitHubApiStubSupport.noContent());

        run(api -> api.block("username"));

        HTTP.verifyRequested(PUT, "/user/blocks/username");
        HTTP.verifyAbsentBody(PUT, "/user/blocks/username");
    }

    @Test
    void block_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/user/blocks/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersBlockingApi> request = api -> api.block("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/user/blocks/username");
    }

    @Test
    void unblock_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/user/blocks/username", GitHubApiStubSupport.noContent());

        run(api -> api.unblock("username"));

        HTTP.verifyRequested(DELETE, "/user/blocks/username");
        HTTP.verifyAbsentBody(DELETE, "/user/blocks/username");
    }

    @Test
    void unblock_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/user/blocks/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubUsersBlockingApi> request = api -> api.unblock("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/user/blocks/username");
    }
}

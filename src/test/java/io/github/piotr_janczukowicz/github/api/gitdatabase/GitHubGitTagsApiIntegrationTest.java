package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubGitTagsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGitTagsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGitTagsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/git/tags",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitTag.class, "git-tag.json")));

        final GitHubGitTag result =
                call(api -> api.createTag("owner", "repo", GitDatabaseCatalogFixtures.createTagPayload()));

        assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitTag());
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/tags");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/git/tags",
                GitHubApiStubSupport.json(GitDatabaseCatalogFixtures.createTagPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/git/tags", "Content-Type", "application/json");
    }

    @Test
    void createTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/git/tags", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGitTagsApi, Object> request =
                api -> api.createTag("owner", "repo", GitDatabaseCatalogFixtures.createTagPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/tags");
    }

    @Test
    void getTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/git/tags/tag_sha",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitTag.class, "git-tag.json")));

        final Optional<GitHubGitTag> result = call(api -> api.getTag("owner", "repo", "tag_sha"));

        assertThat(result).contains(GitDatabaseCatalogFixtures.gitTag());
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/tags/tag_sha");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/git/tags/tag_sha");
    }

    @Test
    void getTag_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/git/tags/tag_sha", GitHubApiStubSupport.notFound());

        final Optional<GitHubGitTag> result = call(api -> api.getTag("owner", "repo", "tag_sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/tags/tag_sha");
    }
}

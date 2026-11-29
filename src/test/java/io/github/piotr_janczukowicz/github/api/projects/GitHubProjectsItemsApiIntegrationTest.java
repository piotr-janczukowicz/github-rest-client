package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubProjectsItemsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubProjectsItemsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubProjectsItemsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubProjectsItemsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubProjectsItemsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listItemsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/projectsV2/3000000000/items",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/projectsV2/3000000000/items?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final List<GitHubProjectItem> items =
                call(api -> api.listItemsForOrg("org", 3_000_000_000L).all());

        assertThat(items).containsExactly(ProjectsCatalogFixtures.projectItem(), ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000/items", 2);
    }

    @Test
    void addItemForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/projectsV2/3000000000/items",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result =
                call(api -> api.addItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/items");
        HTTP.verifyBody(
                POST,
                "/orgs/org/projectsV2/3000000000/items",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.addProjectItemPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/projectsV2/3000000000/items", "Content-Type", "application/json");
    }

    @Test
    void addItemForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/projectsV2/3000000000/items", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsItemsApi, Object> request =
                api -> api.addItemForOrg("org", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/projectsV2/3000000000/items");
    }

    @Test
    void getOrgItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/projectsV2/3000000000/items/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final Optional<GitHubProjectItem> result = call(api -> api.getOrgItem("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000/items/3000000000");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/projectsV2/3000000000/items/3000000000", "fields");
        HTTP.verifyAbsentBody(GET, "/orgs/org/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void getOrgItem_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubProjectItem> result = call(api -> api.getOrgItem("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void updateItemForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/projectsV2/3000000000/items/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final GitHubProjectItem result = call(api -> api.updateItemForOrg(
                "org", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.updateProjectItemPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(PATCH, "/orgs/org/projectsV2/3000000000/items/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/projectsV2/3000000000/items/3000000000",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.updateProjectItemPayload()));
        HTTP.verifyHeader(
                PATCH, "/orgs/org/projectsV2/3000000000/items/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateItemForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsItemsApi, Object> request = api -> api.updateItemForOrg(
                "org", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.updateProjectItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void deleteItemForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteItemForOrg("org", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/projectsV2/3000000000/items/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void deleteItemForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubProjectsItemsApi> request =
                api -> api.deleteItemForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void listViewItemsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/projectsV2/3000000000/views/3000000000/items",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/projectsV2/3000000000/views/3000000000/items?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final List<GitHubProjectItem> items = call(api ->
                api.listViewItemsForOrg("org", 3_000_000_000L, 3_000_000_000L).all());

        assertThat(items).containsExactly(ProjectsCatalogFixtures.projectItem(), ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(GET, "/orgs/org/projectsV2/3000000000/views/3000000000/items", 2);
    }

    @Test
    void listItemsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/projectsV2/3000000000/items",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/users/username/projectsV2/3000000000/items?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final List<GitHubProjectItem> items =
                call(api -> api.listItemsForUser("username", 3_000_000_000L).all());

        assertThat(items).containsExactly(ProjectsCatalogFixtures.projectItem(), ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000/items", 2);
    }

    @Test
    void addItemForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/users/username/projectsV2/3000000000/items",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubProjectItemSimple.class, "project-item-simple.json")));

        final GitHubProjectItemSimple result = call(
                api -> api.addItemForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItemSimple());
        HTTP.verifyRequested(POST, "/users/username/projectsV2/3000000000/items");
        HTTP.verifyBody(
                POST,
                "/users/username/projectsV2/3000000000/items",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.addProjectItemPayload()));
        HTTP.verifyHeader(POST, "/users/username/projectsV2/3000000000/items", "Content-Type", "application/json");
    }

    @Test
    void addItemForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/users/username/projectsV2/3000000000/items", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsItemsApi, Object> request =
                api -> api.addItemForUser("username", 3_000_000_000L, ProjectsCatalogFixtures.addProjectItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/users/username/projectsV2/3000000000/items");
    }

    @Test
    void getUserItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/projectsV2/3000000000/items/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final Optional<GitHubProjectItem> result =
                call(api -> api.getUserItem("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000/items/3000000000");
        HTTP.verifyNoQueryParam(GET, "/users/username/projectsV2/3000000000/items/3000000000", "fields");
        HTTP.verifyAbsentBody(GET, "/users/username/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void getUserItem_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubProjectItem> result =
                call(api -> api.getUserItem("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void updateItemForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/users/username/projectsV2/3000000000/items/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubProjectItem.class, "project-item.json")));

        final GitHubProjectItem result = call(api -> api.updateItemForUser(
                "username", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.updateProjectItemPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(PATCH, "/users/username/projectsV2/3000000000/items/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/users/username/projectsV2/3000000000/items/3000000000",
                GitHubApiStubSupport.json(ProjectsCatalogFixtures.updateProjectItemPayload()));
        HTTP.verifyHeader(
                PATCH, "/users/username/projectsV2/3000000000/items/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateItemForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/users/username/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubProjectsItemsApi, Object> request = api -> api.updateItemForUser(
                "username", 3_000_000_000L, 3_000_000_000L, ProjectsCatalogFixtures.updateProjectItemPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/users/username/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void deleteItemForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteItemForUser("username", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/users/username/projectsV2/3000000000/items/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/users/username/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void deleteItemForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/projectsV2/3000000000/items/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubProjectsItemsApi> request =
                api -> api.deleteItemForUser("username", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/projectsV2/3000000000/items/3000000000");
    }

    @Test
    void listViewItemsForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/projectsV2/3000000000/views/3000000000/items",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/users/username/projectsV2/3000000000/views/3000000000/items?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubProjectItem.class, "project-item.json") + "]"));

        final List<GitHubProjectItem> items =
                call(api -> api.listViewItemsForUser("username", 3_000_000_000L, 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(ProjectsCatalogFixtures.projectItem(), ProjectsCatalogFixtures.projectItem());
        HTTP.verifyRequested(GET, "/users/username/projectsV2/3000000000/views/3000000000/items", 2);
    }
}

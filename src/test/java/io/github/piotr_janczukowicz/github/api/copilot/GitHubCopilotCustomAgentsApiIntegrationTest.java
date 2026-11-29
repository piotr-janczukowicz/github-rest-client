package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotCustomAgentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotCustomAgentsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotCustomAgentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCopilotCustomAgentsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCopilotCustomAgentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getCopilotCustomAgentsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/custom-agents",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubGetCopilotCustomAgentsForEnterpriseResponse.class,
                                "get-copilot-custom-agents-for-enterprise-response.json"))
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/copilot/custom-agents?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetCopilotCustomAgentsForEnterpriseResponse.class,
                        "get-copilot-custom-agents-for-enterprise-response.json")));

        final List<GitHubCopilotCustomAgent> items = call(
                api -> api.getCopilotCustomAgentsForEnterprise("enterprise").all());

        final List<GitHubCopilotCustomAgent> once = CopilotCatalogFixtures.getCopilotCustomAgentsForEnterpriseResponse()
                .customAgents();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/custom-agents", 2);
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/custom-agents/source",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse.class,
                        "get-copilot-custom-agents-source-for-enterprise-response.json")));

        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse result =
                call(api -> api.getCopilotCustomAgentsSourceForEnterprise("enterprise"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponse());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/custom-agents/source");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/custom-agents/source");
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/custom-agents/source", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCustomAgentsApi, Object> request =
                api -> api.getCopilotCustomAgentsSourceForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/custom-agents/source");
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/copilot/custom-agents/source",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse.class,
                        "set-copilot-custom-agents-source-for-enterprise-response.json")));

        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse result =
                call(api -> api.setCopilotCustomAgentsSourceForEnterprise(
                        "enterprise", CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponse());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/custom-agents/source");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/copilot/custom-agents/source",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/copilot/custom-agents/source", "Content-Type", "application/json");
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/copilot/custom-agents/source", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCustomAgentsApi, Object> request =
                api -> api.setCopilotCustomAgentsSourceForEnterprise(
                        "enterprise", CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/custom-agents/source");
    }

    @Test
    void deleteCopilotCustomAgentsSourceForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/copilot/custom-agents/source", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCopilotCustomAgentsSourceForEnterprise("enterprise"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/custom-agents/source");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/copilot/custom-agents/source");
    }

    @Test
    void deleteCopilotCustomAgentsSourceForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/copilot/custom-agents/source", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotCustomAgentsApi> request =
                api -> api.deleteCopilotCustomAgentsSourceForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/copilot/custom-agents/source");
    }
}

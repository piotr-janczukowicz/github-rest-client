package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDelivery;
import io.github.piotr_janczukowicz.github.api.common.GitHubHookDeliveryItem;
import io.github.piotr_janczukowicz.github.api.common.GitHubListWebhookDeliveriesFilter;
import io.github.piotr_janczukowicz.github.api.common.GitHubUpdateWebhookConfigForRepoPayload;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubDeliveryCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubRepositoriesWebhooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubRepositoriesWebhooksApi api() {
        return new GitHubRepositoriesWebhooksApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubRepositoriesWebhooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listWebhooks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubHook.class, "hook.json") + "]"));

        final GitHubPage<GitHubHook> page = api().listWebhooks("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.hook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/hooks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWebhooks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubHook.class, "hook.json") + "]"));

        final GitHubPage<GitHubHook> page = api().listWebhooks("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(RepositoriesCatalogFixtures.hook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/hooks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWebhooks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWebhooks("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWebhooks_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listWebhooks("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWebhooks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWebhooks(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubHook.class, "hook.json")));

        final GitHubHook result =
                api().createWebhook("owner", "repo", RepositoriesCatalogFixtures.createWebhookPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.hook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/hooks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createWebhook("owner", "repo", RepositoriesCatalogFixtures.createWebhookPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createWebhook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWebhook("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWebhook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();
        final GitHubCreateWebhookPayload payload = RepositoriesCatalogFixtures.createWebhookPayload();

        final Throwable thrown = catchThrowable(() -> api.createWebhook(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWebhookWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubHook.class, "hook.json")));

        final GitHubHook result = api().createWebhook("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.hook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/hooks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createWebhookWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWebhook("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWebhookWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWebhook(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubHook.class, "hook.json")));

        final Optional<GitHubHook> result = api().getWebhook("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(RepositoriesCatalogFixtures.hook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/hooks/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWebhook_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubHook> result = api().getWebhook("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWebhook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWebhook(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWebhook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubHook.class, "hook.json")));

        final GitHubHook result = api().updateWebhook(
                        "owner", "repo", 3_000_000_000L, RepositoriesCatalogFixtures.updateWebhookPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(RepositoriesCatalogFixtures.hook());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo/hooks/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"config\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWebhook(
                        "owner", "repo", 3_000_000_000L, RepositoriesCatalogFixtures.updateWebhookPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateWebhook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWebhook("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWebhook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();
        final GitHubUpdateWebhookPayload payload = RepositoriesCatalogFixtures.updateWebhookPayload();

        final Throwable thrown = catchThrowable(() -> api.updateWebhook(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWebhook("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/hooks/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteWebhook("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWebhook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWebhook(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWebhookConfigForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final Optional<GitHubWebhookConfig> result = api().getWebhookConfigForRepo("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.webhookConfig());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/hooks/3000000000/config");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWebhookConfigForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubWebhookConfig> result = api().getWebhookConfigForRepo("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWebhookConfigForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWebhookConfigForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWebhookConfigForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = api().updateWebhookConfigForRepo(
                        "owner", "repo", 3_000_000_000L, CommonCatalogFixtures.updateWebhookConfigForRepoPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/hooks/3000000000/config");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"url\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWebhookConfigForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateWebhookConfigForRepo(
                        "owner", "repo", 3_000_000_000L, CommonCatalogFixtures.updateWebhookConfigForRepoPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateWebhookConfigForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateWebhookConfigForRepo("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWebhookConfigForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();
        final GitHubUpdateWebhookConfigForRepoPayload payload =
                CommonCatalogFixtures.updateWebhookConfigForRepoPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateWebhookConfigForRepo(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWebhookConfigForRepoWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWebhookConfig.class, "webhook-config.json")));

        final GitHubWebhookConfig result = api().updateWebhookConfigForRepo("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookConfig());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/hooks/3000000000/config");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWebhookConfigForRepoWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateWebhookConfigForRepo("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWebhookConfigForRepoWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWebhookConfigForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page = api().listWebhookDeliveries("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/hooks/3000000000/deliveries");
        });
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page = api().listWebhookDeliveries(
                        "owner", "repo", 3_000_000_000L, CommonCatalogFixtures.listWebhookDeliveriesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/hooks/3000000000/deliveries");
            softly.assertThat(request.uri()).hasParameter("status", "success");
        });
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page =
                api().listWebhookDeliveries("owner", "repo", 3_000_000_000L, GitHubDeliveryCursorRequest.of("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/hooks/3000000000/deliveries");
            softly.assertThat(request.uri()).hasParameter("cursor", "c");
        });
    }

    @Test
    void listWebhookDeliveries_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubHookDeliveryItem.class, "hook-delivery-item.json") + "]"));

        final GitHubPage<GitHubHookDeliveryItem> page = api().listWebhookDeliveries(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        CommonCatalogFixtures.listWebhookDeliveriesFilter(),
                        GitHubDeliveryCursorRequest.of("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.hookDeliveryItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/hooks/3000000000/deliveries");
            softly.assertThat(request.uri()).hasParameter("cursor", "c");
            softly.assertThat(request.uri()).hasParameter("status", "success");
        });
    }

    @Test
    void listWebhookDeliveries_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listWebhookDeliveries("owner", "repo", 3_000_000_000L, (GitHubListWebhookDeliveriesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWebhookDeliveries_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWebhookDeliveries("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWebhookDeliveries_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown =
                catchThrowable(() -> api.listWebhookDeliveries("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWebhookDeliveries_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWebhookDeliveries(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWebhookDelivery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubHookDelivery.class, "hook-delivery.json")));

        final Optional<GitHubHookDelivery> result =
                api().getWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.hookDelivery());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/hooks/3000000000/deliveries/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWebhookDelivery_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubHookDelivery> result =
                api().getWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWebhookDelivery_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getWebhookDelivery(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void redeliverWebhookDelivery_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().redeliverWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/hooks/3000000000/deliveries/3000000000/attempts");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void redeliverWebhookDelivery_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().redeliverWebhookDelivery("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void redeliverWebhookDelivery_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.redeliverWebhookDelivery(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pingWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().pingWebhook("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/hooks/3000000000/pings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void pingWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pingWebhook("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void pingWebhook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pingWebhook(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void testPushWebhook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().testPushWebhook("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/hooks/3000000000/tests");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void testPushWebhook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().testPushWebhook("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void testPushWebhook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubRepositoriesWebhooksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.testPushWebhook(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}

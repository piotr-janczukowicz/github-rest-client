package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class GitHubEnterpriseAdminTokenInventoryApi extends GitHubResourceApi {
    private static final String SINCE_2026_09_29 = "2026-09-29";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate LIST_ENTERPRISE_TOKEN_INVENTORY =
            PathTemplate.of("/enterprises/{enterprise}/credentials");
    private static final PathTemplate CREATE_ENTERPRISE_TOKEN_INVENTORY_EXPORT =
            PathTemplate.of("/enterprises/{enterprise}/credentials/exports");
    private static final PathTemplate GET_ENTERPRISE_TOKEN_INVENTORY_EXPORT =
            PathTemplate.of("/enterprises/{enterprise}/credentials/exports/{export_id}");
    private static final PathTemplate GET_ENTERPRISE_TOKEN_INVENTORY_ITEM =
            PathTemplate.of("/enterprises/{enterprise}/credentials/{inventory_id}");
    private static final JsonType<List<GitHubEnterpriseTokenInventoryItem>> ENTERPRISE_TOKEN_INVENTORY_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubEnterpriseTokenInventoryItem.class);
    private static final GitHubListSpec<GitHubEnterpriseTokenInventoryItem>
            ENTERPRISE_TOKEN_INVENTORY_ITEM_CURSOR_SPEC = GitHubListSpec.array(
                    Set.of(GitHubPageRequestKind.CURSOR), ENTERPRISE_TOKEN_INVENTORY_ITEM_LIST_TYPE);

    public GitHubEnterpriseAdminTokenInventoryApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List enterprise token inventory ({@code GET /enterprises/{enterprise}/credentials}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2026_09_29)
    public GitHubPage<GitHubEnterpriseTokenInventoryItem> listEnterpriseTokenInventory(final String enterprise)
            throws IOException {
        return listEnterpriseTokenInventory(
                enterprise, GitHubListEnterpriseTokenInventoryFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List enterprise token inventory ({@code GET /enterprises/{enterprise}/credentials}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2026_09_29)
    public GitHubPage<GitHubEnterpriseTokenInventoryItem> listEnterpriseTokenInventory(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listEnterpriseTokenInventory(enterprise, GitHubListEnterpriseTokenInventoryFilter.empty(), request);
    }

    /**
     * List enterprise token inventory ({@code GET /enterprises/{enterprise}/credentials}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2026_09_29)
    public GitHubPage<GitHubEnterpriseTokenInventoryItem> listEnterpriseTokenInventory(
            final String enterprise, final GitHubListEnterpriseTokenInventoryFilter filter) throws IOException {
        return listEnterpriseTokenInventory(enterprise, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List enterprise token inventory ({@code GET /enterprises/{enterprise}/credentials}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2026_09_29)
    public GitHubPage<GitHubEnterpriseTokenInventoryItem> listEnterpriseTokenInventory(
            final String enterprise,
            final GitHubListEnterpriseTokenInventoryFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-enterprise-token-inventory", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_ENTERPRISE_TOKEN_INVENTORY,
                filter.toQueryParameters(),
                request,
                ENTERPRISE_TOKEN_INVENTORY_ITEM_CURSOR_SPEC,
                enterprise);
    }

    /**
     * Create enterprise token inventory export ({@code POST /enterprises/{enterprise}/credentials/exports}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubEnterpriseTokenInventoryExport createEnterpriseTokenInventoryExport(
            final String enterprise, final GitHubCreateEnterpriseTokenInventoryExportPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/create-enterprise-token-inventory-export", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_ENTERPRISE_TOKEN_INVENTORY_EXPORT, enterprise), payload),
                GitHubEnterpriseTokenInventoryExport.class);
    }

    /**
     * Create enterprise token inventory export ({@code POST /enterprises/{enterprise}/credentials/exports}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubEnterpriseTokenInventoryExport createEnterpriseTokenInventoryExport(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/create-enterprise-token-inventory-export", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                post(CREATE_ENTERPRISE_TOKEN_INVENTORY_EXPORT, enterprise), GitHubEnterpriseTokenInventoryExport.class);
    }

    /**
     * Get enterprise token inventory export ({@code GET /enterprises/{enterprise}/credentials/exports/{export_id}}).
     *
     * <p>When GitHub redirects, use {@link #getEnterpriseTokenInventoryExportLocation} for the location.
     *
     * @param enterprise the enterprise
     * @param exportId the export id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code exportId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubEnterpriseTokenInventoryExport> getEnterpriseTokenInventoryExport(
            final String enterprise, final String exportId) throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-token-inventory-export", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(exportId, "exportId");
        return caller.find(
                get(GET_ENTERPRISE_TOKEN_INVENTORY_EXPORT, enterprise, exportId),
                GitHubEnterpriseTokenInventoryExport.class);
    }

    /**
     * Get enterprise token inventory export location ({@code GET
     * /enterprises/{enterprise}/credentials/exports/{export_id}}).
     *
     * @param enterprise the enterprise
     * @param exportId the export id
     * @return the location when GitHub redirects, or empty when it answers with the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code exportId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<URI> getEnterpriseTokenInventoryExportLocation(final String enterprise, final String exportId)
            throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-token-inventory-export", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(exportId, "exportId");
        return caller.findLocation(get(GET_ENTERPRISE_TOKEN_INVENTORY_EXPORT, enterprise, exportId));
    }

    /**
     * Get enterprise token inventory item ({@code GET /enterprises/{enterprise}/credentials/{inventory_id}}).
     *
     * @param enterprise the enterprise
     * @param inventoryId the inventory id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code inventoryId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors(GitHubFlavor.GHEC)
    @Deprecated(since = SINCE_2026_09_29)
    public Optional<GitHubEnterpriseTokenInventoryItem> getEnterpriseTokenInventoryItem(
            final String enterprise, final String inventoryId) throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-token-inventory-item", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(inventoryId, "inventoryId");
        return caller.find(
                get(GET_ENTERPRISE_TOKEN_INVENTORY_ITEM, enterprise, inventoryId),
                GitHubEnterpriseTokenInventoryItem.class);
    }
}

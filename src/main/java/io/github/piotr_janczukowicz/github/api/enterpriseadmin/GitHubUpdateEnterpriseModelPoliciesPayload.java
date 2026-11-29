package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateEnterpriseModelPoliciesPayload(
        @Nullable GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability defaultAvailability,
        @Nullable List<GitHubUpdateEnterpriseModelPoliciesPayloadModel> models) {
    public GitHubUpdateEnterpriseModelPoliciesPayload {
        models = ListUtils.copy(models);
        if (defaultAvailability == null && models == null) {
            throw new IllegalArgumentException("at least one of defaultAvailability or models is required");
        }
    }
}

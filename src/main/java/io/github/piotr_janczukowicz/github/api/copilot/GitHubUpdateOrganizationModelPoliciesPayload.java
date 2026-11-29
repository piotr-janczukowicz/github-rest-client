package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.rejectEmpty;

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
public record GitHubUpdateOrganizationModelPoliciesPayload(
        @Nullable GitHubUpdateOrganizationModelPoliciesDefaultAvailability defaultAvailability,
        @Nullable List<GitHubUpdateOrganizationModelPoliciesModel> models) {
    public GitHubUpdateOrganizationModelPoliciesPayload {
        models = ListUtils.copy(rejectEmpty(models, "models"));
        if (defaultAvailability == null && models == null) {
            throw new IllegalArgumentException("at least one of defaultAvailability or models is required");
        }
    }
}

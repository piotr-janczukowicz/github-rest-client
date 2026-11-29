package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageSetMaintenancePayload(
        boolean enabled,
        @Nullable String uuid,
        @Nullable Instant when,
        @Nullable List<String> ipExceptionList,
        @Nullable String maintenanceModeMessage) {
    public GitHubManageSetMaintenancePayload {
        ipExceptionList = ListUtils.copy(ipExceptionList);
    }
}

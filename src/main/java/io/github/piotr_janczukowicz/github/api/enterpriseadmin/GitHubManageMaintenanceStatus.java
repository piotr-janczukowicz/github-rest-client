package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageMaintenanceStatus(
        @Nullable String hostname,
        @Nullable String uuid,
        @Nullable GitHubManageMaintenanceStatusStatus status,
        @Nullable Instant scheduledTime,
        @Nullable List<GitHubManageMaintenanceStatusConnectionService> connectionServices,
        @Nullable Boolean canUnsetMaintenance,
        @Nullable List<String> ipExceptionList,
        @Nullable String maintenanceModeMessage) {}

package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubServerStatisticsPackagesEcosystem(
        @Nullable GitHubServerStatisticsPackagesEcosystemName name,
        @Nullable GitHubServerStatisticsPackagesEcosystemEnabled enabled,
        @Nullable Integer publishedPackagesCount,
        @Nullable Integer privatePackagesCount,
        @Nullable Integer publicPackagesCount,
        @Nullable Integer internalPackagesCount,
        @Nullable Integer userPackagesCount,
        @Nullable Integer organizationPackagesCount,
        @Nullable Integer dailyDownloadCount,
        @Nullable Integer dailyUpdateCount,
        @Nullable Integer dailyDeleteCount,
        @Nullable Integer dailyCreateCount) {}

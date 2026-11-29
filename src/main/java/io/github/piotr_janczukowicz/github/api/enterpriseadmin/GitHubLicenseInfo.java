package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLicenseInfo(
        @Nullable GitHubLicenseInfoSeats seats,
        @Nullable Integer seatsUsed,
        @Nullable GitHubLicenseInfoSeatsAvailable seatsAvailable,
        @Nullable String kind,
        @Nullable Integer daysUntilExpiration,
        @Nullable String expireAt) {}

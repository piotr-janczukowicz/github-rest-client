package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubLicenseInfoSeatsAvailableUnknown(
        @JsonValue Object value) implements GitHubLicenseInfoSeatsAvailable {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubLicenseInfoSeatsAvailableUnknown {
        requireNonNull(value, "value");
    }
}

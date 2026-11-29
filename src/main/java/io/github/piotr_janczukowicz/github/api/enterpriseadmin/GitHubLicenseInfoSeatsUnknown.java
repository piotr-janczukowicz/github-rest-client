package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubLicenseInfoSeatsUnknown(@JsonValue Object value) implements GitHubLicenseInfoSeats {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubLicenseInfoSeatsUnknown {
        requireNonNull(value, "value");
    }
}

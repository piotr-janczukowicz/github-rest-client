package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;

@Flavors(GitHubFlavor.GHES)
@ValueUnion(
        string = GitHubLicenseInfoSeatsAvailable.Text.class,
        integer = GitHubLicenseInfoSeatsAvailable.IntegerValue.class,
        unknown = GitHubLicenseInfoSeatsAvailableUnknown.class)
public sealed interface GitHubLicenseInfoSeatsAvailable
        permits GitHubLicenseInfoSeatsAvailable.Text,
                GitHubLicenseInfoSeatsAvailable.IntegerValue,
                GitHubLicenseInfoSeatsAvailableUnknown {

    static GitHubLicenseInfoSeatsAvailable of(final String value) {
        return new Text(value);
    }

    static GitHubLicenseInfoSeatsAvailable of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitHubLicenseInfoSeatsAvailable {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubLicenseInfoSeatsAvailable {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}

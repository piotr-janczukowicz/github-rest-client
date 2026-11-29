package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;

@Flavors(GitHubFlavor.GHES)
@ValueUnion(
        string = GitHubLicenseInfoSeats.Text.class,
        integer = GitHubLicenseInfoSeats.IntegerValue.class,
        unknown = GitHubLicenseInfoSeatsUnknown.class)
public sealed interface GitHubLicenseInfoSeats
        permits GitHubLicenseInfoSeats.Text, GitHubLicenseInfoSeats.IntegerValue, GitHubLicenseInfoSeatsUnknown {

    static GitHubLicenseInfoSeats of(final String value) {
        return new Text(value);
    }

    static GitHubLicenseInfoSeats of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitHubLicenseInfoSeats {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitHubLicenseInfoSeats {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}

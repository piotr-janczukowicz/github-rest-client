package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;

@Flavors(GitHubFlavor.GHEC)
@ValueUnion(
        string = GitHubGrantCredentialAuthorizationsCredentialId.Text.class,
        integer = GitHubGrantCredentialAuthorizationsCredentialId.IntegerValue.class)
public sealed interface GitHubGrantCredentialAuthorizationsCredentialId {

    static GitHubGrantCredentialAuthorizationsCredentialId of(final long value) {
        return new IntegerValue(value);
    }

    static GitHubGrantCredentialAuthorizationsCredentialId of(final String value) {
        return new Text(value);
    }

    record IntegerValue(@JsonValue long value) implements GitHubGrantCredentialAuthorizationsCredentialId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue String value) implements GitHubGrantCredentialAuthorizationsCredentialId {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}

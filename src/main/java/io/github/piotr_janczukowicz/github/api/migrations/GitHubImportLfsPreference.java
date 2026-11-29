package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.ValueUnion;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@ValueUnion(
        string = GitHubImportLfsPreference.Text.class,
        flag = GitHubImportLfsPreference.Flag.class,
        unknown = GitHubImportLfsPreferenceUnknown.class)
@Deprecated
public sealed interface GitHubImportLfsPreference
        permits GitHubImportLfsPreference.Flag, GitHubImportLfsPreference.Text, GitHubImportLfsPreferenceUnknown {

    static GitHubImportLfsPreference of(final boolean value) {
        return new Flag(value);
    }

    static GitHubImportLfsPreference of(final GitHubImportLfsPreferenceText value) {
        return new Text(value);
    }

    record Flag(@JsonValue boolean value) implements GitHubImportLfsPreference {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Text(@JsonValue GitHubImportLfsPreferenceText value) implements GitHubImportLfsPreference {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}

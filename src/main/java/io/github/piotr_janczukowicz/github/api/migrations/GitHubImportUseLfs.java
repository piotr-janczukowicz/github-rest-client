package io.github.piotr_janczukowicz.github.api.migrations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@Deprecated
public enum GitHubImportUseLfs {
    OPT_IN("opt_in"),
    OPT_OUT("opt_out");

    private static final EnumUtils.ValueIndex<GitHubImportUseLfs> VALUE_INDEX =
            EnumUtils.index(GitHubImportUseLfs.class, GitHubImportUseLfs::value);

    private final String value;

    GitHubImportUseLfs(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubImportUseLfs of(final String value) {
        return VALUE_INDEX.require(value, "import use lfs");
    }
}

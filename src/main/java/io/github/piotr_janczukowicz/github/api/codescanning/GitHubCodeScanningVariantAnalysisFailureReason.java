package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCodeScanningVariantAnalysisFailureReason {
    NO_REPOS_QUERIED("no_repos_queried"),
    ACTIONS_WORKFLOW_RUN_FAILED("actions_workflow_run_failed"),
    INTERNAL_ERROR("internal_error"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningVariantAnalysisFailureReason> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCodeScanningVariantAnalysisFailureReason.class,
                    GitHubCodeScanningVariantAnalysisFailureReason::value);

    private final String value;

    GitHubCodeScanningVariantAnalysisFailureReason(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubCodeScanningVariantAnalysisFailureReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

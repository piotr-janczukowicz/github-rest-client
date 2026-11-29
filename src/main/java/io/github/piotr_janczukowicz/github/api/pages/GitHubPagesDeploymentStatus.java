package io.github.piotr_janczukowicz.github.api.pages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPagesDeploymentStatus {
    DEPLOYMENT_IN_PROGRESS("deployment_in_progress"),
    SYNCING_FILES("syncing_files"),
    FINISHED_FILE_SYNC("finished_file_sync"),
    UPDATING_PAGES("updating_pages"),
    PURGING_CDN("purging_cdn"),
    DEPLOYMENT_CANCELLED("deployment_cancelled"),
    DEPLOYMENT_FAILED("deployment_failed"),
    DEPLOYMENT_CONTENT_FAILED("deployment_content_failed"),
    DEPLOYMENT_ATTEMPT_ERROR("deployment_attempt_error"),
    DEPLOYMENT_LOST("deployment_lost"),
    SUCCEED("succeed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPagesDeploymentStatus> VALUE_INDEX =
            EnumUtils.index(GitHubPagesDeploymentStatus.class, GitHubPagesDeploymentStatus::value);

    private final String value;

    GitHubPagesDeploymentStatus(final String value) {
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
    public static GitHubPagesDeploymentStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

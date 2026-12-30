package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependabotAlertWithRepositoryReachabilityReason {
    UNKNOWN("unknown"),
    UNAVAILABLE_UNSUPPORTED_ECOSYSTEM("unavailable_unsupported_ecosystem"),
    UNAVAILABLE_ANALYSIS_TIMED_OUT("unavailable_analysis_timed_out"),
    POTENTIALLY_REACHABLE_INVALID_MANIFEST_PATH("potentially_reachable_invalid_manifest_path"),
    POTENTIALLY_REACHABLE_MISSING_VULNERABLE_FUNCTION_ANNOTATION(
            "potentially_reachable_missing_vulnerable_function_annotation"),
    POTENTIALLY_REACHABLE_DEPENDENCY_NOT_FOUND("potentially_reachable_dependency_not_found"),
    POTENTIALLY_REACHABLE_DEPENDENCY_ANALYSIS_INCOMPLETE("potentially_reachable_dependency_analysis_incomplete"),
    POTENTIALLY_REACHABLE_REPOSITORY_ANALYSIS_INCOMPLETE("potentially_reachable_repository_analysis_incomplete"),
    POTENTIALLY_REACHABLE_CALL_FOUND_OUTSIDE_MANIFEST_SCOPE("potentially_reachable_call_found_outside_manifest_scope"),
    POTENTIALLY_REACHABLE_UNCLASSIFIED_ANALYSIS_STATE("potentially_reachable_unclassified_analysis_state"),
    REACHABLE_VULNERABLE_FUNCTION_CALLED("reachable_vulnerable_function_called"),
    UNREACHABLE_VULNERABLE_FUNCTION_NOT_CALLED("unreachable_vulnerable_function_not_called"),
    POTENTIALLY_REACHABLE_UNRESOLVED_DYNAMIC_CALL("potentially_reachable_unresolved_dynamic_call"),
    POTENTIALLY_REACHABLE_VULNERABILITY_NOT_REVIEWABLE("potentially_reachable_vulnerability_not_reviewable"),
    POTENTIALLY_REACHABLE_MINIFIED_FILES_FUNCTION("potentially_reachable_minified_files_function"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDependabotAlertWithRepositoryReachabilityReason> VALUE_INDEX =
            EnumUtils.index(
                    GitHubDependabotAlertWithRepositoryReachabilityReason.class,
                    GitHubDependabotAlertWithRepositoryReachabilityReason::value);

    private final String value;

    GitHubDependabotAlertWithRepositoryReachabilityReason(final String value) {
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
    public static GitHubDependabotAlertWithRepositoryReachabilityReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

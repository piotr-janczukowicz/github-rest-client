package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListInstallationsForAuthenticatedUserPage(int totalCount, List<GitHubInstallation> installations) {
    public GitHubListInstallationsForAuthenticatedUserPage {
        requireNonNull(installations, "installations");
    }
}

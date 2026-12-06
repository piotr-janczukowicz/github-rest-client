package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateSocialAccountsPayload(List<String> accountUrls) {
    public GitHubUpdateSocialAccountsPayload {
        accountUrls = ListUtils.copyOf(accountUrls, "accountUrls");
    }
}

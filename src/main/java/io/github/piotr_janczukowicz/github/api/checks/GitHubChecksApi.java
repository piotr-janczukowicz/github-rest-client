package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubChecksApi {

    private final LazyValue<GitHubChecksRunsApi> runs;
    private final LazyValue<GitHubChecksSuitesApi> suites;

    public GitHubChecksApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.runs = new LazyValue<>(() -> new GitHubChecksRunsApi(caller));
        this.suites = new LazyValue<>(() -> new GitHubChecksSuitesApi(caller));
    }

    public GitHubChecksRunsApi runs() {
        return runs.get();
    }

    public GitHubChecksSuitesApi suites() {
        return suites.get();
    }
}

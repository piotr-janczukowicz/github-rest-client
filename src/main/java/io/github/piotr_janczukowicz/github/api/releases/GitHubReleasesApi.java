package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubReleasesApi {

    private final LazyValue<GitHubReleaseApi> release;
    private final LazyValue<GitHubReleasesAssetsApi> assets;

    public GitHubReleasesApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.release = new LazyValue<>(() -> new GitHubReleaseApi(caller));
        this.assets = new LazyValue<>(() -> new GitHubReleasesAssetsApi(caller));
    }

    public GitHubReleaseApi release() {
        return release.get();
    }

    public GitHubReleasesAssetsApi assets() {
        return assets.get();
    }
}

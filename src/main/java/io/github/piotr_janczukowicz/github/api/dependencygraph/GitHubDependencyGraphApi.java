package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubDependencyGraphApi {

    private final LazyValue<GitHubDependencyGraphDependencyReviewApi> dependencyReview;
    private final LazyValue<GitHubDependencyGraphDependencySubmissionApi> dependencySubmission;
    private final LazyValue<GitHubDependencyGraphLicenseComplianceApi> licenseCompliance;
    private final LazyValue<GitHubDependencyGraphSbomsApi> sboms;

    public GitHubDependencyGraphApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.dependencyReview = new LazyValue<>(() -> new GitHubDependencyGraphDependencyReviewApi(caller));
        this.dependencySubmission = new LazyValue<>(() -> new GitHubDependencyGraphDependencySubmissionApi(caller));
        this.licenseCompliance = new LazyValue<>(() -> new GitHubDependencyGraphLicenseComplianceApi(caller));
        this.sboms = new LazyValue<>(() -> new GitHubDependencyGraphSbomsApi(caller));
    }

    public GitHubDependencyGraphDependencyReviewApi dependencyReview() {
        return dependencyReview.get();
    }

    public GitHubDependencyGraphDependencySubmissionApi dependencySubmission() {
        return dependencySubmission.get();
    }

    public GitHubDependencyGraphLicenseComplianceApi licenseCompliance() {
        return licenseCompliance.get();
    }

    public GitHubDependencyGraphSbomsApi sboms() {
        return sboms.get();
    }
}

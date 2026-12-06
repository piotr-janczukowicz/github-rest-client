package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder {

    private String repositoryNwo;
    private long backfillResourcesAdded;
    private long backfillResourcesProcessed;
    private long backfillResourcesFailed;
    private long backfillResourcesEligible;
    private long backfillResourcesAcknowledged;
    private long liveUpdateResourcesAdded;
    private long liveUpdateResourcesProcessed;
    private long liveUpdateResourcesEligible;
    private long liveUpdateResourcesAcknowledged;
    private long liveUpdateResourcesFailed;
    private boolean allResourcesSent;
    private boolean initialGitPushComplete;
    private boolean repositoryLocked;

    private GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder builder(final GitHubLiveMigrationDetailsTargetStateRepositoryProgress from) {
        return new GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder()
                .repositoryNwo(from.repositoryNwo())
                .backfillResourcesAdded(from.backfillResourcesAdded())
                .backfillResourcesProcessed(from.backfillResourcesProcessed())
                .backfillResourcesFailed(from.backfillResourcesFailed())
                .backfillResourcesEligible(from.backfillResourcesEligible())
                .backfillResourcesAcknowledged(from.backfillResourcesAcknowledged())
                .liveUpdateResourcesAdded(from.liveUpdateResourcesAdded())
                .liveUpdateResourcesProcessed(from.liveUpdateResourcesProcessed())
                .liveUpdateResourcesEligible(from.liveUpdateResourcesEligible())
                .liveUpdateResourcesAcknowledged(from.liveUpdateResourcesAcknowledged())
                .liveUpdateResourcesFailed(from.liveUpdateResourcesFailed())
                .allResourcesSent(from.allResourcesSent())
                .initialGitPushComplete(from.initialGitPushComplete())
                .repositoryLocked(from.repositoryLocked());
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder repositoryNwo(final String repositoryNwo) {
        this.repositoryNwo = repositoryNwo;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder backfillResourcesAdded(final long backfillResourcesAdded) {
        this.backfillResourcesAdded = backfillResourcesAdded;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder backfillResourcesProcessed(final long backfillResourcesProcessed) {
        this.backfillResourcesProcessed = backfillResourcesProcessed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder backfillResourcesFailed(final long backfillResourcesFailed) {
        this.backfillResourcesFailed = backfillResourcesFailed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder backfillResourcesEligible(final long backfillResourcesEligible) {
        this.backfillResourcesEligible = backfillResourcesEligible;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder backfillResourcesAcknowledged(final long backfillResourcesAcknowledged) {
        this.backfillResourcesAcknowledged = backfillResourcesAcknowledged;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder liveUpdateResourcesAdded(final long liveUpdateResourcesAdded) {
        this.liveUpdateResourcesAdded = liveUpdateResourcesAdded;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder liveUpdateResourcesProcessed(final long liveUpdateResourcesProcessed) {
        this.liveUpdateResourcesProcessed = liveUpdateResourcesProcessed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder liveUpdateResourcesEligible(final long liveUpdateResourcesEligible) {
        this.liveUpdateResourcesEligible = liveUpdateResourcesEligible;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder liveUpdateResourcesAcknowledged(final long liveUpdateResourcesAcknowledged) {
        this.liveUpdateResourcesAcknowledged = liveUpdateResourcesAcknowledged;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder liveUpdateResourcesFailed(final long liveUpdateResourcesFailed) {
        this.liveUpdateResourcesFailed = liveUpdateResourcesFailed;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder allResourcesSent(final boolean allResourcesSent) {
        this.allResourcesSent = allResourcesSent;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder initialGitPushComplete(final boolean initialGitPushComplete) {
        this.initialGitPushComplete = initialGitPushComplete;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgressBuilder repositoryLocked(final boolean repositoryLocked) {
        this.repositoryLocked = repositoryLocked;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateRepositoryProgress build() {
        return new GitHubLiveMigrationDetailsTargetStateRepositoryProgress(repositoryNwo, backfillResourcesAdded, backfillResourcesProcessed, backfillResourcesFailed, backfillResourcesEligible, backfillResourcesAcknowledged, liveUpdateResourcesAdded, liveUpdateResourcesProcessed, liveUpdateResourcesEligible, liveUpdateResourcesAcknowledged, liveUpdateResourcesFailed, allResourcesSent, initialGitPushComplete, repositoryLocked);
    }
}

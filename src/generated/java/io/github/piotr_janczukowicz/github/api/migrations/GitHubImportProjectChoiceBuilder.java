package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubImportProjectChoiceBuilder {

    private String vcs;
    private String tfvcProject;
    private String humanName;

    private GitHubImportProjectChoiceBuilder() {}

    public static GitHubImportProjectChoiceBuilder builder() {
        return new GitHubImportProjectChoiceBuilder();
    }

    public static GitHubImportProjectChoiceBuilder builder(final GitHubImportProjectChoice from) {
        return new GitHubImportProjectChoiceBuilder()
                .vcs(from.vcs())
                .tfvcProject(from.tfvcProject())
                .humanName(from.humanName());
    }

    public GitHubImportProjectChoiceBuilder vcs(final String vcs) {
        this.vcs = vcs;
        return this;
    }

    public GitHubImportProjectChoiceBuilder tfvcProject(final String tfvcProject) {
        this.tfvcProject = tfvcProject;
        return this;
    }

    public GitHubImportProjectChoiceBuilder humanName(final String humanName) {
        this.humanName = humanName;
        return this;
    }

    public GitHubImportProjectChoice build() {
        return new GitHubImportProjectChoice(vcs, tfvcProject, humanName);
    }
}

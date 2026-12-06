package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubProjectIterationSettingBuilder {

    private String id;
    private LocalDate startDate;
    private int duration;
    private GitHubProjectFormattedText title;
    private boolean completed;

    private GitHubProjectIterationSettingBuilder() {}

    public static GitHubProjectIterationSettingBuilder builder() {
        return new GitHubProjectIterationSettingBuilder();
    }

    public static GitHubProjectIterationSettingBuilder builder(final GitHubProjectIterationSetting from) {
        return new GitHubProjectIterationSettingBuilder()
                .id(from.id())
                .startDate(from.startDate())
                .duration(from.duration())
                .title(from.title())
                .completed(from.completed());
    }

    public GitHubProjectIterationSettingBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubProjectIterationSettingBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubProjectIterationSettingBuilder duration(final int duration) {
        this.duration = duration;
        return this;
    }

    public GitHubProjectIterationSettingBuilder title(final GitHubProjectFormattedText title) {
        this.title = title;
        return this;
    }

    public GitHubProjectIterationSettingBuilder completed(final boolean completed) {
        this.completed = completed;
        return this;
    }

    public GitHubProjectIterationSetting build() {
        return new GitHubProjectIterationSetting(id, startDate, duration, title, completed);
    }
}

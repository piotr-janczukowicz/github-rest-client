package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTopicSearchResultItemRelatedTopicBuilder {

    private GitHubTopicRelation topicRelation;

    private GitHubTopicSearchResultItemRelatedTopicBuilder() {}

    public static GitHubTopicSearchResultItemRelatedTopicBuilder builder() {
        return new GitHubTopicSearchResultItemRelatedTopicBuilder();
    }

    public static GitHubTopicSearchResultItemRelatedTopicBuilder builder(final GitHubTopicSearchResultItemRelatedTopic from) {
        return new GitHubTopicSearchResultItemRelatedTopicBuilder()
                .topicRelation(from.topicRelation());
    }

    public GitHubTopicSearchResultItemRelatedTopicBuilder topicRelation(final GitHubTopicRelation topicRelation) {
        this.topicRelation = topicRelation;
        return this;
    }

    public GitHubTopicSearchResultItemRelatedTopic build() {
        return new GitHubTopicSearchResultItemRelatedTopic(topicRelation);
    }
}

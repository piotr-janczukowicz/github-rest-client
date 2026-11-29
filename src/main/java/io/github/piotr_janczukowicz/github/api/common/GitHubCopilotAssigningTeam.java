package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({@JsonSubTypes.Type(GitHubTeam.class), @JsonSubTypes.Type(GitHubEnterpriseTeam.class)})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubCopilotAssigningTeamUnknown.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubCopilotAssigningTeam
        permits GitHubTeam, GitHubEnterpriseTeam, GitHubCopilotAssigningTeamUnknown {}

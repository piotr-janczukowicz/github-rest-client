package io.github.piotr_janczukowicz.github.api.meta;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubApiOverview(
        boolean verifiablePasswordAuthentication,
        @Nullable GitHubSshKeyFingerprints sshKeyFingerprints,
        @Nullable List<String> sshKeys,
        @Nullable List<String> hooks,
        @Nullable List<String> githubEnterpriseImporter,
        @Nullable List<String> web,
        @Nullable List<String> sharedIngress,
        @Nullable List<String> api,
        @Nullable List<String> git,
        @Nullable List<String> packages,
        @Nullable List<String> pages,
        @Nullable List<String> importer,
        @Nullable List<String> actions,
        @Nullable List<String> actionsMacos,
        @Nullable List<String> codespaces,
        @Nullable List<String> dependabot,
        @Nullable List<String> copilot,
        @Nullable List<String> commitSigningKeys,
        @Nullable GitHubApiOverviewDomains domains,
        @Nullable String installedVersion) {}

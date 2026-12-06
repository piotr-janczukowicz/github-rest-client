package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCopilotSpaceForUserPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateCopilotSpaceForUserPayloadBuilder builder =
                GitHubCreateCopilotSpaceForUserPayloadBuilder.builder(
                                CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuse_whenGeneralInstructionsIsTooLong() {
        final GitHubCreateCopilotSpaceForUserPayloadBuilder builder =
                GitHubCreateCopilotSpaceForUserPayloadBuilder.builder(
                                CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload())
                        .generalInstructions("x".repeat(4001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGeneralInstructionsHasTheMaximumLength() {
        final GitHubCreateCopilotSpaceForUserPayloadBuilder builder =
                GitHubCreateCopilotSpaceForUserPayloadBuilder.builder(
                                CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload())
                        .generalInstructions("x".repeat(4000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyResourcesAttributes_whenSourceChanges() {
        final List<GitHubCopilotSpaceResourceAttributeInput> source =
                new ArrayList<>(List.of(CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeInput()));
        final GitHubCreateCopilotSpaceForUserPayload value = GitHubCreateCopilotSpaceForUserPayloadBuilder.builder(
                        CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload())
                .resourcesAttributes(source)
                .build();

        source.clear();

        assertThat(value.resourcesAttributes())
                .isEqualTo(List.of(CopilotSpacesCatalogFixtures.copilotSpaceResourceAttributeInput()));
    }
}

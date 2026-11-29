package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAttachConfigurationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenScopeIsNull() {
        final GitHubAttachConfigurationPayloadBuilder builder = GitHubAttachConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.attachConfigurationPayload())
                .scope(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scope");
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubAttachConfigurationPayload value = GitHubAttachConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.attachConfigurationPayload())
                .selectedRepositoryIds(source)
                .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }
}

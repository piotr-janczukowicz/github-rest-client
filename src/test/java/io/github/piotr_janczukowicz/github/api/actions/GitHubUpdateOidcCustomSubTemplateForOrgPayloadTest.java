package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOidcCustomSubTemplateForOrgPayloadTest {

    @Test
    void constructor_shouldCopyIncludeClaimKeys_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateOidcCustomSubTemplateForOrgPayload value =
                GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateOidcCustomSubTemplateForOrgPayload())
                        .includeClaimKeys(source)
                        .build();

        source.clear();

        assertThat(value.includeClaimKeys()).isEqualTo(List.of("item-0"));
    }
}

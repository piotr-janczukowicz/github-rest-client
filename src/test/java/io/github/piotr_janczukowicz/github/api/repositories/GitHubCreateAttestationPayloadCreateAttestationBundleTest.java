package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateAttestationPayloadCreateAttestationBundleTest {

    @Test
    void constructor_shouldLeaveVerificationMaterialNull_whenVerificationMaterialIsNull() {
        final GitHubCreateAttestationPayloadCreateAttestationBundle value =
                GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(
                                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle())
                        .verificationMaterial(null)
                        .build();

        assertThat(value.verificationMaterial()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenVerificationMaterialHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateAttestationPayloadCreateAttestationBundle value =
                GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(
                                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle())
                        .verificationMaterial(values)
                        .build();

        assertThat(value.verificationMaterial()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyVerificationMaterial_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreateAttestationPayloadCreateAttestationBundle value =
                GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(
                                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle())
                        .verificationMaterial(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.verificationMaterial()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveDsseEnvelopeNull_whenDsseEnvelopeIsNull() {
        final GitHubCreateAttestationPayloadCreateAttestationBundle value =
                GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(
                                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle())
                        .dsseEnvelope(null)
                        .build();

        assertThat(value.dsseEnvelope()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenDsseEnvelopeHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateAttestationPayloadCreateAttestationBundle value =
                GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(
                                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle())
                        .dsseEnvelope(values)
                        .build();

        assertThat(value.dsseEnvelope()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyDsseEnvelope_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreateAttestationPayloadCreateAttestationBundle value =
                GitHubCreateAttestationPayloadCreateAttestationBundleBuilder.builder(
                                RepositoriesCatalogFixtures.createAttestationPayloadCreateAttestationBundle())
                        .dsseEnvelope(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.dsseEnvelope()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}

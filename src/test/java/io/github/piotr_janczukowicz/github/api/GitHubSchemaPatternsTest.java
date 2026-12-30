package io.github.piotr_janczukowicz.github.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.lang.reflect.Constructor;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubSchemaPatternsTest {

    @Test
    void constructor_shouldThrow_whenInvoked() throws Exception {
        final Constructor<GitHubSchemaPatterns> constructor = GitHubSchemaPatterns.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        final Throwable thrown = catchThrowable(constructor::newInstance);

        assertThat(thrown).hasCauseInstanceOf(UnsupportedOperationException.class);
    }

    private static Stream<Arguments> constants() {
        return Stream.of(
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, "^[a-zA-Z0-9._-]+$"),
                Arguments.of("ARTIFACT_DIGEST", GitHubSchemaPatterns.ARTIFACT_DIGEST, "^sha256:[a-f0-9]{64}$"),
                Arguments.of(
                        "ARTIFACT_GITHUB_REPOSITORY",
                        GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY,
                        "^[A-Za-z0-9.\\-_]+$"),
                Arguments.of(
                        "CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "^refs/(heads|tags|pull)/.*$"),
                Arguments.of("COMMIT_OID", GitHubSchemaPatterns.COMMIT_OID, "^([0-9a-f]{40}(?:[0-9a-f]{24})?)$"),
                Arguments.of("COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, "^([0-9a-fA-F]{40}(?:[0-9a-fA-F]{24})?)$"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "^\\d+\\.\\d+\\.\\d+$"),
                Arguments.of(
                        "ENCRYPTED_VALUE",
                        GitHubSchemaPatterns.ENCRYPTED_VALUE,
                        "^(?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{4})$"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME",
                        GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME,
                        "^[a-zA-Z0-9]+$"),
                Arguments.of("GHES_BUILD_ID", GitHubSchemaPatterns.GHES_BUILD_ID, "[0-9a-f]{8}"),
                Arguments.of("GHES_VERSION", GitHubSchemaPatterns.GHES_VERSION, "\\d\\.\\d{2}\\.\\d"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "^refs/"),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "^https://"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "^pkg"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT",
                        GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT,
                        "^(current|all|[0-9a-f]{40}(?:[0-9a-f]{24})?)$"),
                Arguments.of(
                        "SSH_PUBLIC_KEY",
                        GitHubSchemaPatterns.SSH_PUBLIC_KEY,
                        "^ssh-(rsa|dss|ed25519) |^ecdsa-sha2-nistp(256|384|521) "),
                Arguments.of(
                        "SSH_SIGNING_KEY",
                        GitHubSchemaPatterns.SSH_SIGNING_KEY,
                        "^ssh-(rsa|dss|ed25519) |^ecdsa-sha2-nistp(256|384|521) |^(sk-ssh-ed25519|sk-ecdsa-sha2-nistp256)@openssh.com "));
    }

    @MethodSource("constants")
    @ParameterizedTest(name = "{0}")
    void constant_shouldHoldTheSpecRegex_whenItIsCompiled(
            final String constant, final Pattern pattern, final String regex) {
        assertThat(pattern.pattern()).isEqualTo(regex);
    }

    private static Stream<Arguments> matched() {
        return Stream.of(
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, "a"),
                Arguments.of(
                        "ARTIFACT_DIGEST",
                        GitHubSchemaPatterns.ARTIFACT_DIGEST,
                        "sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"),
                Arguments.of("ARTIFACT_GITHUB_REPOSITORY", GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY, "A"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "refs/heads/"),
                Arguments.of("COMMIT_OID", GitHubSchemaPatterns.COMMIT_OID, "0000000000000000000000000000000000000000"),
                Arguments.of("COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, "0000000000000000000000000000000000000000"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "1.1.1"),
                Arguments.of("ENCRYPTED_VALUE", GitHubSchemaPatterns.ENCRYPTED_VALUE, "AA=="),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME", GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME, "a"),
                Arguments.of("GHES_BUILD_ID", GitHubSchemaPatterns.GHES_BUILD_ID, "00000000"),
                Arguments.of("GHES_VERSION", GitHubSchemaPatterns.GHES_VERSION, "0.00.0"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "refs/"),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "https://"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "pkg"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT", GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT, "current"),
                Arguments.of("SSH_PUBLIC_KEY", GitHubSchemaPatterns.SSH_PUBLIC_KEY, "ssh-rsa "),
                Arguments.of("SSH_SIGNING_KEY", GitHubSchemaPatterns.SSH_SIGNING_KEY, "ssh-rsa "));
    }

    @MethodSource("matched")
    @ParameterizedTest(name = "{0}")
    void constant_shouldMatch_whenTheValueIsPlain(final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isTrue();
    }

    private static Stream<Arguments> refused() {
        return Stream.of(
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, "!"),
                Arguments.of("ARTIFACT_DIGEST", GitHubSchemaPatterns.ARTIFACT_DIGEST, "x"),
                Arguments.of("ARTIFACT_GITHUB_REPOSITORY", GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY, "!"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "x"),
                Arguments.of("COMMIT_OID", GitHubSchemaPatterns.COMMIT_OID, "x"),
                Arguments.of("COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, "x"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "x"),
                Arguments.of("ENCRYPTED_VALUE", GitHubSchemaPatterns.ENCRYPTED_VALUE, "x"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME", GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME, "!"),
                Arguments.of("GHES_BUILD_ID", GitHubSchemaPatterns.GHES_BUILD_ID, "x"),
                Arguments.of("GHES_VERSION", GitHubSchemaPatterns.GHES_VERSION, "x"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "x"),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "x"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "x"),
                Arguments.of("PULL_REQUEST_ARTIFACT_COMMIT", GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT, "x"),
                Arguments.of("SSH_PUBLIC_KEY", GitHubSchemaPatterns.SSH_PUBLIC_KEY, "x"),
                Arguments.of("SSH_SIGNING_KEY", GitHubSchemaPatterns.SSH_SIGNING_KEY, "x"));
    }

    @MethodSource("refused")
    @ParameterizedTest(name = "{0}")
    void constant_shouldNotMatch_whenTheValueIsOutsideIt(
            final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isFalse();
    }

    private static Stream<Arguments> sampleAccepted() {
        return Stream.of(
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, "my-cluster.01_prod"),
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, "ClusterA"),
                Arguments.of(
                        "ARTIFACT_DIGEST",
                        GitHubSchemaPatterns.ARTIFACT_DIGEST,
                        "sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"),
                Arguments.of(
                        "ARTIFACT_GITHUB_REPOSITORY",
                        GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY,
                        "my.repo-name_1"),
                Arguments.of("ARTIFACT_GITHUB_REPOSITORY", GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY, "Repo"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "refs/heads/x"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "refs/tags/v1.0.0"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "refs/pull/42/merge"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "refs/pull/42/head"),
                Arguments.of("COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, "0123456789abcdef0123456789abcdef01234567"),
                Arguments.of(
                        "COMMIT_SHA",
                        GitHubSchemaPatterns.COMMIT_SHA,
                        "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "1.0.0"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "10.20.300"),
                Arguments.of("ENCRYPTED_VALUE", GitHubSchemaPatterns.ENCRYPTED_VALUE, "YWJjZA=="),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME",
                        GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME,
                        "Team123"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME", GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME, "A"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME",
                        GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME,
                        "ABC123XYZ"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "refs/heads/main"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "refs/tags/v1"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "refs/"),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "https://registry.example.com/artifact"),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "https://"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "pkg:maven/org.example/lib@1.0.0"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "pkg:npm/left-pad@1.3.0"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT", GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT, "current"),
                Arguments.of("PULL_REQUEST_ARTIFACT_COMMIT", GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT, "all"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT",
                        GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT,
                        "0123456789abcdef0123456789abcdef01234567"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT",
                        GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT,
                        "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"),
                Arguments.of(
                        "SSH_PUBLIC_KEY",
                        GitHubSchemaPatterns.SSH_PUBLIC_KEY,
                        "ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIExampleKeyMaterial"),
                Arguments.of(
                        "SSH_PUBLIC_KEY",
                        GitHubSchemaPatterns.SSH_PUBLIC_KEY,
                        "ssh-rsa AAAAB3NzaC1yc2EAAAADAQABAAABAQ user@example"),
                Arguments.of(
                        "SSH_PUBLIC_KEY",
                        GitHubSchemaPatterns.SSH_PUBLIC_KEY,
                        "ecdsa-sha2-nistp256 AAAAE2VjZHNhLXNoYTItbmlzdHAyNTY"),
                Arguments.of(
                        "SSH_SIGNING_KEY",
                        GitHubSchemaPatterns.SSH_SIGNING_KEY,
                        "ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIExampleKeyMaterial"),
                Arguments.of(
                        "SSH_SIGNING_KEY",
                        GitHubSchemaPatterns.SSH_SIGNING_KEY,
                        "ecdsa-sha2-nistp384 AAAAE2VjZHNhLXNoYTItbmlzdHAzODQ"),
                Arguments.of(
                        "SSH_SIGNING_KEY",
                        GitHubSchemaPatterns.SSH_SIGNING_KEY,
                        "sk-ssh-ed25519@openssh.com AAAAC3NzaC1lZDI1NTE5AAAAIExampleKeyMaterial"),
                Arguments.of(
                        "SSH_SIGNING_KEY",
                        GitHubSchemaPatterns.SSH_SIGNING_KEY,
                        "sk-ecdsa-sha2-nistp256@openssh.com AAAAInNrLWVjZHNh"));
    }

    @MethodSource("sampleAccepted")
    @ParameterizedTest(name = "{0}")
    void constant_shouldMatch_whenTheSampleIsAccepted(
            final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isTrue();
    }

    private static Stream<Arguments> sampleRefused() {
        return Stream.of(
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, "my cluster"),
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, "cluster/prod"),
                Arguments.of("ARTIFACT_CLUSTER", GitHubSchemaPatterns.ARTIFACT_CLUSTER, ""),
                Arguments.of(
                        "ARTIFACT_DIGEST",
                        GitHubSchemaPatterns.ARTIFACT_DIGEST,
                        "sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcde"),
                Arguments.of(
                        "ARTIFACT_DIGEST",
                        GitHubSchemaPatterns.ARTIFACT_DIGEST,
                        "sha512:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"),
                Arguments.of(
                        "ARTIFACT_DIGEST",
                        GitHubSchemaPatterns.ARTIFACT_DIGEST,
                        "sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef00"),
                Arguments.of(
                        "ARTIFACT_DIGEST",
                        GitHubSchemaPatterns.ARTIFACT_DIGEST,
                        "sha256:0123456789ABCDEF0123456789ABCDEF0123456789ABCDEF0123456789ABCDEF"),
                Arguments.of("ARTIFACT_GITHUB_REPOSITORY", GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY, "my repo"),
                Arguments.of(
                        "ARTIFACT_GITHUB_REPOSITORY", GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY, "repo/name"),
                Arguments.of("ARTIFACT_GITHUB_REPOSITORY", GitHubSchemaPatterns.ARTIFACT_GITHUB_REPOSITORY, ""),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "refs/foo"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "refs/heads"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "heads/x"),
                Arguments.of("CODE_SCANNING_REF", GitHubSchemaPatterns.CODE_SCANNING_REF, "main"),
                Arguments.of("COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, "0123456789abcdef0123456789abcdef0123456"),
                Arguments.of(
                        "COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, "0123456789abcdef0123456789abcdef012345670"),
                Arguments.of(
                        "COMMIT_SHA",
                        GitHubSchemaPatterns.COMMIT_SHA,
                        "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef0"),
                Arguments.of("COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, "g0123456789abcdef0123456789abcdef0123456"),
                Arguments.of("COMMIT_SHA", GitHubSchemaPatterns.COMMIT_SHA, ""),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "1.0"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "v1.0.0"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "1.0.0-beta"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, "1.0.0.0"),
                Arguments.of("CUSTOM_IMAGE_VERSION", GitHubSchemaPatterns.CUSTOM_IMAGE_VERSION, ""),
                Arguments.of("ENCRYPTED_VALUE", GitHubSchemaPatterns.ENCRYPTED_VALUE, "not base64!"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME",
                        GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME,
                        "Team 123"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME",
                        GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME,
                        "Team-Name"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME",
                        GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME,
                        "Team_1"),
                Arguments.of(
                        "EXTERNAL_PROPERTIES_DISPLAY_NAME", GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME, ""),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "heads/main"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, "xrefs/heads/main"),
                Arguments.of("GIT_REF", GitHubSchemaPatterns.GIT_REF, ""),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "http://registry.example.com"),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "ftp://registry.example.com"),
                Arguments.of("HTTPS_URL", GitHubSchemaPatterns.HTTPS_URL, "registry.example.com"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "maven:pkg"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "PKG:npm/x"),
                Arguments.of("PACKAGE_URL", GitHubSchemaPatterns.PACKAGE_URL, "npm/left-pad"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT", GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT, "latest"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT",
                        GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT,
                        "0123456789abcdef0123456789abcdef0123456"),
                Arguments.of(
                        "PULL_REQUEST_ARTIFACT_COMMIT",
                        GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT,
                        "0123456789ABCDEF0123456789ABCDEF01234567"),
                Arguments.of("PULL_REQUEST_ARTIFACT_COMMIT", GitHubSchemaPatterns.PULL_REQUEST_ARTIFACT_COMMIT, ""),
                Arguments.of(
                        "SSH_PUBLIC_KEY",
                        GitHubSchemaPatterns.SSH_PUBLIC_KEY,
                        "ssh-ed25519AAAAC3NzaC1lZDI1NTE5AAAAIExampleKeyMaterial"),
                Arguments.of("SSH_PUBLIC_KEY", GitHubSchemaPatterns.SSH_PUBLIC_KEY, "ssh-ed25519"),
                Arguments.of("SSH_PUBLIC_KEY", GitHubSchemaPatterns.SSH_PUBLIC_KEY, "ecdsa-sha2-nistp256AAAA"),
                Arguments.of(
                        "SSH_PUBLIC_KEY",
                        GitHubSchemaPatterns.SSH_PUBLIC_KEY,
                        "sk-ssh-ed25519@openssh.com AAAAC3NzaC1lZDI1NTE5AAAAIExampleKeyMaterial"),
                Arguments.of(
                        "SSH_SIGNING_KEY",
                        GitHubSchemaPatterns.SSH_SIGNING_KEY,
                        "ssh-ed25519AAAAC3NzaC1lZDI1NTE5AAAAIExampleKeyMaterial"),
                Arguments.of("SSH_SIGNING_KEY", GitHubSchemaPatterns.SSH_SIGNING_KEY, "sk-ssh-ed25519@openssh.com"),
                Arguments.of("SSH_SIGNING_KEY", GitHubSchemaPatterns.SSH_SIGNING_KEY, "sk-ed25519@openssh.com AAAA"),
                Arguments.of(
                        "SSH_SIGNING_KEY", GitHubSchemaPatterns.SSH_SIGNING_KEY, "sk-ssh-ed25519@openssh.comAAAA"));
    }

    @MethodSource("sampleRefused")
    @ParameterizedTest(name = "{0}")
    void constant_shouldNotMatch_whenTheSampleIsRefused(
            final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isFalse();
    }
}

package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;

public final class GitHubRepositoriesContentsApi extends GitHubResourceApi {
    private static final String ACCEPT_ANY = "*/*";
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PATH = "path";
    private static final String PARAM_REF = "ref";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_CONTENT = PathTemplate.of("/repos/{owner}/{repo}/contents/{+path}");
    private static final PathTemplate GET_README = PathTemplate.of("/repos/{owner}/{repo}/readme");
    private static final PathTemplate GET_README_IN_DIRECTORY = PathTemplate.of("/repos/{owner}/{repo}/readme/{+dir}");
    private static final PathTemplate DOWNLOAD_TARBALL_ARCHIVE =
            PathTemplate.of("/repos/{owner}/{repo}/tarball/{+ref}");
    private static final PathTemplate DOWNLOAD_ZIPBALL_ARCHIVE =
            PathTemplate.of("/repos/{owner}/{repo}/zipball/{+ref}");

    public GitHubRepositoriesContentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get content ({@code GET /repos/{owner}/{repo}/contents/{path}}).
     *
     * <p>When GitHub redirects, use {@link #getContentLocation} for the location.
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubContentResult> getContent(final String owner, final String repo, final String path)
            throws IOException {
        return getContent(owner, repo, path, GitHubGetContentFilter.empty());
    }

    /**
     * Get content ({@code GET /repos/{owner}/{repo}/contents/{path}}).
     *
     * <p>When GitHub redirects, use {@link #getContentLocation} for the location.
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubContentResult> getContent(
            final String owner, final String repo, final String path, final GitHubGetContentFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_CONTENT, owner, repo, path).withQuery(filter.toQueryParameters()), GitHubContentResult.class);
    }

    /**
     * Get content object ({@code GET /repos/{owner}/{repo}/contents/{path}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getContentObject(final String owner, final String repo, final String path)
            throws IOException {
        return getContentObject(owner, repo, path, GitHubGetContentFilter.empty());
    }

    /**
     * Get content object ({@code GET /repos/{owner}/{repo}/contents/{path}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @param filter the optional query parameters
     * @return the text of the body, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<String> getContentObject(
            final String owner, final String repo, final String path, final GitHubGetContentFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(filter, PARAM_FILTER);
        return findText(get(GET_CONTENT, owner, repo, path)
                .withQuery(filter.toQueryParameters())
                .withHeader(PARAM_ACCEPT, "application/vnd.github.object"));
    }

    /**
     * Get content location ({@code GET /repos/{owner}/{repo}/contents/{path}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @return the location when GitHub redirects, or empty when it answers with the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     */
    public Optional<URI> getContentLocation(final String owner, final String repo, final String path)
            throws IOException {
        return getContentLocation(owner, repo, path, GitHubGetContentFilter.empty());
    }

    /**
     * Get content location ({@code GET /repos/{owner}/{repo}/contents/{path}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @param filter the optional query parameters
     * @return the location when GitHub redirects, or empty when it answers with the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     */
    public Optional<URI> getContentLocation(
            final String owner, final String repo, final String path, final GitHubGetContentFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(filter, PARAM_FILTER);
        return caller.findLocation(get(GET_CONTENT, owner, repo, path).withQuery(filter.toQueryParameters()));
    }

    /**
     * Create or update file contents ({@code PUT /repos/{owner}/{repo}/contents/{path}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFileCommit createOrUpdateFileContents(
            final String owner,
            final String repo,
            final String path,
            final GitHubCreateOrUpdateFileContentsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(GET_CONTENT, owner, repo, path), payload), GitHubFileCommit.class);
    }

    /**
     * Delete file ({@code DELETE /repos/{owner}/{repo}/contents/{path}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param path the path
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code path} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFileCommit deleteFile(
            final String owner, final String repo, final String path, final GitHubDeleteFilePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(path, PARAM_PATH);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(delete(GET_CONTENT, owner, repo, path), payload), GitHubFileCommit.class);
    }

    /**
     * Get readme ({@code GET /repos/{owner}/{repo}/readme}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubContentFile> getReadme(final String owner, final String repo) throws IOException {
        return getReadme(owner, repo, GitHubGetContentFilter.empty());
    }

    /**
     * Get readme ({@code GET /repos/{owner}/{repo}/readme}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubContentFile> getReadme(
            final String owner, final String repo, final GitHubGetContentFilter filter) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(get(GET_README, owner, repo).withQuery(filter.toQueryParameters()), GitHubContentFile.class);
    }

    /**
     * Get readme in directory ({@code GET /repos/{owner}/{repo}/readme/{dir}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param dir the dir
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code dir} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubContentFile> getReadmeInDirectory(final String owner, final String repo, final String dir)
            throws IOException {
        return getReadmeInDirectory(owner, repo, dir, GitHubGetContentFilter.empty());
    }

    /**
     * Get readme in directory ({@code GET /repos/{owner}/{repo}/readme/{dir}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param dir the dir
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code dir} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubContentFile> getReadmeInDirectory(
            final String owner, final String repo, final String dir, final GitHubGetContentFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(dir, "dir");
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_README_IN_DIRECTORY, owner, repo, dir).withQuery(filter.toQueryParameters()),
                GitHubContentFile.class);
    }

    /**
     * Download tarball archive ({@code GET /repos/{owner}/{repo}/tarball/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI downloadTarballArchive(final String owner, final String repo, final String ref) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        return caller.location(get(DOWNLOAD_TARBALL_ARCHIVE, owner, repo, ref));
    }

    /**
     * Download tarball archive ({@code GET /repos/{owner}/{repo}/tarball/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long downloadTarballArchive(final String owner, final String repo, final String ref, final OutputStream out)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_TARBALL_ARCHIVE, owner, repo, ref).withHeader(PARAM_ACCEPT, ACCEPT_ANY), out);
    }

    /**
     * Download tarball archive ({@code GET /repos/{owner}/{repo}/tarball/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path downloadTarballArchive(final String owner, final String repo, final String ref, final Path target)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_TARBALL_ARCHIVE, owner, repo, ref).withHeader(PARAM_ACCEPT, ACCEPT_ANY), target);
    }

    /**
     * Download zipball archive ({@code GET /repos/{owner}/{repo}/zipball/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI downloadZipballArchive(final String owner, final String repo, final String ref) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        return caller.location(get(DOWNLOAD_ZIPBALL_ARCHIVE, owner, repo, ref));
    }

    /**
     * Download zipball archive ({@code GET /repos/{owner}/{repo}/zipball/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long downloadZipballArchive(final String owner, final String repo, final String ref, final OutputStream out)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_ZIPBALL_ARCHIVE, owner, repo, ref).withHeader(PARAM_ACCEPT, ACCEPT_ANY), out);
    }

    /**
     * Download zipball archive ({@code GET /repos/{owner}/{repo}/zipball/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path downloadZipballArchive(final String owner, final String repo, final String ref, final Path target)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_ZIPBALL_ARCHIVE, owner, repo, ref).withHeader(PARAM_ACCEPT, ACCEPT_ANY), target);
    }
}

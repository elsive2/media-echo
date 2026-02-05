package io.github.elsive2.mediaecho.postservice.domain.upload;

import java.util.List;

public record UploadSession(
    UploadSessionPostId postId,
    List<UploadSessionMedia> uploadSessionMedia
) {
}

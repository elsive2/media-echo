package io.github.elsive2.mediaecho.postservice.infrastructure.enums;

import java.util.List;

public enum UploadSessionState {
    CREATED,
    PRESIGNED,
    UPLOADING,
    FINALIZED,
    COMPENSATED,
    INIT_ABORTED,
    COMMIT_ABORTED;

    public static List<UploadSessionState> getInitRetryableStates() {
        return List.of(
                CREATED,
                INIT_ABORTED
        );
    }

    public static List<UploadSessionState> getCommitRetryableStates() {
        return List.of(
                PRESIGNED,
                UPLOADING,
                COMMIT_ABORTED
        );
    }

}

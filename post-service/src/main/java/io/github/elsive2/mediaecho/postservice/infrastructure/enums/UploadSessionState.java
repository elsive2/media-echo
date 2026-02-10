package io.github.elsive2.mediaecho.postservice.infrastructure.enums;

import java.util.List;

public enum UploadSessionState {
    CREATED,
    PRESIGNED,
    FINALIZED,
    ABORTED;

    public static List<UploadSessionState> getRetryableStates() {
        return List.of(
                CREATED,
                ABORTED
        );
    }

}

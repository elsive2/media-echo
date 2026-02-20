package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.exception.ClientException;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class WrongUploadExtensionException extends ClientException {
    public WrongUploadExtensionException(
            @NotNull final String extension,
            @NotNull final List<String> acceptableExtensions
    ) {
        super("WRONG_UPLOAD_EXTENSION", "Wrong uploaded extension", Map.of(
                "extension", extension,
                "acceptableExtensions", acceptableExtensions
        ));
    }
}

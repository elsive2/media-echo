package io.github.elsive2.postservice.dto.response;

import java.util.List;

public record PostInitiatedResponseDto(
    long id,
    List<MediaResponseDto> media
) { }

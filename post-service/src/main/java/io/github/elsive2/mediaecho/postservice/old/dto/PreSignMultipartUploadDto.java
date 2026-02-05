package io.github.elsive2.mediaecho.postservice.old.dto;

import java.util.List;
import java.util.UUID;

public record PreSignMultipartUploadDto(
    String uploadUrl,
    List<PartDto> parts,
    UUID mediaId
) { }

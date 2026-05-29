package io.github.elsive2.mediaecho.postservice.domain.post;

import io.github.elsive2.mediaecho.sharedcontext.domain.aggregate.PostId;

public record PostCommittedEvent(PostId postId) {
}

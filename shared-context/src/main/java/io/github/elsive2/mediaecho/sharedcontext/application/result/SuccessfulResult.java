package io.github.elsive2.mediaecho.sharedcontext.application.result;

public record SuccessfulResult(boolean isSuccess) implements UseCaseResult {
    public static SuccessfulResult success() {
        return new SuccessfulResult(true);
    }
}

package com.agroflow.irrigation.platform.u202418645.shared.application.result;

import java.util.function.Function;

public sealed interface Result<T, E> {

    record Success<T, E>(T value) implements Result<T, E> {}

    record Failure<T, E>(E error) implements Result<T, E> {}

    static <T, E> Result<T, E> success(T value) {
        return new Success<>(value);
    }

    static <T, E> Result<T, E> failure(E error) {
        return new Failure<>(error);
    }

    default boolean isFailure() {
        return this instanceof Failure;
    }

    default <T2> Result<T2, E> map(Function<T, T2> mapper) {
        return switch (this) {
            case Success<T, E> s -> Result.success(mapper.apply(s.value()));
            case Failure<T, E> f -> Result.failure(f.error());
        };
    }
}
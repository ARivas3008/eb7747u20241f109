package com.bulkflow.supply.platform.eb7747u20241f109.shared.application.result;

import java.util.function.Function;


public sealed interface Result<T, E> {
    record Success<T, E>(T value) implements Result<T, E> {}
    record Failure<T, E>(E error) implements Result<T, E> {}
    static <T, E> Result<T, E> success(T value) { return new Success<>(value); }
    static <T, E> Result<T, E> failure(E error) { return new Failure<>(error); }
    default <R> R match(Function<T, R> success, Function<E, R> failure) {
        return switch (this) {
            case Success<T, E> s -> success.apply(s.value());
            case Failure<T, E> f -> failure.apply(f.error());
        };
    }
}
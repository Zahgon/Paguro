package org.organicdesign.fp.oneOf;

import org.jetbrains.annotations.NotNull;
import org.organicdesign.fp.function.Fn0;
import org.organicdesign.fp.function.Fn1;

/**
 * Represents the absence of a value
 */
public final class None<T> implements Option<T> {

    // For serializable.  Make sure to change whenever internal data format changes.
    private static final long serialVersionUID = 20170810211300L;

    // ========================================== Static ==========================================
    /**
     * None is a singleton and this is its only instance.
     * In general, you want to use {@link Option#none()} instead of
     * accessing this directly so that the generic types work out.
     */
    @SuppressWarnings("rawtypes")
    static final Option NONE = new None();

    /**
     * Private constructor for singleton.
     */
    private None() {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public T getOrElse(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isSome() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <U> U match(@NotNull Fn1<T, U> has, @NotNull Fn0<U> hasNot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <U> Option<U> then(Fn1<T, Option<U>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This final singleton class always returns zero (it represents None after all).
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Asks if the other object is instanceof the final singleton class None
     */
    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Defend our singleton property in the face of deserialization.
     */
    @NotNull
    private Object readResolve() {
        return NONE;
    }

    @Override
    @NotNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

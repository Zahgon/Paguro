package org.organicdesign.fp.collections;

import org.jetbrains.annotations.NotNull;

/**
 * Implements equals and hashCode() methods compatible with all java.util collections (this
 * algorithm is not order-dependent) and toString which takes the name of the sub-class.
 */
public abstract class AbstractUnmodIterable<T> implements UnmodIterable<T> {

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NotNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

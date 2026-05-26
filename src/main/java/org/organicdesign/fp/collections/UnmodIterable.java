package org.organicdesign.fp.collections;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.organicdesign.fp.function.Fn1;
import org.organicdesign.fp.function.Fn2;
import org.organicdesign.fp.oneOf.Option;
import org.organicdesign.fp.oneOf.Or;
import org.organicdesign.fp.xform.Transformable;
import org.organicdesign.fp.xform.Xform;
import java.util.Iterator;
import java.util.Objects;
import static org.organicdesign.fp.FunctionUtils.stringify;

/**
 * An unmodifiable Iterable, without any guarantee about order.
 */
public interface UnmodIterable<T> extends Iterable<T>, Transformable<T> {

    // ========================================== Static ==========================================
    // Need raw types here.
    @SuppressWarnings("rawtypes")
    enum UnIterable implements UnmodIterable {

        EMPTY {

            @Override
            @NotNull
            public UnmodIterator iterator() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }

    /**
     * We only ever need one empty iterable in memory.
     */
    @SuppressWarnings("unchecked")
    @NotNull
    static <T> UnmodIterable<T> emptyUnmodIterable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    /**
    // Caution: this is a convenient optimization for immutable data structures and a nightmare
    // waiting to happen to mutable ones.  Don't go slapping this on immutable wrappers for mutable
    // data.  If all the underlying data is truly immutable, this allows you to compute the hashCode
    // the first time it is needed, then return that same code without re-computing it again.  It's
    // the internal version of a memoizer.  Also, use this only for decent sized collections.  If you
    // only have 2 or 3 fields, this isn't buying you anything.
    //     */
    //    static Lazy.Int lazyHashCode(UnmodIterable iter) {
    //        if (iter == null) { throw new IllegalArgumentException("Can't have a null iterable."); }
    //        return Lazy.Int.of(() -> UnmodIterable.hashCode(iter));
    //    }
    //
    //    /**
    //     Caution: this is a convenient optimization for immutable data structures and a nightmare
    //     waiting to happen to mutable ones.  Don't go slapping this on immutable wrappers for mutable
    //     data structures.  If all the underlying data is truly immutable, this allows you to compute a
    //     reasonable toString() the first time it is needed, then return that same String without
    //     re-computing it again.  It's the internal version of a memoizer.
    //     */
    //    static LazyRef<String> lazyToString(String name, UnmodIterable iter) {
    //        if (name == null) { throw new IllegalArgumentException("Can't have a null name."); }
    //        if (iter == null) { throw new IllegalArgumentException("Can't have a null iterable."); }
    //        return LazyRef.of(() -> UnmodIterable.toString(name, iter));
    //    }
    //    /** Lets underlying compareTo method handle comparing nulls to non-null values. */
    //    static <E extends Comparable<E>> int compareHelper(E e1, E e2) {
    //        if (e1 == e2) { return 0; }
    //        if (e1 == null) {
    //            //noinspection ConstantConditions
    //            return -e2.compareTo(e1);
    //        }
    //        return e1.compareTo(e2);
    //    }
    //
    //    /** A default comparator for UnIterables comparable */
    //    static <F extends Comparable<F>,E extends UnmodIterable<F>> Comparator<E>
    //    iterableComparator() {
    //        return new Comparator<E>() {
    //            @Override
    //            public int compare(E o1, E o2) {
    //                if (o1 == null) {
    //                    if (o2 == null) {
    //                        return 0;
    //                    } else {
    //                        //noinspection ConstantConditions
    //                        return -compare(o2, o1);
    //                    }
    //                }
    //                UnmodIterator<F> as = o1.iterator();
    //                UnmodIterator<F> bs = o2.iterator();
    //                while (as.hasNext() && bs.hasNext()) {
    //                    int ret = compareHelper(as.next(), bs.next());
    //                    if (ret != 0) {
    //                        return ret;
    //                    }
    //                }
    //                // If we run out of items in one, the longer one is considered greater, just like
    //                // ordering words in a dictionary.
    //                if (as.hasNext()) { return -1; }
    //                if (bs.hasNext()) { return 1; }
    //                // All items compare 0 and same number of items - these are sorted the same (and
    //                // probably equal)
    //                return 0;
    //            }
    //        };
    //    }
    /**
     *     This is correct, but O(n).  It also works regardless of the order of the items because
     *     a + b = b + a, even when an overflow occurs.
     */
    static int hash(@NotNull Iterable<?> is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes a reasonable to-string.
     */
    @NotNull
    static String toString(@NotNull String name, @NotNull Iterable<?> iterable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ================================== Inherited from Iterable ==================================
    /**
     *     A one-time use, mutable, not-thread-safe way to get each value of the underling collection in
     *     turn. I experimented with various thread-safe alternatives, but the JVM is optimized around
     *     iterators so this is the lowest common denominator of collection iteration, even though
     *     iterators are inherently mutable.
     */
    @Override
    @NotNull
    UnmodIterator<T> iterator();

    // =============================== Inherited from Transformable ===============================
    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<T> concat(@Nullable Iterable<? extends T> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<T> precat(@Nullable Iterable<? extends T> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<T> drop(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<T> dropWhile(@NotNull Fn1<? super T, Boolean> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    default <B> B fold(B ident, @NotNull Fn2<? super B, ? super T, B> reducer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default <G, B> Or<G, B> foldUntil(G accum, @Nullable Fn2<? super G, ? super T, B> terminator, @NotNull Fn2<? super G, ? super T, G> reducer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<T> filter(@NotNull Fn1<? super T, Boolean> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<@NotNull T> whereNonNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default <B> UnmodIterable<B> flatMap(@NotNull Fn1<? super T, Iterable<B>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default <B> UnmodIterable<B> map(@NotNull Fn1<? super T, ? extends B> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<T> take(long numItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodIterable<T> takeWhile(@NotNull Fn1<? super T, Boolean> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The first item in this iterable.
     */
    @Override
    @NotNull
    default Option<T> head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

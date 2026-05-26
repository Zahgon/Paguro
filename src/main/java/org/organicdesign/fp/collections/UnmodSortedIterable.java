package org.organicdesign.fp.collections;

import org.jetbrains.annotations.NotNull;
import java.io.Serializable;
import java.util.*;

/**
 * An unmodifiable Iterable, with guaranteed order.  The signature of this interface is nearly
 * identical to UnmodIterable, but implementing this interface represents a contract to always return
 * iterators that have the same ordering.
 */
public interface UnmodSortedIterable<T> extends UnmodIterable<T> {

    // ========================================== Static ==========================================
    /**
     * This is correct, but O(n).  This only works with an ordered iterable.
     */
    @SuppressWarnings("rawtypes")
    static boolean equal(UnmodSortedIterable a, UnmodSortedIterable b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    static <E> UnmodSortedIterable<E> castFromSortedSet(SortedSet<E> ss) {
    //        return () -> new UnmodSortedIterator<E>() {
    //            Iterator<E> iter = ss.iterator();
    //            @Override public boolean hasNext() { return iter.hasNext(); }
    //            @Override public E next() { return iter.next(); }
    //        };
    //    }
    @NotNull
    static <E> UnmodSortedIterable<E> castFromSortedSet(final SortedSet<E> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    static <E> UnmodSortedIterable<E> castFromList(List<E> ss) {
    //        return () -> new UnmodSortedIterator<E>() {
    //            Iterator<E> iter = ss.iterator();
    //            @Override public boolean hasNext() { return iter.hasNext(); }
    //            @Override public E next() { return iter.next(); }
    //        };
    //    }
    @NotNull
    static <E> UnmodSortedIterable<E> castFromList(List<E> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    static <U> UnmodSortedIterable<U> castFromTypedList(List<U> ss) {
    //        return () -> new UnmodSortedIterator<U>() {
    //            Iterator<U> iter = ss.iterator();
    //            @Override public boolean hasNext() { return iter.hasNext(); }
    //            @Override public U next() { return iter.next(); }
    //        };
    //    }
    //
    //    static <U> UnmodSortedIterable<U> castFromCollection(Collection<U> ss) {
    //        return () -> new UnmodSortedIterator<U>() {
    //            Iterator<U> iter = ss.iterator();
    //            @Override public boolean hasNext() { return iter.hasNext(); }
    //            @Override public U next() { return iter.next(); }
    //        };
    //    }
    //    static <K,V> UnmodSortedIterable<Map.Entry<K,V>> castFromSortedMap(SortedMap<K,V> sm) {
    //        return () -> new UnmodSortedIterator<Map.Entry<K,V>>() {
    //            Iterator<Map.Entry<K,V>> iter = sm.entrySet().iterator();
    //            @Override public boolean hasNext() { return iter.hasNext(); }
    //            @Override public Map.Entry<K,V> next() { return iter.next(); }
    //        };
    //    }
    @NotNull
    static <K, V> UnmodSortedIterable<UnmodMap.UnEntry<K, V>> castFromSortedMap(SortedMap<K, V> sm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ========================================= Instance =========================================
    /**
     * Returns items in a guaranteed order.
     */
    @NotNull
    @Override
    UnmodSortedIterator<T> iterator();
}

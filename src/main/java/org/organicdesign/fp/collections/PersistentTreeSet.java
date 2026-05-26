/*
 Copyright (c) Rich Hickey. All rights reserved. The use and distribution terms for this software
 are covered by the Eclipse Public License 1.0 (http://opensource.org/licenses/eclipse-1.0.php)
 which can be found in the file epl-v10.html at the root of this distribution. By using this
 software in any fashion, you are agreeing to be bound by the terms of this license. You must not
 remove this notice, or any other, from this software.
 */
/* rich Mar 3, 2008 */
package org.organicdesign.fp.collections;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedSet;
import org.jetbrains.annotations.NotNull;
import org.organicdesign.fp.oneOf.Option;
import static org.organicdesign.fp.collections.Equator.defaultComparator;

/**
 * A wrapper that turns a PersistentTreeMap into a set.
 *
 * This file is a derivative work based on a Clojure collection licensed under the Eclipse Public
 * License 1.0 Copyright Rich Hickey.  Errors by Glen Peterson.
 */
public class PersistentTreeSet<E> extends AbstractUnmodSet<E> implements ImSortedSet<E>, Serializable {

    /**
     *     Be extremely careful with this because it uses the default comparator, which only works for
     *     items that implement Comparable (have a "natural ordering").  An attempt to use it with other
     *     items will blow up at runtime.  Either a withComparator() method will be added, or this will
     *     be removed.
     */
    // TODO: Should really require a comparator.
    @SuppressWarnings("unchecked")
    static public final PersistentTreeSet EMPTY = new PersistentTreeSet(PersistentTreeMap.EMPTY);

    /**
     *     Be extremely careful with this because it uses the default comparator, which only works for
     *     items that implement Comparable (have a "natural ordering").  An attempt to use it with other
     *     items will blow up at runtime.  Either a withComparator() method will be added, or this will
     *     be removed.
     */
    @SuppressWarnings("unchecked")
    static public <T extends Comparable<T>> PersistentTreeSet<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Returns a new PersistentTreeSet of the given comparator.  Always use this instead of starting
     *     with empty() because there is no way to assign a comparator to an existing set.
     */
    public static <T> PersistentTreeSet<T> ofComp(Comparator<? super T> comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Returns a new PersistentTreeSet of the given comparator and items.
     *
     *     @param comp A comparator that defines the sort order of elements in the new set.  This
     *     becomes part of the set (it's not for pre-sorting).
     *     @param elements items to go into the set.  In the case of a duplicate element, later
     *     values in the input list overwrite the earlier ones.
     *     @return a new PersistentTreeSet of the specified comparator and the given elements
     */
    public static <T> PersistentTreeSet<T> ofComp(Comparator<? super T> comp, Iterable<T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new PersistentTreeSet of the given comparable items.
     */
    public static <T extends Comparable<T>> PersistentTreeSet<T> of(Iterable<T> items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Returns a new PersistentTreeSet of the keys and comparator in the given map.  Since
     *     PersistentTreeSet is just a wrapper for a PersistentTreeMap, this can be a very cheap
     *     operation.
     */
    public static <T> PersistentTreeSet<T> ofMap(ImSortedMap<T, ?> i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================================== Instance Variables ====================================
    private transient final ImSortedMap<E, ?> impl;

    // ======================================= Constructor =======================================
    private PersistentTreeSet(ImSortedMap<E, ?> i) {
        impl = i;
    }

    // ======================================= Serialization =======================================
    // This class has a custom serialized form designed to be as small as possible.  It does not
    // have the same internal structure as an instance of this class.
    // For serializable.  Make sure to change whenever internal data format changes.
    private static final long serialVersionUID = 20160904120000L;

    // Check out Josh Bloch Item 78, p. 312 for an explanation of what's going on here.
    private static class SerializationProxy<K> implements Serializable {

        // For serializable.  Make sure to change whenever internal data format changes.
        private static final long serialVersionUID = 20160904120000L;

        private Comparator<? super K> comparator;

        private final int size;

        private transient ImSortedMap<K, ?> theMap;

        SerializationProxy(ImSortedMap<K, ?> phm) {
            comparator = phm.comparator();
            if ((comparator != null) && !(comparator instanceof Serializable)) {
                throw new IllegalStateException("Comparator must implement serializable." + "  Instead it was " + comparator);
            }
            if (comparator instanceof PersistentTreeMap.KeyComparator) {
                Comparator wc = ((PersistentTreeMap.KeyComparator) comparator).unwrap();
                if (!(wc instanceof Serializable)) {
                    throw new IllegalStateException("Wrapped key comparator must implement" + "serializable.  Instead it was " + wc);
                }
            }
            size = phm.size();
            theMap = phm;
        }

        // Taken from Josh Bloch Item 75, p. 298
        private void writeObject(ObjectOutputStream s) throws IOException {
            s.defaultWriteObject();
            // Write out all elements in the proper order
            for (Map.Entry<K, ?> entry : theMap) {
                s.writeObject(entry.getKey());
            }
        }

        @SuppressWarnings("unchecked")
        private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
            s.defaultReadObject();
            if (comparator == null) {
                comparator = defaultComparator();
            }
            theMap = PersistentTreeMap.ofComp(comparator, null);
            for (int i = 0; i < size; i++) {
                theMap = theMap.assoc((K) s.readObject(), null);
            }
        }

        private Object readResolve() {
            return new PersistentTreeSet<>(theMap);
        }
    }

    private Object writeReplace() {
        return new SerializationProxy<>(impl);
    }

    private void readObject(java.io.ObjectInputStream in) throws IOException, ClassNotFoundException {
        throw new InvalidObjectException("Proxy required");
    }

    // ===================================== Instance Methods =====================================
    /**
     *     Returns the comparator used to order the items in this set, or null if it uses
     *     Fn2.DEFAULT_COMPARATOR (for compatibility with java.util.SortedSet).
     */
    @Override
    public Comparator<? super E> comparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Returns true if the set contains the given item in O(log n) time.  This is the defining method
     *     of a set.
     */
    @SuppressWarnings("SuspiciousMethodCalls")
    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NotNull
    @Override
    public PersistentTreeSet<E> without(E key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NotNull
    @Override
    public UnmodSortedIterator<E> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     This is designed to be correct, rather than fully compatible with TreeSet.equals().
     *     TreeSet.equals() does not take ordering into account and this does.
     *
     *     You want better equality?  Define an Equator.  This is for Java@trade; interop.
     */
    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Use head() inherited from Sequence instead of this method which is inherited from SortedSet.
     *     This method returns the first element if it exists, or throws a NoSuchElementException if the
     *     set is empty.
     *
     *     head() returns an Option of the first element where as this method throws an exception if this
     *     set is empty.  I had to rename the method on Sequence from first() to head() to work around
     *     this.  Also returning an Option is thread-safe for building a lazy sequence.  The alternative,
     *     examining the rest() of a sequence to see if it's == Sequence.empty() gets ugly very quickly
     *     and makes many transformations eager (especially flatMap).
     */
    @Override
    public E first() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NotNull
    @Override
    public Option<E> head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Inherited from SortedSet, returns the last item in this set, or throw an exception if this set
     *     is empty.  Good luck with that.
     */
    @Override
    public E last() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NotNull
    @Override
    public PersistentTreeSet<E> put(E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The size of this set.
     */
    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NotNull
    @Override
    public ImSortedSet<E> subSet(E fromElement, E toElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NotNull
    @Override
    public ImSortedSet<E> tailSet(E fromElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    //    /** {@inheritDoc} */
    //    @Override public Sequence<E> tail() { return impl.without(first()).keySet().seq(); }
    //    @Override
    //    public ISeq<E> rseq() {
    //        return APersistentMap.KeySeq.create(((Reversible<E>) impl).rseq());
    //    }
    //
    //    @Override
    //    public Comparator comparator() {
    //        return ((Sorted) impl).comparator();
    //    }
    //    @Override
    //    public Object entryKey(E entry) {
    //        return entry;
    //    }
    //    @SuppressWarnings("unchecked")
    //    @Override
    //    public ISeq<E> seq(boolean ascending) {
    //        PersistentTreeMap m = (PersistentTreeMap) impl;
    //        return RT.keys(m.seq(ascending));
    //    }
    //
    //    @SuppressWarnings("unchecked")
    //    @Override
    //    public ISeq<E> seqFrom(Object key, boolean ascending) {
    //        PersistentTreeMap m = (PersistentTreeMap) impl;
    //        return RT.keys(m.seqFrom(key, ascending));
    //    }
}

/*
 *   Copyright (c) Rich Hickey. All rights reserved.
 *   The use and distribution terms for this software are covered by the
 *   Eclipse Public License 1.0 (http://opensource.org/licenses/eclipse-1.0.php)
 *   which can be found in the file epl-v10.html at the root of this distribution.
 *   By using this software in any fashion, you are agreeing to be bound by
 * 	 the terms of this license.
 *   You must not remove this notice, or any other, from this software.
 **/
/* rich Mar 3, 2008 */
/* glen added types 2015-06-06 any errors are now mine. */
package org.organicdesign.fp.collections;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

/**
 * A wrapper that turns a PersistentTreeMap into a set.
 *
 * This file is a derivative work based on a Clojure collection licensed under the Eclipse Public
 * License 1.0 Copyright Rich Hickey
 */
public class PersistentHashSet<E> extends AbstractUnmodSet<E> implements ImSet<E>, Serializable {

    // If you don't put this here, it inherits EMPTY from UnmodSet, which does not have .equals()
    // defined.  UnmodSet.empty won't put() either.
    public static final PersistentHashSet<Object> EMPTY = new PersistentHashSet<>(PersistentHashMap.EMPTY);

    @SuppressWarnings("unchecked")
    public static <E> PersistentHashSet<E> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Works around some type inference limitations of Java 8.
     */
    public static <E> MutHashSet<E> emptyMutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> PersistentHashSet<E> empty(Equator<E> eq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Works around some type inference limitations of Java 8.
     */
    public static <E> MutHashSet<E> emptyMutable(Equator<E> eq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Returns a new PersistentHashSet of the values.  The vararg version of this method is
     *     {@link org.organicdesign.fp.StaticImports#set(Object...)}   If the input contains duplicate
     *     elements, later values overwrite earlier ones.
     *
     *     @param elements The items to put into a vector.
     *     @return a new PersistentHashSet of the given elements.
     */
    public static <E> PersistentHashSet<E> of(Iterable<E> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> PersistentHashSet<E> ofEq(Equator<E> eq, Iterable<E> init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <E> PersistentHashSet<E> ofMap(ImMap<E, ?> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================================== Instance Variables ====================================
    private final ImMap<E, E> impl;

    // ======================================= Constructor =======================================
    private PersistentHashSet(ImMap<E, E> i) {
        impl = i;
    }

    // ======================================= Serialization =======================================
    // This class has a custom serialized form designed to be as small as possible.  It does not
    // have the same internal structure as an instance of this class.
    // For serializable.  Make sure to change whenever internal data format changes.
    private static final long serialVersionUID = 20160904155600L;

    // Check out Josh Bloch Item 78, p. 312 for an explanation of what's going on here.
    private static class SerializationProxy<K> implements Serializable {

        // For serializable.  Make sure to change whenever internal data format changes.
        private static final long serialVersionUID = 20160904155600L;

        private final int size;

        private transient ImMap<K, K> theMap;

        SerializationProxy(ImMap<K, K> phm) {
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
            MutMap<K, K> tempMap = PersistentHashMap.<K, K>empty().mutable();
            for (int i = 0; i < size; i++) {
                K k = (K) s.readObject();
                tempMap = tempMap.assoc(k, k);
            }
            theMap = tempMap.immutable();
        }

        private Object readResolve() {
            return PersistentHashSet.ofMap(theMap);
        }
    }

    private Object writeReplace() {
        return new SerializationProxy<>(impl);
    }

    private void readObject(java.io.ObjectInputStream in) throws IOException, ClassNotFoundException {
        throw new InvalidObjectException("Proxy required");
    }

    // ===================================== Instance Methods =====================================
    @Override
    public boolean contains(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the Equator used by this set for equals comparisons and hashCodes
     */
    public Equator<E> equator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public PersistentHashSet<E> without(E key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public PersistentHashSet<E> put(E o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Override public Sequence<E> seq() { return impl.seq().map(e -> e.getKey()); }
    @NotNull
    @Override
    public UnmodIterator<E> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Contract(pure = true)
    @NotNull
    public MutHashSet<E> mutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class MutHashSet<E> extends AbstractUnmodSet<E> implements MutSet<E> {

        MutMap<E, E> impl;

        MutHashSet(MutMap<E, E> impl) {
            this.impl = impl;
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NotNull
        @Override
        public MutHashSet<E> put(E val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NotNull
        @Override
        public UnmodIterator<E> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public boolean contains(Object key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NotNull
        @Override
        public MutHashSet<E> without(E key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Contract(pure = true)
        @NotNull
        public PersistentHashSet<E> immutable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}

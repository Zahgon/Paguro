// Copyright 2015-04-13 PlanBase Inc. & Glen Peterson
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
package org.organicdesign.fp.collections;

import org.jetbrains.annotations.NotNull;
import org.organicdesign.fp.tuple.Tuple2;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * An unmodifiable map.
 * This cannot extend Collection because the remove() method would then be inherited
 * from both Collection and Map and Collection.remove() returns a boolean while Map.remove() returns
 * a V (the type of the value in the key/value pair).  Maybe an UnmodSizedIterable is called for?
 */
public interface UnmodMap<K, V> extends Map<K, V>, UnmodIterable<UnmodMap.UnEntry<K, V>>, Sized {

    // ========================================== Static ==========================================
    /**
     * A map entry (key-value pair).  The <tt>UnmodMap.entrySet</tt> method returns
     * a collection-view of the map, whose elements are of this class.  The
     * <i>only</i> way to obtain a reference to a map entry is from the
     * iterator of this collection-view.
     *
     * @see UnmodMap#entrySet()
     */
    interface UnEntry<K, V> extends Map.Entry<K, V> {

        class EntryToUnEntryIter<K, V> implements UnmodIterator<UnEntry<K, V>> {

            //, Serializable {
            // For serializable.  Make sure to change whenever internal data format changes.
            // private static final long serialVersionUID = 20160903082500L;
            private final Iterator<Entry<K, V>> innerIter;

            EntryToUnEntryIter(Iterator<Entry<K, V>> i) {
                innerIter = i;
            }

            @Override
            public boolean hasNext() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @NotNull
            public UnEntry<K, V> next() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        class EntryToUnEntrySortedIter<K, V> extends EntryToUnEntryIter<K, V> implements UnmodSortedIterator<UnEntry<K, V>> {

            //, Serializable {
            // For serializable.  Make sure to change whenever internal data format changes.
            //            private static final long serialVersionUID = 20160903082500L;
            EntryToUnEntrySortedIter(Iterator<Entry<K, V>> i) {
                super(i);
            }
        }

        class UnmodKeyIter<K, V> implements UnmodIterator<K> {

            //, Serializable {
            // For serializable.  Make sure to change whenever internal data format changes.
            // private static final long serialVersionUID = 20160903174100L;
            private final Iterator<? extends Map.Entry<K, V>> iter;

            UnmodKeyIter(Iterator<? extends Map.Entry<K, V>> i) {
                iter = i;
            }

            @Override
            public boolean hasNext() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public K next() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        class UnmodSortedKeyIter<K, V> extends UnmodKeyIter<K, V> implements UnmodSortedIterator<K> {

            // , Serializable {
            // For serializable.  Make sure to change whenever internal data format changes.
            //            private static final long serialVersionUID = 20160903174100L;
            UnmodSortedKeyIter(Iterator<? extends Map.Entry<K, V>> i) {
                super(i);
            }
        }

        class UnmodValIter<K, V> implements UnmodIterator<V> {

            //, Serializable {
            // For serializable.  Make sure to change whenever internal data format changes.
            // private static final long serialVersionUID = 20160903174100L;
            private final Iterator<? extends Map.Entry<K, V>> iter;

            UnmodValIter(Iterator<? extends Map.Entry<K, V>> i) {
                iter = i;
            }

            @Override
            public boolean hasNext() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public V next() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        class UnmodSortedValIter<K, V> extends UnmodValIter<K, V> implements UnmodSortedIterator<V> {

            // , Serializable {
            // For serializable.  Make sure to change whenever internal data format changes.
            //            private static final long serialVersionUID = 20160903174100L;
            UnmodSortedValIter(Iterator<? extends Map.Entry<K, V>> i) {
                super(i);
            }
        }

        @NotNull
        static <K, V> UnmodIterator<UnEntry<K, V>> entryIterToUnEntryUnIter(Iterator<Entry<K, V>> innerIter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NotNull
        static <K, V> UnmodSortedIterator<UnEntry<K, V>> entryIterToUnEntrySortedUnIter(Iterator<Entry<K, V>> innerIter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // This should be done with a cast, not with code.
        //        static <K,V> UnmodSortedIterator<UnEntry<K,V>> unSortIterEntToUnSortIterUnEnt(
        //                UnmodSortedIterator<Entry<K,V>> innerIter) {
        //            return new UnmodSortedIterator<UnEntry<K, V>>() {
        //                @Override public boolean hasNext() { return innerIter.hasNext(); }
        //                @Override public UnEntry<K, V> next() {
        //                    return UnmodMap.UnEntry.entryToUnEntry(innerIter.next());
        //                }
        //            };
        //        }
        //
        /**
         *         Not compatible with immutability - use
         *         {@link ImMap#assoc(Object, Object)}
         *         instead because it returns a new map.
         */
        @Override
        @Deprecated
        default V setValue(V value) {
            throw new UnsupportedOperationException("Modification attempted");
        }
    }

    // ========================================= Instance =========================================
    // Modification Operations
    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default void clear() {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default V compute(K key, @NotNull BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default V computeIfAbsent(K key, @NotNull Function<? super K, ? extends V> mappingFunction) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default V computeIfPresent(K key, @NotNull BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    // boolean	containsKey(Object key)
    // boolean	containsValue(Object value)
    /**
     *     Most maps are not designed for this - the default implementation has O(n) performance.
     *     {@inheritDoc}
     */
    // This is the place to define this slow operation so that it can be used in
    // values().contains(), UnmodSortedMap.containsValue() and UnmodSortedMap.values().contains().
    @Override
    default boolean containsValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Returns a view of the mappings contained in this map.  The set will contain UnmodMap.UnEntry
     *     items, but that return signature is illegal in Java, so you'll just have to remember. An
     *     UnmodMap is iterable, so this method is probably not nearly as useful as it once was.
     *
     *     {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodSet<Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // boolean	equals(Object o)
    //    @Override default boolean equals(Object other) {
    //        // Cheapest operation first...
    //        if (this == other) { return true; }
    //
    //        if ( (other == null) ||
    //                !(other instanceof Map) ||
    //                (this.hashCode() != other.hashCode()) ) {
    //            return false;
    //        }
    //        // Details...
    //        final Map that = (Map) other;
    //        if (this.size() != that.size()) {
    //            return false;
    //        }
    //        return this.entrySet().containsAll(that.entrySet());
    //    }
    // default void	forEach(BiConsumer<? super K,? super V> action)
    // V	get(Object key)
    // default V	getOrDefault(Object key, V defaultValue)
    //    @Override default int hashCode() {
    //        if (size() == 0) { return 0; }
    //        return Arrays.hashCode(entrySet().toArray());
    //    };
    /**
     * {@inheritDoc}
     */
    @Override
    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Returns a view of the keys contained in this map.  An UnmodMap is iterable, so this method
     *     is probably not nearly as useful as it once was.
     *
     *     {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodSet<K> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    default UnmodIterator<K> keyIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    default UnmodIterator<V> valIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default V merge(K key, @NotNull V value, @NotNull BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     *     Not compatible with immutability - use
     *     {@link ImMap#assoc(Object, Object)}
     *     instead because it returns a new map.
     */
    @Override
    @Deprecated
    default V put(K key, V value) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default void putAll(@NotNull Map<? extends K, ? extends V> m) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default V putIfAbsent(K key, V value) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default V remove(Object key) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default boolean remove(Object key, Object value) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default boolean replace(K key, V oldValue, V newValue) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default V replace(K key, V value) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default void replaceAll(BiFunction<? super K, ? super V, ? extends V> function) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    // int	size()
    /**
     *     This method has been deprecated because it is impossible to implement equals() or hashCode()
     *     on the resulting collection, and calling this method is probably at least a missed opportunity,
     *     if not an outright error.  Use an UnmodMap as an UnmodIterable&lt;UnmodMap.UnEntry&gt; instead.
     *
     *     If you don't care about eliminating duplicate values, and want a compatible return type call:
     *     <pre><code>myMap.map((UnEntry&lt;K,V&gt; entry) -&gt; entry.getValue())
     *             .toImSet();</code></pre>
     *
     *     If you want to keep a count of duplicates, try something like this, but it has a different
     *     signature:
     *     <pre><code>ImMap&lt;V,Integer&gt; valueCounts = myMap.fold(PersistentHashMap.empty(),
     *                     (ImMap&lt;V,Integer&gt; accum, UnEntry&lt;K,V&gt; origEntry) -&gt; {
     *                             V inVal = origEntry.getValue();
     *                             return accum.assoc(inVal,
     *                                                accum.getOrElse(inVal, 0) + 1);
     *                         });</code></pre>
     *
     *     You really shouldn't turn values() into a List, because a List has order and an unsorted Map
     *     is unordered by key, and especially unordered by value.  On a SortedMap, List is the proper
     *     return type.
     *
     *     java.util.HashMap.values() returns an instance of java.util.HashMap.Values which does *not*
     *     have equals() or hashCode() defined.  This is because List.equals() and Set.equals() return
     *     not-equal when compared to a Collection.  There is no good way to implement a reflexive
     *     equals with both of those because they are just too different.  Ultimately, Collection just
     *     isn't specific enough to instantiate, but we do it anyway here for backward compatibility.
     *     We don't implement equals() or hashCode() either because the result could have duplicates.
     *     If the Map isn't sorted, the result could have random ordering.
     *
     *     {@inheritDoc}
     */
    @Override
    @Deprecated
    @NotNull
    default UnmodCollection<V> values() {
        class Impl implements UnmodCollection<V>, Serializable {

            // For serializable.  Make sure to change whenever internal data format changes.
            private static final long serialVersionUID = 20160903104400L;

            private final UnmodMap<K, V> parent;

            private Impl(UnmodMap<K, V> p) {
                parent = p;
            }

            @SuppressWarnings("SuspiciousMethodCalls")
            @Override
            public boolean contains(Object o) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @NotNull
            @Override
            public UnmodIterator<V> iterator() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public int size() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @NotNull
            public String toString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        return new Impl(this);
    }
}

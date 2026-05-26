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

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import org.jetbrains.annotations.NotNull;
import org.organicdesign.fp.tuple.Tuple2;

/**
 * An unmodifiable SortedMap.
 */
public interface UnmodSortedMap<K, V> extends UnmodMap<K, V>, SortedMap<K, V>, UnmodSortedIterable<UnmodMap.UnEntry<K, V>> {

    // ========================================= Instance =========================================
    // public Comparator<? super K>	comparator()
    /**
     *     Returns a view of the mappings contained in this map.  The set should actually contain
     *     UnmodMap.Entry items, but that return signature is illegal in Java, so you'll just have to
     *     remember.
     */
    @NotNull
    @Override
    default UnmodSortedSet<Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // public  K	firstKey()
    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodSortedMap<K, V> headMap(K toKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    /** {@inheritDoc} */
    //    @Override default UnmodSortedIterator<UnEntry<K,V>> iterator() {
    //        return UnmodMap.UnEntry.unSortIterEntToUnSortIterUnEnt(entrySet().iterator());
    //    }
    @NotNull
    @Override
    default UnmodSortedIterator<K> keyIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    default UnmodSortedIterator<V> valIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a view of the keys contained in this map.
     */
    @NotNull
    @Override
    default UnmodSortedSet<K> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // public  K	lastKey()
    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    UnmodSortedMap<K, V> subMap(K fromKey, K toKey);

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    UnmodSortedMap<K, V> tailMap(K fromKey);

    /**
     *     This method is deprecated on UnmodMap because equals() and hashCode() cannot be implemented
     *     on the resulting collection, but the guaranteed order of the result in a SortedMap makes this
     *     able to return a List.  It's still an unnecessary convenience method and you should use
     *     this map as an Iterable instead for consistency in dealing with all maps.
     *
     *     <pre><code>mySortedMap.map((UnEntry&lt;K,V&gt; entry) -&gt; entry.getValue())
     *             .toImList();</code></pre>
     *
     *     {@inheritDoc}
     */
    @NotNull
    @SuppressWarnings("deprecation")
    @Override
    default UnmodSortedCollection<V> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    // Methods inherited from interface java.util.Map
    // clear, compute, computeIfAbsent, computeIfPresent, containsKey, containsValue, equals, forEach, get, getOrDefault, hashCode, isEmpty, merge, put, putAll, putIfAbsent, remove, remove, replace, replace, replaceAll, size
}

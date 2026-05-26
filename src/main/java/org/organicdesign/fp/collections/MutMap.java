// Copyright 2016 PlanBase Inc. & Glen Peterson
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

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

/**
 * Interface for mutable (hash) map builder.
 */
public interface MutMap<K, V> extends BaseUnsortedMap<K, V> {

    /**
     * {@inheritDoc}
     */
    @Override
    @Contract(mutates = "this")
    @NotNull
    MutMap<K, V> assoc(K key, V val);

    /**
     * {@inheritDoc}
     */
    @Override
    @Contract(mutates = "this")
    @NotNull
    default MutMap<K, V> assoc(@NotNull Map.Entry<K, V> entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NotNull
    default MutSet<Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a mutable view of the keys contained in this map.
     */
    @Override
    @NotNull
    default MutSet<K> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an immutable version of this mutable map.
     */
    @NotNull
    ImMap<K, V> immutable();

    /**
     * {@inheritDoc}
     */
    @Override
    @Contract(mutates = "this")
    @NotNull
    MutMap<K, V> without(K key);
}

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

import java.util.Comparator;
import java.util.SortedSet;
import org.jetbrains.annotations.NotNull;

/**
 * An unmodifiable SortedSet.
 */
public interface UnmodSortedSet<E> extends UnmodSet<E>, SortedSet<E>, UnmodSortedCollection<E> {

    /**
     * {@inheritDoc}
     */
    @SuppressWarnings("unchecked")
    @Override
    @NotNull
    default UnmodSortedSet<E> headSet(E toElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Iterates over contents in a guaranteed order.
     *     {@inheritDoc}
     */
    @NotNull
    @Override
    UnmodSortedIterator<E> iterator();

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    UnmodSortedSet<E> subSet(E fromElement, E toElement);

    /**
     * {@inheritDoc}
     */
    // Note: there is no simple default implementation because subSet() is exclusive of the given
    // end element and there is no way to reliably find an element exactly larger than last().
    // Otherwise we could just return subSet(fromElement, last());
    @Override
    @NotNull
    UnmodSortedSet<E> tailSet(E fromElement);
}

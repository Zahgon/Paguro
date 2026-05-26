// Copyright 2015 PlanBase Inc. & Glen Peterson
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
import org.organicdesign.fp.function.Fn2;
import java.util.*;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/**
 * Formalizes the return type of {@link java.util.Collections#unmodifiableList(List)}, deprecating
 * mutator methods and implementing them to throw exceptions.  You could think of this as
 * "clearing the slate" to a point where immutable, functional, fluent interfaces can be built again.
 */
public interface UnmodList<E> extends List<E>, UnmodSortedCollection<E> {

    // ========================================== Static ==========================================
    /**
     *     Implements equals and hashCode() methods compatible with java.util.List (which ignores order)
     *     to make defining unmod lists easier.
     */
    abstract class AbstractUnmodList<E> extends AbstractUnmodIterable<E> implements UnmodList<E> {

        @SuppressWarnings("unchecked")
        @Override
        public boolean equals(Object other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * This implementation is compatible with java.util.AbstractList but O(n).
         */
        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     *     Apply the given function against all unique pairings of items in the list.  Does this belong on
     *     Fn2 instead of List?
     */
    static <T> void permutations(@NotNull List<T> items, @NotNull Fn2<? super T, ? super T, ?> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ========================================= Instance =========================================
    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @SuppressWarnings("deprecation")
    @Override
    @Deprecated
    default boolean add(E e) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default void add(int index, E element) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @SuppressWarnings("deprecation")
    @Override
    @Deprecated
    default boolean addAll(@NotNull Collection<? extends E> c) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default boolean addAll(int index, @NotNull Collection<? extends E> c) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @SuppressWarnings("deprecation")
    @Override
    @Deprecated
    default void clear() {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     *     This method is deprecated because implementing it on a List has O(n) performance.  It will
     *     never go away because it's declared on java.util.Collection which List extends.  It still
     *     shouldn't be used.
     *
     *     If you need repeated or fast contains() tests, use a Set instead of a List.
     *     SortedSet.contains() has O(log2 n) performance.  HashSet.contains() has O(1) performance!
     *     If you truly need a one-shot contains test, iterate the list manually, or override the
     *     deprecation warning, but include a description of why you need to use a List instead of some
     *     kind of Set or Map!
     */
    @Override
    @Deprecated
    default boolean contains(Object o) {
        for (Object item : this) {
            if (Objects.equals(item, o)) {
                return true;
            }
        }
        return false;
    }

    /**
     *     The default implementation of this method has O(this.size() + that.size()) or O(n) performance.
     *     So even though contains() is impossible to implement efficiently for Lists, containsAll()
     *     has a decent implementation (brute force would be O(this.size() * that.size()) or O(n^2) ).
     */
    @Override
    default boolean containsAll(@NotNull Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //boolean	equals(Object o)
    //E	get(int index)
    //int	hashCode()
    /**
     *     The default implementation of this method has O(this.size()) performance.  If you call this
     *     much, you probably want to use a Map&lt;Integer,T&gt; instead for O(1) performance.
     */
    @Override
    default int indexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A convenience method to check if size is 0
     */
    @Override
    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A convenience method to get a listIterator.
     */
    @Override
    @NotNull
    default UnmodSortedIterator<E> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The default implementation of this method has O(this.size()) performance.
     */
    @Override
    default int lastIndexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodListIterator<E> listIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}  Subclasses should override this when they can do so more efficiently.
     */
    @Override
    @NotNull
    default UnmodListIterator<E> listIterator(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default E remove(int index) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @SuppressWarnings("deprecation")
    @Override
    @Deprecated
    default boolean remove(Object o) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @SuppressWarnings("deprecation")
    @Override
    @Deprecated
    default boolean removeAll(@NotNull Collection<?> c) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default void replaceAll(UnaryOperator<E> operator) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @SuppressWarnings("deprecation")
    @Override
    @Deprecated
    default boolean retainAll(@NotNull Collection<?> c) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default E set(int index, E element) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    //int	size()
    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @Override
    @Deprecated
    default void sort(Comparator<? super E> c) {
        throw new UnsupportedOperationException("Modification attempted");
    }

    //default Spliterator<E> spliterator()
    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    default UnmodList<E> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     This method goes against Josh Bloch's Item 25: "Prefer Lists to Arrays", but is provided for
     *     backwards compatibility in some performance-critical situations.  If you really need an array,
     *     consider using the somewhat type-safe version of this method instead, but read the caveats
     *     first.
     *
     *     {@inheritDoc}
     */
    @Override
    default Object @NotNull [] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method goes against Josh Bloch's Item 25: "Prefer Lists to Arrays", but is provided for
     * backwards compatibility in some performance-critical situations.  If you need to create an
     * array, the best way to use this method is:
     *
     * <code>MyThing[] things = col.toArray(new MyThing[coll.size()]);</code>
     *
     * Calling this method any other way causes unnecessary work to be done - memory
     * allocation and potential garbage collection if the passed array is too small,
     * the work of filling the end of the array with nulls if it is too large.
     *
     * {@inheritDoc}
     */
    @SuppressWarnings("SuspiciousToArrayCall")
    @Override
    default <T> T @NotNull [] toArray(T @NotNull [] as) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //Methods inherited from interface java.util.Collection
    //parallelStream, removeIf, stream
    /**
     * Not allowed - this is supposed to be unmodifiable
     */
    @SuppressWarnings("deprecation")
    @Override
    @Deprecated
    default boolean removeIf(Predicate<? super E> filter) {
        throw new UnsupportedOperationException("Modification attempted");
    }
    //Methods inherited from interface java.lang.Iterable
    //forEach
}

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
import org.jetbrains.annotations.Nullable;
import java.util.Comparator;

/**
 * An Equator represents an equality context in a way that is analgous to the java.util.Comparator
 * interface.
 * <a href="http://glenpeterson.blogspot.com/2013/09/object-equality-is-context-relative.html" target="_blank">Comparing Objects is Relative</a>
 * This will need to be passed to Hash-based collections the way a Comparator is passed to tree-based
 * ones.
 *
 * The method names hash() and eq() are intentionally elisions of hashCode() and equals() so that your
 * IDE will suggest the shorter name as you start typing which is almost always what you want.
 * You want the hash() and eq() methods because that's how Equators compare things.  You don't want
 * an equator's .hashCode() or .equals() methods because those are for comparing *Equators* and are
 * inherited from java.lang.Object.  I'd deprecate those methods, but you can't do that on an
 * interface.
 *
 * A common mistake is to implement an Equator, ComparisonContext, or Comparator as an anonymous class
 * or lambda, then be surprised when it is can't be serialized, or is deserialized as null.  These
 * one-off classes are often singletons, which are easiest to serialize as enums.  If your
 * implementation requires generic type parameters, observe how {@link #defaultEquator()} tricks
 * the type system into using generic type parameters (correctly) with an enum.
 */
public interface Equator<T> {

    // ============================================= Static ========================================
    // Enums are serializable and lambdas are not.  Therefore enums make better singletons.
    enum Equat implements Equator<Object> {

        /**
         *         Assumes the object is not an array.  Default array.equals() is == comparison which is probably not what
         *         you want.
         */
        DEFAULT {

            @Override
            public int hash(@Nullable Object o) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean eq(@Nullable Object o1, @Nullable Object o2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }

    @SuppressWarnings("unchecked")
    @NotNull
    static <T> Equator<T> defaultEquator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Enums are serializable and lambdas are not.  Therefore, enums make better singletons.
    enum Comp implements Comparator<Comparable<Object>> {

        DEFAULT {

            @Override
            public int compare(Comparable<Object> o1, Comparable<Object> o2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }

    @SuppressWarnings("unchecked")
    @NotNull
    static <T> Comparator<T> defaultComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This is the guts of building a comparator from Comparables.
     */
    static int doCompare(Comparable<Object> o1, Comparable<Object> o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ========================================= Instance =========================================
    /**
     *     An integer digest used for very quick "can-equal" testing.
     *     This method MUST return equal hash codes for equal objects.
     *     It should USUALLY return unequal hash codes for unequal objects.
     *     You should not change mutable objects while you rely on their hash codes.
     *     That said, if a mutable object's internal state changes, the hash code generally must change to
     *     reflect the new state.
     *     The name of this method is short so that auto-complete can offer it before hashCode().
     */
    int hash(T t);

    /**
     *     Determines whether two objects are equal.  The name of this method is short so that
     *     auto-complete can offer it before equals().
     *
     *     You can do anything you want here, but consider having null == null but null != anything else.
     *
     *     @return true if this Equator considers the two objects to be equal.
     */
    boolean eq(T o1, T o2);

    /**
     *     Returns true if two objects are NOT equal.  By default, just delegates to {@link #eq(Object, Object)} and reverses
     *     the result.
     *
     *     @return true if this Equator considers the two objects to NOT be equal.
     */
    default boolean neq(T o1, T o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

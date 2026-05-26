// Copyright (c) 2014-03-08 PlanBase Inc. & Glen Peterson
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

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/**
 * An efficient (in both time and memory) implementation of List.  If you want to compare a RangeOfInt
 * to generic List&lt;Integer&gt;, use RangeOfInt.LIST_EQUATOR so that the hashCodes will be
 * compatible.
 *
 * A RangeOfInt is an indexed sequence of integers.  It currently assumes a step of 1.
 * Like everything in Java and similar classes in Clojure, Python, and Scala, it is inclusive of the
 * start value but exclusive of the end.
 *
 * In theory, a class like this could be made for anything that can provide it's next() and previous()
 * item and a size.  To do that, Integer would need to implement something that defined what the
 * next() and previous() values.  Currently limited to Integer.MIN_VALUE to Integer.MAX_VALUE.
 */
// Note: In theory, this could implement both List<Integer> and SortedSet<Integer>
public class RangeOfInt implements UnmodList<Integer>, Serializable {

    // Enums are serializable and anonymous classes are not.  Therefore enums make better singletons.
    public enum Equat implements Equator<List<Integer>> {

        LIST {

            /**
             *             This is an *inefficient* hash code for RangeOfInt, but it is compatible with List.
             *             @param integers the list
             *             @return a HashCode which is compatible with java.util.List of the same integers as
             *             a range.
             */
            @Override
            public int hash(List<Integer> integers) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean eq(List<Integer> o1, List<Integer> o2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }

    //    public static RangeOfInt of(int s, int e) {
    //        if (e < s) {
    //            throw new IllegalArgumentException("end of range must be >= start of range");
    //        }
    //        return new RangeOfInt(s, e);
    //    }
    @NotNull
    public static RangeOfInt of(@NotNull Number s, @NotNull Number e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    @NotNull
    public static RangeOfInt of(@NotNull Number e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    public static RangeOfInt of(int s, int e) { return of((int) s, (int) e); }
    // ==================================== Instance Variables ====================================
    private final int start;

    private final int end;

    private transient int size;

    // ======================================== Constructor ========================================
    private RangeOfInt(int s, int e) {
        start = s;
        end = e;
        size = (end - start);
    }

    // ======================================= Serialization =======================================
    // For serializable.  Make sure to change whenever internal data format changes.
    private static final long serialVersionUID = 20160906061300L;

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        size = end - start;
    }

    // ===================================== Instance Methods =====================================
    //    public int start() { return start; }
    //    public int end() { return end; }
    /**
     *     Returns true if the number is within the bounds of this range (low end incluive, high end
     *     exclusive).  In math terms, returns true if the argument is [low, high).  False
     *     otherwise.  This is an efficient method when the compiler can see that it's being passed a
     *     primitive int, but contains(Object o) delegates to this method when it's passed a reasonable
     *     and unambiguous argument.
     */
    public boolean contains(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Though this overrides List.contains(Object o), it is effectively a convenience method for
     *     calling contains(int i).  Therefore, it only accepts Integers, Longs, BigIntegers, and
     *     Strings that parse as signed decimal Integers.  It does not accept Numbers since they can't
     *     easily be checked for truncation and floating-point might not round properly with respect to
     *     bounds, or might not make sense if you are using your range to define a set of integers.
     *     Handles truncation (returns false) for the types it accepts.  Throws exceptions for types it
     *     does not accept.
     *
     *     Thanks for all the help from codereview.stackexchange:
     *     http://codereview.stackexchange.com/questions/100846/rounding-and-truncation-in-intrange-containsobject-o
     *
     *     @param o an Integer, Long, BigInteger, or String that parses as a signed decimal Integer.
     *     @return true if the number is within the bounds of this range (high end is exclusive).  False
     *     otherwise.
     *     @throws IllegalArgumentException if the argument is not an Integer, Long, BigInteger, or
     *     String.
     *     @throws NumberFormatException if a String argument cannot be parsed using Integer.valueOf().
     */
    @SuppressWarnings("deprecation")
    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer get(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Unlike most implementations of List, this method has excellent O(1) performance!
     *     {@inheritDoc}
     */
    @Override
    public int indexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Unlike most implementations of List, this method has excellent O(1) performance!
     *     {@inheritDoc}
     */
    @Override
    public int lastIndexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Override
    //    public int hashCode() {
    //        // My theory is that we can compute a hashCode compatible with ArrayList using
    //        // sum of a series.  Maybe the summing hashCode truncates differently on overflow, but I
    //        // thought this was worth a try.
    //
    //        // size * (start + end) / 2
    //        // But convert to long to avoid premature overflow
    //        long tmp = ((long) start) + ((long) end);
    //        tmp = tmp * (long) size;
    //        return (int) (tmp / 2L);
    //    }
    //    @Override
    //    public boolean equals(Object other) {
    //        if (this == other) { return true; }
    //        if ( !(other instanceof List) ) { return false; }
    //
    //        // Fast compare for other int ranges:
    //        if (other instanceof RangeOfInt) {
    //            final RangeOfInt that = (RangeOfInt) other;
    //            return (this.start == that.start) &&
    //                   (this.end == that.end);
    //        }
    //
    //        // Slower compare for other lists:
    //        final List that = (List) other;
    //        // This is not a database object; compare "significant" fields here.
    //        return UnmodSortedIterable.equals(this, UnmodSortedIterable.castFromList(that));
    //    }
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     {@inheritDoc}
     *     Iterates from start of range (inclusive) up-to, but excluding, the end of the range.
     *     I'm not sure this is a good idea, but Python, Clojure, Scala, and just about everything in
     *     Java expects similar behavior.
     */
    @NotNull
    @Override
    public UnmodListIterator<Integer> listIterator(final int startIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NotNull
    @Override
    public RangeOfInt subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

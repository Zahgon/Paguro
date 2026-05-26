package org.organicdesign.fp.collections;

import java.lang.reflect.Array;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.organicdesign.fp.tuple.Tuple2;

/**
 *  Cowry is short for Copy On Write aRraY and contains utilities for doing this quickly and correctly.
 *  While a key goal of Paguro is to get away from working with arrays, you still need to do it sometimes and
 *  shouldn't have to re-implement common copy-on-write modifictions.
 *
 *  Never, ever, ever do this:
 *  <pre>{@code
 * // Evil, bad, and wrong!
 * (Class<T>) items[0].getClass()
 * }</pre>
 *
 *  If you are using an array of Numbers and the first item is an Integer and the second a Double,
 *  You'll get an array of Integers which will blow up when you try to add a Double.
 *
 *  This class is final and cannot be instantiated.
 *  Created by gpeterso on 5/21/2017.
 */
@SuppressWarnings("WeakerAccess")
public final class Cowry {

    private Cowry() {
        throw new UnsupportedOperationException("Do not instantiate");
    }

    /**
     * We only one empty array and it makes the code simpler than pointing to null all the time.
     * Have to time the difference between using this and null.  The only difference I can imagine
     * is that this has an address in memory and null does not, so it could save a memory lookup
     * in some places.
     *
     * Since no objects are ever added to or removed from an empty array, it is effectively immutable
     * and there only ever needs to be one.  It also turns out that the type doesn't matter.
     */
    static final Object @NotNull [] EMPTY_ARRAY = new Object[0];

    // =================================== Array Helper Functions ==================================
    // Helper function to return the empty array of whatever type you need.
    @SuppressWarnings("unchecked")
    public static <T> T @NotNull [] emptyArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    // Thank you jeannicolas
    //    // http://stackoverflow.com/questions/80476/how-can-i-concatenate-two-arrays-in-java
    //    private static <T> T[] arrayGenericConcat(T[] a, T[] b) {
    //        int aLen = a.length;
    //        int bLen = b.length;
    //
    //        @SuppressWarnings("unchecked")
    //        T[] c = (T[]) Array.newInstance(a.getClass().getComponentType(), aLen + bLen);
    //        System.arraycopy(a, 0, c, 0, aLen);
    //        System.arraycopy(b, 0, c, aLen, bLen);
    //
    //        return c;
    //    }
    /**
     * Helper function to avoid type warnings.
     * @return an Object[1] containing the single element.
     */
    @SuppressWarnings("unchecked")
    static <T> T @NotNull [] singleElementArray(T elem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper function to avoid type warnings.
     * @param elem the item to put in the array.
     * @param tClass the class of the array.
     * @return an array of the appropriate class containing the single element.
     */
    @SuppressWarnings("unchecked")
    public static <T> T @NotNull [] singleElementArray(T elem, @Nullable Class<T> tClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new array one longer than the given one, with the specified item inserted at the specified index.
     * @param item The item to insert
     * @param items The original array (will not be modified)
     * @param idx the index to insert the item at.
     * @param tClass The runtime class to store in the new array (or null for an Object array).
     * @return A copy of the given array with the additional item at the appropriate index
     *         (will be one longer than the original array).
     */
    public static <T> T @NotNull [] insertIntoArrayAt(T item, T @NotNull [] items, int idx, @Nullable Class<T> tClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new array containing the first n items of the given array.
     *
     * @param items the items to copy
     * @param length the maximum length of the new array
     * @param tClass the class of the items in the array (null for Object)
     * @return a copy of the original array with the given length
     */
    public static <T> T @NotNull [] arrayCopy(T @NotNull [] items, int length, @Nullable Class<T> tClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    private static <T> T[] insertIntoArrayAt(T item, T[] items, int idx) {
    //        return insertIntoArrayAt(item, items, idx, null);
    //    }
    /**
     *     Called splice, but handles precat (idx = 0) and concat (idx = origItems.length).
     *     @param insertedItems the items to insert
     *     @param origItems the original items.
     *     @param idx the index to insert new items at
     *     @param tClass the class of the resulting new array
     *     @return a new array with the new items inserted at the proper position of the old array.
     */
    public static <A> A @NotNull [] spliceIntoArrayAt(A @NotNull [] insertedItems, A @NotNull [] origItems, int idx, @Nullable Class<A> tClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    private static int[] replaceInIntArrayAt(int replacedItem, int[] origItems, int idx) {
    //        // Make an array that big enough.  It's too bad that the JVM bothers to
    //        // initialize this with nulls.
    //        int[] newItems = new int[origItems.length];
    //        System.arraycopy(origItems, 0, newItems, 0, origItems.length);
    //        newItems[idx] = replacedItem;
    //        return newItems;
    //    }
    public static <T> T @NotNull [] replaceInArrayAt(T replacedItem, T @NotNull [] origItems, int idx, @Nullable Class<T> tClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Only call this if the array actually needs to be split (0 &lt; splitPoint &lt; orig.length).
     *     @param orig array to split
     *     @param splitIndex items less than this index go in the left, equal or greater in the right.
     *     @return a pair of leftItems and rightItems
     */
    @NotNull
    public static <T> Tuple2<T @NotNull [], T @NotNull []> splitArray(T @NotNull [] orig, int splitIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Only call this if the array actually needs to be split (0 &lt; splitPoint &lt; orig.length).
     *     @param orig array to split
     *     @param splitIndex items less than this index go in the left, equal or greater in the right.
     *     @return a 2D array of leftItems then rightItems
     */
    public static int @NotNull [] @NotNull [] splitArray(int @NotNull [] orig, int splitIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    //    static <T> T[] truncateArray(T[] origItems, int newLength, Class<T> tClass) {
    //        if (origItems.length == newLength) {
    //            return origItems;
    //        }
    //
    //        @SuppressWarnings("unchecked")
    //        T[] newItems = (T[]) ((tClass == null) ? new Object[newLength]
    //                                               : Array.newInstance(tClass, newLength) );
    //
    //        //                      src, srcPos,    dest,destPos, length
    //        System.arraycopy(origItems, 0, newItems, 0, newLength);
    //        return newItems;
    //    }
}

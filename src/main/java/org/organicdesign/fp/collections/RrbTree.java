// Copyright 2016-05-28 PlanBase Inc. & Glen Peterson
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
import org.jetbrains.annotations.Nullable;
import org.organicdesign.fp.function.Fn0;
import org.organicdesign.fp.indent.Indented;
import org.organicdesign.fp.oneOf.Option;
import org.organicdesign.fp.tuple.Tuple2;
import org.organicdesign.fp.tuple.Tuple4;
import java.io.*;
import java.util.Arrays;
import java.util.List;
import static org.organicdesign.fp.collections.Cowry.*;
import static org.organicdesign.fp.indent.IndentUtils.arrayString;
import static org.organicdesign.fp.indent.IndentUtils.indentSpace;

/**
 * <p>An RRB Tree is an immutable List (like Clojure's PersistentVector) that also supports random inserts, deletes,
 * and can be split and joined back together in logarithmic time.
 * This is based on the paper, "RRB-Trees: Efficient Immutable Vectors" by Phil Bagwell and
 * Tiark Rompf, with the following differences:</p>
 *
 * <ul>
 * <li>The Relaxed nodes can be sized between n/3 and 2n/3 (Bagwell/Rompf specify n and n-1)</li>
 * <li>The Join operation sticks the shorter tree unaltered into the larger tree (except for very
 * small trees which just get concatenated).</li>
 * </ul>
 *
 * <p>Details were filled in from the Cormen, Leiserson, Rivest &amp; Stein Algorithms book entry
 * on B-Trees.  Also with an awareness of the Clojure PersistentVector by Rich Hickey.  All errors
 * are by Glen Peterson.</p>
 *
 * <h4>History (what little I know):</h4>
 * 1972: B-Tree: Rudolf Bayer and Ed McCreight<br>
 * 1998: Purely Functional Data Structures: Chris Okasaki<br>
 * 2007: Clojure's Persistent Vector (and HashMap) implementations: Rich Hickey<br>
 * 2012: RRB-Tree: Phil Bagwell and Tiark Rompf<br>
 *
 * <p>Compared to other collections (timings summary from 2017-06-11):</p>
 *
 * <ul>
 * <li>append() - {@link ImRrbt} varies between 90% and 100% of the speed of {@link PersistentVector} (biggest difference above 100K).
 * {@link MutRrbt} varies between 45% and 80% of the speed of
 * {@link PersistentVector.MutVector} (biggest difference from 100 to 1M).</li>
 * <li>get() - varies between 50% and 150% of the speed of PersistentVector (PV wins above 1K) if you build RRB using append().
 * If you build rrb using random inserts (worst case), it goes from 90% at 10 items down to 15% of the speed of the PV at 1M items.</li>
 * <li>iterate() - is about the same speed as PersistentVector</li>
 * <li>insert(0, item) - beats ArrayList above 1K items (worse than ArrayList below 100 items).</li>
 * <li>insert(random, item) - beats ArrayList above 10K items (worse than ArrayList until then).</li>
 * <li>O(log n) split(), join(), and remove() (not timed yet).</li>
 * </ul>
 *
 * <p>Latest detailed timing results are
 * <a target="_blank" href="https://docs.google.com/spreadsheets/d/1D0bjfsHpmK7aJzyE2WwArlioI6w69YhZ2f-x0yM6_Z0/edit?usp=sharing">here</a>.</p>
 */
@SuppressWarnings("WeakerAccess")
public abstract class RrbTree<E> implements BaseList<E>, Indented {

    // Focus is like the tail in Rich Hickey's Persistent Vector, but named after the structure
    // in Scala's implementation.  Tail and focus are both designed to allow repeated appends or
    // inserts to the same area of a vector to be done in constant time.  Tail only handles appends
    // but this can handle repeated inserts to any area of a vector.
    /**
     * Mutable version of an {@link RrbTree}.  Timing information is available there.
     */
    public static class MutRrbt<E> extends RrbTree<E> implements MutList<E> {

        private E @NotNull [] focus;

        private int focusStartIndex;

        private int focusLength;

        @NotNull
        private Node<E> root;

        private int size;

        MutRrbt(E @NotNull [] f, int fi, int fl, @NotNull Node<E> r, int s) {
            focus = f;
            focusStartIndex = fi;
            focusLength = fl;
            root = r;
            size = s;
        }

        @Override
        @NotNull
        protected MutRrbt<E> makeNew(E @NotNull [] f, int fi, int fl, @NotNull Node<E> r, int s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @SuppressWarnings("unchecked")
        @Override
        @Contract(mutates = "this")
        @NotNull
        public MutRrbt<E> append(E val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(mutates = "this")
        @NotNull
        public MutRrbt<E> appendSome(@NotNull Fn0<? extends @NotNull Option<E>> supplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(mutates = "this")
        @NotNull
        public MutRrbt<E> concat(@Nullable Iterable<? extends E> es) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(mutates = "this")
        @NotNull
        public MutRrbt<E> precat(@Nullable Iterable<? extends E> es) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void debugValidate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public E get(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public ImRrbt<E> immutable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public String indentedStr(int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(mutates = "this")
        @NotNull
        public MutRrbt<E> insert(int idx, E element) {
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
         * {@inheritDoc}
         */
        @Override
        @NotNull
        Node<E> pushFocus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Joins the given tree to the right side of this tree (or this to the left side of that one) in
         * something like O(log n) time.
         */
        @NotNull
        public MutRrbt<E> join(@NotNull RrbTree<E> that) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(mutates = "this")
        @NotNull
        public MutRrbt<E> replace(int index, E item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @NotNull
        public MutRrbt<E> without(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        protected MutRrbt<E> mt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         *         Divides this RRB-Tree such that every index less-than the given index ends up in the
         *         left-hand tree and the indexed item and all subsequent ones end up in the right-hand tree.
         *
         *         @param splitIndex the split point (excluded from the left-tree, included in the right one)
         *         @return two new sub-trees as determined by the split point.  If the point is 0 or
         *         this.size() one tree will be empty (but never null).
         */
        @SuppressWarnings("unchecked")
        @Override
        @NotNull
        public Tuple2<MutRrbt<E>, MutRrbt<E>> split(int splitIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Immutable version of an {@link RrbTree}.  Timing information is available there.
     */
    public static class ImRrbt<E> extends RrbTree<E> implements ImList<E>, Serializable {

        private final E @NotNull [] focus;

        private final int focusStartIndex;

        @NotNull
        private transient final Node<E> root;

        private final int size;

        ImRrbt(E @NotNull [] f, int fi, @NotNull Node<E> r, int s) {
            focus = f;
            focusStartIndex = fi;
            root = r;
            size = s;
        }

        @Override
        @NotNull
        protected ImRrbt<E> makeNew(E @NotNull [] f, int fi, int fl, @NotNull Node<E> r, int s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // ===================================== Serialization =====================================
        // This class has a custom serialized form designed to be as small as possible.  It does not
        // have the same internal structure as an instance of this class.
        // For serializable.  Make sure to change whenever internal data format changes.
        private static final long serialVersionUID = 20170625165600L;

        // Check out Josh Bloch Item 78, p. 312 for an explanation of what's going on here.
        private static class SerializationProxy<E> implements Serializable {

            // For serializable.  Make sure to change whenever internal data format changes.
            private static final long serialVersionUID = 20160904155600L;

            private final int size;

            private transient RrbTree<E> rrbTree;

            SerializationProxy(@NotNull RrbTree<E> v) {
                size = v.size();
                rrbTree = v;
            }

            // Taken from Josh Bloch Item 75, p. 298
            private void writeObject(@NotNull ObjectOutputStream s) throws IOException {
                s.defaultWriteObject();
                // Write out all elements in the proper order
                for (E entry : rrbTree) {
                    s.writeObject(entry);
                }
            }

            @SuppressWarnings("unchecked")
            private void readObject(@NotNull ObjectInputStream s) throws IOException, ClassNotFoundException {
                s.defaultReadObject();
                MutRrbt<E> temp = emptyMutable();
                for (int i = 0; i < size; i++) {
                    temp.append((E) s.readObject());
                }
                rrbTree = temp.immutable();
            }

            private Object readResolve() {
                return rrbTree;
            }
        }

        @NotNull
        private Object writeReplace() {
            return new SerializationProxy<>(this);
        }

        private void readObject(java.io.ObjectInputStream in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("Proxy required");
        }

        // =================================== Instance Methods ===================================
        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public ImRrbt<E> append(E val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(pure = true)
        @NotNull
        public ImRrbt<E> appendSome(@NotNull Fn0<? extends @NotNull Option<E>> supplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(pure = true)
        @NotNull
        public ImRrbt<E> concat(@Nullable Iterable<? extends E> es) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @Contract(pure = true)
        @NotNull
        public ImRrbt<E> precat(@Nullable Iterable<? extends E> es) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void debugValidate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public E get(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public ImRrbt<E> insert(int idx, E element) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public MutRrbt<E> mutable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public UnmodSortedIterator<E> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        Node<E> pushFocus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Joins the given tree to the right side of this tree (or this to the left side of that one) in
         * something like O(log n) time.
         */
        @NotNull
        public ImRrbt<E> join(@NotNull RrbTree<E> that) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public ImRrbt<E> replace(int index, E item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @NotNull
        public ImRrbt<E> without(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        protected ImRrbt<E> mt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         *         Divides this RRB-Tree such that every index less-than the given index ends up in the left-hand
         *         tree and the indexed item and all subsequent ones end up in the right-hand tree.
         *
         *         @param splitIndex the split point (excluded from the left-tree, included in the right one)
         *         @return two new sub-trees as determined by the split point.  If the point is 0 or this.size()
         *         one tree will be empty (but never null).
         */
        @SuppressWarnings("unchecked")
        @Override
        @NotNull
        public Tuple2<ImRrbt<E>, ImRrbt<E>> split(int splitIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public String indentedStr(int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        @NotNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("rawtypes")
        private static final ImRrbt EMPTY_IM_RRBT = new ImRrbt<>(emptyArray(), 0, emptyLeaf(), 0);
    }

    /**
     * Returns the empty, immutable RRB-Tree (there is only one)
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public static <T> ImRrbt<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the empty, mutable RRB-Tree (there is only one)
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public static <T> MutRrbt<T> emptyMutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ===================================== Instance Methods =====================================
    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    abstract public RrbTree<E> append(E t);

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    abstract public RrbTree<E> appendSome(@NotNull Fn0<? extends @NotNull Option<E>> supplier);

    /**
     * Internal validation method for testing.
     */
    abstract void debugValidate();

    /**
     * {@inheritDoc}
     */
    @Override
    abstract public E get(int i);

    /**
     *     Inserts an item in the RRB tree pushing the current element at that index and all subsequent
     *     elements to the right.
     *     @param idx the insertion point
     *     @param element the item to insert
     *     @return a new RRB-Tree with the item inserted.
     */
    @SuppressWarnings("WeakerAccess")
    @NotNull
    public abstract RrbTree<E> insert(int idx, E element);

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    abstract public UnmodSortedIterator<E> iterator();

    /*
I'm implementing something like the [Bagwell/Rompf RRB-Tree][1] and I'm a little unsatisfied with
the details of the join/merge algorithm.  I wonder if there's a standard way to do this that they
assume that I know (I don't), or if someone has come up with a better way to do this.

My basic approach was to fit the shorter tree into the left-most or right-most leg of the taller
tree at the correct height.  For `a.join(b)`, if `b` is taller, fit `a` into `b`'s left-most leg at
the right height, otherwise fit `b` into `a`'s right-most leg at the right height

Overview:

1. Push the focus of both trees, so we don't have to worry about it.

2. Find the height of each tree.

3. Stick the shorter tree into the proper level of the larger tree (on the left or right as
appropriate).  If the leftmost/rightmost node at the proper level of the larger tree is full,
add a "skinny leg" (a new root with a single child) to the short tree and stick it on the left or
right one level up in the large one.  If the large tree is packed, several skinny-leg insertion
attempts may be required, or even a new root added to the large tree with 2 children: the old
large tree and the smaller tree on the appropriate side of it.

Optimization: If one tree is really small, we could do an append or prepend.

I don't see the advantage of zipping nodes together at every level the very complicated
way it seems to do in the paper.  Even after all that work, it still has nodes of varying sizes and
involves changing more nodes than maybe necessary.

  [1]: https://infoscience.epfl.ch/record/169879/files/RMTrees.pdf
*/
    /**
     * Joins the given tree to the right side of this tree (or this to the left side of that one) in
     * something like O(log n) time.
     */
    @NotNull
    public RrbTree<E> join(@NotNull RrbTree<E> that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Allows removing duplicated code by letting super-class produce new members of subclass types.
     */
    @NotNull
    protected abstract RrbTree<E> makeNew(E @NotNull [] f, int fi, int fl, @NotNull Node<E> r, int s);

    /**
     * Creates a new empty ("M-T") tree of the appropriate (mutable/immutable) type.
     */
    @NotNull
    protected abstract RrbTree<E> mt();

    /**
     * {@inheritDoc}
     * Precat is implemented here because it is a very cheap operation on an RRB-Tree.
     * It's not implemented on PersistentVector because it is very expensive there.
     */
    @Override
    @NotNull
    public abstract RrbTree<E> precat(@Nullable Iterable<? extends E> es);

    /**
     * Internal method - do not use.
     */
    @NotNull
    abstract Node<E> pushFocus();

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    abstract public RrbTree<E> replace(int index, E item);

    /**
     * {@inheritDoc}
     */
    @Override
    abstract public int size();

    /**
     *     Divides this RRB-Tree such that every index less-than the given index ends up in the left-hand
     *     tree and the indexed item and all subsequent ones end up in the right-hand tree.
     *
     *     @param splitIndex the split point (excluded from the left-tree, included in the right one)
     *     @return two new sub-trees as determined by the split point.  If the point is 0 or this.size()
     *     one tree will be empty (but never null).
     */
    @NotNull
    public Tuple2<? extends RrbTree<E>, ? extends RrbTree<E>> split(int splitIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new RrbTree minus the given item (all items to the right are shifted left one)
     * This is O(log n).
     */
    @NotNull
    public RrbTree<E> without(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    private static <E> Node<E> eliminateUnnecessaryAncestors(Node<E> n) {
        while (!(n instanceof Leaf) && (n.numChildren() == 1)) {
            n = n.child(0);
        }
        return n;
    }

    @SuppressWarnings("unchecked")
    @NotNull
    private static <E> Node<E> addAncestor(@NotNull Node<E> n) {
        return new Relaxed<>(new int[] { n.size() }, (Node<E>[]) new Node[] { n });
    }

    // ================================== Standard Object Methods ==================================
    /**
     * {@inheritDoc}
     */
    @SuppressWarnings("unchecked")
    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This implementation is correct and compatible with java.util.AbstractList, but O(n).
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @NotNull
    abstract public String indentedStr(int indent);

    // ================================== Implementation Details ==================================
    // Definitions:
    // Relaxed: short for "Relaxed Radix."   Relaxed nodes are of somewhat varying sizes, ranging
    //          from MIN_NODE_LENGTH (Cormen et al. calls this "Minimum Degree") to MAX_NODE_LENGTH.
    //          This requires linear interpolation, a bit of searching, and subtraction to find an
    //          index into a sub-node, but supports inserts, split, and combine (with another
    //          RrbTree)
    // There's bit shifting going on here because it's a very fast operation.
    // Shifting right by 5 is eons faster than dividing by 32.
    // 2 for testing, 5 for real
    private static final int NODE_LENGTH_POW_2 = 5;

    // 0b00000000000000000000000000100000 = 0x20 = 32
    static final int STRICT_NODE_LENGTH = 1 << NODE_LENGTH_POW_2;

    private static final int HALF_STRICT_NODE_LENGTH = STRICT_NODE_LENGTH >> 1;

    // (MIN_NODE_LENGTH + MAX_NODE_LENGTH) / 2 should equal STRICT_NODE_LENGTH so that they have roughly the
    // same average node size to make the index interpolation easier.
    private static final int MIN_NODE_LENGTH = (STRICT_NODE_LENGTH + 1) * 2 / 3;

    // Always check if less-than this.  Never if less-than-or-equal.  Cormen adds a -1 here and tests
    // for <= (I think!).
    private static final int MAX_NODE_LENGTH = ((STRICT_NODE_LENGTH + 1) * 4 / 3);

    @SuppressWarnings("rawtypes")
    @NotNull
    private static final Leaf EMPTY_LEAF = new Leaf<>(EMPTY_ARRAY);

    @SuppressWarnings("unchecked")
    @NotNull
    private static <T> Leaf<T> emptyLeaf() {
        return (Leaf<T>) EMPTY_LEAF;
    }

    // ================================ Node private inner classes ================================
    private interface Node<T> extends Indented {

        /**
         * Returns the immediate child node at the given index.
         */
        @NotNull
        Node<T> child(int childIdx);

        int debugValidate();

        /**
         * Returns the leftMost (first) or right-most (last) child
         */
        @NotNull
        Node<T> endChild(boolean leftMost);

        /**
         * Adds a node as the first/leftmost or last/rightmost child
         */
        @NotNull
        Node<T> addEndChild(boolean leftMost, @NotNull Node<T> shorter);

        /**
         * Adds kids as leftmost or rightmost of current children
         */
        @NotNull
        Node<T> addEndChildren(boolean leftMost, Node<T> @NotNull [] newKids);

        /**
         * Return the item at the given index
         */
        T get(int i);

        /**
         * Returns the maximum depth below this node.  Leaf nodes are height 1.
         */
        int height();

        //        /** Try to add all sub-nodes to this one. */
        //        Node<T> join(Node<T> that);
        /**
         * Number of items stored in this node
         */
        int size();

        //        /** Returns true if this node's array is not full */
        //        boolean thisNodeHasCapacity();
        /**
         * Can this node take the specified number of children?
         */
        boolean thisNodeHasRelaxedCapacity(int numItems);

        /**
         *         Can we put focus at the given index without reshuffling nodes?
         *         @param index the index we want to insert at
         *         @param size the number of items to insert.  Must be size < MAX_NODE_LENGTH
         *         @return true if we can do so without otherwise adjusting the tree.
         */
        boolean hasRelaxedCapacity(int index, int size);

        // Splitting a strict node yields an invalid Relaxed node (too short).
        // We don't yet split Leaf nodes.
        // So this needs to only be implemented on Relaxed for now.
        //        Relaxed<T>[] split();
        /**
         * Returns the number of immediate children of this node, not all descendants.
         */
        int numChildren();

        // Because we want to append/insert into the focus as much as possible, we will treat
        // the insert or append of a single item as a degenerate case.  Instead, the primary way
        // to add to the internal data structure will be to push the entire focus array into it
        @NotNull
        Node<T> pushFocus(int index, T @NotNull [] oldFocus);

        @NotNull
        Node<T> replace(int idx, T t);

        @NotNull
        SplitNode<T> splitAt(int splitIndex);
    }

    //    private interface BranchNode<T> extends Node<T> {
    //    }
    //    /** For calcCumulativeSizes */
    //    private static final class CumulativeSizes {
    //        int szSoFar; // Size so far (of all things to left)
    //        int srcOffset; // offset in source array
    //        int[] destArray; // the destination array
    //        int destPos; // offset in destArray to copy to
    //        int length; // number of items to copy.
    //    }
    /**
     * This class is the return type when splitting a node.
     */
    private static class SplitNode<T> extends Tuple4<Node<T>, T[], Node<T>, T[]> implements Indented {

        /**
         *         Constructor.
         *         @param ln Left-hand whole-node
         *         @param lf Left-focus (leftover items from left node)
         *         @param rn Right-hand whole-node
         *         @param rf Right-focus (leftover items from right node)
         */
        SplitNode(@NotNull Node<T> ln, T @NotNull [] lf, @NotNull Node<T> rn, T @NotNull [] rf) {
            super(ln, lf, rn, rf);
            //            if (lf.length > STRICT_NODE_LENGTH) {
            //                throw new IllegalStateException("Left focus too long: " + arrayString(lf));
            //            }
            //            if (rf.length > STRICT_NODE_LENGTH) {
            //                throw new IllegalStateException("Right focus too long: " + arrayString(rf));
            //            }
        }

        @NotNull
        public Node<T> left() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T @NotNull [] leftFocus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NotNull
        public Node<T> right() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T @NotNull [] rightFocus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public String indentedStr(int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class Leaf<T> implements Node<T> {

        final T[] items;

        Leaf(T[] ts) {
            items = ts;
        }

        @Override
        @NotNull
        public Node<T> child(int childIdx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int debugValidate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the leftMost (first) or right-most (last) child
         */
        @Override
        @NotNull
        public Node<T> endChild(boolean leftMost) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds a node as the first/leftmost or last/rightmost child
         */
        @Override
        @NotNull
        public Node<T> addEndChild(boolean leftMost, @NotNull Node<T> shorter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds kids as leftmost or rightmost of current children
         */
        @Override
        @NotNull
        public Node<T> addEndChildren(boolean leftMost, Node<T> @NotNull [] newKids) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T get(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int height() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // If we want to add one more to an existing leaf node, it must already be part of a
        // relaxed tree.
        //        public boolean thisNodeHasCapacity() { return items.length < MAX_NODE_LENGTH; }
        @Override
        public boolean hasRelaxedCapacity(int index, int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public SplitNode<T> splitAt(int splitIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @NotNull
        private Leaf<T> @NotNull [] spliceAndSplit(T @NotNull [] oldFocus, int splitIndex) {
            // Consider optimizing:
            T[] newItems = spliceIntoArrayAt(oldFocus, items, splitIndex, null);
            //                                             (Class<T>) items[0].getClass());
            // Shift right one is divide-by 2.
            Tuple2<T[], T[]> split = splitArray(newItems, newItems.length >> 1);
            return new Leaf[] { new Leaf<>(split._1()), new Leaf<>(split._2()) };
        }

        @Override
        public int numChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // I think this can only be called when the root node is a leaf.
        @Override
        @NotNull
        public Node<T> pushFocus(int index, T @NotNull [] oldFocus) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public Node<T> replace(int idx, T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean thisNodeHasRelaxedCapacity(int numItems) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public String indentedStr(int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // end class Leaf
    // Contains a relaxed tree of nodes that average around 32 items each.
    private static class Relaxed<T> implements Node<T> {

        // Holds the size of each sub-node and plus all nodes to its left.  You could think of this
        // as maxIndex + 1. This is a separate array so that it can be retrieved in a single memory
        // fetch.  Note that this is a 1-based count, not a zero-based index.
        final int[] cumulativeSizes;

        // The sub nodes
        final Node<T>[] nodes;

        // Constructor
        Relaxed(int[] szs, Node<T>[] ns) {
            cumulativeSizes = szs;
            nodes = ns;
            // Consider removing constraint validations before shipping for performance
            //            if (cumulativeSizes.length < 1) {
            //                throw new IllegalArgumentException("cumulativeSizes.length < 1");
            //            }
            //            if (nodes.length < 1) {
            //                throw new IllegalArgumentException("nodes.length < 1");
            //            }
            //            if (cumulativeSizes.length != nodes.length) {
            //                throw new IllegalArgumentException(
            //                        "cumulativeSizes.length:" + cumulativeSizes.length +
            //                        " != nodes.length:" + nodes.length);
            //            }
            //            int cumulativeSize = 0;
            //            for (int i = 0; i < nodes.length; i++) {
            //                cumulativeSize += nodes[i].size();
            //                if (cumulativeSize != cumulativeSizes[i]) {
            //                    throw new IllegalArgumentException(
            //                            "nodes[" + i + "].size() was " +
            //                            nodes[i].size() +
            //                            " which is not compatible with cumulativeSizes[" +
            //                            i + "] which was " + cumulativeSizes[i] +
            //                            "\n\tcumulativeSizes=" + arrayString(cumulativeSizes) +
            //                            "\n\tnodes=" + arrayString(nodes));
            //                }
            //            }
        }

        @Override
        @NotNull
        public Node<T> child(int childIdx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int debugValidate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the leftMost (first) or right-most (last) child
         */
        @Override
        @NotNull
        public Node<T> endChild(boolean leftMost) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds a node as the first/leftmost or last/rightmost child
         */
        @Override
        @NotNull
        public Node<T> addEndChild(boolean leftMost, @NotNull Node<T> shorter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds kids as leftmost or rightmost of current children
         */
        @Override
        @NotNull
        public Node<T> addEndChildren(boolean leftMost, Node<T> @NotNull [] newKids) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int height() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         *         Converts the index of an item into the index of the sub-node containing that item.
         *         @param treeIndex The index of the item in the tree
         *         @return The index of the immediate child of this node that the desired node resides in.
         */
        private int subNodeIndex(int treeIndex) {
            // For radix=4 this is actually faster, or at least as fast...
            //            for (int i = 0; i < cumulativeSizes.length; i++) {
            //                if (treeIndex < cumulativeSizes[i]) {
            //                    return i;
            //                }
            //            }
            //            if (treeIndex == size()) {
            //                return cumulativeSizes.length - 1;
            //            }
            // treeSize = cumulativeSizes[cumulativeSizes.length - 1]
            // range of sub-node indices: 0 to cumulativeSizes.length - 1
            // range of tree indices: 0 to treeSize
            // liner interpolation:
            //     treeIndex / treeSize ~= subNodeIndex / cumulativeSizes.length
            // solve for endIdxSlot
            //     cumulativeSizes.length * (treeIndex / treeSize) =  subNodeIndex
            // Put division last
            //     subNodeIndex = cumulativeSizes.length * treeIndex / treeSize
            //
            // Now guess the sub-node index (quickly).
            int guess = (cumulativeSizes.length * treeIndex) / size();
            if (guess >= cumulativeSizes.length) {
                // Guessed beyond end length - returning last item.
                return cumulativeSizes.length - 1;
            }
            int guessedCumSize = cumulativeSizes[guess];
            // Now we must check the guess.  The cumulativeSizes we store are slightly misnamed because
            // the max valid treeIndex for a node is its size - 1.  If our guessedCumSize is
            //  - less than the treeIndex
            //         Increment guess and check result again until greater, then return
            //         that guess
            //  - greater than (treeIndex + MIN_NODE_SIZE)
            //         Decrement guess and check result again until less, then return PREVIOUS guess
            //  - equal to the treeIndex (see note about size)
            //         If treeIndex == size Return guess
            //         Else return guess + 1
            // guessedCumSize less than the treeIndex
            //         Increment guess and check result again until greater, then return
            //         that guess
            if (guessedCumSize < treeIndex) {
                while (guess < (cumulativeSizes.length - 1)) {
                    //                    System.out.println("    Too low.  Check higher...");
                    guessedCumSize = cumulativeSizes[++guess];
                    if (guessedCumSize >= treeIndex) {
                        //                        System.out.println("    RIGHT!");
                        // See note in equal case below...
                        return (guessedCumSize == treeIndex) ? guess + 1 : guess;
                    }
                    //                    System.out.println("    ==== Guess higher...");
                }
                throw new IllegalStateException("Can we get here?  If so, how?");
            } else if (guessedCumSize > (treeIndex + MIN_NODE_LENGTH)) {
                // guessedCumSize greater than (treeIndex + MIN_NODE_LENGTH)
                //         Decrement guess and check result again until less, then return PREVIOUS guess
                while (guess > 0) {
                    //                    System.out.println("    Maybe too high.  Check lower...");
                    int nextGuess = guess - 1;
                    guessedCumSize = cumulativeSizes[nextGuess];
                    if (guessedCumSize <= treeIndex) {
                        //                        System.out.println("    RIGHT!");
                        return guess;
                    }
                    //                    System.out.println("    ======= Guess lower...");
                    guess = nextGuess;
                }
                //                System.out.println("    Returning lower: " + guess);
                return guess;
            } else if (guessedCumSize == treeIndex) {
                // guessedCumSize equal to the treeIndex (see note about size)
                //         If treeIndex == size Return guess
                //         Else return guess + 1
                //                System.out.println("    Equal, so should be simple...");
                // For an append just one element beyond the end of the existing data structure,
                // just try to add it to the last node.  This might seem overly permissive to accept
                // these as inserts or appends without differentiating between the two, but it flows
                // naturally with this data structure and I think makes it easier to use without
                // encouraging user programming errors.
                // Hopefully this still leads to a relatively balanced tree...
                return (treeIndex == size()) ? guess : guess + 1;
            } else {
                //                System.out.println("    First guess: " + guess);
                return guess;
            }
        }

        /**
         *         Converts the index of an item into the index to pass to the sub-node containing that item.
         *         @param index The index of the item in the entire tree
         *         @param subNodeIndex the index into this node's array of sub-nodes.
         *         @return The index to pass to the sub-branch the item resides in
         */
        // Better name might be: nextLevelIndex?  subNodeSubIndex?
        private int subNodeAdjustedIndex(int index, int subNodeIndex) {
            return (subNodeIndex == 0) ? index : index - cumulativeSizes[subNodeIndex - 1];
        }

        @Override
        public T get(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean thisNodeHasRelaxedCapacity(int numNodes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasRelaxedCapacity(int index, int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @NotNull
        Relaxed<T> @NotNull [] split() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public SplitNode<T> splitAt(int splitIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int numChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        @NotNull
        public Node<T> pushFocus(int index, T @NotNull [] oldFocus) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        @NotNull
        public Node<T> replace(int index, T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public String indentedStr(int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NotNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         *         This asks each node what size it is, then puts the cumulative sizes into a new array.
         *         In theory, it might be faster to figure out what side we added/removed nodes and do
         *         some addition/subtraction (in the amount of the added/removed nodes).  But I want to
         *         optimize other things first and be sure everything is correct before experimenting with
         *         that.  After all, it might not even be faster!
         *         @param newNodes the nodes to take sizes from.
         *         @return An array of cumulative sizes of each node in the passed array.
         */
        private static int @NotNull [] makeSizeArray(@SuppressWarnings("rawtypes") @NotNull Node @NotNull [] newNodes) {
            int[] newCumSizes = new int[newNodes.length];
            int cumulativeSize = 0;
            for (int i = 0; i < newCumSizes.length; i++) {
                cumulativeSize += newNodes[i].size();
                newCumSizes[i] = cumulativeSize;
            }
            return newCumSizes;
        }

        // TODO: Search for more opportunities to use this
        /**
         *         Replace a node in a relaxed node by recalculating the cumulative sizes and copying
         *         all sub nodes.
         *         @param is original cumulative sizes
         *         @param ns original nodes
         *         @param newNode replacement node
         *         @param subNodeIndex index to replace in this node's immediate children
         *         @param insertSize the difference in size between the original node and the new node.
         *         @return a new immutable Relaxed node with the immediate child node replaced.
         */
        @NotNull
        static <T> Relaxed<T> replaceInRelaxedAt(int @NotNull [] is, @NotNull Node<T> @NotNull [] ns, @NotNull Node<T> newNode, int subNodeIndex, int insertSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         *         Insert a node in a relaxed node by recalculating the cumulative sizes and copying
         *         all sub nodes.
         *         @param oldCumSizes original cumulative sizes
         *         @param ns original nodes
         *         @param newNode replacement node
         *         @param subNodeIndex index to insert in this node's immediate children
         *         @return a new immutable Relaxed node with the immediate child node inserted.
         */
        @NotNull
        static <T> Relaxed<T> insertInRelaxedAt(int @NotNull [] oldCumSizes, @NotNull Node<T> @NotNull [] ns, @NotNull Node<T> newNode, int subNodeIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         *         Fixes up nodes on the right-hand side of the split.  Might want to explain this better...
         *
         *         @param origNodes the immediate children of the node we're splitting
         *         @param splitRight the pre-split right node
         *         @param subNodeIndex the index to split children at?
         *         @return a copy of this node with only the right-hand side of the split.
         */
        @SuppressWarnings("unchecked")
        @NotNull
        public static <T> Node<T> fixRight(@NotNull Node<T> @NotNull [] origNodes, @NotNull Node<T> splitRight, int subNodeIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
        // end fixRight()
    }

    // end class Relaxed
    // =================================== Tree-walking Iterator ==================================
    /**
     * Holds a node and the index of the child node we are currently iterating in.
     */
    private static final class IdxNode<E> {

        int idx = 0;

        @NotNull
        final Node<E> node;

        IdxNode(@NotNull Node<E> n) {
            node = n;
        }

        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NotNull
        public Node<E> next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
        //        public String toString() { return "IdxNode(" + idx + " " + node + ")"; }
    }

    final class Iter implements UnmodSortedIterator<E> {

        // We want this iterator to walk the node tree.
        private final IdxNode<E> @NotNull [] stack;

        private int stackMaxIdx = -1;

        private E @NotNull [] leafArray;

        private int leafArrayIdx;

        // Focus must be pre-pushed so we don't have to ever check the index.
        @SuppressWarnings("unchecked")
        private Iter(@NotNull Node<E> root) {
            stack = (IdxNode<E>[]) new IdxNode<?>[root.height()];
            leafArray = findLeaf(root);
        }

        // Descent to the leftmost unused leaf node.
        private E @NotNull [] findLeaf(@NotNull Node<E> node) {
            // Descent to left-most bottom node.
            while (!(node instanceof Leaf)) {
                IdxNode<E> in = new IdxNode<>(node);
                // Add indexNode to ancestor stack
                stack[++stackMaxIdx] = in;
                node = in.next();
            }
            return ((Leaf<E>) node).items;
        }

        private E @NotNull [] nextLeafArray() {
            // While nodes are used up, get next node from node one level up.
            while ((stackMaxIdx > -1) && !stack[stackMaxIdx].hasNext()) {
                stackMaxIdx--;
            }
            if (stackMaxIdx < 0) {
                return emptyArray();
            }
            // If node one level up is used up, find a node that isn't used up and descend to its
            // leftmost leaf.
            return findLeaf(stack[stackMaxIdx].next());
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public E next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // =================================== Array Helper Functions ==================================
    // Helper function to avoid type warnings.
    @SuppressWarnings("unchecked")
    private static <T> Node<T> @NotNull [] genericNodeArray(int size) {
        return (Node<T>[]) new Node<?>[size];
    }

    // =============================== Debugging and pretty-printing ===============================
    @NotNull
    private static StringBuilder showSubNodes(@NotNull StringBuilder sB, Object @NotNull [] items, int nextIndent) {
        boolean isFirst = true;
        for (Object n : items) {
            if (isFirst) {
                isFirst = false;
            } else {
                //                sB.append(" ");
                if (items[0] instanceof Leaf) {
                    sB.append(" ");
                } else {
                    sB.append("\n").append(indentSpace(nextIndent));
                }
            }
            //noinspection rawtypes
            sB.append(((Node) n).indentedStr(nextIndent));
        }
        return sB;
    }
}
// end class RrbTree

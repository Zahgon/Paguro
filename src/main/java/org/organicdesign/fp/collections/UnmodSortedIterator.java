package org.organicdesign.fp.collections;

import java.util.Iterator;

/**
 * This represents an iterator with a guaranteed ordering.
 */
public interface UnmodSortedIterator<E> extends UnmodIterator<E> {

    class Wrapper<E> implements UnmodSortedIterator<E> {

        //        , Serializable {
        //        // For serializable.  Make sure to change whenever internal data format changes.
        //        private static final long serialVersionUID = 20160903174100L;
        private final Iterator<E> iter;

        Wrapper(Iterator<E> i) {
            iter = i;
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
}

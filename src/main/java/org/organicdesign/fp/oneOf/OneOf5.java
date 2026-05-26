package org.organicdesign.fp.oneOf;

import org.jetbrains.annotations.NotNull;
import org.organicdesign.fp.collections.ImList;
import org.organicdesign.fp.function.Fn1;
import org.organicdesign.fp.type.RuntimeTypes;
import java.util.Objects;
import static org.organicdesign.fp.type.RuntimeTypes.union2Str;

/**
 * Holds one of 5 types of value. See {@link OneOf2} for a full description.
 */
public abstract class OneOf5<A, B, C, D, E> {

    @NotNull
    protected final Object item;

    private final int sel;

    @SuppressWarnings("rawtypes")
    @NotNull
    private final ImList<Class> types;

    /**
     * Protected constructor for subclassing.
     *
     * @param o the item
     * @param aClass class 0
     * @param bClass class 1
     * @param cClass class 2
     * @param dClass class 3
     * @param eClass class 4
     * @param index 0 means this represents an A, 1 a B, 2 a C, 3 a D, and 4 an E.
     */
    protected OneOf5(@NotNull Object o, @NotNull Class<A> aClass, @NotNull Class<B> bClass, @NotNull Class<C> cClass, @NotNull Class<D> dClass, @NotNull Class<E> eClass, int index) {
        types = RuntimeTypes.registerClasses(aClass, bClass, cClass, dClass, eClass);
        sel = index;
        item = o;
        if (index < 0) {
            throw new IllegalArgumentException("Selected item index must be 0-4");
        } else if (index > 4) {
            throw new IllegalArgumentException("Selected item index must be 0-4");
        }
        if (!types.get(index).isInstance(o)) {
            throw new ClassCastException("You specified index " + index + ", indicating a " + types.get(index).getCanonicalName() + "," + " but passed a " + o.getClass().getCanonicalName());
        }
    }

    /**
     * Languages that have union types built in have a match statement that works like this method.
     * Exactly one of these functions will be executed - determined by which type of item this object holds.
     * @param fa applied iff this stores the first type.
     * @param fb applied iff this stores the second type.
     * @param fc applied iff this stores the third type.
     * @param fd applied iff this stores the fourth type.
     * @param fe applied iff this stores the fifth type.
     * @return the return value of whichever function is executed.
     */
    // We only store one item and its type is erased, so we have to cast it at runtime.
    // If sel is managed correctly, this ensures that cast is accurate.
    @SuppressWarnings("unchecked")
    public <R> R match(@NotNull Fn1<A, R> fa, @NotNull Fn1<B, R> fb, @NotNull Fn1<C, R> fc, @NotNull Fn1<D, R> fd, @NotNull Fn1<E, R> fe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NotNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

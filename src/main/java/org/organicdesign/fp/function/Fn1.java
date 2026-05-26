// Copyright 2013-12-30 PlanBase Inc. & Glen Peterson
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
package org.organicdesign.fp.function;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.organicdesign.fp.collections.UnmodIterable;
import org.organicdesign.fp.oneOf.Option;
import org.organicdesign.fp.oneOf.Or;
import org.organicdesign.fp.xform.Transformable;
import org.organicdesign.fp.xform.Xform;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * This is like Java 8's java.util.function.Function, but retrofitted to turn checked exceptions
 * into unchecked ones.
 */
@FunctionalInterface
public interface Fn1<T, U> extends Function<T, U>, Consumer<T> {

    // ========================================== Static ==========================================
    /**
     * Constant functions that take an Object and return an Object
     */
    enum ConstObjObj implements Fn1<Object, Object> {

        /**
         * The Identity function
         */
        IDENTITY {

            @Override
            public Object applyEx(Object t) throws Exception {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings({ "unchecked", "TypeParameterExplicitlyExtendsObject" })
            @Override
            @NotNull
            public <S> Fn1<S, Object> compose(@NotNull Fn1<? super S, ? extends Object> f) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }

    /**
     * Constant functions that take an Object and return a Boolean
     */
    enum ConstObjBool implements Fn1<Object, Boolean> {

        /**
         *         A predicate that always returns true.  Use {@link #accept()} for a type-safe version of
         *         this predicate.
         */
        ACCEPT {

            @Override
            @NotNull
            public Boolean applyEx(Object ignored) throws Exception {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         *         A predicate that always returns false. Use {@link #reject()} for a type-safe version of
         *         this predicate.
         */
        REJECT {

            @Override
            @NotNull
            public Boolean applyEx(Object ignored) throws Exception {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }

    @SuppressWarnings("unchecked")
    @NotNull
    static <V> Fn1<V, V> identity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    static <S> Fn1<S, Boolean> or(@NotNull Fn1<S, Boolean> a, @NotNull Fn1<S, Boolean> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    static <S> Fn1<S, Boolean> and(@NotNull Fn1<S, Boolean> a, @NotNull Fn1<S, Boolean> b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    static <S> Fn1<S, Boolean> negate(@NotNull Fn1<? super S, Boolean> a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a type-safe version of the {@link ConstObjBool#ACCEPT} predicate.
     */
    @SuppressWarnings("unchecked")
    @NotNull
    static <T> Fn1<T, Boolean> accept() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a type-safe version of the {@link ConstObjBool#REJECT} predicate.
     */
    @SuppressWarnings("unchecked")
    @NotNull
    static <T> Fn1<T, Boolean> reject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Composes multiple functions into a single function to potentially minimize trips through
     *     the source data.  The resultant function will loop through the functions for each item in the
     *     source.  For a few functions and many source items, that takes less memory.  Considers no
     *     function to mean the IDENTITY function.  This decision is based on the way filters work and
     *     may or may not prove useful in practice.  Please use the identity()/IDENTITY
     *     sentinel value in this abstract class since function comparison is done by reference.
     *
     *     LIMITATION: You could have a function that maps from T to U then the next from U to V, the
     *     next from V to W and so on.  So long as the output type of one matches up to the input type of
     *     the next, you're golden.  But type safety curls up and dies when you try to detect the
     *     IDENTITY function at some point in the chain.
     *
     *     For arbitrary chaining, it's best to roll your own.  The following example shows how simple it
     *     is to chain two functions with an intermediate type into a single composite function:
     *
     *     <pre><code>
     *     public static &lt;A,B,C&gt; Fn1&lt;A,C&gt; chain2(final Fn1&lt;A,B&gt; f1,
     *                                                             final Fn1&lt;B,C&gt; f2) {
     *         return new Fn1&lt;A,C&gt;() {
     *             &#64;Override
     *             public C applyEx(A a) throws Exception {
     *                 return f2.applyEx(f1.applyEx(a));
     *             }
     *         };
     *     }</code></pre>
     *
     *     Even with 2 arguments, there are several signatures that would work: imagine where A=B, B=C,
     *     or A=C.  I just don't see the value to providing a bunch of chain2(), chain3() etc. functions
     *     that will ultimately not be type-safe and cannot perform optimizations for you, when you can
     *     roll your own type safe versions as you need them.  Only the simplest case seems worth
     *     providing, along the lines of the and() helper function in Filter()
     *
     *     @param in the functions to applyEx in order.  Nulls and IDENTITY functions are ignored.
     *     No functions: returns IDENTITY.
     *
     *     @param <V> the type of object to chain functions on
     *
     *     @return a function which applies all the given functions in order.
     */
    @NotNull
    static <V> Fn1<V, V> compose(@Nullable Iterable<@Nullable Fn1<V, V>> in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Composes multiple predicates into a single predicate to potentially minimize trips through
     *     the source data.  The resultant predicate will loop through the predicates for each item in
     *     the source, but for few predicates and many source items, that takes less memory.  Considers
     *     no predicate to mean "accept all."  Use only accept()/ACCEPT and reject()/REJECT since
     *     function comparison is done by reference.
     *
     *     @param in the predicates to test in order.  Nulls and ACCEPT predicates are ignored.  Any
     *     REJECT predicate will cause this entire method to return a single REJECT predicate.  No
     *     predicates: returns ACCEPT.
     *
     *     @param <T> the type of object to predicate on.
     *
     *     @return a predicate which returns true if all input predicates return true, false otherwise.
     */
    @NotNull
    static <T> Fn1<T, Boolean> and(@Nullable Iterable<@Nullable Fn1<T, Boolean>> in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     Composes multiple predicates into a single predicate to potentially minimize trips through
     *     the source data.  The resultant predicate will loop through the predicates for each item in
     *     the source, but for few predicates and many source items, that takes less memory.  Considers
     *     no predicate to mean "reject all."  Use only {@link #accept()} and {@link #reject()} since
     *     function comparison is done by reference.
     *
     *     @param in the predicates to test in order.  Nulls and REJECT predicates are ignored.  Any
     *     ACCEPT predicate will cause this entire method to return the ACCEPT predicate.
     *     No predicates: returns REJECT.
     *
     *     @param <T> the type of object to predicate on.
     *
     *     @return a predicate which returns true if any of the input predicates return true,
     *     false otherwise.
     */
    @NotNull
    static <T> Fn1<T, Boolean> or(@Nullable Iterable<@Nullable Fn1<T, Boolean>> in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum BooleanCombiner {

        AND {

            @Override
            @NotNull
            public <T> Fn1<T, Boolean> combine(Iterable<Fn1<T, Boolean>> in) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , OR {

            @Override
            @NotNull
            public <T> Fn1<T, Boolean> combine(Iterable<Fn1<T, Boolean>> in) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        @NotNull
        public abstract <T> Fn1<T, Boolean> combine(Iterable<Fn1<T, Boolean>> in);
    }

    /**
     *     Use only on pure functions with no side effects.  Wrap an expensive function with this and for
     *     each input value, the output will only be computed once.  Subsequent calls with the same input
     *     will return identical output very quickly.  Please note that the return values from f need to
     *     implement equals() and hashCode() correctly for this to work correctly and quickly.
     */
    @NotNull
    static <A, B> Fn1<A, B> memoize(@NotNull Fn1<A, B> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ========================================= Instance =========================================
    /**
     * Implement this one method, and you don't have to worry about checked exceptions.
     */
    U applyEx(T t) throws Exception;

    /**
     * Call this convenience method so that you don't have to worry about checked exceptions.
     */
    @Override
    default U apply(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For compatibility with java.util.function.Consumer.  Just a wrapper around apply().
     */
    @Override
    default void accept(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @NotNull
    default <S> Fn1<S, U> compose(@NotNull final Fn1<? super S, ? extends T> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

// Copygood 2015 PlanBase Inc. & Glen Peterson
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
package org.organicdesign.fp.oneOf;

import org.jetbrains.annotations.NotNull;
import org.organicdesign.fp.function.Fn1;
import java.util.Objects;
import static org.organicdesign.fp.FunctionUtils.stringify;

/**
 * `Or` represents the presence of a successful outcome, or an error.
 * Contrast this with Option which represents the presence or absence of a value.
 * Option.Some and Or.Good are just about identical.  Unlike Option.None, Bad contains an error code or value.
 * <a href="https://www.youtube.com/watch?v=bCTZQi2dpl8" target="_blank">Bill Venners, Scalactic, SuperSafe, and
 * Functional Error Handling talk at SF Scala 2015-02-24</a> convinced me that Or is friendlier than
 * <a href="http://www.scala-lang.org/api/rc2/scala/Either.html" target="_blank">Either</a>.
 * This class is based on Bill Venners' Or.  I did not make Every, One, and Many subclasses, figuring that you can
 * make an Or&lt;GoodType,ImList&lt;BadType&gt;&gt; if you expect that.
 *
 * Bill makes the point that there are still some reasons to throw exceptions, but he says to "Throw exceptions at
 * developers, not at code" meaning that if there's code in your program that can recover from the issue, use a
 * functional return type (like Or).  Throw exceptions for things a program can't handle without developer intervention.
 *
 * Any errors are my own.
 *
 * This implementation is more like a sealed trait (in Kotlin or Scala) than a simple {@link OneOf2} union type.
 * This makes it a little less general, and more meaningful to use.
 */
public interface Or<G, B> {

    /**
     * Construct a new Good from the given object.
     */
    @NotNull
    static <G, B> Or<G, B> good(G good) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a new Bad from the given object.
     */
    @NotNull
    static <G, B> Or<G, B> bad(B bad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if this Or has a good value.
     */
    boolean isGood();

    /**
     * Returns true if this Or has a bad value.
     */
    boolean isBad();

    /**
     * Returns the good value if this is a Good, or throws an exception if this is a Bad.
     */
    G good();

    /**
     * Returns the bad value if this is a Bad, or throws an exception if this is a Good.
     */
    B bad();

    /**
     *     Exactly one of these functions will be executed - determined by whether this is a Good or a Bad.
     *     @param fg the function to be executed if this OneOf stores the first type.
     *     @param fb the function to be executed if this OneOf stores the second type.
     *     @return the return value of whichever function is executed.
     */
    <R> R match(@NotNull Fn1<G, R> fg, @NotNull Fn1<B, R> fb);

    /**
     * Represents the presence of a Good value (and absence of a Bad).
     */
    final class Good<G, B> implements Or<G, B> {

        private final G g;

        private Good(G good) {
            g = good;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public boolean isGood() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public boolean isBad() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public G good() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public B bad() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public <R> R match(@NotNull Fn1<G, R> fg, @NotNull Fn1<B, R> fb) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public boolean equals(Object other) {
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
    }

    /**
     * Represents the presence of a Bad value (and absence of a Good).
     */
    final class Bad<G, B> implements Or<G, B> {

        private final B b;

        private Bad(B bad) {
            b = bad;
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public boolean isGood() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public boolean isBad() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public G good() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public B bad() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public <R> R match(@NotNull Fn1<G, R> fg, @NotNull Fn1<B, R> fb) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        // Returns twos compliment of contained item.
        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * {@inheritDoc}
         */
        @Override
        public boolean equals(Object other) {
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
    }
}
// end interface Or

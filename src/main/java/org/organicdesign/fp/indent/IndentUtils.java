package org.organicdesign.fp.indent;

import org.jetbrains.annotations.NotNull;

public class IndentUtils {

    private IndentUtils() {
        throw new UnsupportedOperationException("No instantiation");
    }

    // ========================================== STATIC ==========================================
    // Note, this is part of something completely different, but was especially useful for
    // debugging the above.  So much so, that I want to keep it when I'm done, but it needs
    // to move somewhere else before releasing.
    private static final String[] SPACES = { "", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    ", "                     ", "                      ", "                       ", "                        ", "                         ", "                          ", "                           ", "                            ", "                             ", "                              ", "                               ", "                                ", "                                 ", "                                  ", "                                   ", "                                    ", "                                     ", "                                      ", "                                       ", "                                        ", "                                         ", "                                          ", "                                           ", "                                            ", "                                             ", "                                              ", "                                               ", "                                                " };

    private static final int SPACES_LENGTH_MINUS_ONE = SPACES.length - 1;

    /**
     *     Creates a new StringBuilder with the given number of spaces and returns it.
     *     @param len the number of spaces
     *     @return a {@link StringBuilder} with the specificed number of initial spaces.
     */
    @NotNull
    public static StringBuilder indentSpace(int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     There is Arrays.toString, but this is intended to produce Cymling code some day.
     */
    @NotNull
    public static <T> String arrayString(T @NotNull [] items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *     There is Arrays.toString, but this is intended to produce Cymling code some day.
     */
    // TODO: We need one of these for each type of primitive for pretty-printing without commas.
    @NotNull
    public static String arrayString(int @NotNull [] items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲈᛳᛱ {
    private static final void ᛴᛱᛲᛵ(int i, int i2) {
        throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
    }

    public static final void ᛶᛴᛵᲁ(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            ᲇᛲᛲᛳ(i, size);
        }
    }

    private static final void ᛸᛲᛵᲁ(int i) {
        throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("fromIndex (", i, ") is less than 0."));
    }

    private static final void ᲇᛲᛲᛳ(int i, int i2) {
        throw new IndexOutOfBoundsException("Index " + i + " is out of bounds. The list has " + i2 + " elements.");
    }

    private static final void ᲇᛸᛵᛶ(int i, int i2) {
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is more than than the list size (" + i2 + ')');
    }

    public static final void ᲈᛵᲇᛶ(List list, int i, int i2) {
        if (i > i2) {
            ᛴᛱᛲᛵ(i, i2);
        }
        if (i < 0) {
            ᛸᛲᛵᲁ(i);
        }
        if (i2 > list.size()) {
            ᲇᛸᛵᛶ(i2, list.size());
        }
    }
}

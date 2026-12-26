package yyds;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛱᛳᲁ extends ᲇᛴᲈᲈ implements ᛵᲁᲁᛷ, RandomAccess, Serializable {
    public final Enum[] ᛴᛱᛲᛵ;

    public ᛴᛱᛳᲁ(Enum[] enumArr) {
        this.ᛴᛱᛲᛵ = enumArr;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r2 = (Enum) obj;
        return ((Enum) ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(r2.ordinal(), this.ᛴᛱᛲᛵ)) == r2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.ᛴᛱᛲᛵ;
        int length = enumArr.length;
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, length, "index: ", ", size: "));
        }
        return enumArr[i];
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(iOrdinal, this.ᛴᛱᛲᛵ)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(iOrdinal, this.ᛴᛱᛲᛵ)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.length;
    }
}

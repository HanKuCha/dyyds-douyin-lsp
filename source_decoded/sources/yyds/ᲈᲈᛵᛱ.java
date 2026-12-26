package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᛵᛱ implements Iterator, ᛸᛱᛳᛸ {
    public final int ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    public ᲈᲈᛵᛱ(int i, int i2, int i3) {
        this.ᛴᛱᛲᛵ = i3;
        this.ᛲᛲᛸᲈ = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.ᲁᲈᲁᛶ = z;
        this.ᛸᛳᛱᛷ = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.ᛸᛳᛱᛷ;
        if (i != this.ᛲᛲᛸᲈ) {
            this.ᛸᛳᛱᛷ = this.ᛴᛱᛲᛵ + i;
            return i;
        }
        if (this.ᲁᲈᲁᛶ) {
            this.ᲁᲈᲁᛶ = false;
            return i;
        }
        ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

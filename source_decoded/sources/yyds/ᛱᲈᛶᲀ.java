package yyds;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲈᛶᲀ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public Object ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    public ᛱᲈᛶᲀ() {
        if (ᲀᛷᲇᛵ.ᛲᛲᛸᲈ == null) {
            ᲀᛷᲇᛵ.ᛲᛲᛸᲈ = new ᲀᛷᲇᛵ((byte) 18);
        }
    }

    public final boolean hasNext() {
        return this.ᛴᛱᛲᛵ < ((ᛴᲈᛱᛷ) this.ᛸᛳᛱᛷ).ᛷᲈᛸᲀ;
    }

    public final void remove() {
        ᛴᲈᛱᛷ r0 = (ᛴᲈᛱᛷ) this.ᛸᛳᛱᛷ;
        ᲈᛵᲇᛶ();
        if (this.ᛲᛲᛸᲈ == -1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Call next() before removing element from the iterator.");
            return;
        }
        r0.ᲇᛲᛲᛳ();
        r0.ᛸᛳᛱᛷ(this.ᛲᛲᛸᲈ);
        this.ᛲᛲᛸᲈ = -1;
        this.ᲁᲈᲁᛶ = r0.ᛶᛲᲁᲀ;
    }

    public final int ᛶᛴᛵᲁ(int i) {
        if (i < this.ᲁᲈᲁᛶ) {
            return ((ByteBuffer) this.ᛸᛳᛱᛷ).getShort(this.ᛲᛲᛸᲈ + i);
        }
        return 0;
    }

    public final void ᲇᛲᛲᛳ() {
        while (true) {
            int i = this.ᛴᛱᛲᛵ;
            ᛴᲈᛱᛷ r1 = (ᛴᲈᛱᛷ) this.ᛸᛳᛱᛷ;
            if (i >= r1.ᛷᲈᛸᲀ || r1.ᲁᲈᲁᛶ[i] >= 0) {
                return;
            } else {
                this.ᛴᛱᛲᛵ = i + 1;
            }
        }
    }

    public final void ᲈᛵᲇᛶ() {
        if (((ᛴᲈᛱᛷ) this.ᛸᛳᛱᛷ).ᛶᛲᲁᲀ != this.ᲁᲈᲁᛶ) {
            throw new ConcurrentModificationException();
        }
    }
}

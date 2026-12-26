package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᲇᛵ implements Iterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public boolean ᲁᲈᲁᛶ;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᛲᛵᲇᛵ(ᛷᛲᛴᛲ r1, byte b) {
        this(r1.ᲁᲈᲁᛶ);
        this.ᛸᛳᛱᛷ = b;
        switch (b) {
            case 1:
                this.ᲀᛵᛵᲁ = r1;
                this(r1.ᲁᲈᲁᛶ);
                break;
            default:
                this.ᲀᛵᛵᲁ = r1;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᛲᛲᛸᲈ < this.ᛴᛱᛲᛵ;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        if (!hasNext()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        int i = this.ᛲᛲᛸᲈ;
        byte b = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                obj = ((ᛷᛲᛴᛲ) obj2).ᛴᛱᛲᛵ(i);
                break;
            case 1:
                obj = ((ᛷᛲᛴᛲ) obj2).ᲀᛵᛵᲁ(i);
                break;
            default:
                obj = ((ᲇᛵᲇᛳ) obj2).ᛲᛲᛸᲈ[i];
                break;
        }
        this.ᛲᛲᛸᲈ++;
        this.ᲁᲈᲁᛶ = true;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Call next() before removing an element.");
            return;
        }
        int i = this.ᛲᛲᛸᲈ - 1;
        this.ᛲᛲᛸᲈ = i;
        byte b = this.ᛸᛳᛱᛷ;
        Object obj = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛷᛲᛴᛲ) obj).ᲁᲈᲁᛶ(i);
                break;
            case 1:
                ((ᛷᛲᛴᛲ) obj).ᲁᲈᲁᛶ(i);
                break;
            default:
                ((ᲇᛵᲇᛳ) obj).ᛶᛴᛵᲁ(i);
                break;
        }
        this.ᛴᛱᛲᛵ--;
        this.ᲁᲈᲁᛶ = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᛲᛵᲇᛵ(ᲇᛵᲇᛳ r2) {
        this(r2.ᲁᲈᲁᛶ);
        this.ᛸᛳᛱᛷ = (byte) 2;
        this.ᲀᛵᛵᲁ = r2;
    }

    public ᛲᛵᲇᛵ(int i) {
        this.ᛴᛱᛲᛵ = i;
    }
}

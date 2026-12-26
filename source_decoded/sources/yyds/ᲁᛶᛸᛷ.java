package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᛸᛷ extends ᛱᲈᛶᲀ implements Iterator, ᛸᛱᛳᛸ {
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    public ᲁᛶᛸᛷ(ᛴᲈᛱᛷ r1, byte b) {
        this.ᲀᛵᛵᲁ = b;
        this.ᛸᛳᛱᛷ = r1;
        this.ᛲᛲᛸᲈ = -1;
        this.ᲁᲈᲁᛶ = r1.ᛶᛲᲁᲀ;
        ᲇᛲᛲᛳ();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᛵᲇᛶ();
                int i = this.ᛴᛱᛲᛵ;
                ᛴᲈᛱᛷ r2 = (ᛴᲈᛱᛷ) this.ᛸᛳᛱᛷ;
                if (i >= r2.ᛷᲈᛸᲀ) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                this.ᛴᛱᛲᛵ = i + 1;
                this.ᛲᛲᛸᲈ = i;
                ᛶᛲᛲ r1 = new ᛶᛲᛲ(r2, i);
                ᲇᛲᛲᛳ();
                return r1;
            case 1:
                ᲈᛵᲇᛶ();
                int i2 = this.ᛴᛱᛲᛵ;
                ᛴᲈᛱᛷ r3 = (ᛴᲈᛱᛷ) this.ᛸᛳᛱᛷ;
                if (i2 >= r3.ᛷᲈᛸᲀ) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                this.ᛴᛱᛲᛵ = i2 + 1;
                this.ᛲᛲᛸᲈ = i2;
                Object obj = r3.ᛴᛱᛲᛵ[i2];
                ᲇᛲᛲᛳ();
                return obj;
            default:
                ᲈᛵᲇᛶ();
                int i3 = this.ᛴᛱᛲᛵ;
                ᛴᲈᛱᛷ r4 = (ᛴᲈᛱᛷ) this.ᛸᛳᛱᛷ;
                if (i3 >= r4.ᛷᲈᛸᲀ) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                this.ᛴᛱᛲᛵ = i3 + 1;
                this.ᛲᛲᛸᲈ = i3;
                Object obj2 = r4.ᛲᛲᛸᲈ[i3];
                ᲇᛲᛲᛳ();
                return obj2;
        }
    }
}

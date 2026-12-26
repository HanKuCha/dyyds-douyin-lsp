package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛱᛵᛱ implements ᲁᲇᛷᛱ, Serializable {
    public final ᲁᛴᲀᛳ ᛲᛲᛸᲈ;
    public final ᲁᲇᛷᛱ ᛴᛱᛲᛵ;

    public ᲇᛱᛵᛱ(ᲁᲇᛷᛱ r1, ᲁᛴᲀᛳ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲇᛱᛵᛱ) {
            ᲇᛱᛵᛱ r7 = (ᲇᛱᛵᛱ) obj;
            int i = 2;
            ᲇᛱᛵᛱ r2 = r7;
            int i2 = 2;
            while (true) {
                ᲁᲇᛷᛱ r3 = r2.ᛴᛱᛲᛵ;
                r2 = r3 instanceof ᲇᛱᛵᛱ ? (ᲇᛱᛵᛱ) r3 : null;
                if (r2 == null) {
                    break;
                }
                i2++;
            }
            ᲇᛱᛵᛱ r4 = this;
            while (true) {
                ᲁᲇᛷᛱ r5 = r4.ᛴᛱᛲᛵ;
                r4 = r5 instanceof ᲇᛱᛵᛱ ? (ᲇᛱᛵᛱ) r5 : null;
                if (r4 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    ᲁᛴᲀᛳ r0 = this.ᛲᛲᛸᲈ;
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᛳᲈᲁᛲ(r0.getKey()), r0)) {
                        z = false;
                        break;
                    }
                    ᲁᲇᛷᛱ r6 = this.ᛴᛱᛲᛵ;
                    if (!(r6 instanceof ᲇᛱᛵᛱ)) {
                        ᲁᛴᲀᛳ r8 = (ᲁᛴᲀᛳ) r6;
                        z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᛳᲈᲁᛲ(r8.getKey()), r8);
                        break;
                    }
                    this = (ᲇᛱᛵᛱ) r6;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛲᛲᛸᲈ.hashCode() + this.ᛴᛱᛲᛵ.hashCode();
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("["), (String) ᲇᛸᛵᛶ("", new ᛴᛶᲈᛱ((byte) 1)), ']');
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r2) {
        while (true) {
            ᲁᛴᲀᛳ r0 = this.ᛲᛲᛸᲈ.ᛳᲈᲁᛲ(r2);
            if (r0 != null) {
                return r0;
            }
            ᲁᲇᛷᛱ r1 = this.ᛴᛱᛲᛵ;
            if (!(r1 instanceof ᲇᛱᛵᛱ)) {
                return r1.ᛳᲈᲁᛲ(r2);
            }
            this = (ᲇᛱᛵᛱ) r1;
        }
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r4) {
        ᲁᛴᲀᛳ r0 = this.ᛲᛲᛸᲈ;
        ᲁᛴᲀᛳ r1 = r0.ᛳᲈᲁᛲ(r4);
        ᲁᲇᛷᛱ r2 = this.ᛴᛱᛲᛵ;
        if (r1 != null) {
            return r2;
        }
        ᲁᲇᛷᛱ r5 = r2.ᲁᛱᲇᛳ(r4);
        if (r5 == r2) {
            return this;
        }
        return r5 == ᛲᛲᲈᛶ.ᛴᛱᛲᛵ ? r0 : new ᲇᛱᛵᛱ(r5, r0);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final Object ᲇᛸᛵᛶ(Object obj, ᛶᲀᲇᲁ r3) {
        return r3.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(obj, r3), this.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final /* bridge */ ᲁᲇᛷᛱ ᲇᲀᛴᛸ(ᲁᲇᛷᛱ r1) {
        return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(this, r1);
    }
}

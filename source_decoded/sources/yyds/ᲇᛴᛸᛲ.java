package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛴᛸᛲ implements Runnable, Comparable, ᛳᛸᲈᛴ {
    private volatile Object _heap;
    public int ᛲᛲᛸᲈ = -1;
    public long ᛴᛱᛲᛵ;

    public ᲇᛴᛸᛲ(long j) {
        this.ᛴᛱᛲᛵ = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.ᛴᛱᛲᛵ - ((ᲇᛴᛸᛲ) obj).ᛴᛱᛲᛵ;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public String toString() {
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(new StringBuilder("Delayed[nanos="), this.ᛴᛱᛲᛵ, ']');
    }

    @Override // yyds.ᛳᛸᲈᛴ
    public final void ᛶᛴᛵᲁ() {
        synchronized (this) {
            Object obj = this._heap;
            ᛸᛲᲈᛴ r1 = ᛱᲈᛳᛲ.ᛶᛴᛵᲁ;
            if (obj == r1) {
                return;
            }
            ᛸᲇᛱᛵ r0 = obj instanceof ᛸᲇᛱᛵ ? (ᛸᲇᛱᛵ) obj : null;
            if (r0 != null) {
                synchronized (r0) {
                    Object obj2 = this._heap;
                    if ((obj2 instanceof ᛸᛱᲀᲀ ? (ᛸᛱᲀᲀ) obj2 : null) != null) {
                        r0.ᲇᛲᛲᛳ(this.ᛲᛲᛸᲈ);
                    }
                }
            }
            this._heap = r1;
        }
    }

    public final void ᛸᛲᛵᲁ(ᛸᲇᛱᛵ r3) {
        if (this._heap != ᛱᲈᛳᛲ.ᛶᛴᛵᲁ) {
            this._heap = r3;
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Failed requirement.");
        }
    }

    public final int ᲈᛵᲇᛶ(long j, ᛸᲇᛱᛵ r11, ᛵᛵᛱᲁ r12) {
        synchronized (this) {
            if (this._heap == ᛱᲈᛳᛲ.ᛶᛴᛵᲁ) {
                return 2;
            }
            synchronized (r11) {
                ᲇᛴᛸᛲ[] r0 = r11.ᛶᛴᛵᲁ;
                ᲇᛴᛸᛲ r1 = r0 != null ? r0[0] : null;
                int i = ᛵᛵᛱᲁ.ᛶᛲᲁᲀ;
                if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(r12, ᛵᛵᛱᲁ.ᛷᲈᛸᲀ) != 0) {
                    return 1;
                }
                if (r1 == null) {
                    r11.ᲇᛲᛲᛳ = j;
                } else {
                    long j2 = r1.ᛴᛱᛲᛵ;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = r11.ᲇᛲᛲᛳ;
                    if (j - j3 > 0) {
                        r11.ᲇᛲᛲᛳ = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.ᛴᛱᛲᛵ - j < 0) {
                    this.ᛴᛱᛲᛵ = j;
                }
                r11.ᛶᛴᛵᲁ(this);
                return 0;
            }
        }
    }
}

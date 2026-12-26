package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀ {
    public final ᛴᲁᛵᛱ ᛶᛴᛵᲁ;
    public final Throwable ᲇᛲᛲᛳ;
    public final ᛴᲁᛵᛱ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᲀ(ᛴᲁᛵᛱ r3, ᛷᛸᲈᲀ r4, Throwable th, int i) {
        this(r3, (i & 2) != 0 ? null : r4, (i & 4) != 0 ? null : th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᲀ)) {
            return false;
        }
        ᛴᲀ r5 = (ᛴᲀ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        ᛴᲁᛵᛱ r2 = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (r2 == null ? 0 : r2.hashCode())) * 31;
        Throwable th = this.ᲇᛲᛲᛳ;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.ᛶᛴᛵᲁ + ", nextPlan=" + this.ᲈᛵᲇᛶ + ", throwable=" + this.ᲇᛲᛲᛳ + ')';
    }

    public ᛴᲀ(ᛴᲁᛵᛱ r1, ᛴᲁᛵᛱ r2, Throwable th) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = th;
    }
}

package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᛱᛴ {
    public final Object ᛶᛴᛵᲁ;
    public final Object ᛸᛲᛵᲁ;
    public final ᛱᲀᛶᲁ ᲇᛲᛲᛳ;
    public final Throwable ᲇᛸᛵᛶ;
    public final ᛵᲁᛴᛱ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲇᛵᛱᛴ(Object obj, ᛵᲁᛴᛱ r4, ᛱᲀᛶᲁ r5, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : r4, (i & 4) != 0 ? null : r5, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    public static ᲇᛵᛱᛴ ᛶᛴᛵᲁ(ᲇᛵᛱᛴ r6, ᛵᲁᛴᛱ r7, CancellationException cancellationException, int i) {
        Object obj = r6.ᛶᛴᛵᲁ;
        if ((i & 2) != 0) {
            r7 = r6.ᲈᛵᲇᛶ;
        }
        ᛵᲁᛴᛱ r2 = r7;
        ᛱᲀᛶᲁ r3 = r6.ᲇᛲᛲᛳ;
        Object obj2 = r6.ᛸᛲᛵᲁ;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = r6.ᲇᛸᛵᛶ;
        }
        return new ᲇᛵᛱᛴ(obj, r2, r3, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛵᛱᛴ)) {
            return false;
        }
        ᲇᛵᛱᛴ r5 = (ᲇᛵᛱᛴ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ);
    }

    public final int hashCode() {
        Object obj = this.ᛶᛴᛵᲁ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ᛵᲁᛴᛱ r2 = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (r2 == null ? 0 : r2.hashCode())) * 31;
        ᛱᲀᛶᲁ r3 = this.ᲇᛲᛲᛳ;
        int iHashCode3 = (iHashCode2 + (r3 == null ? 0 : r3.hashCode())) * 31;
        Object obj2 = this.ᛸᛲᛵᲁ;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.ᲇᛸᛵᛶ;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.ᛶᛴᛵᲁ + ", cancelHandler=" + this.ᲈᛵᲇᛶ + ", onCancellation=" + this.ᲇᛲᛲᛳ + ", idempotentResume=" + this.ᛸᛲᛵᲁ + ", cancelCause=" + this.ᲇᛸᛵᛶ + ')';
    }

    public ᲇᛵᛱᛴ(Object obj, ᛵᲁᛴᛱ r2, ᛱᲀᛶᲁ r3, Object obj2, Throwable th) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = obj2;
        this.ᲇᛸᛵᛶ = th;
    }
}

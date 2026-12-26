package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛸᲁ {
    public final byte ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public final long ᛶᛲᲁᲀ;
    public final long ᛶᛴᛵᲁ;
    public final float ᛷᲈᛸᲀ;
    public final long ᛸᛲᛵᲁ;
    public final ArrayList ᛸᛳᛱᛷ;
    public final long ᲀᛵᛵᲁ;
    public final long ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;
    public final long ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final long ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛴᲀᛸᲁ(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
        this.ᲇᛲᛲᛳ = j3;
        this.ᛸᛲᛵᲁ = j4;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = z2;
        this.ᛸᛳᛱᛷ = arrayList;
        this.ᲀᛵᛵᲁ = j5;
        this.ᛷᲈᛸᲀ = f2;
        this.ᲁᲈᛳᛸ = j6;
        this.ᛶᛲᲁᲀ = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᲀᛸᲁ)) {
            return false;
        }
        ᛴᲀᛸᲁ r5 = (ᛴᲀᛸᲁ) obj;
        return ᛶᛸᛵᛶ.ᛲᛴᲁᛷ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ && Float.compare(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) == 0 && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ && this.ᲁᲈᲁᛶ == r5.ᲁᲈᲁᛶ && this.ᛸᛳᛱᛷ.equals(r5.ᛸᛳᛱᛷ) && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r5.ᲀᛵᛵᲁ) && Float.compare(this.ᛷᲈᛸᲀ, r5.ᛷᲈᛸᲀ) == 0 && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᲁᲈᛳᛸ, r5.ᲁᲈᛳᛸ) && ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᛶᛲᲁᲀ, r5.ᛶᛲᲁᲀ);
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛲᲁᲀ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛷᲈᛸᲀ, ᲁᛴᛸᛱ.ᛸᛳᛱᛷ((this.ᛸᛳᛱᛷ.hashCode() + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛲᛲᛸᲈ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(Long.hashCode(this.ᛶᛴᛵᲁ) * 31, 31, this.ᲈᛵᲇᛶ), 31, this.ᲇᛲᛲᛳ), 31, this.ᛸᛲᛵᲁ), 31, this.ᲇᛸᛵᛶ), 31), 31), 31, this.ᲁᲈᲁᛶ)) * 31, 31, this.ᲀᛵᛵᲁ), 31), 31, this.ᲁᲈᛳᛸ);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) ᛶᛸᛵᛶ.ᛵᛱᛲᛴ(this.ᛶᛴᛵᲁ)) + ", uptime=" + this.ᲈᛵᲇᛶ + ", positionOnScreen=" + ((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲇᛲᛲᛳ)) + ", position=" + ((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᛸᛲᛵᲁ)) + ", down=" + this.ᲇᛸᛵᛶ + ", pressure=" + this.ᛴᛱᛲᛵ + ", type=" + ((Object) ᲀᛸᛶᲈ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ)) + ", activeHover=" + this.ᲁᲈᲁᛶ + ", historical=" + this.ᛸᛳᛱᛷ + ", scrollDelta=" + ((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲀᛵᛵᲁ)) + ", scaleGestureFactor=" + this.ᛷᲈᛸᲀ + ", panGestureOffset=" + ((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲁᲈᛳᛸ)) + ", originalEventPosition=" + ((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᛶᛲᲁᲀ)) + ')';
    }
}

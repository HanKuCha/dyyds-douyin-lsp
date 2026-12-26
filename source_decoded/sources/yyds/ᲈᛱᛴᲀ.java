package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛴᲀ {
    public final long ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public final long ᛴᛱᛲᛵ;
    public ᲈᛱᛴᲀ ᛵᛷᛶ;
    public final ArrayList ᛶᛲᲁᲀ;
    public final long ᛶᛴᛵᲁ;
    public final float ᛷᲈᛸᲀ;
    public final boolean ᛸᛲᛵᲁ;
    public final byte ᛸᛳᛱᛷ;
    public final long ᲀᛵᛵᲁ;
    public final long ᲁᛱᲇᛳ;
    public final long ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;
    public final long ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;
    public boolean ᲇᲈᛱᛵ;
    public final long ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲈᛱᛴᲀ(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
        this.ᲇᛲᛲᛳ = j3;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = f;
        this.ᛴᛱᛲᛵ = j4;
        this.ᛲᛲᛸᲈ = j5;
        this.ᲁᲈᲁᛶ = z2;
        this.ᛸᛳᛱᛷ = i;
        this.ᲀᛵᛵᲁ = j6;
        this.ᛷᲈᛸᲀ = f2;
        this.ᲁᲈᛳᛸ = j7;
        this.ᲁᛱᲇᛳ = 0L;
        this.ᛲᛴᲁᛷ = z3;
        this.ᲇᲈᛱᛵ = z3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) ᛶᛸᛵᛶ.ᛵᛱᛲᛴ(this.ᛶᛴᛵᲁ));
        sb.append(", uptimeMillis=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", position=");
        sb.append((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲇᛲᛲᛳ));
        sb.append(", pressed=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", pressure=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", previousUptimeMillis=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", previousPosition=");
        sb.append((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ));
        sb.append(", previousPressed=");
        sb.append(this.ᲁᲈᲁᛶ);
        sb.append(", isConsumed=");
        sb.append(ᲈᛵᲇᛶ());
        sb.append(", type=");
        sb.append((Object) ᲀᛸᛶᲈ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ));
        sb.append(", historical=");
        Object obj = this.ᛶᛲᲁᲀ;
        if (obj == null) {
            obj = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        sb.append(obj);
        sb.append(", scrollDelta=");
        sb.append((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲀᛵᛵᲁ));
        sb.append(", scaleFactor=");
        sb.append(this.ᛷᲈᛸᲀ);
        sb.append(", panOffset=");
        sb.append((Object) ᛳᛵᛸᛲ.ᛴᛱᛲᛵ(this.ᲁᲈᛳᛸ));
        sb.append(')');
        return sb.toString();
    }

    public final void ᛶᛴᛵᲁ() {
        ᲈᛱᛴᲀ r0 = this.ᛵᛷᛶ;
        if (r0 == null) {
            this.ᛲᛴᲁᛷ = true;
            this.ᲇᲈᛱᛵ = true;
        } else if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
    }

    public final boolean ᲈᛵᲇᛶ() {
        ᲈᛱᛴᲀ r0 = this.ᛵᛷᛶ;
        if (r0 != null) {
            return r0.ᲈᛵᲇᛶ();
        }
        return this.ᛲᛴᲁᛷ || this.ᲇᲈᛱᛵ;
    }

    public ᲈᛱᛴᲀ(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, ArrayList arrayList, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6, f2, j7);
        this.ᛶᛲᲁᲀ = arrayList;
        this.ᲁᛱᲇᛳ = j8;
    }
}

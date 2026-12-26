package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᛶᲈ {
    public final long ᛲᛲᛸᲈ;
    public final long ᛴᛱᛲᛵ;
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final long ᲁᲈᲁᛶ;
    public final float ᲇᛲᛲᛳ;
    public final long ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    static {
        ᛶᛸᛵᛶ.ᲈᛵᲇᛶ(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public ᛸᛷᛶᲈ(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
        this.ᲇᛸᛵᛶ = j;
        this.ᛴᛱᛲᛵ = j2;
        this.ᛲᛲᛸᲈ = j3;
        this.ᲁᲈᲁᛶ = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛷᛶᲈ)) {
            return false;
        }
        ᛸᛷᛶᲈ r5 = (ᛸᛷᛶᲈ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0 && Float.compare(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) == 0 && ᛶᛱᛱᛸ.ᛸᛳᛱᛷ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) && ᛶᛱᛱᛸ.ᛸᛳᛱᛷ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) && ᛶᛱᛱᛸ.ᛸᛳᛱᛷ(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ) && ᛶᛱᛱᛸ.ᛸᛳᛱᛷ(this.ᲁᲈᲁᛶ, r5.ᲁᲈᲁᛶ);
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲁᲈᲁᛶ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31), 31, this.ᲇᛸᛵᛶ), 31, this.ᛴᛱᛲᛵ), 31, this.ᛲᛲᛸᲈ);
    }

    public final String toString() {
        String str = ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᛶᛴᛵᲁ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᲈᛵᲇᛶ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᲇᛲᛲᛳ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᛸᛲᛵᲁ);
        long j = this.ᲇᛸᛵᛶ;
        long j2 = this.ᛴᛱᛲᛵ;
        boolean z = ᛶᛱᛱᛸ.ᛸᛳᛱᛷ(j, j2);
        long j3 = this.ᛲᛲᛸᲈ;
        long j4 = this.ᲁᲈᲁᛶ;
        if (!z || !ᛶᛱᛱᛸ.ᛸᛳᛱᛷ(j2, j3) || !ᛶᛱᛱᛸ.ᛸᛳᛱᛷ(j3, j4)) {
            StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("RoundRect(rect=", str, ", topLeft=");
            sb.append((Object) ᛶᛱᛱᛸ.ᲈᛴᛱᲇ(j));
            sb.append(", topRight=");
            sb.append((Object) ᛶᛱᛱᛸ.ᲈᛴᛱᲇ(j2));
            sb.append(", bottomRight=");
            sb.append((Object) ᛶᛱᛱᛸ.ᲈᛴᛱᲇ(j3));
            sb.append(", bottomLeft=");
            sb.append((Object) ᛶᛱᛱᛸ.ᲈᛴᛱᲇ(j4));
            sb.append(')');
            return sb.toString();
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            StringBuilder sb2 = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("RoundRect(rect=", str, ", radius=");
            sb2.append(ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat(i)));
            sb2.append(')');
            return sb2.toString();
        }
        StringBuilder sb3 = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ("RoundRect(rect=", str, ", x=");
        sb3.append(ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat(i)));
        sb3.append(", y=");
        sb3.append(ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat(i2)));
        sb3.append(')');
        return sb3.toString();
    }

    public final float ᛶᛴᛵᲁ() {
        return this.ᛸᛲᛵᲁ - this.ᲈᛵᲇᛶ;
    }

    public final float ᲈᛵᲇᛶ() {
        return this.ᲇᛲᛲᛳ - this.ᛶᛴᛵᲁ;
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᲀᛶ {
    public final ᛳᛸᛶᛶ ᛶᛴᛵᲁ;
    public final ᛲᛴᛵᲈ ᲇᛲᛲᛳ;
    public final ᛸᛱᛲᛴ ᲈᛵᲇᛶ;

    static {
        new ᛵᛶᲀᛶ(0L, null, 0L, 16777215);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ᛵᛶᲀᛶ(long j, ᛷᛲᲀᛸ r25, long j2, int i) {
        long j3 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
        long j4 = (i & 2) != 0 ? ᛲᛲᛳᛸ.ᲇᛲᛲᛳ : j;
        ᛷᛲᲀᛸ r5 = (i & 4) != 0 ? null : r25;
        long j5 = ᛲᛲᛳᛸ.ᲇᛲᛲᛳ;
        this(new ᛳᛸᛶᛶ(j3, j4, r5, null, null, null, null, j5, null, null, null, j3, null, null), new ᛸᛱᛲᛴ(0, 0, (i & 131072) != 0 ? j5 : j2, null, null, null, 0, 0, null), null);
    }

    public static ᛵᛶᲀᛶ ᲈᛵᲇᛶ(ᛵᛶᲀᛶ r28, long j, long j2, ᛷᛲᲀᛸ r33, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? ᛲᛲᛳᛸ.ᲇᛲᛲᛳ : j2;
        ᛷᛲᲀᛸ r11 = (i2 & 4) != 0 ? null : r33;
        long j6 = (i2 & 128) != 0 ? ᛲᛲᛳᛸ.ᲇᛲᛲᛳ : j3;
        long j7 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? ᛲᛲᛳᛸ.ᲇᛲᛲᛳ : j4;
        ᛳᛸᛶᛶ r1 = ᲀᲇᛳᲀ.ᛶᛴᛵᲁ(r28.ᛶᛴᛵᲁ, j, null, Float.NaN, j5, r11, null, null, null, null, j6, null, null, null, j7, null, null, null);
        ᛸᛱᛲᛴ r2 = ᛷᛱᲁᛱ.ᛶᛴᛵᲁ(r28.ᲈᛵᲇᛶ, i3, 0, j8, null, null, null, 0, 0, null);
        return (r28.ᛶᛴᛵᲁ == r1 && r28.ᲈᛵᲇᛶ == r2) ? r28 : new ᛵᛶᲀᛶ(r1, r2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛶᲀᛶ)) {
            return false;
        }
        ᛵᛶᲀᛶ r5 = (ᛵᛶᲀᛶ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31;
        ᛲᛴᛵᲈ r2 = this.ᲇᛲᛲᛳ;
        return iHashCode + (r2 != null ? r2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(ᛶᛴᛵᲁ()));
        sb.append(", brush=");
        ᛳᛸᛶᛶ r1 = this.ᛶᛴᛵᲁ;
        sb.append(r1.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ());
        sb.append(", alpha=");
        sb.append(r1.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ());
        sb.append(", fontSize=");
        sb.append((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(r1.ᲈᛵᲇᛶ));
        sb.append(", fontWeight=");
        sb.append(r1.ᲇᛲᛲᛳ);
        sb.append(", fontStyle=");
        sb.append(r1.ᛸᛲᛵᲁ);
        sb.append(", fontSynthesis=");
        sb.append(r1.ᲇᛸᛵᛶ);
        sb.append(", fontFamily=");
        sb.append(r1.ᛴᛱᛲᛵ);
        sb.append(", fontFeatureSettings=");
        sb.append(r1.ᛲᛲᛸᲈ);
        sb.append(", letterSpacing=");
        sb.append((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(r1.ᲁᲈᲁᛶ));
        sb.append(", baselineShift=");
        sb.append(r1.ᛸᛳᛱᛷ);
        sb.append(", textGeometricTransform=");
        sb.append(r1.ᲀᛵᛵᲁ);
        sb.append(", localeList=");
        sb.append(r1.ᛷᲈᛸᲀ);
        sb.append(", background=");
        sb.append((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(r1.ᲁᲈᛳᛸ));
        sb.append(", textDecoration=");
        sb.append(r1.ᛶᛲᲁᲀ);
        sb.append(", shadow=");
        sb.append(r1.ᲁᛱᲇᛳ);
        sb.append(", drawStyle=");
        sb.append(r1.ᛲᛴᲁᛷ);
        sb.append(", textAlign=");
        ᛸᛱᛲᛴ r2 = this.ᲈᛵᲇᛶ;
        sb.append((Object) ᛳᛱᛸᛷ.ᛶᛴᛵᲁ(r2.ᛶᛴᛵᲁ));
        sb.append(", textDirection=");
        sb.append((Object) ᛴᛸᛸᛷ.ᛶᛴᛵᲁ(r2.ᲈᛵᲇᛶ));
        sb.append(", lineHeight=");
        sb.append((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(r2.ᲇᛲᛲᛳ));
        sb.append(", textIndent=");
        sb.append(r2.ᛸᛲᛵᲁ);
        sb.append(", platformStyle=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", lineHeightStyle=");
        sb.append(r2.ᛴᛱᛲᛵ);
        sb.append(", lineBreak=");
        sb.append((Object) ᲀᲀᛸᛶ.ᛶᛴᛵᲁ(r2.ᛲᛲᛸᲈ));
        sb.append(", hyphens=");
        sb.append((Object) ᛸᛶᛴᛳ.ᛶᛴᛵᲁ(r2.ᲁᲈᲁᛶ));
        sb.append(", textMotion=");
        sb.append(r2.ᛸᛳᛱᛷ);
        sb.append(')');
        return sb.toString();
    }

    public final long ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ᛵᛶᲀᛶ(ᛳᛸᛶᛶ r3, ᛸᛱᛲᛴ r4) {
        r3.getClass();
        ᛱᛴᛲᛷ r0 = r4.ᲇᛸᛵᛶ;
        this(r3, r4, r0 == null ? null : new ᛲᛴᛵᲈ(r0));
    }

    public ᛵᛶᲀᛶ(ᛳᛸᛶᛶ r1, ᛸᛱᛲᛴ r2, ᛲᛴᛵᲈ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
    }
}

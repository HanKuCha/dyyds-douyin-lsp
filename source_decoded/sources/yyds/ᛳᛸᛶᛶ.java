package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᛶᛶ implements ᛴᛵᛲᛶ {
    public final String ᛲᛲᛸᲈ;
    public final ᛸᲁᛴᛵ ᛲᛴᲁᛷ;
    public final ᛸᛵᛶᛳ ᛴᛱᛲᛵ;
    public final ᛳᛲᛶᲈ ᛶᛲᲁᲀ;
    public final ᛳᛳᛶᛸ ᛶᛴᛵᲁ;
    public final ᲁᛵᛵᲇ ᛷᲈᛸᲀ;
    public final ᲇᛶᛶᛳ ᛸᛲᛵᲁ;
    public final ᛱᲇᲇᲁ ᛸᛳᛱᛷ;
    public final ᲁᛳᛱ ᲀᛵᛵᲁ;
    public final ᲈᲁᛴᛱ ᲁᛱᲇᛳ;
    public final long ᲁᲈᛳᛸ;
    public final long ᲁᲈᲁᛶ;
    public final ᛷᛲᲀᛸ ᲇᛲᛲᛳ;
    public final ᛸᛷᛱᛲ ᲇᛸᛵᛶ;
    public final long ᲈᛵᲇᛶ;

    public ᛳᛸᛶᛶ(long j, long j2, ᛷᛲᲀᛸ r23, ᲇᛶᛶᛳ r24, ᛸᛷᛱᛲ r25, ᛸᛵᛶᛳ r26, String str, long j3, ᛱᲇᲇᲁ r30, ᲁᛳᛱ r31, ᲁᛵᛵᲇ r32, long j4, ᛳᛲᛶᲈ r35, ᲈᲁᛴᛱ r36, int i) {
        this((i & 1) != 0 ? ᲀᛷᛳᲇ.ᲁᲈᲁᛶ : j, (i & 2) != 0 ? ᛲᛲᛳᛸ.ᲇᛲᛲᛳ : j2, (i & 4) != 0 ? null : r23, (i & 8) != 0 ? null : r24, (i & 16) != 0 ? null : r25, (i & 32) != 0 ? null : r26, (i & 64) != 0 ? null : str, (i & 128) != 0 ? ᛲᛲᛳᛸ.ᲇᛲᛲᛳ : j3, (i & 256) != 0 ? null : r30, (i & 512) != 0 ? null : r31, (i & 1024) != 0 ? null : r32, (i & 2048) != 0 ? ᲀᛷᛳᲇ.ᲁᲈᲁᛶ : j4, (i & 4096) != 0 ? null : r35, (i & 8192) != 0 ? null : r36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛸᛶᛶ)) {
            return false;
        }
        ᛳᛸᛶᛶ r4 = (ᛳᛸᛶᛶ) obj;
        return ᛶᛴᛵᲁ(r4) && ᲈᛵᲇᛶ(r4);
    }

    public final int hashCode() {
        ᛳᛳᛶᛸ r0 = this.ᛶᛴᛵᲁ;
        long j = r0.ᛸᛲᛵᲁ();
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        int iHashCode = Long.hashCode(j) * 31;
        ᛵᛶᲈᛱ r3 = r0.ᛸᛳᛱᛷ();
        int iHashCode2 = (Float.hashCode(r0.ᲀᛵᛵᲁ()) + ((iHashCode + (r3 != null ? r3.hashCode() : 0)) * 31)) * 31;
        ᛲᛴᲈᛶ[] r1 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        int i2 = ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(iHashCode2, 31, this.ᲈᛵᲇᛶ);
        ᛷᛲᲀᛸ r2 = this.ᲇᛲᛲᛳ;
        int i3 = (i2 + (r2 != null ? r2.ᛴᛱᛲᛵ : 0)) * 31;
        ᲇᛶᛶᛳ r4 = this.ᛸᛲᛵᲁ;
        int iHashCode3 = (i3 + (r4 != null ? Integer.hashCode(r4.ᛶᛴᛵᲁ) : 0)) * 31;
        ᛸᛷᛱᛲ r5 = this.ᲇᛸᛵᛶ;
        int iHashCode4 = (iHashCode3 + (r5 != null ? Integer.hashCode(r5.ᛶᛴᛵᲁ) : 0)) * 31;
        ᛸᛵᛶᛳ r6 = this.ᛴᛱᛲᛵ;
        int iHashCode5 = (iHashCode4 + (r6 != null ? r6.hashCode() : 0)) * 31;
        String str = this.ᛲᛲᛸᲈ;
        int i4 = ᲁᛴᛸᛱ.ᛸᛳᛱᛷ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.ᲁᲈᲁᛶ);
        ᛱᲇᲇᲁ r7 = this.ᛸᛳᛱᛷ;
        int iHashCode6 = (i4 + (r7 != null ? Float.hashCode(r7.ᛶᛴᛵᲁ) : 0)) * 31;
        ᲁᛳᛱ r8 = this.ᲀᛵᛵᲁ;
        int iHashCode7 = (iHashCode6 + (r8 != null ? r8.hashCode() : 0)) * 31;
        ᲁᛵᛵᲇ r9 = this.ᛷᲈᛸᲀ;
        int i5 = ᲁᛴᛸᛱ.ᛸᛳᛱᛷ((iHashCode7 + (r9 != null ? r9.ᛴᛱᛲᛵ.hashCode() : 0)) * 31, 31, this.ᲁᲈᛳᛸ);
        ᛳᛲᛶᲈ r10 = this.ᛶᛲᲁᲀ;
        int i6 = (i5 + (r10 != null ? r10.ᛶᛴᛵᲁ : 0)) * 31;
        ᲈᲁᛴᛱ r11 = this.ᲁᛱᲇᛳ;
        int iHashCode8 = (i6 + (r11 != null ? r11.hashCode() : 0)) * 961;
        ᛸᲁᛴᛵ r12 = this.ᛲᛴᲁᛷ;
        return iHashCode8 + (r12 != null ? r12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        ᛳᛳᛶᛸ r1 = this.ᛶᛴᛵᲁ;
        sb.append((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(r1.ᛸᛲᛵᲁ()));
        sb.append(", brush=");
        sb.append(r1.ᛸᛳᛱᛷ());
        sb.append(", alpha=");
        sb.append(r1.ᲀᛵᛵᲁ());
        sb.append(", fontSize=");
        sb.append((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(this.ᲈᛵᲇᛶ));
        sb.append(", fontWeight=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", fontStyle=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", fontSynthesis=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", fontFamily=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", fontFeatureSettings=");
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(", letterSpacing=");
        sb.append((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(this.ᲁᲈᲁᛶ));
        sb.append(", baselineShift=");
        sb.append(this.ᛸᛳᛱᛷ);
        sb.append(", textGeometricTransform=");
        sb.append(this.ᲀᛵᛵᲁ);
        sb.append(", localeList=");
        sb.append(this.ᛷᲈᛸᲀ);
        sb.append(", background=");
        sb.append((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᲁᲈᛳᛸ));
        sb.append(", textDecoration=");
        sb.append(this.ᛶᛲᲁᲀ);
        sb.append(", shadow=");
        sb.append(this.ᲁᛱᲇᛳ);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.ᛲᛴᲁᛷ);
        sb.append(')');
        return sb.toString();
    }

    public final boolean ᛶᛴᛵᲁ(ᛳᛸᛶᛶ r8) {
        if (this == r8) {
            return true;
        }
        if (!ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r8.ᲈᛵᲇᛶ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r8.ᲇᛲᛲᛳ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r8.ᛸᛲᛵᲁ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r8.ᲇᛸᛵᛶ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r8.ᛴᛱᛲᛵ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r8.ᛲᛲᛸᲈ) || !ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r8.ᲁᲈᲁᛶ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r8.ᛸᛳᛱᛷ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r8.ᲀᛵᛵᲁ) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, r8.ᛷᲈᛸᲀ)) {
            return false;
        }
        long j = r8.ᲁᲈᛳᛸ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᲁᲈᛳᛸ, j);
    }

    public final boolean ᲈᛵᲇᛶ(ᛳᛸᛶᛶ r4) {
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r4.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛲᲁᲀ, r4.ᛶᛲᲁᲀ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᛱᲇᛳ, r4.ᲁᛱᲇᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛴᲁᛷ, r4.ᛲᛴᲁᛷ);
    }

    public ᛳᛸᛶᛶ(ᛳᛳᛶᛸ r1, long j, ᛷᛲᲀᛸ r4, ᲇᛶᛶᛳ r5, ᛸᛷᛱᛲ r6, ᛸᛵᛶᛳ r7, String str, long j2, ᛱᲇᲇᲁ r11, ᲁᛳᛱ r12, ᲁᛵᛵᲇ r13, long j3, ᛳᛲᛶᲈ r16, ᲈᲁᛴᛱ r17, ᛸᲁᛴᛵ r18) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = r6;
        this.ᛴᛱᛲᛵ = r7;
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = j2;
        this.ᛸᛳᛱᛷ = r11;
        this.ᲀᛵᛵᲁ = r12;
        this.ᛷᲈᛸᲀ = r13;
        this.ᲁᲈᛳᛸ = j3;
        this.ᛶᛲᲁᲀ = r16;
        this.ᲁᛱᲇᛳ = r17;
        this.ᛲᛴᲁᛷ = r18;
    }

    public ᛳᛸᛶᛶ(long j, long j2, ᛷᛲᲀᛸ r27, ᲇᛶᛶᛳ r28, ᛸᛷᛱᛲ r29, ᛸᛵᛶᛳ r30, String str, long j3, ᛱᲇᲇᲁ r34, ᲁᛳᛱ r35, ᲁᛵᛵᲇ r36, long j4, ᛳᛲᛶᲈ r39, ᲈᲁᛴᛱ r40) {
        ᛳᛳᛶᛸ r2;
        if (j != 16) {
            r2 = new ᛲᛲᛴᛶ(j);
        } else {
            r2 = ᛴᛳᛳᛵ.ᛵᛷᛶ;
        }
        this(r2, j2, r27, r28, r29, r30, str, j3, r34, r35, r36, j4, r39, r40, (ᛸᲁᛴᛵ) null);
    }
}

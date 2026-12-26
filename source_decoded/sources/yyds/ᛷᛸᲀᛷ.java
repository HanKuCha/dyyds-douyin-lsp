package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᛸᲀᛷ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᛸᲀᛷ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5 = 90.0d;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᲇᛵᲁ r0 = (ᲇᲇᛵᲁ) obj;
                if (r0.ᛸᛳᛱᛷ != 1) {
                    return Double.valueOf(1.0d);
                }
                int i = r0.ᲈᛵᲇᛶ;
                if (i == 2) {
                    d = 2.2d;
                } else if (i == 3) {
                    d = 1.7d;
                } else if (i != 5) {
                    d = 1.0d;
                } else if (r0.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ()) {
                    d = r0.ᲇᛲᛲᛳ ? 3.0d : 2.3d;
                } else {
                    d = 1.6d;
                }
                return Double.valueOf(d);
            case 1:
                ᛵᛱᛲᲈ r1 = ᛶᲀᲇᛶ.ᛳᲈᲁᛲ;
                ᲇᲇᛵᲁ r2 = (ᲇᲇᛵᲁ) obj;
                if (r2.ᛸᛳᛱᛷ == 1) {
                    return r2.ᲇᛲᛲᛳ ? r1.ᲈᛶᛱᛳ() : r1.ᛵᲇᛴᲇ();
                }
                return r1.ᲇᲀᛴᛸ();
            case 2:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(3.0d) : ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(4.5d);
            case 3:
                return ((ᲇᲇᛵᲁ) obj).ᛴᛱᛲᛵ;
            case 4:
                ᲇᲇᛵᲁ r3 = (ᲇᲇᛵᲁ) obj;
                ᛴᛵᲈ r4 = r3.ᲇᛸᛵᛶ;
                boolean z = r3.ᲇᛲᛲᛳ;
                int i2 = r3.ᛸᛳᛱᛷ;
                int i3 = r3.ᲈᛵᲇᛶ;
                if (i2 == 2) {
                    if (i3 != 2) {
                        d5 = ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r4, 0.0d, 90.0d);
                    }
                } else if (i3 == 2) {
                    d5 = z ? ᛴᛳᛳᛵ.ᛵᛵᛴ(r4, 0.0d, 98.0d) : ᛴᛳᛳᛵ.ᛳᛵᲀᛶ(r4);
                } else if (i3 == 4) {
                    d5 = ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r4, 0.0d, z ? 90 : 98);
                } else {
                    d5 = z ? 80.0d : ᛴᛳᛳᛵ.ᛳᛵᲀᛶ(r4);
                }
                return Double.valueOf(d5);
            case 5:
                ᲇᲇᛵᲁ r5 = (ᲇᲇᛵᲁ) obj;
                ᛴᛵᲈ r6 = r5.ᛴᛱᛲᛵ;
                boolean z2 = r5.ᲇᛲᛲᛳ;
                int i4 = r5.ᛸᛳᛱᛷ;
                int i5 = r5.ᲈᛵᲇᛶ;
                if (i4 != 2) {
                    if (i5 != 2) {
                        int i6 = 100;
                        if (i5 == 3) {
                            d2 = ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r6, 0.0d, z2 ? 93 : 100);
                        } else if (i5 != 5) {
                            d2 = !z2 ? ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r6, 72.0d, 100.0d) : ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r6, 0.0d, 93.0d);
                        } else {
                            if (r6.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ()) {
                                i6 = 88;
                            } else if (z2) {
                                i6 = 93;
                            }
                            d2 = ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r6, 75.0d, i6);
                        }
                    } else if (!z2) {
                        d2 = ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r6, 0.0d, 96.0d);
                    } else {
                        d2 = ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r6, 0.0d, 93.0d);
                    }
                } else if (i5 != 3) {
                    d2 = ᛴᛳᛳᛵ.ᛳᛵᲀᛶ(r6);
                } else {
                    d2 = ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r6, 0.0d, 90.0d);
                }
                break;
            case 6:
                return null;
            case 7:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛲᛵᲁ;
            case 8:
                return ᛶᲀᲇᛶ.ᛳᲈᲁᛲ.ᛲᛴᲁᛷ();
            case 9:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(6.0d) : ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(7.0d);
            case 10:
                return ((ᲇᲇᛵᲁ) obj).ᛲᛲᛸᲈ;
            case 11:
                ᲇᲇᛵᲁ r7 = (ᲇᲇᛵᲁ) obj;
                if (r7.ᛸᛳᛱᛷ != 1) {
                    return Double.valueOf(1.0d);
                }
                int i7 = r7.ᲈᛵᲇᛶ;
                if (i7 == 2) {
                    d3 = 2.2d;
                } else if (i7 == 3) {
                    d3 = 1.7d;
                } else if (i7 != 5) {
                    d3 = 1.0d;
                } else if (r7.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ()) {
                    d3 = r7.ᲇᛲᛲᛳ ? 3.0d : 2.3d;
                } else {
                    d3 = 1.6d;
                }
                return Double.valueOf(d3);
            case 12:
                ᛵᛱᛲᲈ r8 = ᛶᲀᲇᛶ.ᛳᲈᲁᛲ;
                ᲇᲇᛵᲁ r9 = (ᲇᲇᛵᲁ) obj;
                if (r9.ᛸᛳᛱᛷ == 1) {
                    return r9.ᲇᛲᛲᛳ ? r8.ᲈᛶᛱᛳ() : r8.ᛵᲇᛴᲇ();
                }
                return r8.ᲇᲀᛴᛸ();
            case 13:
                ᲇᲇᛵᲁ r10 = (ᲇᲇᛵᲁ) obj;
                if (r10.ᛸᛳᛱᛷ == 1) {
                    return r10.ᲇᛲᛲᛳ ? ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(6.0d) : ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(4.5d);
                }
                return ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(7.0d);
            case 14:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛲᛵᲁ;
            case 15:
                ᛵᛱᛲᲈ r11 = ᛶᲀᲇᛶ.ᛳᲈᲁᛲ;
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? r11.ᲁᛱᲇᛳ() : r11.ᛳᲈᲁᛲ();
            case 16:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(6.0d) : ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(7.0d);
            case 17:
                ᲇᲇᛵᲁ r12 = (ᲇᲇᛵᲁ) obj;
                return Double.valueOf(r12.ᛸᛳᛱᛷ != 2 ? ᛶᲀᲇᛶ.ᛳᲈᲁᛲ.ᲇᲈᛷᲈ().ᛶᛴᛵᲁ(r12) : 100.0d);
            case 18:
                return ((ᲇᲇᛵᲁ) obj).ᲀᛵᛵᲁ;
            case 19:
                ᛵᛱᛲᲈ r13 = ᛶᲀᲇᛶ.ᛳᲈᲁᛲ;
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? r13.ᲈᛵᲇᛶ() : r13.ᛶᛱᛳᛸ();
            case 20:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(6.0d) : ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(7.0d);
            case 21:
                return ((ᲇᲇᛵᲁ) obj).ᛲᛲᛸᲈ;
            case 22:
                ᲇᲇᛵᲁ r14 = (ᲇᲇᛵᲁ) obj;
                if (r14.ᛸᛳᛱᛷ != 1) {
                    return Double.valueOf(1.0d);
                }
                int i8 = r14.ᲈᛵᲇᛶ;
                if (i8 == 2) {
                    d4 = 2.2d;
                } else if (i8 == 3) {
                    d4 = 1.7d;
                } else if (i8 != 5) {
                    d4 = i8 == 4 ? 1.29d : 1.0d;
                } else if (r14.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ()) {
                    d4 = r14.ᲇᛲᛲᛳ ? 3.0d : 2.3d;
                } else {
                    d4 = 1.6d;
                }
                return Double.valueOf(d4);
            case 23:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(4.5d) : ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(7.0d);
            case 24:
                ᛵᛱᛲᲈ r15 = ᛶᲀᲇᛶ.ᛳᲈᲁᛲ;
                ᲇᲇᛵᲁ r16 = (ᲇᲇᛵᲁ) obj;
                if (r16.ᛸᛳᛱᛷ == 1) {
                    return r16.ᲇᛲᛲᛳ ? r15.ᲈᛶᛱᛳ() : r15.ᛵᲇᛴᲇ();
                }
                return r15.ᲇᲀᛴᛸ();
            case 25:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛳᛱᛷ == 1 ? ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(1.5d) : ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(3.0d);
            case 26:
                return ((ᲇᲇᛵᲁ) obj).ᲇᛸᛵᛶ;
            case 27:
                ᲇᲇᛵᲁ r17 = (ᲇᲇᛵᲁ) obj;
                d2 = r17.ᲈᛵᲇᛶ != 2 ? ᛴᛳᛳᛵ.ᛱᲀᛲᲀ(r17.ᲇᛸᛵᛶ, 0.0d, 90.0d) : 85.0d;
                break;
            case 28:
                return ᛴᛳᛳᛵ.ᛶᛱᛳᛸ(4.5d);
            default:
                return ((ᲇᲇᛵᲁ) obj).ᛴᛱᛲᛵ;
        }
        return Double.valueOf(d2);
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᲁᛳᲇ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᲁᛳᲇ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:130:0x023d  */
    /* JADX WARN: Code duplicated, block: B:73:0x013f  */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        double d;
        double d2 = 40.0d;
        double d3 = 0.0d;
        double d4 = 10.0d;
        double d5 = 30.0d;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛵᲈᲁᛵ(1.5d, 3.0d, 4.5d, 7.0d);
            case 1:
                return ((ᲇᲇᛵᲁ) obj).ᲇᛸᛵᛶ;
            case 2:
                ᛵᛱᛲᲈ r0 = ᛶᲀᲇᛶ.ᛳᲈᲁᛲ;
                ᲇᲇᛵᲁ r2 = (ᲇᲇᛵᲁ) obj;
                boolean z = r2.ᲇᛲᛲᛳ;
                if (r2.ᲈᛵᲇᛶ == 1) {
                    if (z) {
                        d4 = 90.0d;
                    }
                } else if (ᲀᛵᲀᛲ.ᛶᛲᲁᲀ(r2)) {
                    d4 = ᛳᛲᛵᲁ.ᲁᲈᲁᛶ(((Number) r0.ᲁᛵᲀᛵ().ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r2)).doubleValue(), 4.5d);
                } else if (z) {
                    d4 = 90.0d;
                } else {
                    d4 = 30.0d;
                }
                return Double.valueOf(d4);
            case 3:
                return ᛶᲀᲇᛶ.ᛳᲈᲁᛲ.ᲁᛵᲀᛵ();
            case 4:
                return new ᛵᲈᲁᛵ(3.0d, 4.5d, 7.0d, 11.0d);
            case 5:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛲᛵᲁ;
            case 6:
                return ((ᲇᲇᛵᲁ) obj).ᲇᛸᛵᛶ;
            case 7:
                ᲇᲇᛵᲁ r1 = (ᲇᲇᛵᲁ) obj;
                int i = r1.ᲈᛵᲇᛶ;
                boolean z2 = r1.ᲇᛲᛲᛳ;
                if (i == 1) {
                    if (!z2) {
                        d4 = 100.0d;
                    }
                } else if (z2) {
                    d4 = 20.0d;
                } else {
                    d4 = 100.0d;
                }
                return Double.valueOf(d4);
            case 8:
                return ᛶᲀᲇᛶ.ᛳᲈᲁᛲ.ᛸᛳᛶᲁ();
            case 9:
                return new ᛵᲈᲁᛵ(4.5d, 7.0d, 11.0d, 21.0d);
            case 10:
                return ((ᲇᲇᛵᲁ) obj).ᛲᛲᛸᲈ;
            case 11:
                return Double.valueOf(((ᲇᲇᛵᲁ) obj).ᲇᛲᛲᛳ ? 22.0d : 90.0d);
            case 12:
                return ((ᲇᲇᛵᲁ) obj).ᲇᛸᛵᛶ;
            case 13:
                ᲇᲇᛵᲁ r3 = (ᲇᲇᛵᲁ) obj;
                boolean z3 = r3.ᲇᛲᛲᛳ;
                double d6 = z3 ? 30.0d : 90.0d;
                if (r3.ᲈᛵᲇᛶ == 1) {
                    if (!z3) {
                        d = 85.0d;
                    }
                    return Double.valueOf(d);
                }
                if (ᲀᛵᲀᛲ.ᛶᛲᲁᲀ(r3)) {
                    ᛴᛵᲈ r4 = r3.ᲇᛸᛵᛶ;
                    double d7 = r4.ᛶᛴᛵᲁ;
                    double d8 = r4.ᲈᛵᲇᛶ;
                    ᛷᛷᲇᛵ r5 = ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(d7, d8, d6);
                    double dMax = r5.ᲇᛲᛲᛳ;
                    if (dMax < d8) {
                        while (true) {
                            double d9 = r5.ᲇᛲᛲᛳ;
                            if (d9 < d8) {
                                d5 = (!z3 ? -1.0d : 1.0d) + d6;
                                double d10 = dMax;
                                double d11 = d7;
                                double d12 = d8;
                                ᛷᛷᲇᛵ r6 = ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(d11, d12, d5);
                                double d13 = r6.ᲇᛲᛲᛳ;
                                if (d10 <= d13) {
                                    double d14 = d13 - d12;
                                    if (Math.abs(d14) >= 0.4d) {
                                        if (Math.abs(d14) < Math.abs(d9 - d12)) {
                                            r5 = r6;
                                        }
                                        dMax = Math.max(d10, d13);
                                        d7 = d11;
                                        d8 = d12;
                                        d6 = d5;
                                    }
                                }
                            }
                        }
                    }
                }
                d = d6;
                return Double.valueOf(d);
                return Double.valueOf(d);
            case 14:
                return new ᛵᲈᲁᛵ(1.0d, 1.0d, 3.0d, 4.5d);
            case 15:
                ᲇᲇᛵᲁ r7 = (ᲇᲇᛵᲁ) obj;
                if (ᲀᛵᲀᛲ.ᛶᛲᲁᲀ(r7)) {
                    d = r7.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ;
                } else {
                    int i2 = r7.ᲈᛵᲇᛶ;
                    boolean z4 = r7.ᲇᛲᛲᛳ;
                    if (i2 != 1) {
                        d = !z4 ? 90.0d : d5;
                    } else if (z4) {
                        d = 85.0d;
                    } else {
                        d = 25.0d;
                    }
                }
                return Double.valueOf(d);
            case 16:
                return ((ᲇᲇᛵᲁ) obj).ᛲᛲᛸᲈ;
            case 17:
                if (((ᲇᲇᛵᲁ) obj).ᲇᛲᛲᛳ) {
                    d4 = 90.0d;
                }
                return Double.valueOf(d4);
            case 18:
                return new ᛵᲈᲁᛵ(4.5d, 7.0d, 11.0d, 21.0d);
            case 19:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛲᛵᲁ;
            case 20:
                ᲇᲇᛵᲁ r8 = (ᲇᲇᛵᲁ) obj;
                int i3 = r8.ᲈᛵᲇᛶ;
                boolean z5 = r8.ᲇᛲᛲᛳ;
                if (i3 == 1) {
                    d2 = z5 ? 100.0d : 0.0d;
                } else if (z5) {
                    d2 = 80.0d;
                }
                return Double.valueOf(d2);
            case 21:
                return new ᛵᲈᲁᛵ(3.0d, 4.5d, 7.0d, 7.0d);
            case 22:
                return ((ᲇᲇᛵᲁ) obj).ᛲᛲᛸᲈ;
            case 23:
                return Double.valueOf(((ᲇᲇᛵᲁ) obj).ᲇᛲᛲᛳ ? 6.0d : 98.0d);
            case 24:
                return ((ᲇᲇᛵᲁ) obj).ᛸᛲᛵᲁ;
            case 25:
                return new ᛵᲈᲁᛵ(1.0d, 1.0d, 3.0d, 4.5d);
            case 26:
                if (((ᲇᲇᛵᲁ) obj).ᲈᛵᲇᛶ != 1) {
                    d2 = 90.0d;
                }
                return Double.valueOf(d2);
            case 27:
                return new ᛵᲈᲁᛵ(1.0d, 1.0d, 3.0d, 4.5d);
            case 28:
                return ((ᲇᲇᛵᲁ) obj).ᛴᛱᛲᛵ;
            default:
                ᛵᛱᛲᲈ r9 = ᛶᲀᲇᛶ.ᛳᲈᲁᛲ;
                ᲇᲇᛵᲁ r10 = (ᲇᲇᛵᲁ) obj;
                boolean z6 = r10.ᲇᛲᛲᛳ;
                if (r10.ᲈᛵᲇᛶ == 1) {
                    if (!z6) {
                        d3 = 100.0d;
                    }
                } else if (ᲀᛵᲀᛲ.ᛶᛲᲁᲀ(r10)) {
                    d3 = ᛳᛲᛵᲁ.ᲁᲈᲁᛶ(((Number) r9.ᲈᛴᛱᲇ().ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r10)).doubleValue(), 4.5d);
                } else {
                    d3 = z6 ? 90.0d : 30.0d;
                }
                return Double.valueOf(d3);
        }
    }

    public /* synthetic */ ᛴᲁᛳᲇ(ᲀᛵᲀᛲ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
    }
}

package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᛲᲈ extends ᲀᛵᲀᛲ {
    public final ᛵᛶᛲᛵ ᛱᛸᛷᛸ() {
        ᛸᲀᲁᛳ r4 = new ᛸᲀᲁᛳ();
        r4.ᲈᛵᲇᛶ = "surface_container_highest";
        r4.ᲇᛲᛲᛳ = new ᛴᛴᲀᲈ((byte) 12);
        r4.ᛸᛲᛵᲁ = new ᛴᛴᲀᲈ((byte) 13);
        r4.ᛶᛴᛵᲁ = true;
        r4.ᲇᛸᛵᛶ = new ᛴᛴᲀᲈ((byte) 15);
        ᛵᛶᛲᛵ r5 = r4.ᛶᛴᛵᲁ();
        ᛸᲀᲁᛳ r2 = new ᛸᲀᲁᛳ();
        r2.ᲈᛵᲇᛶ = "surface_container_highest";
        r2.ᲇᛲᛲᛳ = new ᛴᲁᛳᲇ((byte) 10);
        r2.ᛸᛲᛵᲁ = new ᛴᲁᛳᲇ((byte) 11);
        r2.ᛶᛴᛵᲁ = true;
        return r2.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r5).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛴᛵᲈ ᛲᛲᛸᲈ(int i, ᛷᛷᲇᛵ r6, boolean z) {
        double d = r6.ᲈᛵᲇᛶ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 1) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 3.08d);
        }
        if (i2 == 2) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 8.5d);
        }
        if (i2 == 3) {
            double d2 = ᛴᛳᛳᛵ.ᲀᲈᛳᲁ(r6);
            ᛴᛳᛳᛵ.ᲇᛵᲀᛷ(r6);
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 36.120000000000005d);
        }
        if (i2 != 4) {
            return super.ᛲᛲᛸᲈ(i, r6, z);
        }
        double d3 = ᛴᛳᛳᛵ.ᛳᲈᲁᛲ(r6);
        return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d3, ᛴᛳᛳᛵ.ᲇᲈᛷᲈ(r6, z) * ((d3 < 105.0d || d3 >= 125.0d) ? 2.3d : 1.6d));
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᛲᛴᲁᛷ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary_container";
        r0.ᲇᛲᛲᛳ = new ᛴᛴᲀᲈ((byte) 6);
        r0.ᛸᛲᛵᲁ = new ᛴᛴᲀᲈ((byte) 7);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 19);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 20);
        r0.ᲁᲈᲁᛶ = new ᛴᛴᲀᲈ((byte) 8);
        return super.ᛲᛴᲁᛷ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    public final ᛵᛶᛲᛵ ᛲᲀᛳᛶ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "secondary_dim";
        byte b = 26;
        r0.ᲇᛲᛲᛳ = new ᛷᛸᲀᛷ(b);
        byte b2 = 27;
        r0.ᛸᛲᛵᲁ = new ᛷᛸᲀᛷ(b2);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, b);
        r0.ᲁᲈᲁᛶ = new ᛷᛸᲀᛷ((byte) 28);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, b2);
        return r0.ᛶᛴᛵᲁ();
    }

    public final ᛵᛶᛲᛵ ᛳᲈᲁᛲ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary_dim";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 0);
        byte b = 1;
        r0.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ(b);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, b);
        byte b2 = 2;
        r0.ᲁᲈᲁᛶ = new ᛵᲇᲁᛶ(b2);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, b2);
        return r0.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛴᛵᲈ ᛴᛱᛲᛵ(int i, ᛷᛷᲇᛵ r6, boolean z) {
        double d = r6.ᲈᛵᲇᛶ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 1) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 1.4d);
        }
        if (i2 == 2) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 5.0d);
        }
        if (i2 != 3) {
            return i2 != 4 ? super.ᛴᛱᛲᛵ(i, r6, z) : ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᛴᛳᛳᛵ.ᛳᲈᲁᛲ(r6), ᛴᛳᛳᛵ.ᲇᲈᛷᲈ(r6, z));
        }
        double d2 = ᛴᛳᛳᛵ.ᲀᲈᛳᲁ(r6);
        ᛴᛳᛳᛵ.ᲇᛵᲀᛷ(r6);
        return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d2, 28.0d);
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᛵᛷᛶ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary_fixed_dim";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 7);
        r0.ᛸᛲᛵᲁ = new ᛴᛷᛸᲇ(this, (byte) 5);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 6);
        return super.ᛵᛷᛶ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᛵᲇᛴᲇ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "surface_dim";
        r0.ᲇᛲᛲᛳ = new ᛳᲈᲈᛲ((byte) 27);
        r0.ᛸᛲᛵᲁ = new ᛳᲈᲈᛲ((byte) 28);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᲇᛸᛵᛶ = new ᛳᲈᲈᛲ((byte) 29);
        return super.ᛵᲇᛴᲇ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    public final ᛵᛶᛲᛵ ᛶᛱᛳᛸ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "error_dim";
        byte b = 4;
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ(b);
        r0.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ((byte) 5);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 3);
        r0.ᲁᲈᲁᛶ = new ᛵᲇᲁᛶ((byte) 6);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, b);
        return r0.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᛶᛴᛵᲁ() {
        ᛸᲀᲁᛳ r0 = ᲁᛵᛵᛶ().ᲈᛵᲇᛶ();
        r0.ᲈᛵᲇᛶ = "background";
        return super.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final double ᛷᲈᛸᲀ(ᲇᲇᛵᲁ r35, ᛵᛶᛲᛵ r36) {
        ᛵᛶᛲᛵ r1;
        ᛵᲈᲁᛵ r4;
        ᛵᛶᛲᛵ r2;
        double d;
        boolean z = r35.ᲇᛲᛲᛳ;
        boolean z2 = r36.ᛸᛲᛵᲁ;
        ᲀᛸᲁᛱ r5 = r36.ᛴᛱᛲᛵ;
        ᲀᛸᲁᛱ r6 = r36.ᲁᲈᲁᛶ;
        String str = r36.ᛶᛴᛵᲁ;
        ᲀᛸᲁᛱ r7 = r36.ᛸᛳᛱᛷ;
        Double dValueOf = null;
        ᛲᛷᲈᛴ r8 = r7 != null ? (ᛲᛷᲈᛴ) r7.ᲁᲈᲁᛶ(r35) : null;
        if (r8 == null) {
            double dDoubleValue = ((Number) r36.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r35)).doubleValue();
            Double dValueOf2 = (r5 == null || (r2 = (ᛵᛶᛲᛵ) r5.ᲁᲈᲁᛶ(r35)) == null) ? null : Double.valueOf(r2.ᛶᛴᛵᲁ(r35));
            if (r6 != null && (r4 = (ᛵᲈᲁᛵ) r6.ᲁᲈᲁᛶ(r35)) != null) {
                dValueOf = Double.valueOf(r4.ᛶᛴᛵᲁ());
            }
            if (dValueOf2 == null || dValueOf == null) {
                return dDoubleValue;
            }
            if (ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(dValueOf2.doubleValue(), dDoubleValue) < dValueOf.doubleValue()) {
                dDoubleValue = ᛳᛲᛵᲁ.ᲁᲈᲁᛶ(dValueOf2.doubleValue(), dValueOf.doubleValue());
            }
            double d2 = dDoubleValue;
            if (z2 && !ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, "_fixed_dim", false)) {
                d2 = d2 >= 57.0d ? ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(d2, 65.0d, 100.0d) : ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(d2, 0.0d, 49.0d);
            }
            double d3 = d2;
            ᲀᛸᲁᛱ r3 = r36.ᛲᛲᛸᲈ;
            if (r3 != null && (r1 = (ᛵᛶᛲᛵ) r3.ᲁᲈᲁᛶ(r35)) != null) {
                double d4 = r1.ᛶᛴᛵᲁ(r35);
                double dMax = Math.max(dValueOf2.doubleValue(), d4);
                double dMin = Math.min(dValueOf2.doubleValue(), d4);
                if (ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(dMax, d3) < dValueOf.doubleValue() || ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(dMin, d3) < dValueOf.doubleValue()) {
                    double d5 = ᛵᛳᲁᲈ.ᛵᛷᛶ(dMax, dValueOf.doubleValue());
                    double d6 = ᛵᛳᲁᲈ.ᛸᛳᛱᛷ(dMin, dValueOf.doubleValue());
                    ArrayList arrayList = new ArrayList();
                    if (d5 != -1.0d) {
                        arrayList.add(Double.valueOf(d5));
                    }
                    if (d6 != -1.0d) {
                        arrayList.add(Double.valueOf(d6));
                    }
                    if (Math.rint(dValueOf2.doubleValue()) < 60.0d || Math.rint(d4) < 60.0d) {
                        if (d5 < 0.0d) {
                            return 100.0d;
                        }
                        return d5;
                    }
                    if (arrayList.size() == 1) {
                        return ((Number) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(arrayList)).doubleValue();
                    }
                    if (d6 < 0.0d) {
                        return 0.0d;
                    }
                    return d6;
                }
            }
            return d3;
        }
        double d7 = r8.ᲇᛲᛲᛳ;
        ᛵᛶᛲᛵ r9 = r8.ᛶᛴᛵᲁ;
        ᛵᛶᛲᛵ r10 = r8.ᲈᛵᲇᛶ;
        int i = r8.ᛸᛲᛵᲁ;
        int i2 = r8.ᛴᛱᛲᛵ;
        if (i == 1 || ((i == 4 && z) || (i == 3 && !z))) {
            d7 = -d7;
        }
        boolean z3 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, r9.ᛶᛴᛵᲁ);
        if (z3) {
            r10 = r9;
            r9 = r10;
        }
        double dDoubleValue2 = ((Number) r10.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r35)).doubleValue();
        double d8 = r9.ᛶᛴᛵᲁ(r35);
        double d9 = d7 * ((double) (z3 ? 1 : -1));
        int i3 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i2);
        if (i3 == 0) {
            d = ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(d8 + d9, 0.0d, 100.0d);
        } else if (i3 == 1) {
            double d10 = d8 + d9;
            d = d9 > 0.0d ? ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(dDoubleValue2, d8, d10), 0.0d, 100.0d) : ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(dDoubleValue2, d10, d8), 0.0d, 100.0d);
        } else {
            if (i3 != 2) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return 0.0d;
            }
            d = d9 > 0.0d ? ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(dDoubleValue2, d8 + d9, 100.0d) : ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(dDoubleValue2, 0.0d, d8 + d9);
        }
        if (r5 != null && r6 != null) {
            ᛵᛶᛲᛵ r11 = (ᛵᛶᛲᛵ) r5.ᲁᲈᲁᛶ(r35);
            ᛵᲈᲁᛵ r12 = (ᛵᲈᲁᛵ) r6.ᲁᲈᲁᛶ(r35);
            if (r11 != null && r12 != null) {
                double d11 = r11.ᛶᛴᛵᲁ(r35);
                double d12 = r12.ᛶᛴᛵᲁ();
                if (ᛵᛳᲁᲈ.ᲈᛴᛱᲇ(d11, d) < d12) {
                    d = ᛳᛲᛵᲁ.ᲁᲈᲁᛶ(d11, d12);
                }
            }
        }
        double d13 = d;
        if (!z2 || ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str, "_fixed_dim", false)) {
            return d13;
        }
        return d13 >= 57.0d ? ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(d13, 65.0d, 100.0d) : ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(d13, 0.0d, 49.0d);
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛴᛵᲈ ᛸᛲᛵᲁ(int i, ᛷᛷᲇᛵ r10, boolean z) {
        double[] dArr = {0.0d, 3.0d, 13.0d, 23.0d, 33.0d, 43.0d, 153.0d, 273.0d, 360.0d};
        double[] dArr2 = {12.0d, 22.0d, 32.0d, 12.0d, 22.0d, 32.0d, 22.0d, 12.0d};
        double d = r10.ᲈᛵᲇᛶ;
        for (int i2 = 0; i2 < 8; i2++) {
            if (d >= dArr[i2] && d < dArr[i2 + 1]) {
                double d2 = dArr2[i2] % 360.0d;
                if (d2 < 0.0d) {
                    d2 += 360.0d;
                }
                d = d2;
                break;
            }
        }
        int i3 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i3 == 1) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 50.0d);
        }
        if (i3 == 2) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 60.0d);
        }
        if (i3 == 3) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 80.0d);
        }
        if (i3 == 4) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 64.0d);
        }
        super.ᛸᛲᛵᲁ(i, r10, z);
        return null;
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛴᛵᲈ ᛸᛳᛱᛷ(int i, ᛷᛷᲇᛵ r8, boolean z) {
        double d = r8.ᲈᛵᲇᛶ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 1) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, (d < 250.0d || d >= 270.0d) ? 4.0d : 6.0d);
        }
        if (i2 == 2) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 16.0d);
        }
        if (i2 == 3) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r8, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d}), 56.0d);
        }
        if (i2 != 4) {
            return super.ᛸᛳᛱᛷ(i, r8, z);
        }
        return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r8, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-160.0d, 155.0d, -100.0d, 96.0d, -96.0d, -156.0d, -165.0d, -160.0d}), z ? 16.0d : 24.0d);
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᛸᛳᛶᲁ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "secondary";
        byte b = 25;
        r0.ᲇᛲᛲᛳ = new ᛴᛴᲀᲈ(b);
        r0.ᛸᛲᛵᲁ = new ᛷᛸᲀᛷ((byte) 4);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, b);
        r0.ᲁᲈᲁᛶ = new ᛷᛸᲀᛷ((byte) 23);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 29);
        return super.ᛸᛳᛶᲁ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᛸᛴᲈᛳ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "tertiary";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 12);
        r0.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ((byte) 13);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 7);
        r0.ᲁᲈᲁᛶ = new ᛵᲇᲁᛶ((byte) 14);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 8);
        return super.ᛸᛴᲈᛳ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛴᛵᲈ ᲀᛵᛵᲁ(int i, ᛷᛷᲇᛵ r6, boolean z) {
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 1) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r6, new double[]{0.0d, 38.0d, 105.0d, 161.0d, 204.0d, 278.0d, 333.0d, 360.0d}, new double[]{-32.0d, 26.0d, 10.0d, -39.0d, 24.0d, -15.0d, -32.0d}), 20.0d);
        }
        if (i2 == 2) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r6, new double[]{0.0d, 20.0d, 71.0d, 161.0d, 333.0d, 360.0d}, new double[]{-40.0d, 48.0d, -32.0d, 40.0d, -32.0d}), 28.0d);
        }
        if (i2 != 3) {
            return i2 != 4 ? super.ᲀᛵᛵᲁ(i, r6, z) : ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r6, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-165.0d, 160.0d, -105.0d, 101.0d, -101.0d, -160.0d, -170.0d, -165.0d}), 48.0d);
        }
        return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r6, new double[]{0.0d, 38.0d, 71.0d, 105.0d, 140.0d, 161.0d, 253.0d, 333.0d, 360.0d}, new double[]{-72.0d, 35.0d, 24.0d, -24.0d, 62.0d, 50.0d, 62.0d, -72.0d}), 56.0d);
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᲁᛱᲇᛳ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 16);
        r0.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ((byte) 17);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 9);
        r0.ᲁᲈᲁᛶ = new ᛵᲇᲁᛶ((byte) 18);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 10);
        return super.ᲁᛱᲇᛳ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    public final ᛵᛶᛲᛵ ᲁᛵᛵᛶ() {
        ᛸᲀᲁᛳ r4 = new ᛸᲀᲁᛳ();
        r4.ᲈᛵᲇᛶ = "surface";
        r4.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 19);
        r4.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ((byte) 20);
        r4.ᛶᛴᛵᲁ = true;
        ᛵᛶᛲᛵ r5 = r4.ᛶᛴᛵᲁ();
        ᛸᲀᲁᛳ r2 = new ᛸᲀᲁᛳ();
        r2.ᲈᛵᲇᛶ = "surface";
        r2.ᲇᛲᛲᛳ = new ᛴᲁᛳᲇ((byte) 22);
        r2.ᛸᛲᛵᲁ = new ᛴᲁᛳᲇ((byte) 23);
        r2.ᛶᛴᛵᲁ = true;
        return r2.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r5).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᲁᛵᲀᛵ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "secondary_container";
        r0.ᲇᛲᛲᛳ = new ᛴᛴᲀᲈ((byte) 26);
        r0.ᛸᛲᛵᲁ = new ᛴᛴᲀᲈ((byte) 27);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 21);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 22);
        r0.ᲁᲈᲁᛶ = new ᛴᛴᲀᲈ((byte) 28);
        return super.ᲁᛵᲀᛵ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛴᛵᲈ ᲁᲈᲁᛶ(int i, ᛷᛷᲇᛵ r6, boolean z) {
        double d = r6.ᲈᛵᲇᛶ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 1) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, (d < 250.0d || d >= 270.0d) ? 8.0d : 12.0d);
        }
        if (i2 == 2) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, z ? 26.0d : 32.0d);
        }
        if (i2 == 3) {
            return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, 74.0d);
        }
        if (i2 != 4) {
            return super.ᲁᲈᲁᛶ(i, r6, z);
        }
        return ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(d, z ? 36.0d : 48.0d);
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᲇᛲᛲᛳ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "error_container";
        r0.ᲇᛲᛲᛳ = new ᛳᲈᲈᛲ((byte) 25);
        r0.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ((byte) 21);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 15);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 18);
        r0.ᲁᲈᲁᛶ = new ᛴᛴᲀᲈ((byte) 14);
        return super.ᲇᛲᛲᛳ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    public final ᛵᛶᛲᛵ ᲇᛵᲀᛷ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "tertiary_dim";
        r0.ᲇᛲᛲᛳ = new ᛷᛸᲀᛷ((byte) 29);
        byte b = 0;
        r0.ᛸᛲᛵᲁ = new ᛲᛲᛲᛳ(b);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 28);
        r0.ᲁᲈᲁᛶ = new ᛳᲈᲈᛲ((byte) 26);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, b);
        return r0.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛷᛷᲇᛵ ᲇᛸᛵᛶ(ᲇᲇᛵᲁ r8, ᛵᛶᛲᛵ r9) {
        Number number;
        ᛴᛵᲈ r0 = (ᛴᛵᲈ) r9.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(r8);
        double d = ᛷᲈᛸᲀ(r8, r9);
        double d2 = r0.ᛶᛴᛵᲁ;
        ᲀᛸᲁᛱ r7 = r9.ᲇᛸᛵᛶ;
        if (r7 == null || (number = (Double) r7.ᲁᲈᲁᛶ(r8)) == null) {
            number = 1;
        }
        return ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(d2, number.doubleValue() * r0.ᲈᛵᲇᛶ, d);
    }

    public final ᛵᛶᛲᛵ ᲇᲀᛴᛸ() {
        ᛸᲀᲁᛳ r6 = new ᛸᲀᲁᛳ();
        r6.ᲈᛵᲇᛶ = "surface_container_high";
        byte b = 19;
        r6.ᲇᛲᛲᛳ = new ᛴᛴᲀᲈ(b);
        byte b2 = 20;
        r6.ᛸᛲᛵᲁ = new ᛴᛴᲀᲈ(b2);
        r6.ᛶᛴᛵᲁ = true;
        r6.ᲇᛸᛵᛶ = new ᛴᛴᲀᲈ((byte) 21);
        ᛵᛶᛲᛵ r7 = r6.ᛶᛴᛵᲁ();
        ᛸᲀᲁᛳ r4 = new ᛸᲀᲁᛳ();
        r4.ᲈᛵᲇᛶ = "surface_container_high";
        r4.ᲇᛲᛲᛳ = new ᲇᛳᛵᛳ(b);
        r4.ᛸᛲᛵᲁ = new ᲇᛳᛵᛳ(b2);
        r4.ᛶᛴᛵᲁ = true;
        return r4.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r7).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᲇᲈᛱᛵ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "primary_fixed";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 25);
        r0.ᛸᛲᛵᲁ = new ᛴᛷᛸᲇ(this, (byte) 13);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 14);
        r0.ᲁᲈᲁᛶ = new ᛵᲇᲁᛶ((byte) 26);
        return super.ᲇᲈᛱᛵ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    public final ᛵᛶᛲᛵ ᲇᲈᛷᲈ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "on_surface";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 27);
        byte b = 16;
        r0.ᛸᛲᛵᲁ = new ᛴᛷᛸᲇ(this, b);
        r0.ᲇᛸᛵᛶ = new ᛵᲇᲁᛶ((byte) 28);
        byte b2 = 17;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, b2);
        r0.ᲁᲈᲁᛶ = new ᛵᲇᲁᛶ((byte) 29);
        ᛵᛶᛲᛵ r1 = r0.ᛶᛴᛵᲁ();
        ᛸᲀᲁᛳ r2 = new ᛸᲀᲁᛳ();
        r2.ᲈᛵᲇᛶ = "on_surface";
        r2.ᲇᛲᛲᛳ = new ᛴᲁᛳᲇ(b);
        r2.ᛸᛲᛵᲁ = new ᛴᲁᛳᲇ(b2);
        r2.ᛴᛱᛲᛵ = new ᛶᛲᲈᲈ(1, this, ᲀᛵᲀᛲ.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 13);
        r2.ᲁᲈᲁᛶ = new ᛴᲁᛳᲇ((byte) 18);
        return r2.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r1).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᲈᛴᛱᲇ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "tertiary_container";
        r0.ᲇᛲᛲᛳ = new ᛷᛸᲀᛷ((byte) 3);
        r0.ᛸᛲᛵᲁ = new ᛷᛸᲀᛷ((byte) 5);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 23);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 24);
        r0.ᲁᲈᲁᛶ = new ᛷᛸᲀᛷ((byte) 6);
        return super.ᲈᛴᛱᲇ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᲈᛵᲇᛶ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "error";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 22);
        r0.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ((byte) 23);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᛴᛱᛲᛵ = new ᛴᛷᛸᲇ(this, (byte) 11);
        r0.ᲁᲈᲁᛶ = new ᛵᲇᲁᛶ((byte) 24);
        r0.ᛸᛳᛱᛷ = new ᛴᛷᛸᲇ(this, (byte) 12);
        return super.ᲈᛵᲇᛶ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲀᛵᲀᛲ
    public final ᛵᛶᛲᛵ ᲈᛶᛱᛳ() {
        ᛸᲀᲁᛳ r0 = new ᛸᲀᲁᛳ();
        r0.ᲈᛵᲇᛶ = "surface_bright";
        r0.ᲇᛲᛲᛳ = new ᛵᲇᲁᛶ((byte) 8);
        r0.ᛸᛲᛵᲁ = new ᛵᲇᲁᛶ((byte) 9);
        r0.ᛶᛴᛵᲁ = true;
        r0.ᲇᛸᛵᛶ = new ᛵᲇᲁᛶ((byte) 11);
        return super.ᲈᛶᛱᛳ().ᲈᛵᲇᛶ().ᲇᛲᛲᛳ(r0.ᛶᛴᛵᲁ()).ᛶᛴᛵᲁ();
    }
}

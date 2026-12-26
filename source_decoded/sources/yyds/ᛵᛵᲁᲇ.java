package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛵᲁᲇ {
    public static final ᲇᛷᛵᛴ ᛶᛴᛵᲁ;

    static {
        ᲇᛷᛵᛴ r0 = ᲁᲀᲇᲀ.ᛶᛴᛵᲁ;
        ᛶᛴᛵᲁ = new ᲇᛷᛵᛴ();
    }

    public static final boolean ᛴᛱᛲᛵ(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }

    public static final void ᛶᛴᛵᲁ(ᲁᛱᛵᲁ r3, int i, int i2) {
        if (!(r3 instanceof ᛵᛶᛴ)) {
            ᲈᛵᲇᛶ(r3, r3.ᲁᲈᲁᛶ & i, i2);
            return;
        }
        ᛵᛶᛴ r0 = (ᛵᛶᛴ) r3;
        int i3 = r0.ᲈᛶᛱᛳ;
        ᲈᛵᲇᛶ(r3, i3 & i, i2);
        int i4 = i & (~i3);
        for (ᲁᛱᛵᲁ r4 = r0.ᛵᲇᛴᲇ; r4 != null; r4 = r4.ᛷᲈᛸᲀ) {
            ᛶᛴᛵᲁ(r4, i4, i2);
        }
    }

    public static final int ᛸᛲᛵᲁ(ᲁᛱᛵᲁ r5) {
        int i = r5.ᲁᲈᲁᛶ;
        if (i != 0) {
            return i;
        }
        Class<?> cls = r5.getClass();
        ᲇᛷᛵᛴ r1 = ᛶᛴᛵᲁ;
        int i2 = r1.ᲇᛲᛲᛳ(cls);
        if (i2 >= 0) {
            return r1.ᲇᛲᛲᛳ[i2];
        }
        int i3 = r5 instanceof ᛶᲀᛲᛶ ? 3 : 1;
        if (r5 instanceof ᛷᛵᲇᲈ) {
            i3 |= 4;
        }
        if (r5 instanceof ᲇᛲᛳᛷ) {
            i3 |= 8;
        }
        if (r5 instanceof ᲈᲇᛷᛳ) {
            i3 |= 16;
        }
        if (r5 instanceof ᲇᛱᛶ) {
            i3 |= 32;
        }
        if (r5 instanceof ᛳᲇᛵᛲ) {
            i3 |= 64;
        }
        if (r5 instanceof ᛶᛴᛷᛳ) {
            i3 |= 4194432;
        } else if (r5 instanceof ᛳᛸᲇᛱ) {
            i3 |= 128;
        }
        if (r5 instanceof ᲁᛷᛷᲈ) {
            i3 |= 256;
        }
        if (r5 instanceof ᛴᛵᛳᛷ) {
            i3 |= 1024;
        }
        if (r5 instanceof ᲀᛶᛸᛶ) {
            i3 |= 6144;
        }
        if (r5 instanceof ᲁᲈᛷᛴ) {
            i3 |= 8192;
        }
        boolean z = r5 instanceof ᛱᲇᛶᛶ;
        if (z) {
            i3 |= 16384;
        }
        if (r5 instanceof ᲇᛲᛴᲈ) {
            i3 |= 32768;
        }
        if (r5 instanceof ᛵᛵᛵ) {
            i3 |= 262144;
        }
        if (z) {
            i3 |= 524288;
        }
        if (r5 instanceof ᛲᛴᛶᲈ) {
            i3 |= 2097152;
        }
        r1.ᛴᛱᛲᛵ(i3, cls);
        return i3;
    }

    public static final void ᲇᛲᛲᛳ(ᲁᛱᛵᲁ r2) {
        if (!r2.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("autoInvalidateUpdatedNode called on unattached node");
        }
        ᛶᛴᛵᲁ(r2, -1, 0);
    }

    public static final int ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        if (!(r2 instanceof ᛵᛶᛴ)) {
            return ᛸᛲᛵᲁ(r2);
        }
        ᛵᛶᛴ r3 = (ᛵᛶᛴ) r2;
        int i = r3.ᲈᛶᛱᛳ;
        for (ᲁᛱᛵᲁ r4 = r3.ᛵᲇᛴᲇ; r4 != null; r4 = r4.ᛷᲈᛸᲀ) {
            i |= ᲇᛸᛵᛶ(r4);
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ᲈᛵᲇᛶ(ᲁᛱᛵᲁ r6, int i, int i2) {
        if (i2 != 0 || r6.ᛸᲀᲇᛲ()) {
            if ((i & 2) != 0 && (r6 instanceof ᛶᲀᛲᛶ)) {
                ᛶᛵᲈ.ᛸᛳᛶᲁ((ᛶᲀᛲᛶ) r6);
                if (i2 == 2) {
                    ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(r6, 2).ᲇᛷᛸᛴ();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r6).ᲁᛵᛵᛶ();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r6).ᛳᲁᲇ(false);
            }
            if ((i & 256) != 0 && (r6 instanceof ᲁᛷᛷᲈ)) {
                if (i2 == 1) {
                    ᲀᛷᲈᲁ r0 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r6);
                    r0.ᛷᲀᛸᛶ(r0.ᛶᛵ + 1);
                } else if (i2 == 2) {
                    ᲀᛷᲈᲁ r1 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r6);
                    r1.ᛷᲀᛸᛶ(r1.ᛶᛵ - 1);
                }
                if (i2 != 2) {
                    ᲀᛷᲈᲁ r2 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r6);
                    if (r2.ᛶᛵ != 0 && !r2.ᲁᛱᲇᛳ() && !r2.ᛲᛴᲁᛷ() && !r2.ᲁᛳᛵᲀ) {
                        ᲈᛲᛵᛷ r3 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2);
                        ᲇᛱᛳᛶ r4 = (ᲇᛱᛳᛶ) r3.ᛲᲁᛷᛶ.ᲇᛸᛵᛶ;
                        if (r2.ᛶᛵ > 0) {
                            ((ᛵᲈᛴᛳ) r4.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(r2);
                            r2.ᲁᛳᛵᲀ = true;
                        }
                        r3.ᲁᛵᛵᛶ(null);
                    }
                }
            }
            if ((i & 4) != 0 && (r6 instanceof ᛷᛵᲇᲈ)) {
                ᛶᛱᛱᛸ.ᲇᲈᛱᛵ((ᛷᛵᲇᲈ) r6);
            }
            if ((i & 8) != 0 && (r6 instanceof ᲇᛲᛳᛷ)) {
                ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r6).ᛸᛴᲈᛳ = true;
            }
            if ((i & 64) != 0 && (r6 instanceof ᛳᲇᛵᛲ)) {
                ᲈᛷᲀᛳ r5 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ((ᛳᲇᛵᛲ) r6).ᛵᛸᛵᛴ;
                r5.ᲇᲈᛱᛵ.ᲈᛶᛱᛳ = true;
                ᲀᛴᲈᛴ r7 = r5.ᛵᛷᛶ;
                if (r7 != null) {
                    r7.ᛲᲀᛳᛶ = true;
                }
            }
            if ((i & 2048) != 0 && (r6 instanceof ᲀᛶᛸᛶ)) {
                ᛸᲇᛲᛴ r8 = ((ᲀᛶᛸᛶ) r6).ᲈᛶᛱᛳ;
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("applyFocusProperties called on wrong node");
                r8.getClass();
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
            if ((i & 4096) != 0 && (r6 instanceof ᲀᛶᛸᛶ)) {
                ᲀᛶᛸᛶ r9 = (ᲀᛶᛸᛶ) r6;
                ᲁᛶᲇᛴ r10 = (ᲁᛶᲇᛴ) ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r9).getFocusOwner()).ᲀᛵᛵᲁ;
                if (r10.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r9)) {
                    r10.ᛶᛴᛵᲁ();
                }
            }
            if ((i & 2097152) != 0 && (r6 instanceof ᛲᛴᛶᲈ) && i2 == 2) {
                ((ᛲᛴᛶᲈ) r6).ᛵᲇᛴᲇ();
            }
        }
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᛲᛳ implements ᛲᲁᛷᛷ {
    public ᛷᛵᲇᲈ ᛲᛲᛸᲈ;
    public final ᲀᛷᛶᛲ ᛴᛱᛲᛵ = new ᲀᛷᛶᛲ();

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᛲᛴᲁᛷ(long j, long j2, long j3, float f, ᛸᲁᛴᛵ r8, int i) {
        this.ᛴᛱᛲᛵ.ᛲᛴᲁᛷ(j, j2, j3, f, r8, i);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final int ᛲᲀᛳᛶ(float f) {
        return this.ᛴᛱᛲᛵ.ᛲᲀᛳᛶ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛲᲁᛷᛶ(float f) {
        return f / this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛳᲁᲇ(float f) {
        return this.ᛴᛱᛲᛵ.ᛳᲁᲇ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛵᛸᛵᛴ(long j) {
        return this.ᛴᛱᛲᛵ.ᛵᛸᛵᛴ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛶᛱᛳᛸ(long j) {
        return this.ᛴᛱᛲᛵ.ᛶᛱᛳᛸ(j);
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᛶᛲᲈᲈ(ᲀᛴᲁ r1, float f, long j) {
        this.ᛴᛱᛲᛵ.ᛶᛲᲈᲈ(r1, f, j);
    }

    public final void ᛶᛴᛵᲁ() {
        ᲀᛷᛶᛲ r0 = this.ᛴᛱᛲᛵ;
        ᛸᲀᲈᛷ r1 = r0.ᛲᛲᛸᲈ;
        ᛱᲀᛱᲈ r3 = r0.ᛲᛲᛸᲈ.ᛵᛷᛶ();
        ᛳᲈᲀᛳ r11 = this.ᛲᛲᛸᲈ;
        if (r11 == null) {
            throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        ᲁᛱᛵᲁ r2 = (ᲁᛱᛵᲁ) r11;
        ᲁᛱᛵᲁ r4 = r2.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ;
        if (r4 != null && (r4.ᛸᛳᛱᛷ & 4) != 0) {
            while (true) {
                if (r4 != null) {
                    int i = r4.ᲁᲈᲁᛶ;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            r4 = r4.ᛷᲈᛸᲀ;
                        }
                    }
                }
                r4 = null;
                break;
            }
        } else {
            r4 = null;
            break;
        }
        if (r4 == null) {
            ᛴᛶᛴᲀ r12 = ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(r11, 4);
            if (r12.ᛲᲈᛳᲀ() == r2.ᛴᛱᛲᛵ) {
                r12 = r12.ᲈᛶᛱᛳ;
            }
            r12.ᛸᛱᛲ(r3, (ᛸᛷᲀᲁ) r1.ᛲᛲᛸᲈ);
            return;
        }
        ᛵᲈᛴᛳ r13 = null;
        while (r4 != null) {
            if (r4 instanceof ᛷᛵᲇᲈ) {
                ᛷᛵᲇᲈ r7 = (ᛷᛵᲇᲈ) r4;
                ᛸᛷᲀᲁ r8 = (ᛸᛷᲀᲁ) r1.ᛲᛲᛸᲈ;
                ᛴᛶᛴᲀ r6 = ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(r7, 4);
                long j = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(r6.ᲁᲈᲁᛶ);
                ᲀᛷᲈᲁ r5 = r6.ᲁᛵᲀᛵ;
                r5.getClass();
                ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r5).getSharedDrawScope().ᲇᛲᛲᛳ(r3, j, r6, r7, r8);
            } else if ((r4.ᲁᲈᲁᛶ & 4) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                int i2 = 0;
                for (ᲁᛱᛵᲁ r9 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ; r9 != null; r9 = r9.ᛷᲈᛸᲀ) {
                    if ((r9.ᲁᲈᲁᛶ & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            r4 = r9;
                        } else {
                            if (r13 == null) {
                                r13 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                            }
                            if (r4 != null) {
                                r13.ᲈᛵᲇᛶ(r4);
                                r4 = null;
                            }
                            r13.ᲈᛵᲇᛶ(r9);
                        }
                    }
                }
                if (i2 != 1) {
                }
            }
            r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r13);
        }
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᛶᛷᛷᛶ(long j, float f, long j2, ᛸᲁᛴᛵ r6) {
        this.ᛴᛱᛲᛵ.ᛶᛷᛷᛶ(j, f, j2, r6);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛴᛱ(long j) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛴᛱ(j);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᛷᲀᛸᛶ(int i) {
        return this.ᛴᛱᛲᛵ.ᛷᲀᛸᛶ(i);
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final long ᛸᛲᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᛸᛳᛶᲁ(long j) {
        return this.ᛴᛱᛲᛵ.ᛸᛳᛶᲁ(j);
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final ᛸᲀᲈᛷ ᛸᛴᲈᛳ() {
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲁᛵᲀᛵ(float f) {
        return this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ() * f;
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᲁᲈᛳᛸ(ᛸᛲᛲᛲ r1, long j, long j2, float f, ᛸᲁᛴᛵ r7) {
        this.ᛴᛱᛲᛵ.ᲁᲈᛳᛸ(r1, j, j2, f, r7);
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final void ᲁᲈᲁᛶ(ᲀᛱᛳᛷ r1, long j) {
        this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r1, j);
    }

    public final void ᲇᛲᛲᛳ(ᛱᲀᛱᲈ r10, long j, ᛴᛶᛴᲀ r13, ᛷᛵᲇᲈ r14, ᛸᛷᲀᲁ r15) {
        ᛷᛵᲇᲈ r0 = this.ᛲᛲᛸᲈ;
        this.ᛲᛲᛸᲈ = r14;
        ᲀᲈᲈᲁ r1 = r13.ᲁᛵᲀᛵ.ᲇᲀᛴᛸ;
        ᛸᲀᲈᛷ r2 = this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
        ᛳᛳᛴ r3 = ((ᲀᛷᛶᛲ) r2.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ;
        ᛵᲇᛳᲀ r4 = r3.ᛶᛴᛵᲁ;
        ᲀᲈᲈᲁ r5 = r3.ᲈᛵᲇᛶ;
        ᛱᲀᛱᲈ r6 = r2.ᛵᛷᛶ();
        long j2 = r2.ᛸᛴᲈᛳ();
        ᛸᛷᲀᲁ r8 = (ᛸᛷᲀᲁ) r2.ᛲᛲᛸᲈ;
        r2.ᛵᛸᛵᛴ(r13);
        r2.ᲁᛱᲀᲈ(r1);
        r2.ᛶᲈᛸ(r10);
        r2.ᛷᲀᛴᛱ(j);
        r2.ᛲᛲᛸᲈ = r15;
        r10.ᛸᛳᛱᛷ();
        try {
            r14.ᲇᛳᛸᛱ(this);
            r10.ᛲᛲᛸᲈ();
            r2.ᛵᛸᛵᛴ(r4);
            r2.ᲁᛱᲀᲈ(r5);
            r2.ᛶᲈᛸ(r6);
            r2.ᛷᲀᛴᛱ(j2);
            r2.ᛲᛲᛸᲈ = r8;
            this.ᛲᛲᛸᲈ = r0;
        } catch (Throwable th) {
            r10.ᛲᛲᛸᲈ();
            r2.ᛵᛸᛵᛴ(r4);
            r2.ᲁᛱᲀᲈ(r5);
            r2.ᛶᲈᛸ(r6);
            r2.ᛷᲀᛴᛱ(j2);
            r2.ᛲᛲᛸᲈ = r8;
            throw th;
        }
    }

    @Override // yyds.ᛲᲁᛷᛷ
    public final long ᲇᛵᲀᛷ() {
        return this.ᛴᛱᛲᛵ.ᲇᛵᲀᛷ();
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final long ᲇᲈᛱᛵ(float f) {
        return this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ(f);
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ();
    }
}

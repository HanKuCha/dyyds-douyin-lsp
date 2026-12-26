package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᛸᛶ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ, ᛷᛵᲇᲈ, ᲇᛲᛳᛷ, ᲈᲇᛷᛳ, ᲇᛱᛶ, ᛳᲇᛵᛲ, ᛶᛴᛷᛳ, ᲁᛷᛷᲈ, ᛱᛱᲇᛸ, ᛷᛸᲁᛲ {
    public ᛸᲇᛲᛴ ᲈᛶᛱᛳ;

    public final String toString() {
        return this.ᲈᛶᛱᛳ.toString();
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛱᛸᛷᛸ(ᛵᛷᲁᛴ r1, ᛴᛳᲁᛸ r2, long j) {
        this.ᲈᛶᛱᛳ.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᲇᛱᛶ
    public final ᛶᲀᲇᛶ ᛲᛲᛸᲈ() {
        return ᛶᲀᲇᛶ.ᛶᛱᛳᛸ;
    }

    public final void ᛲᛸᛱᛷ() {
        ᛸᲇᛲᛴ r1 = this.ᲈᛶᛱᛳ;
        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("onFocusEvent called on wrong node");
        r1.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final boolean ᛳᛱᲈᛳ() {
        this.ᲈᛶᛱᛳ.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
        if (!this.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("unInitializeModifier called on unattached node");
        }
        if ((this.ᲁᲈᲁᛶ & 8) != 0) {
            ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).ᛶᛱᛳᛸ();
        }
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛵᛱᛲᛴ() {
        this.ᲈᛶᛱᛳ.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᛳᲇᛵᛲ
    public final Object ᛶᛱᛸᛲ(Object obj) {
        this.ᲈᛶᛱᛳ.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᛳᲈᲀᛳ, yyds.ᲈᲇᛷᛳ
    public final void ᛶᛴᛵᲁ() {
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛶᛵᛵᛷ() {
        ᛸᛸᛶᲈ(true);
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r17) {
        ᛷᛳᲈᲇ r0 = (ᛷᛳᲈᲇ) this.ᲈᛶᛱᛳ;
        r0.getClass();
        ᛵᲁᛲᲇ r1 = new ᛵᲁᛲᲇ();
        int i = 0;
        r1.ᲁᲈᲁᛶ = false;
        r0.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(r1);
        ᛵᲁᛲᲇ r2 = (ᛵᲁᛲᲇ) r17;
        ᛴᲀᛶᛷ r3 = r2.ᛴᛱᛲᛵ;
        if (r1.ᲁᲈᲁᛶ) {
            r2.ᲁᲈᲁᛶ = true;
        }
        if (r1.ᛸᛳᛱᛷ) {
            r2.ᛸᛳᛱᛷ = true;
        }
        ᛴᲀᛶᛷ r4 = r1.ᛴᛱᛲᛵ;
        Object[] objArr = r4.ᲈᛵᲇᛶ;
        Object[] objArr2 = r4.ᲇᛲᛲᛳ;
        long[] jArr = r4.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = i; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj = objArr[i5];
                        Object obj2 = objArr2[i5];
                        ᲀᛳᛱᲇ r13 = (ᲀᛳᛱᲇ) obj;
                        if (!r3.ᲈᛵᲇᛶ(r13)) {
                            r3.ᲁᲈᛳᛸ(r13, obj2);
                        } else if (obj2 instanceof ᛵᲈᛲᛴ) {
                            ᛵᲈᛲᛴ r14 = (ᛵᲈᛲᛴ) r3.ᛲᛲᛸᲈ(r13);
                            String str = r14.ᛶᛴᛵᲁ;
                            if (str == null) {
                                str = ((ᛵᲈᛲᛴ) obj2).ᛶᛴᛵᲁ;
                            }
                            ᛵᛲᛱᛴ r15 = r14.ᲈᛵᲇᛶ;
                            if (r15 == null) {
                                r15 = ((ᛵᲈᛲᛴ) obj2).ᲈᛵᲇᛶ;
                            }
                            r3.ᲁᲈᛳᛸ(r13, new ᛵᲈᛲᛴ(str, r15));
                        }
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            }
            i2++;
            i = 0;
        }
    }

    @Override // yyds.ᲁᛷᛷᲈ
    public final void ᛷᲈᛸᲀ(ᛴᛶᛴᲀ r1) {
        this.ᲈᛶᛱᛳ.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᛷᛸᲁᛲ
    public final long ᛸᛲᛵᲁ() {
        return ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(this, 128).ᲁᲈᲁᛶ);
    }

    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᛸᛲᲁᲀ() {
        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(this);
    }

    public final void ᛸᛸᛶᲈ(boolean z) {
        if (!this.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("initializeModifier called on unattached node");
        }
        if ((this.ᲁᲈᲁᛶ & 4) != 0 && !z) {
            ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(this, 2).ᛶᛴᛵᛷ();
        }
        if ((this.ᲁᲈᲁᛶ & 2) != 0) {
            if (((ᛸᲈᛸᛶ) ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᛶᲈᛸ.ᲀᛵᛵᲁ).ᲈᛶᛱᛳ) {
                ᛴᛶᛴᲀ r0 = this.ᛶᛲᲁᲀ;
                ((ᛵᛶᲇ) r0).ᲀᲇᛲᛱ(this);
                ᛸᛸᛵᲁ r1 = r0.ᛴᛸᲁᛷ;
                if (r1 != null) {
                    ((ᛱᲀᛲᛱ) r1).ᲇᛲᛲᛳ();
                }
            }
            if (!z) {
                ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(this, 2).ᛶᛴᛵᛷ();
                ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᲁᛵᛵᛶ();
            }
        }
        if ((this.ᲁᲈᲁᛶ & 8) != 0) {
            ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).ᛶᛱᛳᛸ();
        }
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final boolean ᲀᲈᛳᲁ() {
        this.ᲈᛶᛱᛳ.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᛶᛴᛷᛳ, yyds.ᛳᛸᲇᛱ
    public final void ᲇᛲᛲᛳ(long j) {
    }

    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᲇᛳᛸᛱ(ᛸᛸᛲᛳ r1) {
        ((ᛷᛶ) this.ᲈᛶᛱᛳ).getClass();
        r1.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r1, ᛲᲈᲀᲇ r2, long j) {
        this.ᲈᛶᛱᛳ.getClass();
        throw new ClassCastException();
    }

    @Override // yyds.ᛶᛴᛷᛳ
    public final void ᲈᛴᛱᲇ(ᲇᲁᛴᛷ r1) {
    }

    @Override // yyds.ᛷᛸᲁᛲ
    public final ᛵᲇᛳᲀ ᲈᛵᲇᛶ() {
        return ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᲁᛵᛵᛶ;
    }

    @Override // yyds.ᛱᛱᲇᛸ
    public final boolean ᲈᛶᛱᛳ() {
        return this.ᲁᛵᲀᛵ;
    }
}

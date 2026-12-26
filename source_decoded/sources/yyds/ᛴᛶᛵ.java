package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᛵ extends ᲁᲁᛴ {
    public final int ᛵᲇᛴᲇ;

    public ᛴᛶᛵ(int i, int i2) {
        super(i);
        this.ᛵᲇᛴᲇ = i2;
        if (i2 == 1) {
            ᛶᲀᲁᛲ.ᛸᛴᲈᛳ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᲁᲁᛴ.class).ᲇᛲᛲᛳ(), "This implementation does not support suspension for senders, use ", " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Buffered channel capacity must be at least 1, but ", i, " was specified"));
        throw null;
    }

    public final Object ᛶᲈᛸ(Object obj, boolean z) {
        ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (this.ᛵᲇᛴᲇ == 3) {
            Object obj2 = super.ᛸᛳᛶᲁ(obj);
            return (!(obj2 instanceof ᲈᛴᛴ) || (obj2 instanceof ᲀᛲᛶ)) ? obj2 : r8;
        }
        Object obj3 = ᲁᛶᛸᛶ.ᛸᛲᛵᲁ;
        ᛲᲀᛴᲀ r1 = (ᛲᲀᛴᲀ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᲁᲁᛴ.ᲁᛵᲀᛵ);
        while (true) {
            long andIncrement = ᲁᲁᛴ.ᛲᛲᛸᲈ.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean z2 = ᲈᛶᛱᛳ(andIncrement, false);
            int i = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (r1.ᛸᛲᛵᲁ != j3) {
                ᛲᲀᛴᲀ r2 = ᛸᛳᛱᛷ(j3, r1);
                if (r2 != null) {
                    r1 = r2;
                } else if (z2) {
                    return new ᲀᛲᛶ(ᛲᛴᲁᛷ());
                }
            }
            int i3 = ᲇᛵᲀᛷ(r1, i2, obj, j, obj3, z2);
            if (i3 == 0) {
                r1.ᲈᛵᲇᛶ();
                return r8;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("unexpected");
                        return null;
                    }
                    if (i3 == 4) {
                        if (j < ᲁᛱᲇᛳ()) {
                            r1.ᲈᛵᲇᛶ();
                        }
                        return new ᲀᛲᛶ(ᛲᛴᲁᛷ());
                    }
                    if (i3 == 5) {
                        r1.ᲈᛵᲇᛶ();
                    }
                } else {
                    if (z2) {
                        r1.ᛸᛳᛱᛷ();
                        return new ᲀᛲᛶ(ᛲᛴᲁᛷ());
                    }
                    ᲁᛳᛵᛶ r14 = obj3 instanceof ᲁᛳᛵᛶ ? (ᲁᛳᛵᛶ) obj3 : null;
                    if (r14 != null) {
                        r14.ᲈᛵᲇᛶ(r1, i2 + i);
                    }
                    ᲇᛸᛵᛶ((r1.ᛸᛲᛵᲁ * j2) + ((long) i2));
                }
            }
            return r8;
        }
    }

    @Override // yyds.ᲁᲁᛴ, yyds.ᲀᲈᲇᛷ
    public final Object ᛸᛳᛶᲁ(Object obj) {
        return ᛶᲈᛸ(obj, false);
    }

    @Override // yyds.ᲁᲁᛴ
    public final boolean ᛸᛴᲈᛳ() {
        return this.ᛵᲇᛴᲇ == 2;
    }

    @Override // yyds.ᲁᲁᛴ, yyds.ᲀᲈᲇᛷ
    public final Object ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r2) throws Throwable {
        if (ᛶᲈᛸ(obj, true) instanceof ᲀᛲᛶ) {
            throw ᛲᛴᲁᛷ();
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}

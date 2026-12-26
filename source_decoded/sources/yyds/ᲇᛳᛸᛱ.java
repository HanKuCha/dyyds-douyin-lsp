package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᛳᛸᛱ extends ᛱᲈᲀᲈ implements ᛲᛲᛷ, ᛷᲈᛱᲈ {
    public final ᲁᲇᛷᛱ ᲁᲈᲁᛶ;

    public ᲇᛳᛸᛱ(ᲁᲇᛷᛱ r1, boolean z) {
        super(z);
        ᛴᛸᲁᛷ((ᛵᛳᛵᛶ) r1.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ));
        this.ᲁᲈᲁᛶ = r1.ᲇᲀᛴᛸ(this);
    }

    public void ᛲᛲᛱᲀ(Object obj) {
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final void ᛶᛵ(ᲀᛸᛳᲀ r1) {
        ᛲᲈᛴᛵ.ᲁᲈᲁᛶ(r1, this.ᲁᲈᲁᛶ);
    }

    public final void ᛶᛵᛵᛷ(int i, ᲇᛳᛸᛱ r5, ᛶᲀᲇᲁ r6) {
        Object obj;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        ᛲᛱᛴᲀ r0 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (i2 == 0) {
            try {
                ᛴᛸᛳᛶ.ᛵᲇᛴᲇ(r0, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(ᛷᛴᛱᲀ.ᲀᛵᛵᲁ(r5, this, r6)));
                return;
            } catch (Throwable th) {
                ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(th));
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(ᛷᛴᛱᲀ.ᲀᛵᛵᲁ(r5, this, r6)).ᛷᲈᛸᲀ(r0);
                return;
            }
            if (i2 != 3) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            try {
                ᲁᲇᛷᛱ r4 = this.ᲁᲈᲁᛶ;
                Object obj2 = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r4, null);
                try {
                    if (r6 instanceof ᛲᛲᛷᛲ) {
                        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r6);
                        obj = r6.ᛴᛱᛲᛵ(r5, this);
                    } else {
                        obj = ᛷᛴᛱᲀ.ᛵᛱᛲᛴ(r6, r5, this);
                    }
                    ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r4, obj2);
                    if (obj != ᛱᲇᛶ.ᛴᛱᛲᛵ) {
                        ᛷᲈᛸᲀ(obj);
                    }
                } catch (Throwable th2) {
                    ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r4, obj2);
                    throw th2;
                }
            } catch (Throwable th3) {
                ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(th3));
            }
        }
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th != null) {
            obj = new ᲈᛸᛷᛶ(th, false);
        }
        Object obj2 = ᛶᛷᛷᛶ(obj);
        if (obj2 == ᛵᛳᲁᲈ.ᛲᛲᛸᲈ) {
            return;
        }
        ᛸᛴᲈᛳ(obj2);
    }

    @Override // yyds.ᛷᲈᛱᲈ
    public final ᲁᲇᛷᛱ ᛸᛳᛱᛷ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public String ᲀᛱᛶ() {
        return super.ᲀᛱᛶ();
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final String ᲁᛵᛵᛶ() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // yyds.ᛱᲈᲀᲈ
    public final void ᲇᛳᛸᛱ(Object obj) {
        if (!(obj instanceof ᲈᛸᛷᛶ)) {
            ᛲᛲᛱᲀ(obj);
        } else {
            ᲈᛸᛷᛶ r5 = (ᲈᛸᛷᛶ) obj;
            ᲇᛴᲈᲈ(r5.ᛶᛴᛵᲁ, ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(r5, ᲈᛸᛷᛶ.ᲈᛵᲇᛶ) != 0);
        }
    }

    public void ᲇᛴᲈᲈ(Throwable th, boolean z) {
    }
}

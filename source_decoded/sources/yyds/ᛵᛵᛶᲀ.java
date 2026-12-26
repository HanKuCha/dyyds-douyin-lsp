package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛵᛶᲀ {
    public final ᛳᲈᛲᛴ ᛶᛴᛵᲁ;

    public ᛵᛵᛶᲀ(ᛷᛲᲁᛶ r2) {
        this.ᛶᛴᛵᲁ = new ᛳᲈᛲᛴ(r2);
    }

    public ᛱᛶᛷᛳ ᛶᛴᛵᲁ(Object obj) {
        return new ᛱᛶᛷᛳ(this, obj, obj == null, null, true);
    }

    public final ᲁᛳᲇᛶ ᲇᛲᛲᛳ(ᛱᛶᛷᛳ r3, ᲁᛳᲇᛶ r4) {
        ᲁᛳᲇᛶ r0 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        if (r4 instanceof ᲀᛱᲁᲁ) {
            if (r3.ᛸᛲᛵᲁ) {
                ᲀᛱᲁᲁ r1 = (ᲀᛱᲁᲁ) r4;
                r1.ᛶᛴᛵᲁ.setValue(r3.ᲇᛲᛲᛳ());
                r0 = r1;
            }
        } else if (r4 instanceof ᛲᛷᲀᲈ) {
            if ((r3.ᲇᛲᛲᛳ || r3.ᲈᛵᲇᛶ != null) && !r3.ᛸᛲᛵᲁ) {
                ᛲᛷᲀᲈ r5 = (ᛲᛷᲀᲈ) r4;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲇᛲᛲᛳ(), r5.ᛶᛴᛵᲁ)) {
                    r0 = r5;
                }
            }
        } else if (r4 instanceof ᛴᲀᛲᛶ) {
            r3.getClass();
        }
        if (r0 != null) {
            return r0;
        }
        if (!r3.ᛸᛲᛵᲁ) {
            return new ᛲᛷᲀᲈ(r3.ᲇᛲᛲᛳ());
        }
        Object obj = r3.ᲈᛵᲇᛶ;
        ᛴᛶᛲᲀ r6 = (ᛴᛶᛲᲀ) r3.ᛶᛴᛵᲁ;
        if (r6 == null) {
            r6 = ᛴᛶᛲᲀ.ᛸᛳᛶᲁ;
        }
        return new ᲀᛱᲁᲁ(new ᛳᛷᲀᛴ(obj, r6));
    }

    public ᲁᛳᲇᛶ ᲈᛵᲇᛶ() {
        return this.ᛶᛴᛵᲁ;
    }
}

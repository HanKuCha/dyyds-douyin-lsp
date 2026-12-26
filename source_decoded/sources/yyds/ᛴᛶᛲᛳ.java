package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛶᛲᛳ extends ᛷᲇᛲᛷ implements ᲁᛴᲀᛳ {
    public ᛴᛶᛲᛳ() {
        super(ᛱᲇᛵ.ᲁᲈᲁᛶ);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this);
    }

    public void ᛱᛸᛷᛸ(ᲁᲇᛷᛱ r1, Runnable runnable) {
        ᛷᲀᛸᛱ.ᲁᲈᲁᛶ.ᛱᛸᛷᛸ(r1, runnable);
    }

    @Override // yyds.ᛷᲇᛲᛷ, yyds.ᲁᲇᛷᛱ
    public final ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r3) {
        if (!(r3 instanceof ᛲᲁᛷᛶ)) {
            if (ᛱᲇᛵ.ᲁᲈᲁᛶ == r3) {
                return this;
            }
            return null;
        }
        if (this.ᛴᛱᛲᛵ != ((ᛲᲁᛷᛶ) r3)) {
            return null;
        }
        throw null;
    }

    public ᛴᛶᛲᛳ ᲀᲈᛳᲁ(int i) {
        ᛶᛸᛵᛶ.ᛸᛳᛱᛷ(i);
        return new ᲈᛵᛳᛲ(this, i);
    }

    @Override // yyds.ᛷᲇᛲᛷ, yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r2) {
        if (!(r2 instanceof ᛲᲁᛷᛶ)) {
            return ᛱᲇᛵ.ᲁᲈᲁᛶ == r2 ? ᛲᛲᲈᛶ.ᛴᛱᛲᛵ : this;
        }
        if (this.ᛴᛱᛲᛵ != ((ᛲᲁᛷᛶ) r2)) {
            return this;
        }
        throw null;
    }

    public boolean ᲇᛵᲀᛷ(ᲁᲇᛷᛱ r1) {
        return !(this instanceof ᛸᲀᛴᲈ);
    }
}

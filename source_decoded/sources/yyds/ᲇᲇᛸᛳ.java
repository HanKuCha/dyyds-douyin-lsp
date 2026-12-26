package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲇᛸᛳ extends ᛷᲈᛶᲀ implements ᲀᛳᛳᛶ {
    @Override // yyds.ᲀᛳᛳᛶ
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) ᲀᛵᛴᛶ.ᲇᲈᛱᛵ(this.ᛶᛲᲁᲀ, (this.ᲁᛱᲇᛳ + ((long) ((int) ((ᛵᛷᛶ() + ((long) this.ᲇᲈᛱᛵ)) - this.ᲁᛱᲇᛳ)))) - 1)).intValue());
        }
        return numValueOf;
    }

    public final void ᲇᲈᛷᲈ(int i) {
        synchronized (this) {
            ᲁᛵᲀᛵ(Integer.valueOf(((Number) ᲀᛵᛴᛶ.ᲇᲈᛱᛵ(this.ᛶᛲᲁᲀ, (this.ᲁᛱᲇᛳ + ((long) ((int) ((ᛵᛷᛶ() + ((long) this.ᲇᲈᛱᛵ)) - this.ᲁᛱᲇᛳ)))) - 1)).intValue() + i));
        }
    }
}

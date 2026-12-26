package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᛴ extends ᛸᲇᛱ {
    public final ᛱᛸᛳᛷ ᛸᛳᛱᛷ;
    public Object ᲀᛵᛵᲁ;

    public ᛵᛱᛴ(ᛱᛸᛳᛷ r2, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = obj2;
    }

    @Override // yyds.ᛸᲇᛱ, java.util.Map.Entry
    public final Object getValue() {
        return this.ᲀᛵᛵᲁ;
    }

    @Override // yyds.ᛸᲇᛱ, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.ᲀᛵᛵᲁ;
        this.ᲀᛵᛵᲁ = obj;
        ᲀᛵᛴᲀ r1 = this.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ;
        ᲇᲁᛲᛳ r2 = r1.ᛸᛳᛱᛷ;
        Object obj3 = this.ᛲᛲᛸᲈ;
        if (!r2.containsKey(obj3)) {
            return obj2;
        }
        boolean z = r1.ᲁᲈᲁᛶ;
        if (!z) {
            r2.put(obj3, obj);
        } else {
            if (!z) {
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return null;
            }
            ᛲᲈᛵ r3 = r1.ᛴᛱᛲᛵ[r1.ᛲᛲᛸᲈ];
            Object obj4 = r3.ᛴᛱᛲᛵ[r3.ᲁᲈᲁᛶ];
            r2.put(obj3, obj);
            r1.ᲇᛲᛲᛳ(obj4 != null ? obj4.hashCode() : 0, r2.ᛲᛲᛸᲈ, obj4, 0);
        }
        r1.ᲁᲈᛳᛸ = r2.ᛸᛳᛱᛷ;
        return obj2;
    }
}

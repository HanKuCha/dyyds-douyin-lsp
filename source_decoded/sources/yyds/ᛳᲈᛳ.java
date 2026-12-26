package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᲈᛳ extends ᛴᛴᛲᲈ {
    public ᛲᲁᛵᲈ ᛶᛴᛵᲁ = null;

    @Override // yyds.ᛴᛴᛲᲈ
    public final ᛲᲁᛵᲈ ᛸᛲᛵᲁ() {
        ᛲᲁᛵᲈ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return r0;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r1, Object obj) {
        ᛲᲁᛵᲈ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ(r1, obj);
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r1) {
        ᛲᲁᛵᲈ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return r0.ᲈᛵᲇᛶ(r1);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }
}

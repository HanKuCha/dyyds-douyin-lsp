package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛵᛲᛶ extends ᛲᛲᛷᛲ {
    public ᛳᛵᛲᛶ(ᛲᛲᛷ r1) {
        super(r1);
        if (r1 == null || r1.ᛶᛴᛵᲁ() == ᛲᛲᲈᛶ.ᛴᛱᛲᛵ) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
    }
}

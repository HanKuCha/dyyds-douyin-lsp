package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᛲᛵ extends ᛴᛸᲇᛲ implements ᲀᲇᲁᲀ, ᛳᛲᲇᲇ {
    public ᲇᛶᛲᛵ(Class cls, String str, String str2, int i) {
        super(i, cls, ᛴᛳᛲᲀ.ᛴᛱᛲᛵ, str, str2);
    }

    @Override // yyds.ᲀᲇᲁᲀ
    public final Object get(Object obj) {
        throw null;
    }

    @Override // yyds.ᲁᲇᲇᛲ
    public final ᛳᲇᛱᲀ ᛶᛴᛵᲁ() {
        ᲁᲇᛸᲁ.ᛶᛴᛵᲁ.getClass();
        return this;
    }

    public final void ᛷᲈᛸᲀ() {
        if (this.ᲁᲈᛳᛸ) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        ᛳᲇᛱᲀ r0 = ᛲᛲᛸᲈ();
        if (r0 == this) {
            throw new ᲁᛱᲇᛴ("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((ᲇᛶᛲᛵ) ((ᛳᛲᲇᲇ) r0)).ᛷᲈᛸᲀ();
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        ᛷᲈᛸᲀ();
        throw null;
    }
}

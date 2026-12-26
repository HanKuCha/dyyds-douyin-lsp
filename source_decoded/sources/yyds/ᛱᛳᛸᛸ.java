package yyds;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛸᛸ extends Editable.Factory {
    public static final Object ᛶᛴᛵᲁ = new Object();
    public static Class ᲇᛲᛲᛳ;
    public static volatile ᛱᛳᛸᛸ ᲈᛵᲇᛶ;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = ᲇᛲᛲᛳ;
        return cls != null ? new ᲇᛲᛳᛲ(cls, charSequence) : super.newEditable(charSequence);
    }
}

package yyds;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛷᲁ extends ContextWrapper {
    public final ᛵᛴᛲᛴ ᛶᛴᛵᲁ;

    public ᲈᛳᛷᲁ(Context context) {
        super(context);
        this.ᛶᛴᛵᲁ = new ᛵᛴᛲᛴ(context.getClassLoader());
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        ᛵᛴᛲᛴ r0 = this.ᛶᛴᛵᲁ;
        return r0 != null ? r0 : super.getClassLoader();
    }
}

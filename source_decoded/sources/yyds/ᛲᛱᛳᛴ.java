package yyds;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᛳᛴ extends ᛳᛲᛴᲀ {
    public static final ᛲᛱᛳᛴ ᛲᛲᛸᲈ = new ᛲᛱᛳᛴ();
    public static final ᲀᛳᲈᲈ ᛸᛳᛱᛷ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 7));
    public static Class ᲁᲈᲁᛶ;

    public static ᛴᲇᲀᛱ ᲀᲈᛳᲁ(ViewGroup viewGroup) {
        Object tag = viewGroup.getTag(1711866207);
        if (tag instanceof ᛴᲇᲀᛱ) {
            return (ᛴᲇᲀᛱ) tag;
        }
        return null;
    }

    public static boolean ᛶᲈᛸ(ViewGroup viewGroup) {
        Class cls = ᲁᲈᲁᛶ;
        if (cls != null && cls.isInstance(viewGroup)) {
            return true;
        }
        return false;
    }
}

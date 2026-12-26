package yyds;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᛱᲀ {
    public final ColorStateList ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final Configuration ᲈᛵᲇᛶ;

    public ᛶᛳᛱᲀ(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.ᛶᛴᛵᲁ = colorStateList;
        this.ᲈᛵᲇᛶ = configuration;
        this.ᲇᛲᛲᛳ = theme == null ? 0 : theme.hashCode();
    }
}

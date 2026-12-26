package yyds;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᲀᛲ {
    public final Resources ᛶᛴᛵᲁ;
    public final Resources.Theme ᲈᛵᲇᛶ;

    public ᛸᛷᲀᛲ(Resources resources, Resources.Theme theme) {
        this.ᛶᛴᛵᲁ = resources;
        this.ᲈᛵᲇᛶ = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ᛸᛷᲀᛲ.class == obj.getClass()) {
            ᛸᛷᲀᛲ r5 = (ᛸᛷᲀᛲ) obj;
            if (this.ᛶᛴᛵᲁ.equals(r5.ᛶᛴᛵᲁ) && Objects.equals(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ);
    }
}

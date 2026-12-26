package yyds;

import android.view.View;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᛷᲇ {
    public final String ᛶᛴᛵᲁ;
    public List ᛸᛲᛵᲁ = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    public final ImageView ᲇᛲᛲᛳ;
    public final View ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᲁᛷᲇ)) {
            return false;
        }
        ᛶᲁᛷᲇ r3 = (ᛶᲁᛷᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SettingGroupCollapseConfig(key=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -313301229113344L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", arrow=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", contentViews=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(')');
        return sb.toString();
    }

    public ᛶᲁᛷᲇ(String str, View view, ImageView imageView) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = view;
        this.ᲇᛲᛲᛳ = imageView;
    }
}

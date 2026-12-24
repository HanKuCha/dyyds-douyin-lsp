package yyds;

import android.view.View;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲁᛷᲇ {
    public final String ᛶᛴᛵᲁ;
    public List ᛸᛲᛵᲁ;
    public final ImageView ᲇᛲᛲᛳ;
    public final View ᲈᛵᲇᛶ;

    public ᛶᲁᛷᲇ(String str, View view, ImageView imageView) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312871732383744L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312888912252928L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312918977024000L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312944746827776L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = view;
        this.ᲇᛲᛲᛳ = imageView;
        this.ᛸᛲᛵᲁ = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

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
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-313163790159872L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -313301229113344L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-313344178786304L));
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-313382833491968L));
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(')');
        return sb.toString();
    }
}

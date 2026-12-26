package yyds;

import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᛸᛱ {
    public final List ᛶᛴᛵᲁ;
    public final ImageUrlStruct ᲇᛲᛲᛳ;
    public final List ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᲈᛸᛱ)) {
            return false;
        }
        ᲇᲈᛸᛱ r5 = (ᲇᲈᛸᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31;
        ImageUrlStruct imageUrlStruct = this.ᲇᛲᛲᛳ;
        return iHashCode + (imageUrlStruct == null ? 0 : imageUrlStruct.hashCode());
    }

    public final String toString() {
        return "ImageDisplayItem(imageUrls=" + this.ᛶᛴᛵᲁ + ", videoUrls=" + this.ᲈᛵᲇᛶ + ", source=" + this.ᲇᛲᛲᛳ + ')';
    }

    public ᲇᲈᛸᛱ(List list, List list2, ImageUrlStruct imageUrlStruct) {
        this.ᛶᛴᛵᲁ = list;
        this.ᲈᛵᲇᛶ = list2;
        this.ᲇᛲᛲᛳ = imageUrlStruct;
    }

    public /* synthetic */ ᲇᲈᛸᛱ(List list, List list2, int i) {
        this(list, (i & 2) != 0 ? ᛶᛳᛲᲇ.ᛴᛱᛲᛵ : list2, (ImageUrlStruct) null);
    }
}

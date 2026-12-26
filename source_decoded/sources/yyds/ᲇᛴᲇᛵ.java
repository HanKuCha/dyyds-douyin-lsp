package yyds;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᲇᛵ implements Comparator {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᲇᛴᲇᛵ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 1:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᛵᲈᛲᲀ) obj).ᛶᛴᛵᲁ, ((ᛵᲈᛲᲀ) obj2).ᛶᛴᛵᲁ);
            case 2:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᛸᲁᛸᛴ) obj).ᛶᛴᛵᲁ, ((ᛸᲁᛸᛴ) obj2).ᛶᛴᛵᲁ);
            case 3:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᛸᲈᛲᲁ) obj).ᛶᛴᛵᲁ, ((ᛸᲈᛲᲁ) obj2).ᛶᛴᛵᲁ);
            case 4:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((ᛶᲇᲇᲇ) obj2).ᛲᛲᛸᲈ), Long.valueOf(((ᛶᲇᲇᲇ) obj).ᛲᛲᛸᲈ));
            case 5:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᛱᛱᛷᲀ) obj).ᲇᛲᛲᛳ, ((ᛱᛱᛷᲀ) obj2).ᲇᛲᛲᛳ);
            case 6:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᛲᲁᛶᛱ) obj).ᲈᛵᲇᛶ, ((ᛲᲁᛶᛱ) obj2).ᲈᛵᲇᛶ);
            case 7:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((ᛲᲁᛶᛱ) obj2).ᛲᛲᛸᲈ), Long.valueOf(((ᛲᲁᛶᛱ) obj).ᛲᛲᛸᲈ));
            case 8:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(((ᛲᲁᛶᛱ) obj).ᲈᛵᲇᛶ, ((ᛲᲁᛶᛱ) obj2).ᲈᛵᲇᛶ);
            default:
                return ᛱᛵᲀᛸ.ᲁᲈᛳᛸ(Long.valueOf(((ᛲᲁᛶᛱ) obj2).ᛲᛲᛸᲈ), Long.valueOf(((ᛲᲁᛶᛱ) obj).ᛲᛲᛸᲈ));
        }
    }
}

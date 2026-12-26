package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛵᛸᲈᲈ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛴᛴᛴ((ᲀᛳᛶᲁ) obj2, (byte) 3);
            default:
                List list = (List) obj2;
                ᛶᲇᛳᲈ r3 = (ᛶᲇᛳᲈ) obj;
                if (list != null) {
                    ᛷᛱᲁᛵ r4 = r3.ᲈᛵᲇᛶ("INSERT OR REPLACE INTO `ward_items` (`id`,`category`,`remark`,`awemeId`,`cid`,`text`,`createTime`,`saveTime`,`authorName`,`authorAvatar`,`authorUid`,`type`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)");
                    try {
                        for (Object obj3 : list) {
                            if (obj3 != null) {
                                ᲀᛷᲇᛵ.ᲁᛵᲀᛵ(r4, obj3);
                                r4.ᛴᛱᛲᛵ();
                                r4.ᲇᛸᛵᛶ();
                            }
                        }
                        ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r4, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r4, th);
                            throw th2;
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᛵᛸᲈᲈ(ᲈᲀᲇᛳ r1, List list) {
        this.ᛲᛲᛸᲈ = list;
    }
}

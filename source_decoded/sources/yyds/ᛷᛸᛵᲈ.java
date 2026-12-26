package yyds;

import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᛸᛵᲈ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ String ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ String ᛸᛳᛱᛷ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    public /* synthetic */ ᛷᛸᛵᲈ(String str, String str2, String str3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = str2;
        this.ᛸᛳᛱᛷ = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) throws Exception {
        int i;
        byte b = this.ᛴᛱᛲᛵ;
        String str = this.ᛸᛳᛱᛷ;
        String str2 = this.ᲁᲈᲁᛶ;
        String str3 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj).ᲈᛵᲇᛶ(str3);
                try {
                    r1.ᲈᛵᲇᛶ(1, str2);
                    r1.ᲈᛵᲇᛶ(2, str);
                    int i2 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                    int i3 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                    int i4 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                    int i5 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                    int i6 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                    int i7 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                    int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                    int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                    int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                    int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                    int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                    int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                    return r1.ᛴᛱᛲᛵ() ? new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i2), r1.ᛸᛲᛵᲁ(i3), r1.ᛸᛲᛵᲁ(i4), r1.ᛸᛲᛵᲁ(i5), r1.ᛸᛲᛵᲁ(i6), r1.ᛸᛲᛵᲁ(i7), r1.getLong(i8), r1.getLong(i9), r1.isNull(i10) ? null : r1.ᛸᛲᛵᲁ(i10), r1.isNull(i11) ? null : r1.ᛸᛲᛵᲁ(i11), r1.isNull(i12) ? null : r1.ᛸᛲᛵᲁ(i12), r1.isNull(i13) ? null : r1.ᛸᛲᛵᲁ(i13)) : null;
                } finally {
                    r1.close();
                }
            case 1:
                ᛶᲇᛳᲈ r2 = (ᛶᲇᛳᲈ) obj;
                ᛷᛱᲁᛵ r3 = r2.ᲈᛵᲇᛶ(str3);
                try {
                    r3.ᲈᛵᲇᛶ(1, str2);
                    r3.ᲈᛵᲇᛶ(2, str);
                    r3.ᛴᛱᛲᛵ();
                    i = ᛸᲁᛴᛵ.ᛸᛳᛶᲁ(r2);
                } finally {
                    r3.close();
                }
                break;
            case 2:
                ᛶᲇᛳᲈ r4 = (ᛶᲇᛳᲈ) obj;
                ᛷᛱᲁᛵ r5 = r4.ᲈᛵᲇᛶ(str3);
                try {
                    r5.ᲈᛵᲇᛶ(1, str2);
                    r5.ᲈᛵᲇᛶ(2, str);
                    r5.ᛴᛱᛲᛵ();
                    i = ᛸᲁᛴᛵ.ᛸᛳᛶᲁ(r4);
                } finally {
                    r5.close();
                }
                break;
            default:
                ᛷᛱᲁᛵ r6 = ((ᛶᲇᛳᲈ) obj).ᲈᛵᲇᛶ(str3);
                try {
                    r6.ᲈᛵᲇᛶ(1, str2);
                    r6.ᲈᛵᲇᛶ(2, str);
                    int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, Name.MARK);
                    int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "category");
                    int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "remark");
                    int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "awemeId");
                    int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "cid");
                    int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "text");
                    int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "createTime");
                    int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "saveTime");
                    int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "authorName");
                    int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "authorAvatar");
                    int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "authorUid");
                    int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "type");
                    return r6.ᛴᛱᛲᛵ() ? new ᛲᲁᛶᛱ(r6.ᛸᛲᛵᲁ(i14), r6.ᛸᛲᛵᲁ(i15), r6.ᛸᛲᛵᲁ(i16), r6.ᛸᛲᛵᲁ(i17), r6.ᛸᛲᛵᲁ(i18), r6.ᛸᛲᛵᲁ(i19), r6.getLong(i20), r6.getLong(i21), r6.isNull(i22) ? null : r6.ᛸᛲᛵᲁ(i22), r6.isNull(i23) ? null : r6.ᛸᛲᛵᲁ(i23), r6.isNull(i24) ? null : r6.ᛸᛲᛵᲁ(i24), r6.isNull(i25) ? null : r6.ᛸᛲᛵᲁ(i25)) : null;
                } finally {
                    r6.close();
                }
        }
        return Integer.valueOf(i);
    }
}

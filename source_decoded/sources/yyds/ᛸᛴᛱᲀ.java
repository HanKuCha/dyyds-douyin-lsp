package yyds;

import com.ss.android.ugc.awemes.WardDatabase;
import java.util.ArrayList;
import java.util.List;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛱᲀ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛲᛴᲁᛷ;
    public final /* synthetic */ int ᛵᛷᛶ;
    public final /* synthetic */ int ᛶᛲᲁᲀ;
    public byte ᛷᲈᛸᲀ;
    public final /* synthetic */ ᲀᛸᲁᛱ ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public final /* synthetic */ String ᲁᛱᲇᛳ;
    public final /* synthetic */ int ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛸᛴᲇ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛴᛱᲀ(int i, int i2, String str, String str2, ᛸᛴᲇ r5, int i3, ᲀᛸᲁᛱ r7, ᛲᛲᛷ r8) {
        super(2, r8);
        this.ᲁᲈᛳᛸ = i;
        this.ᛶᛲᲁᲀ = i2;
        this.ᲁᛱᲇᛳ = str;
        this.ᛲᛴᲁᛷ = str2;
        this.ᲇᲈᛱᛵ = r5;
        this.ᛵᛷᛶ = i3;
        this.ᛸᛳᛶᲁ = r7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        if (r0 != r10) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00eb, code lost:
    
        if (r0 != r10) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0106, code lost:
    
        if (r0 != r10) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0120, code lost:
    
        if (r0 != r10) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013a, code lost:
    
        if (r0 != r10) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0160, code lost:
    
        if (r0 != r10) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017f, code lost:
    
        if (r0 != r10) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019c, code lost:
    
        if (r0 != r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b9, code lost:
    
        if (r0 != r10) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d2, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r3, r18) == r10) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f3, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r2, r18) == r10) goto L84;
     */
    @Override // yyds.ᛲᛲᛷᛲ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛲᛴᲁᛷ(Object obj) {
        final int i;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        List list;
        ᲈᲀᲇᛳ r0 = (ᲈᲀᲇᛳ) this.ᲇᲈᛱᛵ.ᛲᛲᛸᲈ;
        final int i2 = this.ᛶᛲᲁᲀ;
        byte b = this.ᛷᲈᛸᲀ;
        ᲀᛸᲁᛱ r8 = this.ᛸᛳᛶᲁ;
        ᛲᛲᛷ r9 = null;
        ᛱᲇᛶ r10 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            switch (b) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = this.ᲁᲈᛳᛸ * i2;
                    String str = this.ᲁᛱᲇᛳ;
                    final String string = str != null ? ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString() : null;
                    final String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(this.ᛲᛴᲁᛷ).toString();
                    final byte b2 = 0;
                    final byte b3 = 1;
                    if (string != null) {
                        final int i3 = this.ᛵᛷᛶ;
                        final int i4 = this.ᛶᛲᲁᲀ;
                        this.ᲀᛵᛵᲁ = i;
                        this.ᛷᲈᛸᲀ = (byte) 1;
                        r0.getClass();
                        final String str2 = "\n        SELECT * FROM ward_items\n        WHERE (? IS NULL OR category = ?)\n          AND (\n            ? = 0\n            OR (? = 1 AND ((cid = '-1' AND (type != 'user' OR type IS NULL)) OR type = 'video'))\n            OR (? = 2 AND ((cid != '-1' AND type != 'user') OR type = 'comment'))\n            OR (? = 3 AND type = 'user')\n          )\n          AND (\n            ? = ''\n            OR category LIKE '%' || ? || '%'\n            OR remark LIKE '%' || ? || '%'\n            OR authorName LIKE '%' || ? || '%'\n            OR text LIKE '%' || ? || '%'\n          )\n        ORDER BY saveTime DESC\n        LIMIT ? OFFSET ?\n    ";
                        WardDatabase wardDatabase = r0.ᛶᛴᛵᲁ;
                        ᲀᛸᲁᛱ r11 = new ᲀᛸᲁᛱ() { // from class: yyds.ᛷᲇᛴᛴ
                            @Override // yyds.ᲀᛸᲁᛱ
                            public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                String str3 = string;
                                int i5 = i3;
                                String str4 = string2;
                                int i6 = i4;
                                int i7 = i;
                                ᛷᛱᲁᛵ r6 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str2);
                                try {
                                    r6.ᲈᛵᲇᛶ(1, str3);
                                    r6.ᲈᛵᲇᛶ(2, str3);
                                    long j = i5;
                                    r6.ᲁᛵᲀᛵ(3, j);
                                    r6.ᲁᛵᲀᛵ(4, j);
                                    r6.ᲁᛵᲀᛵ(5, j);
                                    r6.ᲁᛵᲀᛵ(6, j);
                                    r6.ᲈᛵᲇᛶ(7, str4);
                                    r6.ᲈᛵᲇᛶ(8, str4);
                                    r6.ᲈᛵᲇᛶ(9, str4);
                                    r6.ᲈᛵᲇᛶ(10, str4);
                                    r6.ᲈᛵᲇᛶ(11, str4);
                                    r6.ᲁᛵᲀᛵ(12, i6);
                                    r6.ᲁᛵᲀᛵ(13, i7);
                                    int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, Name.MARK);
                                    int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "category");
                                    int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "remark");
                                    int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "awemeId");
                                    int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "cid");
                                    int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "text");
                                    int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "createTime");
                                    int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "saveTime");
                                    int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "authorName");
                                    int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "authorAvatar");
                                    int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "authorUid");
                                    int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r6, "type");
                                    ArrayList arrayList = new ArrayList();
                                    while (r6.ᛴᛱᛲᛵ()) {
                                        String str5 = r6.ᛸᛲᛵᲁ(i8);
                                        String str6 = r6.ᛸᛲᛵᲁ(i9);
                                        String str7 = r6.ᛸᛲᛵᲁ(i10);
                                        String str8 = r6.ᛸᛲᛵᲁ(i11);
                                        String str9 = r6.ᛸᛲᛵᲁ(i12);
                                        String str10 = r6.ᛸᛲᛵᲁ(i13);
                                        long j2 = r6.getLong(i14);
                                        long j3 = r6.getLong(i15);
                                        String str11 = null;
                                        String str12 = r6.isNull(i16) ? null : r6.ᛸᛲᛵᲁ(i16);
                                        String str13 = r6.isNull(i17) ? null : r6.ᛸᛲᛵᲁ(i17);
                                        String str14 = r6.isNull(i18) ? null : r6.ᛸᛲᛵᲁ(i18);
                                        if (!r6.isNull(i19)) {
                                            str11 = r6.ᛸᛲᛵᲁ(i19);
                                        }
                                        arrayList.add(new ᛲᲁᛶᛱ(str5, str6, str7, str8, str9, str10, j2, j3, str12, str13, str14, str11));
                                    }
                                    return arrayList;
                                } finally {
                                    r6.close();
                                }
                            }
                        };
                        i = i;
                        obj10 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(wardDatabase, this, r11, true, false);
                        break;
                    } else {
                        boolean z = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2);
                        int i5 = this.ᛵᛷᛶ;
                        final byte b4 = 3;
                        final byte b5 = 2;
                        if (!z) {
                            if (i5 == 1) {
                                this.ᲀᛵᛵᲁ = i;
                                this.ᛷᲈᛸᲀ = (byte) 6;
                                r0.getClass();
                                final String str3 = "\n        SELECT * FROM ward_items\n        WHERE (cid = '-1' OR type = 'video')\n          AND (category LIKE '%' || ? || '%'\n               OR remark LIKE '%' || ? || '%'\n               OR authorName LIKE '%' || ? || '%'\n               OR text LIKE '%' || ? || '%')\n        ORDER BY saveTime DESC\n        LIMIT ? OFFSET ?\n    ";
                                final byte b6 = 2;
                                obj2 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᛱᛸᲈᛱ
                                    @Override // yyds.ᲀᛸᲁᛱ
                                    public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                        byte b7 = b6;
                                        int i6 = i;
                                        int i7 = i2;
                                        String str4 = string2;
                                        String str5 = str3;
                                        switch (b7) {
                                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str5);
                                                try {
                                                    r1.ᲈᛵᲇᛶ(1, str4);
                                                    r1.ᲈᛵᲇᛶ(2, str4);
                                                    r1.ᲈᛵᲇᛶ(3, str4);
                                                    r1.ᲈᛵᲇᛶ(4, str4);
                                                    r1.ᲁᛵᲀᛵ(5, i7);
                                                    r1.ᲁᛵᲀᛵ(6, i6);
                                                    int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                    int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                    int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                    int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                    int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                    int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                    int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                    int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                    int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                    int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                    int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                    int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                    ArrayList arrayList = new ArrayList();
                                                    while (r1.ᛴᛱᛲᛵ()) {
                                                        arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                        break;
                                                    }
                                                    return arrayList;
                                                } finally {
                                                    r1.close();
                                                }
                                            case 1:
                                                ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str5);
                                                try {
                                                    r2.ᲈᛵᲇᛶ(1, str4);
                                                    r2.ᲈᛵᲇᛶ(2, str4);
                                                    r2.ᲈᛵᲇᛶ(3, str4);
                                                    r2.ᲈᛵᲇᛶ(4, str4);
                                                    r2.ᲁᛵᲀᛵ(5, i7);
                                                    r2.ᲁᛵᲀᛵ(6, i6);
                                                    int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                    int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                    int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                    int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                    int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                    int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                    int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                    int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                    int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                    int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                    int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                    int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                    ArrayList arrayList2 = new ArrayList();
                                                    while (r2.ᛴᛱᛲᛵ()) {
                                                        arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                        break;
                                                    }
                                                    return arrayList2;
                                                } finally {
                                                    r2.close();
                                                }
                                            case 2:
                                                ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str5);
                                                try {
                                                    r3.ᲈᛵᲇᛶ(1, str4);
                                                    r3.ᲈᛵᲇᛶ(2, str4);
                                                    r3.ᲈᛵᲇᛶ(3, str4);
                                                    r3.ᲈᛵᲇᛶ(4, str4);
                                                    r3.ᲁᛵᲀᛵ(5, i7);
                                                    r3.ᲁᛵᲀᛵ(6, i6);
                                                    int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                    int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                    int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                    int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                    int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                    int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                    int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                    int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                    int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                    int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                    int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                    int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                    ArrayList arrayList3 = new ArrayList();
                                                    while (r3.ᛴᛱᛲᛵ()) {
                                                        arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                        break;
                                                    }
                                                    return arrayList3;
                                                } finally {
                                                    r3.close();
                                                }
                                            default:
                                                ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str5);
                                                try {
                                                    r4.ᲈᛵᲇᛶ(1, str4);
                                                    r4.ᲈᛵᲇᛶ(2, str4);
                                                    r4.ᲈᛵᲇᛶ(3, str4);
                                                    r4.ᲈᛵᲇᛶ(4, str4);
                                                    r4.ᲁᛵᲀᛵ(5, i7);
                                                    r4.ᲁᛵᲀᛵ(6, i6);
                                                    int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                    int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                    int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                    int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                    int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                    int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                    int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                    int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                    int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                    int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                    int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                    int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                    ArrayList arrayList4 = new ArrayList();
                                                    while (r4.ᛴᛱᛲᛵ()) {
                                                        arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                        break;
                                                    }
                                                    return arrayList4;
                                                } finally {
                                                    r4.close();
                                                }
                                        }
                                    }
                                }, true, false);
                            } else if (i5 == 2) {
                                this.ᲀᛵᛵᲁ = i;
                                this.ᛷᲈᛸᲀ = (byte) 7;
                                r0.getClass();
                                final String str4 = "\n        SELECT * FROM ward_items\n        WHERE ((cid != '-1' AND type != 'user') OR type = 'comment')\n          AND (category LIKE '%' || ? || '%'\n               OR remark LIKE '%' || ? || '%'\n               OR authorName LIKE '%' || ? || '%'\n               OR text LIKE '%' || ? || '%')\n        ORDER BY saveTime DESC\n        LIMIT ? OFFSET ?\n    ";
                                final byte b7 = 3;
                                obj3 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᛱᛸᲈᛱ
                                    @Override // yyds.ᲀᛸᲁᛱ
                                    public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                        byte b8 = b7;
                                        int i6 = i;
                                        int i7 = i2;
                                        String str5 = string2;
                                        String str6 = str4;
                                        switch (b8) {
                                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str6);
                                                try {
                                                    r1.ᲈᛵᲇᛶ(1, str5);
                                                    r1.ᲈᛵᲇᛶ(2, str5);
                                                    r1.ᲈᛵᲇᛶ(3, str5);
                                                    r1.ᲈᛵᲇᛶ(4, str5);
                                                    r1.ᲁᛵᲀᛵ(5, i7);
                                                    r1.ᲁᛵᲀᛵ(6, i6);
                                                    int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                    int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                    int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                    int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                    int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                    int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                    int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                    int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                    int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                    int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                    int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                    int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                    ArrayList arrayList = new ArrayList();
                                                    while (r1.ᛴᛱᛲᛵ()) {
                                                        arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                        break;
                                                    }
                                                    return arrayList;
                                                } finally {
                                                    r1.close();
                                                }
                                            case 1:
                                                ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str6);
                                                try {
                                                    r2.ᲈᛵᲇᛶ(1, str5);
                                                    r2.ᲈᛵᲇᛶ(2, str5);
                                                    r2.ᲈᛵᲇᛶ(3, str5);
                                                    r2.ᲈᛵᲇᛶ(4, str5);
                                                    r2.ᲁᛵᲀᛵ(5, i7);
                                                    r2.ᲁᛵᲀᛵ(6, i6);
                                                    int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                    int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                    int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                    int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                    int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                    int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                    int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                    int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                    int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                    int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                    int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                    int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                    ArrayList arrayList2 = new ArrayList();
                                                    while (r2.ᛴᛱᛲᛵ()) {
                                                        arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                        break;
                                                    }
                                                    return arrayList2;
                                                } finally {
                                                    r2.close();
                                                }
                                            case 2:
                                                ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str6);
                                                try {
                                                    r3.ᲈᛵᲇᛶ(1, str5);
                                                    r3.ᲈᛵᲇᛶ(2, str5);
                                                    r3.ᲈᛵᲇᛶ(3, str5);
                                                    r3.ᲈᛵᲇᛶ(4, str5);
                                                    r3.ᲁᛵᲀᛵ(5, i7);
                                                    r3.ᲁᛵᲀᛵ(6, i6);
                                                    int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                    int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                    int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                    int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                    int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                    int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                    int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                    int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                    int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                    int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                    int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                    int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                    ArrayList arrayList3 = new ArrayList();
                                                    while (r3.ᛴᛱᛲᛵ()) {
                                                        arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                        break;
                                                    }
                                                    return arrayList3;
                                                } finally {
                                                    r3.close();
                                                }
                                            default:
                                                ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str6);
                                                try {
                                                    r4.ᲈᛵᲇᛶ(1, str5);
                                                    r4.ᲈᛵᲇᛶ(2, str5);
                                                    r4.ᲈᛵᲇᛶ(3, str5);
                                                    r4.ᲈᛵᲇᛶ(4, str5);
                                                    r4.ᲁᛵᲀᛵ(5, i7);
                                                    r4.ᲁᛵᲀᛵ(6, i6);
                                                    int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                    int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                    int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                    int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                    int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                    int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                    int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                    int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                    int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                    int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                    int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                    int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                    ArrayList arrayList4 = new ArrayList();
                                                    while (r4.ᛴᛱᛲᛵ()) {
                                                        arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                        break;
                                                    }
                                                    return arrayList4;
                                                } finally {
                                                    r4.close();
                                                }
                                        }
                                    }
                                }, true, false);
                            } else if (i5 == 3) {
                                this.ᲀᛵᛵᲁ = i;
                                this.ᛷᲈᛸᲀ = (byte) 8;
                                r0.getClass();
                                final String str5 = "\n        SELECT * FROM ward_items\n        WHERE type = 'user'\n          AND (category LIKE '%' || ? || '%'\n               OR remark LIKE '%' || ? || '%'\n               OR authorName LIKE '%' || ? || '%'\n               OR text LIKE '%' || ? || '%')\n        ORDER BY saveTime DESC\n        LIMIT ? OFFSET ?\n    ";
                                final byte b8 = 0;
                                obj4 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᛱᛸᲈᛱ
                                    @Override // yyds.ᲀᛸᲁᛱ
                                    public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                        byte b9 = b8;
                                        int i6 = i;
                                        int i7 = i2;
                                        String str6 = string2;
                                        String str7 = str5;
                                        switch (b9) {
                                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str7);
                                                try {
                                                    r1.ᲈᛵᲇᛶ(1, str6);
                                                    r1.ᲈᛵᲇᛶ(2, str6);
                                                    r1.ᲈᛵᲇᛶ(3, str6);
                                                    r1.ᲈᛵᲇᛶ(4, str6);
                                                    r1.ᲁᛵᲀᛵ(5, i7);
                                                    r1.ᲁᛵᲀᛵ(6, i6);
                                                    int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                    int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                    int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                    int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                    int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                    int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                    int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                    int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                    int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                    int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                    int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                    int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                    ArrayList arrayList = new ArrayList();
                                                    while (r1.ᛴᛱᛲᛵ()) {
                                                        arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                        break;
                                                    }
                                                    return arrayList;
                                                } finally {
                                                    r1.close();
                                                }
                                            case 1:
                                                ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str7);
                                                try {
                                                    r2.ᲈᛵᲇᛶ(1, str6);
                                                    r2.ᲈᛵᲇᛶ(2, str6);
                                                    r2.ᲈᛵᲇᛶ(3, str6);
                                                    r2.ᲈᛵᲇᛶ(4, str6);
                                                    r2.ᲁᛵᲀᛵ(5, i7);
                                                    r2.ᲁᛵᲀᛵ(6, i6);
                                                    int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                    int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                    int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                    int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                    int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                    int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                    int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                    int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                    int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                    int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                    int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                    int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                    ArrayList arrayList2 = new ArrayList();
                                                    while (r2.ᛴᛱᛲᛵ()) {
                                                        arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                        break;
                                                    }
                                                    return arrayList2;
                                                } finally {
                                                    r2.close();
                                                }
                                            case 2:
                                                ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str7);
                                                try {
                                                    r3.ᲈᛵᲇᛶ(1, str6);
                                                    r3.ᲈᛵᲇᛶ(2, str6);
                                                    r3.ᲈᛵᲇᛶ(3, str6);
                                                    r3.ᲈᛵᲇᛶ(4, str6);
                                                    r3.ᲁᛵᲀᛵ(5, i7);
                                                    r3.ᲁᛵᲀᛵ(6, i6);
                                                    int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                    int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                    int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                    int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                    int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                    int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                    int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                    int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                    int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                    int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                    int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                    int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                    ArrayList arrayList3 = new ArrayList();
                                                    while (r3.ᛴᛱᛲᛵ()) {
                                                        arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                        break;
                                                    }
                                                    return arrayList3;
                                                } finally {
                                                    r3.close();
                                                }
                                            default:
                                                ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str7);
                                                try {
                                                    r4.ᲈᛵᲇᛶ(1, str6);
                                                    r4.ᲈᛵᲇᛶ(2, str6);
                                                    r4.ᲈᛵᲇᛶ(3, str6);
                                                    r4.ᲈᛵᲇᛶ(4, str6);
                                                    r4.ᲁᛵᲀᛵ(5, i7);
                                                    r4.ᲁᛵᲀᛵ(6, i6);
                                                    int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                    int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                    int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                    int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                    int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                    int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                    int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                    int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                    int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                    int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                    int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                    int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                    ArrayList arrayList4 = new ArrayList();
                                                    while (r4.ᛴᛱᛲᛵ()) {
                                                        arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                        break;
                                                    }
                                                    return arrayList4;
                                                } finally {
                                                    r4.close();
                                                }
                                        }
                                    }
                                }, true, false);
                            } else {
                                this.ᲀᛵᛵᲁ = i;
                                this.ᛷᲈᛸᲀ = (byte) 9;
                                r0.getClass();
                                final String str6 = "\n        SELECT * FROM ward_items\n        WHERE category LIKE '%' || ? || '%'\n           OR remark LIKE '%' || ? || '%'\n           OR authorName LIKE '%' || ? || '%'\n           OR text LIKE '%' || ? || '%'\n        ORDER BY saveTime DESC\n        LIMIT ? OFFSET ?\n    ";
                                final byte b9 = 1;
                                obj5 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᛱᛸᲈᛱ
                                    @Override // yyds.ᲀᛸᲁᛱ
                                    public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                        byte b10 = b9;
                                        int i6 = i;
                                        int i7 = i2;
                                        String str7 = string2;
                                        String str8 = str6;
                                        switch (b10) {
                                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                                try {
                                                    r1.ᲈᛵᲇᛶ(1, str7);
                                                    r1.ᲈᛵᲇᛶ(2, str7);
                                                    r1.ᲈᛵᲇᛶ(3, str7);
                                                    r1.ᲈᛵᲇᛶ(4, str7);
                                                    r1.ᲁᛵᲀᛵ(5, i7);
                                                    r1.ᲁᛵᲀᛵ(6, i6);
                                                    int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                    int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                    int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                    int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                    int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                    int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                    int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                    int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                    int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                    int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                    int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                    int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                    ArrayList arrayList = new ArrayList();
                                                    while (r1.ᛴᛱᛲᛵ()) {
                                                        arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                        break;
                                                    }
                                                    return arrayList;
                                                } finally {
                                                    r1.close();
                                                }
                                            case 1:
                                                ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                                try {
                                                    r2.ᲈᛵᲇᛶ(1, str7);
                                                    r2.ᲈᛵᲇᛶ(2, str7);
                                                    r2.ᲈᛵᲇᛶ(3, str7);
                                                    r2.ᲈᛵᲇᛶ(4, str7);
                                                    r2.ᲁᛵᲀᛵ(5, i7);
                                                    r2.ᲁᛵᲀᛵ(6, i6);
                                                    int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                    int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                    int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                    int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                    int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                    int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                    int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                    int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                    int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                    int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                    int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                    int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                    ArrayList arrayList2 = new ArrayList();
                                                    while (r2.ᛴᛱᛲᛵ()) {
                                                        arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                        break;
                                                    }
                                                    return arrayList2;
                                                } finally {
                                                    r2.close();
                                                }
                                            case 2:
                                                ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                                try {
                                                    r3.ᲈᛵᲇᛶ(1, str7);
                                                    r3.ᲈᛵᲇᛶ(2, str7);
                                                    r3.ᲈᛵᲇᛶ(3, str7);
                                                    r3.ᲈᛵᲇᛶ(4, str7);
                                                    r3.ᲁᛵᲀᛵ(5, i7);
                                                    r3.ᲁᛵᲀᛵ(6, i6);
                                                    int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                    int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                    int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                    int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                    int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                    int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                    int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                    int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                    int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                    int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                    int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                    int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                    ArrayList arrayList3 = new ArrayList();
                                                    while (r3.ᛴᛱᛲᛵ()) {
                                                        arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                        break;
                                                    }
                                                    return arrayList3;
                                                } finally {
                                                    r3.close();
                                                }
                                            default:
                                                ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                                try {
                                                    r4.ᲈᛵᲇᛶ(1, str7);
                                                    r4.ᲈᛵᲇᛶ(2, str7);
                                                    r4.ᲈᛵᲇᛶ(3, str7);
                                                    r4.ᲈᛵᲇᛶ(4, str7);
                                                    r4.ᲁᛵᲀᛵ(5, i7);
                                                    r4.ᲁᛵᲀᛵ(6, i6);
                                                    int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                    int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                    int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                    int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                    int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                    int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                    int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                    int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                    int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                    int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                    int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                    int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                    ArrayList arrayList4 = new ArrayList();
                                                    while (r4.ᛴᛱᛲᛵ()) {
                                                        arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                        break;
                                                    }
                                                    return arrayList4;
                                                } finally {
                                                    r4.close();
                                                }
                                        }
                                    }
                                }, true, false);
                            }
                        } else if (i5 == 1) {
                            this.ᲀᛵᛵᲁ = i;
                            this.ᛷᲈᛸᲀ = (byte) 2;
                            r0.getClass();
                            final String str7 = "SELECT * FROM ward_items WHERE (cid = '-1' and (type != 'user' or type is null)) OR type = 'video' ORDER BY saveTime DESC LIMIT ? OFFSET ?";
                            obj6 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᲇᛱᛸᲇ
                                @Override // yyds.ᲀᛸᲁᛱ
                                public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                    byte b10 = b4;
                                    int i6 = i;
                                    int i7 = i2;
                                    String str8 = str7;
                                    switch (b10) {
                                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                            ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                            try {
                                                r1.ᲁᛵᲀᛵ(1, i7);
                                                r1.ᲁᛵᲀᛵ(2, i6);
                                                int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                ArrayList arrayList = new ArrayList();
                                                while (r1.ᛴᛱᛲᛵ()) {
                                                    arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                    break;
                                                }
                                                return arrayList;
                                            } finally {
                                                r1.close();
                                            }
                                        case 1:
                                            ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                            try {
                                                r2.ᲁᛵᲀᛵ(1, i7);
                                                r2.ᲁᛵᲀᛵ(2, i6);
                                                int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                ArrayList arrayList2 = new ArrayList();
                                                while (r2.ᛴᛱᛲᛵ()) {
                                                    arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                    break;
                                                }
                                                return arrayList2;
                                            } finally {
                                                r2.close();
                                            }
                                        case 2:
                                            ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                            try {
                                                r3.ᲁᛵᲀᛵ(1, i7);
                                                r3.ᲁᛵᲀᛵ(2, i6);
                                                int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                ArrayList arrayList3 = new ArrayList();
                                                while (r3.ᛴᛱᛲᛵ()) {
                                                    arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                    break;
                                                }
                                                return arrayList3;
                                            } finally {
                                                r3.close();
                                            }
                                        default:
                                            ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str8);
                                            try {
                                                r4.ᲁᛵᲀᛵ(1, i7);
                                                r4.ᲁᛵᲀᛵ(2, i6);
                                                int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                ArrayList arrayList4 = new ArrayList();
                                                while (r4.ᛴᛱᛲᛵ()) {
                                                    arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                    break;
                                                }
                                                return arrayList4;
                                            } finally {
                                                r4.close();
                                            }
                                    }
                                }
                            }, true, false);
                        } else if (i5 == 2) {
                            this.ᲀᛵᛵᲁ = i;
                            this.ᛷᲈᛸᲀ = (byte) 3;
                            r0.getClass();
                            final String str8 = "SELECT * FROM ward_items WHERE (cid != '-1' AND type != 'user') OR type = 'comment' ORDER BY saveTime DESC LIMIT ? OFFSET ?";
                            obj7 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᲇᛱᛸᲇ
                                @Override // yyds.ᲀᛸᲁᛱ
                                public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                    byte b10 = b2;
                                    int i6 = i;
                                    int i7 = i2;
                                    String str9 = str8;
                                    switch (b10) {
                                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                            ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str9);
                                            try {
                                                r1.ᲁᛵᲀᛵ(1, i7);
                                                r1.ᲁᛵᲀᛵ(2, i6);
                                                int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                ArrayList arrayList = new ArrayList();
                                                while (r1.ᛴᛱᛲᛵ()) {
                                                    arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                    break;
                                                }
                                                return arrayList;
                                            } finally {
                                                r1.close();
                                            }
                                        case 1:
                                            ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str9);
                                            try {
                                                r2.ᲁᛵᲀᛵ(1, i7);
                                                r2.ᲁᛵᲀᛵ(2, i6);
                                                int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                ArrayList arrayList2 = new ArrayList();
                                                while (r2.ᛴᛱᛲᛵ()) {
                                                    arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                    break;
                                                }
                                                return arrayList2;
                                            } finally {
                                                r2.close();
                                            }
                                        case 2:
                                            ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str9);
                                            try {
                                                r3.ᲁᛵᲀᛵ(1, i7);
                                                r3.ᲁᛵᲀᛵ(2, i6);
                                                int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                ArrayList arrayList3 = new ArrayList();
                                                while (r3.ᛴᛱᛲᛵ()) {
                                                    arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                    break;
                                                }
                                                return arrayList3;
                                            } finally {
                                                r3.close();
                                            }
                                        default:
                                            ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str9);
                                            try {
                                                r4.ᲁᛵᲀᛵ(1, i7);
                                                r4.ᲁᛵᲀᛵ(2, i6);
                                                int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                ArrayList arrayList4 = new ArrayList();
                                                while (r4.ᛴᛱᛲᛵ()) {
                                                    arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                    break;
                                                }
                                                return arrayList4;
                                            } finally {
                                                r4.close();
                                            }
                                    }
                                }
                            }, true, false);
                        } else if (i5 == 3) {
                            this.ᲀᛵᛵᲁ = i;
                            this.ᛷᲈᛸᲀ = (byte) 4;
                            r0.getClass();
                            final String str9 = "SELECT * FROM ward_items WHERE type = 'user' ORDER BY saveTime DESC LIMIT ? OFFSET ?";
                            obj8 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᲇᛱᛸᲇ
                                @Override // yyds.ᲀᛸᲁᛱ
                                public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                    byte b10 = b5;
                                    int i6 = i;
                                    int i7 = i2;
                                    String str10 = str9;
                                    switch (b10) {
                                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                            ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str10);
                                            try {
                                                r1.ᲁᛵᲀᛵ(1, i7);
                                                r1.ᲁᛵᲀᛵ(2, i6);
                                                int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                ArrayList arrayList = new ArrayList();
                                                while (r1.ᛴᛱᛲᛵ()) {
                                                    arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                    break;
                                                }
                                                return arrayList;
                                            } finally {
                                                r1.close();
                                            }
                                        case 1:
                                            ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str10);
                                            try {
                                                r2.ᲁᛵᲀᛵ(1, i7);
                                                r2.ᲁᛵᲀᛵ(2, i6);
                                                int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                ArrayList arrayList2 = new ArrayList();
                                                while (r2.ᛴᛱᛲᛵ()) {
                                                    arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                    break;
                                                }
                                                return arrayList2;
                                            } finally {
                                                r2.close();
                                            }
                                        case 2:
                                            ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str10);
                                            try {
                                                r3.ᲁᛵᲀᛵ(1, i7);
                                                r3.ᲁᛵᲀᛵ(2, i6);
                                                int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                ArrayList arrayList3 = new ArrayList();
                                                while (r3.ᛴᛱᛲᛵ()) {
                                                    arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                    break;
                                                }
                                                return arrayList3;
                                            } finally {
                                                r3.close();
                                            }
                                        default:
                                            ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str10);
                                            try {
                                                r4.ᲁᛵᲀᛵ(1, i7);
                                                r4.ᲁᛵᲀᛵ(2, i6);
                                                int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                ArrayList arrayList4 = new ArrayList();
                                                while (r4.ᛴᛱᛲᛵ()) {
                                                    arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                    break;
                                                }
                                                return arrayList4;
                                            } finally {
                                                r4.close();
                                            }
                                    }
                                }
                            }, true, false);
                        } else {
                            this.ᲀᛵᛵᲁ = i;
                            this.ᛷᲈᛸᲀ = (byte) 5;
                            r0.getClass();
                            final String str10 = "SELECT * FROM ward_items ORDER BY saveTime DESC LIMIT ? OFFSET ?";
                            obj9 = ᛸᛴᛷᛷ.ᲁᛵᲀᛵ(r0.ᛶᛴᛵᲁ, this, new ᲀᛸᲁᛱ() { // from class: yyds.ᲇᛱᛸᲇ
                                @Override // yyds.ᲀᛸᲁᛱ
                                public final Object ᲁᲈᲁᛶ(Object obj11) throws Exception {
                                    byte b10 = b3;
                                    int i6 = i;
                                    int i7 = i2;
                                    String str11 = str10;
                                    switch (b10) {
                                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                            ᛷᛱᲁᛵ r1 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str11);
                                            try {
                                                r1.ᲁᛵᲀᛵ(1, i7);
                                                r1.ᲁᛵᲀᛵ(2, i6);
                                                int i8 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, Name.MARK);
                                                int i9 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "category");
                                                int i10 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "remark");
                                                int i11 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "awemeId");
                                                int i12 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "cid");
                                                int i13 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "text");
                                                int i14 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "createTime");
                                                int i15 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "saveTime");
                                                int i16 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorName");
                                                int i17 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorAvatar");
                                                int i18 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "authorUid");
                                                int i19 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r1, "type");
                                                ArrayList arrayList = new ArrayList();
                                                while (r1.ᛴᛱᛲᛵ()) {
                                                    arrayList.add(new ᛲᲁᛶᛱ(r1.ᛸᛲᛵᲁ(i8), r1.ᛸᛲᛵᲁ(i9), r1.ᛸᛲᛵᲁ(i10), r1.ᛸᛲᛵᲁ(i11), r1.ᛸᛲᛵᲁ(i12), r1.ᛸᛲᛵᲁ(i13), r1.getLong(i14), r1.getLong(i15), r1.isNull(i16) ? null : r1.ᛸᛲᛵᲁ(i16), r1.isNull(i17) ? null : r1.ᛸᛲᛵᲁ(i17), r1.isNull(i18) ? null : r1.ᛸᛲᛵᲁ(i18), r1.isNull(i19) ? null : r1.ᛸᛲᛵᲁ(i19)));
                                                    break;
                                                }
                                                return arrayList;
                                            } finally {
                                                r1.close();
                                            }
                                        case 1:
                                            ᛷᛱᲁᛵ r2 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str11);
                                            try {
                                                r2.ᲁᛵᲀᛵ(1, i7);
                                                r2.ᲁᛵᲀᛵ(2, i6);
                                                int i20 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, Name.MARK);
                                                int i21 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "category");
                                                int i22 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "remark");
                                                int i23 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "awemeId");
                                                int i24 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "cid");
                                                int i25 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "text");
                                                int i26 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "createTime");
                                                int i27 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "saveTime");
                                                int i28 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorName");
                                                int i29 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorAvatar");
                                                int i30 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "authorUid");
                                                int i31 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r2, "type");
                                                ArrayList arrayList2 = new ArrayList();
                                                while (r2.ᛴᛱᛲᛵ()) {
                                                    arrayList2.add(new ᛲᲁᛶᛱ(r2.ᛸᛲᛵᲁ(i20), r2.ᛸᛲᛵᲁ(i21), r2.ᛸᛲᛵᲁ(i22), r2.ᛸᛲᛵᲁ(i23), r2.ᛸᛲᛵᲁ(i24), r2.ᛸᛲᛵᲁ(i25), r2.getLong(i26), r2.getLong(i27), r2.isNull(i28) ? null : r2.ᛸᛲᛵᲁ(i28), r2.isNull(i29) ? null : r2.ᛸᛲᛵᲁ(i29), r2.isNull(i30) ? null : r2.ᛸᛲᛵᲁ(i30), r2.isNull(i31) ? null : r2.ᛸᛲᛵᲁ(i31)));
                                                    break;
                                                }
                                                return arrayList2;
                                            } finally {
                                                r2.close();
                                            }
                                        case 2:
                                            ᛷᛱᲁᛵ r3 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str11);
                                            try {
                                                r3.ᲁᛵᲀᛵ(1, i7);
                                                r3.ᲁᛵᲀᛵ(2, i6);
                                                int i32 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, Name.MARK);
                                                int i33 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "category");
                                                int i34 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "remark");
                                                int i35 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "awemeId");
                                                int i36 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "cid");
                                                int i37 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "text");
                                                int i38 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "createTime");
                                                int i39 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "saveTime");
                                                int i40 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorName");
                                                int i41 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorAvatar");
                                                int i42 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "authorUid");
                                                int i43 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r3, "type");
                                                ArrayList arrayList3 = new ArrayList();
                                                while (r3.ᛴᛱᛲᛵ()) {
                                                    arrayList3.add(new ᛲᲁᛶᛱ(r3.ᛸᛲᛵᲁ(i32), r3.ᛸᛲᛵᲁ(i33), r3.ᛸᛲᛵᲁ(i34), r3.ᛸᛲᛵᲁ(i35), r3.ᛸᛲᛵᲁ(i36), r3.ᛸᛲᛵᲁ(i37), r3.getLong(i38), r3.getLong(i39), r3.isNull(i40) ? null : r3.ᛸᛲᛵᲁ(i40), r3.isNull(i41) ? null : r3.ᛸᛲᛵᲁ(i41), r3.isNull(i42) ? null : r3.ᛸᛲᛵᲁ(i42), r3.isNull(i43) ? null : r3.ᛸᛲᛵᲁ(i43)));
                                                    break;
                                                }
                                                return arrayList3;
                                            } finally {
                                                r3.close();
                                            }
                                        default:
                                            ᛷᛱᲁᛵ r4 = ((ᛶᲇᛳᲈ) obj11).ᲈᛵᲇᛶ(str11);
                                            try {
                                                r4.ᲁᛵᲀᛵ(1, i7);
                                                r4.ᲁᛵᲀᛵ(2, i6);
                                                int i44 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, Name.MARK);
                                                int i45 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "category");
                                                int i46 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "remark");
                                                int i47 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "awemeId");
                                                int i48 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "cid");
                                                int i49 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "text");
                                                int i50 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "createTime");
                                                int i51 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "saveTime");
                                                int i52 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorName");
                                                int i53 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorAvatar");
                                                int i54 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "authorUid");
                                                int i55 = ᛷᛴᛱᲀ.ᲇᲈᛱᛵ(r4, "type");
                                                ArrayList arrayList4 = new ArrayList();
                                                while (r4.ᛴᛱᛲᛵ()) {
                                                    arrayList4.add(new ᛲᲁᛶᛱ(r4.ᛸᛲᛵᲁ(i44), r4.ᛸᛲᛵᲁ(i45), r4.ᛸᛲᛵᲁ(i46), r4.ᛸᛲᛵᲁ(i47), r4.ᛸᛲᛵᲁ(i48), r4.ᛸᛲᛵᲁ(i49), r4.getLong(i50), r4.getLong(i51), r4.isNull(i52) ? null : r4.ᛸᛲᛵᲁ(i52), r4.isNull(i53) ? null : r4.ᛸᛲᛵᲁ(i53), r4.isNull(i54) ? null : r4.ᛸᛲᛵᲁ(i54), r4.isNull(i55) ? null : r4.ᛸᛲᛵᲁ(i55)));
                                                    break;
                                                }
                                                return arrayList4;
                                            } finally {
                                                r4.close();
                                            }
                                    }
                                }
                            }, true, false);
                        }
                        break;
                    }
                    return r10;
                case 1:
                    int i6 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i6;
                    obj10 = obj;
                    list = (List) obj10;
                    ᛳᛶᲈᲇ r2 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r3 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r4 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 2:
                    int i7 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i7;
                    obj6 = obj;
                    list = (List) obj6;
                    ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r6 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r7 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 3:
                    int i8 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i8;
                    obj7 = obj;
                    list = (List) obj7;
                    ᛳᛶᲈᲇ r12 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r14 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 4:
                    int i9 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i9;
                    obj8 = obj;
                    list = (List) obj8;
                    ᛳᛶᲈᲇ r15 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r16 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r17 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 5:
                    int i10 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i10;
                    obj9 = obj;
                    list = (List) obj9;
                    ᛳᛶᲈᲇ r18 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r19 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r110 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 6:
                    int i11 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i11;
                    obj2 = obj;
                    list = (List) obj2;
                    ᛳᛶᲈᲇ r111 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r112 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r113 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 7:
                    int i12 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i12;
                    obj3 = obj;
                    list = (List) obj3;
                    ᛳᛶᲈᲇ r114 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r115 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r116 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 8:
                    int i13 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i13;
                    obj4 = obj;
                    list = (List) obj4;
                    ᛳᛶᲈᲇ r117 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r118 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r119 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 9:
                    int i14 = this.ᲀᛵᛵᲁ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    i = i14;
                    obj5 = obj;
                    list = (List) obj5;
                    ᛳᛶᲈᲇ r1110 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r1111 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛷᲁᛷᛷ r1112 = new ᛷᲁᛷᛷ(r8, list, null, (byte) 24);
                    this.ᲀᛵᛵᲁ = i;
                    this.ᛷᲈᛸᲀ = (byte) 10;
                    break;
                case 10:
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                case 11:
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                default:
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Exception e) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("执行失败", e);
            ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r20 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛷᲁᲇᛱ r21 = new ᛷᲁᲇᛱ(r8, r9, (byte) 19);
            this.ᛷᲈᛸᲀ = (byte) 11;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛸᛴᛱᲀ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r11) {
        return new ᛸᛴᛱᲀ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, r11);
    }
}

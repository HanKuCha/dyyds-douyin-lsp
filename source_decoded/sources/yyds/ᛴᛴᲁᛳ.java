package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛴᲁᛳ {
    public static final ᲈᲇᛱᲈ ᛶᛴᛵᲁ;
    public static final String[] ᛸᛲᛵᲁ;
    public static final String[] ᲇᛲᛲᛳ;
    public static final String[] ᲈᛵᲇᛶ;

    static {
        String[] strArr;
        ᲈᲇᛱᲈ r0 = new ᲈᲇᛱᲈ("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n".getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
        r0.ᲁᲈᲁᛶ = "PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n";
        ᛶᛴᛵᲁ = r0;
        ᲈᛵᲇᛶ = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        ᲇᛲᛲᛳ = new String[64];
        String[] strArr2 = new String[256];
        for (int i = 0; i < 256; i++) {
            strArr2[i] = ᲀᛶᛱᛵ.ᛸᛲᛵᲁ("%8s", Integer.toBinaryString(i)).replace(' ', '0');
        }
        ᛸᛲᛵᲁ = strArr2;
        String[] strArr3 = ᲇᛲᛲᛳ;
        strArr3[0] = "";
        strArr3[1] = "END_STREAM";
        int[] iArr = {1};
        strArr3[8] = "PADDED";
        int i2 = iArr[0];
        strArr3[i2 | 8] = ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), strArr3[i2], "|PADDED");
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i3 = 0;
        while (true) {
            strArr = ᲇᛲᛲᛳ;
            if (i3 >= 3) {
                break;
            }
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            int i6 = i5 | i4;
            strArr[i6] = strArr[i5] + '|' + strArr[i4];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr[i5]);
            sb.append('|');
            strArr[i6 | 8] = ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(sb, strArr[i4], "|PADDED");
            i3++;
        }
        int length = strArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            String[] strArr4 = ᲇᛲᛲᛳ;
            if (strArr4[i7] == null) {
                strArr4[i7] = ᛸᛲᛵᲁ[i7];
            }
        }
    }

    public static String ᛶᛴᛵᲁ(int i) {
        String[] strArr = ᲈᛵᲇᛶ;
        return i < strArr.length ? strArr[i] : ᲀᛶᛱᛵ.ᛸᛲᛵᲁ("0x%02x", Integer.valueOf(i));
    }

    public static String ᲇᛲᛲᛳ(boolean z, int i, int i2, long j) {
        return ᲀᛶᛱᛵ.ᛸᛲᛵᲁ("%s 0x%08x %5d %-13s %d", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), ᛶᛴᛵᲁ(8), Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0052  */
    public static String ᲈᛵᲇᛶ(boolean z, int i, int i2, int i3, int i4) {
        String str;
        String str2 = ᛶᛴᛵᲁ(i3);
        if (i4 == 0) {
            str = "";
        } else {
            String[] strArr = ᛸᛲᛵᲁ;
            if (i3 == 2 || i3 == 3) {
                str = strArr[i4];
            } else if (i3 == 4 || i3 == 6) {
                str = i4 == 1 ? "ACK" : strArr[i4];
            } else if (i3 == 7 || i3 == 8) {
                str = strArr[i4];
            } else {
                String[] strArr2 = ᲇᛲᛲᛳ;
                String str3 = i4 < strArr2.length ? strArr2[i4] : strArr[i4];
                if (i3 != 5 || (i4 & 4) == 0) {
                    str = (i3 != 0 || (i4 & 32) == 0) ? str3 : ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str3, "PRIORITY", "COMPRESSED");
                } else {
                    str = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str3, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return ᲀᛶᛱᛵ.ᛸᛲᛵᲁ("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), str2, str);
    }
}

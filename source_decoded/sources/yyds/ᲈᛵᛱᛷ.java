package yyds;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛱᛷ {
    public final String ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final List ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᲈᛵᛱᛷ(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.ᛶᛴᛵᲁ = str;
        str2.getClass();
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        list.getClass();
        this.ᛸᛲᛵᲁ = list;
        this.ᲇᛸᛵᛶ = str4;
        this.ᛴᛱᛲᛵ = str5;
        StringBuilder sb = new StringBuilder(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
        sb.append("-");
        sb.append(str4);
        if (str5 != null) {
            int length = str5.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = str5.codePointAt(iCharCount);
                if (!Character.isWhitespace(iCodePointAt)) {
                    sb.append("-VF");
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        this.ᛲᛲᛸᲈ = sb.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontRequest {mProviderAuthority: ");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", mProviderPackage: ");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", mQuery: ");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", mSystemFont: ");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", mVariationSettings: ");
        StringBuilder sb2 = new StringBuilder(ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(sb, this.ᛴᛱᛲᛵ, ", mCertificates:"));
        int i = 0;
        while (true) {
            List list = this.ᛸᛲᛵᲁ;
            if (i >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List list2 = (List) list.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i++;
        }
    }
}

package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛷᛳ {
    public ᛷᛳᛱᲁ ᛶᛴᛵᲁ;

    public final void ᛶᛴᛵᲁ(String str, byte[] bArr) throws ᛵᛷᛳᲇ {
        int length = bArr.length;
        ᛷᲇᛱᛳ.ᛶᛴᛵᲁ(bArr.length, 0L, length);
        ᛴᲇᛸᲇ r1 = new ᛴᲇᛸᲇ(null, length, bArr);
        String[] strArr = (String[]) new ArrayList(20).toArray(new String[0]);
        ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ((byte) 8);
        r0.ᲁᛱᲇᛳ(str);
        r0.ᛸᛳᛱᛷ("PUT", r1);
        ᲇᛳᛵᛶ r9 = new ᲇᛳᛵᛶ((byte) 3);
        ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(r9.ᛶᛴᛵᲁ, strArr);
        r0.ᛸᛳᛱᛷ = r9;
        ᛵᛳᛴᛳ r10 = new ᛵᛳᛴᛳ(r0);
        ᛷᛳᛱᲁ r8 = this.ᛶᛴᛵᲁ;
        r8.getClass();
        ᲁᛱᛶᛷ.ᛶᲈᛸ(new ᛸᛸᲇᛴ(r8, r10).ᛸᛲᛵᲁ());
    }
}

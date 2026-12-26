package yyds;

import java.io.Serializable;
import java.security.SecureRandom;
import java.util.List;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛶᲁᛳ {
    public static final byte[] ᛶᛴᛵᲁ = {68, 89, 74, 50};
    public static final ᲁᛴᛱᛵ ᲈᛵᲇᛶ;

    static {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[8];
        secureRandom.nextBytes(bArr);
        byte[] bArr2 = new byte[4];
        secureRandom.nextBytes(bArr2);
        ᲈᛵᲇᛶ = new ᲁᛴᛱᛵ(bArr, bArr2);
    }

    public static native Serializable ᛶᛴᛵᲁ(ᛶᛴᛲᲀ r0, byte[] bArr);

    public static native SecurityException ᛸᛲᛵᲁ();

    public static native Cipher ᲇᛲᛲᛳ(int i, ᛵᛲᛸᲈ r1, ᲈᲁᛲᲁ r2, byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native ᛶᛴᛲᲀ ᲈᛵᲇᛶ(String str, List list, ᛵᛲᛸᲈ r2);
}

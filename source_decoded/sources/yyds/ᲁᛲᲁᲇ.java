package yyds;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛲᲁᲇ implements ᛷᲀᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final ᛳᛴᲈᲇ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲁᛲᲁᲇ(ᛳᛴᲈᲇ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // yyds.ᛷᲀᲁ
    public final boolean ᛶᛴᛵᲁ(Object obj, ᛲᛷᛴᛶ r4) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }

    @Override // yyds.ᛷᲀᲁ
    public final ᛳᛶᛴᲁ ᲈᛵᲇᛶ(Object obj, int i, int i2, ᛲᛷᛴᛶ r10) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛴᲈᲇ r0 = this.ᲈᛵᲇᛶ;
                return r0.ᛶᛴᛵᲁ(new ᛸᲀᲈᛷ((ByteBuffer) obj, r0.ᛸᛲᛵᲁ, r0.ᲇᛲᛲᛳ, (byte) 23), i, i2, r10, ᛳᛴᲈᲇ.ᲀᛵᛵᲁ);
            default:
                ᛳᛴᲈᲇ r1 = this.ᲈᛵᲇᛶ;
                return r1.ᛶᛴᛵᲁ(new ᛸᲀᲈᛷ((ParcelFileDescriptor) obj, r1.ᛸᛲᛵᲁ, r1.ᲇᛲᛲᛳ), i, i2, r10, ᛳᛴᲈᲇ.ᲀᛵᛵᲁ);
        }
    }
}

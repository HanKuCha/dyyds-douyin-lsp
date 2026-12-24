package yyds;

import android.graphics.Bitmap;
import android.util.Base64;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛸᲈᲁ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲀᛸᲈᲁ(String str, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = str;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Bitmap bitmap;
        Object obj2;
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str = ᛷᛸᛵᛴ.ᛲᛱᛴᛸ();
                ᛲᛱᲈᲁ r0 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                boolean z = true;
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) || str.length() > 2700000) {
                    bitmap = null;
                } else {
                    try {
                        byte[] bArrDecode = Base64.decode(str, 2);
                        int length = bArrDecode.length;
                        if (1 > length || length >= 2000001) {
                            throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650327312830464L).toString());
                        }
                        obj2 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ(bArrDecode);
                        if (obj2 instanceof ᛴᲇᛴᛶ) {
                            obj2 = null;
                        }
                        bitmap = (Bitmap) obj2;
                    } catch (Throwable th) {
                        obj2 = new ᛴᲇᛴᛶ(th);
                    }
                }
                Object obj3 = ᛲᛱᲈᲁ.ᲈᛵᲇᛶ;
                String str2 = this.ᛷᲈᛸᲀ;
                synchronized (obj3) {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ((String) ᛷᛸᛵᛴ.ᛶᛲᲈᲈ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[35]), str2) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᛲᛱᛴᛸ(), str)) {
                        z = false;
                    } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) || bitmap != null) {
                        ᛲᛱᲈᲁ.ᛸᛲᛵᲁ = new ᛳᛶᛴᛵ(bitmap, str2);
                    } else {
                        ᛷᛸᛵᛴ.ᲁᛲᲈᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-814068646023168L));
                        ᛲᛱᲈᲁ r8 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                        String string = UUID.randomUUID().toString();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-650920018317312L);
                        ᛷᛸᛵᛴ.ᛶᲈᛴ(string);
                        ᛲᛱᲈᲁ.ᛸᛲᛵᲁ = new ᛳᛶᛴᛵ(null, string);
                    }
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛲᛱᲈᲁ.ᲇᛸᛵᛶ, str2)) {
                        ᛲᛱᲈᲁ.ᲇᛸᛵᛶ = null;
                    }
                    break;
                }
                if (z) {
                    ᛲᛱᲈᲁ r7 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                    ᛲᛱᲈᲁ.ᛴᛱᛲᛵ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛷᛷᛵᛶ r9 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
                String str3 = this.ᛷᲈᛸᲀ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-630282700460032L);
                return ᛷᛷᛵᛶ.ᲁᲈᲁᛶ(str3);
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(this.ᛷᲈᛸᲀ);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲀᛸᲈᲁ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 1:
                return ((ᲀᛸᲈᲁ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
            default:
                ((ᲀᛸᲈᲁ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                return r1;
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        byte b = this.ᲀᛵᛵᲁ;
        String str = this.ᛷᲈᛸᲀ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲀᛸᲈᲁ(str, r3, (byte) 0);
            case 1:
                return new ᲀᛸᲈᲁ(str, r3, (byte) 1);
            default:
                return new ᲀᛸᲈᲁ(str, r3, (byte) 2);
        }
    }
}

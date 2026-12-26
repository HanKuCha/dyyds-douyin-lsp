package yyds;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛱᛳᛳ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲈᛲᛵᛷ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲇᛱᛳᛳ(ᲈᛲᛵᛷ r1, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲈᛲᛵᛷ r5 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                byte b2 = ((ᛸᛱᛲᲀ) obj).ᛶᛴᛵᲁ;
                ᲇᛴᲀᲈ r6 = (ᲇᛴᲀᲈ) r5.getFocusOwner();
                ᲈᛲᛵᛷ r0 = (ᲈᛲᛵᛷ) r6.ᛲᛲᛸᲈ;
                ᛶᲀᛳᛲ r2 = new ᛶᲀᛳᛲ();
                r2.ᛴᛱᛲᛵ = Boolean.FALSE;
                ᛴᛵᛳᛷ r3 = r6.ᛴᛱᛲᛵ();
                Boolean bool = r6.ᲇᛸᛵᛶ(b2, r0.getEmbeddedViewFocusRect(), new ᲁᲀᛶᛷ(r2, b2));
                if ((!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.TRUE) || r3 == r6.ᛴᛱᛲᛵ()) && bool != null && r2.ᛴᛱᛲᛵ != null && bool.booleanValue()) {
                    ((Boolean) r2.ᛴᛱᛲᛵ).getClass();
                }
                break;
            default:
                ᛷᛲᲁᛶ r7 = (ᛷᛲᲁᛶ) obj;
                r5.getUncaughtExceptionHandler$ui();
                Handler handler = r5.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = r5.getHandler();
                    if (handler2 != null) {
                        handler2.post(new ᛵᲈᛸᛱ(r7, (byte) 0));
                    }
                } else {
                    r7.ᲈᛵᲇᛶ();
                }
                break;
        }
        return r1;
    }
}

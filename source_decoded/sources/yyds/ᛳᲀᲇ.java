package yyds;

import android.content.DialogInterface;
import android.os.Handler;
import android.widget.TextView;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᲀᲇ implements DialogInterface.OnDismissListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Serializable ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Handler ᲁᲈᲁᛶ;

    public /* synthetic */ ᛳᲀᲇ(ᛲᲁᲇᛱ r2, ᛶᲀᛳᛲ r3, Handler handler, ᛶᲀᛳᛲ r5, TextView textView) {
        this.ᲀᛵᛵᲁ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = handler;
        this.ᛸᛳᛱᛷ = r5;
        this.ᛷᲈᛸᲀ = textView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲀᛵᛵᲁ;
        Handler handler = this.ᲁᲈᲁᛶ;
        ᛶᲀᛳᛲ r4 = this.ᛲᛲᛸᲈ;
        Object obj2 = this.ᛷᲈᛸᲀ;
        Serializable serializable = this.ᛸᛳᛱᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᲇᛵ.ᲇᲈᛱᛵ(r4, handler, (ᛶᲀᛳᛲ) serializable, (TextView) obj2);
                ᲀᛷᛷᛱ.ᛷᲈᛸᲀ((ᛲᲁᲇᛱ) obj, null);
                break;
            case 1:
                ᛶᲀᛳᛲ r6 = (ᛶᲀᛳᛲ) serializable;
                ((ᲇᲇᛱᛱ) obj).ᛴᛱᛲᛵ = true;
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                ᛵᛸᛶᛳ.ᲁᛳᛵᲀ((ᲀᛸᛵ) obj2);
                Runnable runnable = (Runnable) r4.ᛴᛱᛲᛵ;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                r4.ᛴᛱᛲᛵ = null;
                ᛵᛳᛵᛶ r7 = (ᛵᛳᛵᛶ) r6.ᛴᛱᛲᛵ;
                if (r7 != null) {
                    r7.ᲇᛲᛲᛳ(null);
                }
                break;
            default:
                ᛲᲁᲇᛱ r2 = (ᛲᲁᲇᛱ) obj;
                ((ᲇᲇᛱᛱ) serializable).ᛴᛱᛲᛵ = true;
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                ᛵᛸᛶᛳ.ᲁᛳᛵᲀ((ᲀᛸᛵ) obj2);
                Runnable runnable2 = (Runnable) r4.ᛴᛱᛲᛵ;
                if (runnable2 != null) {
                    handler.removeCallbacks(runnable2);
                }
                r4.ᛴᛱᛲᛵ = null;
                ᲀᛷᛷᛱ.ᛷᲈᛸᲀ(r2, null);
                break;
        }
    }

    public /* synthetic */ ᛳᲀᲇ(ᲇᲇᛱᛱ r2, ᲀᛸᛵ r3, ᛶᲀᛳᛲ r4, Handler handler, ᛲᲁᲇᛱ r6) {
        this.ᛸᛳᛱᛷ = r2;
        this.ᛷᲈᛸᲀ = r3;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = handler;
        this.ᲀᛵᛵᲁ = r6;
    }

    public /* synthetic */ ᛳᲀᲇ(ᲇᲇᛱᛱ r2, ᲀᛸᛵ r3, ᛶᲀᛳᛲ r4, Handler handler, ᛶᲀᛳᛲ r6) {
        this.ᲀᛵᛵᲁ = r2;
        this.ᛷᲈᛸᲀ = r3;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲁᲈᲁᛶ = handler;
        this.ᛸᛳᛱᛷ = r6;
    }
}

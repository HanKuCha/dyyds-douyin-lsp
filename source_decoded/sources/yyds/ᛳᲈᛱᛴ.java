package yyds;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᲈᛱᛴ implements OnBackInvokedCallback {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛳᲈᛱᛴ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲇᛷᲀᛳ) obj).ᛶᛱᛳᛸ();
                break;
            case 1:
                ((ᛷᛲᲁᛶ) obj).ᲈᛵᲇᛶ();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}

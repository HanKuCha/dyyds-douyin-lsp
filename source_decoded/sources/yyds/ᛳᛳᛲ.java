package yyds;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛲ implements Handler.Callback {
    public final /* synthetic */ ᛸᛱᛸᛶ ᛶᛴᛵᲁ;

    public ᛳᛳᛲ(ᛸᛱᛸᛶ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        ᛸᛱᛸᛶ r2 = this.ᛶᛴᛵᲁ;
        if (i == 1) {
            r2.ᲈᛵᲇᛶ((ᛳᛳᛶᲈ) message.obj);
            return true;
        }
        if (i != 2) {
            return false;
        }
        r2.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ((ᛳᛳᛶᲈ) message.obj);
        return false;
    }
}

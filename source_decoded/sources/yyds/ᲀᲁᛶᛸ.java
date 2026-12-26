package yyds;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᛶᛸ implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        ((ᛳᛶᛴᲁ) message.obj).ᲇᛸᛵᛶ();
        return true;
    }
}

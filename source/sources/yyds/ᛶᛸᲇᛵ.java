package yyds;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛸᲇᛵ extends BroadcastReceiver {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛶᛸᲇᛵ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛱᛸᛷᲁ) this.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ();
                break;
            default:
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(intent != null ? intent.getAction() : null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899444005933056L))) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899654459330560L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
                        int length = str.length();
                        int i = 0;
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = str.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                    ᛸᛳᛳ r5 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                    ᛸᛳᛳ.ᲈᛵᲇᛶ = true;
                    ((NotificationManager) this.ᲈᛵᲇᛶ).cancel(1001);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-899693114036224L));
                }
                break;
        }
    }
}

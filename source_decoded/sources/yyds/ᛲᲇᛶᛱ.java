package yyds;

import android.os.IBinder;
import com.ss.android.ugc.awemes.MainActivity;
import com.ss.android.ugc.awemes.MainApp;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᲇᛶᛱ implements IBinder.DeathRecipient {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛶᛵᲀᛱ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛲᲇᛶᛱ(ᛶᛵᲀᛱ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x004b: INVOKE (r5 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:84), block:B:14:0x0046 */
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        long j;
        byte b = this.ᛶᛴᛵᲁ;
        byte b2 = 13;
        ᛶᛵᲀᛱ r7 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛳᛲᛴ.ᲈᛵᲇᛶ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                if (MainApp.ᛴᛱᛲᛵ == r7) {
                    MainApp.ᛴᛱᛲᛵ = null;
                }
                ᛶᛵᲀᛱ r8 = MainApp.ᛴᛱᛲᛵ;
                CopyOnWriteArraySet<ᛵᲈᲀᛷ> copyOnWriteArraySet = MainApp.ᛲᛲᛸᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342727580553216L);
                for (ᛵᲈᲀᛷ r2 : copyOnWriteArraySet) {
                    if (copyOnWriteArraySet.contains(r2)) {
                        MainActivity mainActivity = (MainActivity) r2;
                        mainActivity.getClass();
                        mainActivity.runOnUiThread(new ᲈᲈᲁᲀ(mainActivity, r8, b2));
                    }
                }
                break;
            default:
                ᛷᛳᛲᛴ.ᲈᛵᲇᛶ.getClass();
                if (MainApp.ᛴᛱᛲᛵ == r7) {
                    MainApp.ᛴᛱᛲᛵ = null;
                }
                ᛶᛵᲀᛱ r9 = MainApp.ᛴᛱᛲᛵ;
                CopyOnWriteArraySet<ᛵᲈᲀᛷ> copyOnWriteArraySet2 = MainApp.ᛲᛲᛸᲈ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1342727580553216L);
                for (ᛵᲈᲀᛷ r3 : copyOnWriteArraySet2) {
                    if (copyOnWriteArraySet2.contains(r3)) {
                        MainActivity mainActivity2 = (MainActivity) r3;
                        mainActivity2.getClass();
                        mainActivity2.runOnUiThread(new ᲈᲈᲁᲀ(mainActivity2, r9, b2));
                    }
                }
                break;
        }
    }
}

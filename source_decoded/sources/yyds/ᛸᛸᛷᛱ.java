package yyds;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᛸᛷᛱ implements Runnable {
    public final /* synthetic */ ᲈᛲᛵᛷ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛸᛷᛱ(ᲈᛲᛵᛷ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲈᛲᛵᛷ r3 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᛳᛸᛶ r4 = r3.ᲁᛱᲇᛳ;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!r4.isEmpty()) {
                    try {
                        ((ᛷᛲᲁᛶ) r4.removeLast()).ᲈᛵᲇᛶ();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            case 1:
                r3.ᛵᛳᛲᛴ = false;
                MotionEvent motionEvent = r3.ᲈᛸᲇᛴ;
                if (motionEvent.getActionMasked() == 10) {
                    r3.ᛱᛸᛷᛸ(motionEvent);
                    return;
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            default:
                ᲈᛲᛵᛷ.ᲁᲈᛳᛸ(r3.getRoot());
                return;
        }
    }
}

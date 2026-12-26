package yyds;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲈᛲ {
    public boolean ᛶᛴᛵᲁ;
    public Object ᲈᛵᲇᛶ;

    public ᛷᛲᲈᛲ(byte b) {
        switch (b) {
            case 2:
                this.ᲈᛵᲇᛶ = new Handler(Looper.getMainLooper(), new ᲀᲁᛶᛸ());
                break;
            default:
                this.ᛶᛴᛵᲁ = true;
                this.ᲈᛵᲇᛶ = Collections.singletonList(null);
                break;
        }
    }

    public final synchronized void ᛶᛴᛵᲁ(ᛳᛶᛴᲁ r3, boolean z) {
        if (this.ᛶᛴᛵᲁ || z) {
            ((Handler) this.ᲈᛵᲇᛶ).obtainMessage(1, r3).sendToTarget();
        } else {
            this.ᛶᛴᛵᲁ = true;
            r3.ᲇᛸᛵᛶ();
            this.ᛶᛴᛵᲁ = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ᛷᛲᲈᛲ(ᛳᲀᛳᲀ r1, int i) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᛶᛴᛵᲁ = i;
    }

    public ᛷᛲᲈᛲ(String str, boolean z) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = str;
    }
}

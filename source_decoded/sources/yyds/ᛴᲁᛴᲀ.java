package yyds;

import android.content.Context;
import android.view.GestureDetector;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᛴᲀ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Serializable ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public final Object ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛴᲁᛴᲀ(Context context, ᲇᛱᛳᛳ r3) {
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᛸᛲᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = 0;
        this.ᲇᛸᛵᛶ = new GestureDetector(context, new ᛴᛲᲈᛴ(this));
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                StringBuilder sb = new StringBuilder(128);
                sb.append("BackStackEntry{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                if (this.ᲈᛵᲇᛶ >= 0) {
                    sb.append(" #");
                    sb.append(this.ᲈᛵᲇᛶ);
                }
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ᛴᲁᛴᲀ(ᲇᛴᲀᛲ r2) {
        this.ᛶᛴᛵᲁ = (byte) 0;
        r2.getClass();
        this.ᛸᛲᛵᲁ = new ArrayList();
        this.ᲈᛵᲇᛶ = -1;
        this.ᲇᛸᛵᛶ = r2;
    }
}

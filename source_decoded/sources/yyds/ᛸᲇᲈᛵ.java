package yyds;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᲇᲈᛵ {
    public final Rect[][] ᛶᛴᛵᲁ;
    public final Rect[][] ᲈᛵᲇᛶ;

    public ᛸᲇᲈᛵ(ᲀᲇᲈᲇ r3) {
        this.ᛶᛴᛵᲁ = new Rect[10][];
        this.ᲈᛵᲇᛶ = new Rect[10][];
        ᲇᛲᛲᛳ(r3);
    }

    public final void ᛶᛴᛵᲁ() {
    }

    public void ᲇᛲᛲᛳ(ᲀᲇᲈᲇ r5) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> list = r5.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(i);
            int i2 = ᛱᛶᲀᲁ.ᲈᛶᛱᛳ(i);
            this.ᛶᛴᛵᲁ[i2] = (Rect[]) list.toArray(new Rect[list.size()]);
            if (i != 8) {
                List<Rect> list2 = r5.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(i);
                this.ᲈᛵᲇᛶ[i2] = (Rect[]) list2.toArray(new Rect[list2.size()]);
            }
        }
    }

    public abstract ᲀᲇᲈᲇ ᲈᛵᲇᛶ();

    public ᛸᲇᲈᛵ() {
        this(new ᲀᲇᲈᲇ());
    }
}

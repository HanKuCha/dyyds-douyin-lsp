package yyds;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛷᛶ implements View.OnDragListener, ᲈᛶᛴᛶ {
    public final ᛶᛴᛱᛸ ᛶᛴᛵᲁ;
    public final ᛷᛷᛲᲈ ᲇᛲᛲᛳ;
    public final ᲇᛵᲇᛳ ᲈᛵᲇᛶ;

    public ᛷᛷᛷᛶ() {
        ᛶᛴᛱᛸ r0 = new ᛶᛴᛱᛸ();
        r0.ᛸᛴᲈᛳ = 0L;
        this.ᛶᛴᛵᲁ = r0;
        this.ᲈᛵᲇᛶ = new ᲇᛵᲇᛳ(0);
        this.ᲇᛲᛲᛳ = new ᛷᛷᛲᲈ(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        ᛶᲀᛸᛱ r5 = new ᛶᲀᛸᛱ((Object) dragEvent, (byte) 17);
        int action = dragEvent.getAction();
        ᛲᛸᛲᛶ r0 = ᛲᛸᛲᛶ.ᛴᛱᛲᛵ;
        ᲇᛵᲇᛳ r1 = this.ᲈᛵᲇᛶ;
        ᛶᛴᛱᛸ r4 = this.ᛶᛴᛵᲁ;
        switch (action) {
            case 1:
                ᲇᲇᛱᛱ r6 = new ᲇᲇᛱᛱ();
                ᲁᛷᛸᲇ r2 = new ᲁᛷᛸᲇ(r5, r4, r6);
                if (r2.ᲁᲈᲁᛶ(r4) == r0) {
                    ᛴᛵᲈᛷ.ᲇᲈᛷᲈ(r4, r2);
                }
                boolean z = r6.ᛴᛱᛲᛵ;
                ᛲᛵᲇᛵ r7 = new ᛲᛵᲇᛵ(r1);
                while (r7.hasNext()) {
                    ((ᛶᛴᛱᛸ) r7.next()).ᛷᛵᲈᛱ();
                }
                return z;
            case 2:
                r4.ᲇᲀᛵᛴ(r5);
                return false;
            case 3:
                return r4.ᛸᛸᛶᲈ();
            case 4:
                ᲁᛷᛸᲇ r8 = new ᲁᛷᛸᲇ(r5, (byte) 9);
                if (r8.ᲁᲈᲁᛶ(r4) == r0) {
                    ᛴᛵᲈᛷ.ᲇᲈᛷᲈ(r4, r8);
                }
                r1.clear();
                return false;
            case 5:
                r4.ᛲᛸᛱᛷ();
                return false;
            case 6:
                r4.ᛲᛶᲀᲀ();
                return false;
            default:
                return false;
        }
    }
}

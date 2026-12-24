package yyds;

import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛱᛶᛴᛷ {
    public final ᲀᛷᛵᛸ ᛶᛴᛵᲁ = new ᲀᛷᛵᛸ();

    public void ᛲᛲᛸᲈ(ᛳᛵᲁᲈ r1) {
    }

    public ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-351981704581120L);
        ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        Context context = viewGroup.getContext();
        r2.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        return new ᛳᛵᲁᲇ(ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062582, viewGroup, false));
    }

    public abstract int ᛶᛴᛵᲁ();

    public final void ᛸᛲᛵᲁ(int i) {
        this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(i, 1);
    }

    public final void ᲇᛲᛲᛳ() {
        this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ();
    }

    public abstract void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r1, int i);

    public int ᲈᛵᲇᛶ() {
        return 0;
    }
}

package yyds;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᲀᛷ extends WindowInsetsAnimation.Callback {
    public final ᲇᲀᛱᲁ ᛶᛴᛵᲁ;
    public final HashMap ᛸᛲᛵᲁ;
    public ArrayList ᲇᛲᛲᛳ;
    public List ᲈᛵᲇᛶ;

    public ᛴᲁᲀᛷ(ᲇᲀᛱᲁ r2) {
        super(r2.ᛴᛱᛲᛵ);
        this.ᛸᛲᛵᲁ = new HashMap();
        this.ᛶᛴᛵᲁ = r2;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(ᛶᛴᛵᲁ(windowInsetsAnimation));
        this.ᛸᛲᛵᲁ.remove(windowInsetsAnimation);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        ᛶᛴᛵᲁ(windowInsetsAnimation);
        this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.ᲇᛲᛲᛳ;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.ᲇᛲᛲᛳ = arrayList2;
            this.ᲈᛵᲇᛶ = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            ᛵᛵᛳᲁ r2 = ᛶᛴᛵᲁ(windowInsetsAnimation);
            ((WindowInsetsAnimation) r2.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).setFraction(windowInsetsAnimation.getFraction());
            this.ᲇᛲᛲᛳ.add(r2);
        }
        return this.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ(ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, windowInsets), this.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ᲁᛱᛸᛱ r1 = this.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(ᛶᛴᛵᲁ(windowInsetsAnimation), new ᲁᛱᛸᛱ(bounds));
        r1.getClass();
        return new WindowInsetsAnimation.Bounds(((ᛱᛵᲁᲇ) r1.ᲈᛵᲇᛶ).ᲇᛲᛲᛳ(), ((ᛱᛵᲁᲇ) r1.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ());
    }

    public final ᛵᛵᛳᲁ ᛶᛴᛵᲁ(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.ᛸᛲᛵᲁ;
        ᛵᛵᛳᲁ r0 = (ᛵᛵᛳᲁ) map.get(windowInsetsAnimation);
        if (r0 != null) {
            return r0;
        }
        ᛵᛵᛳᲁ r1 = new ᛵᛵᛳᲁ();
        new WindowInsetsAnimation(0, null, 0L);
        r1.ᛶᛴᛵᲁ = new ᛸᛴᲀᲈ(windowInsetsAnimation, (byte) 20);
        map.put(windowInsetsAnimation, r1);
        return r1;
    }
}

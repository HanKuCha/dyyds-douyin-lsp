package yyds;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲁᛱᲇ implements View.OnAttachStateChangeListener {
    public final String ᛲᛲᛸᲈ;
    public final Activity ᛴᛱᛲᛵ;
    public final ᛱᲈᲁᲀ ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public final ᛱᛶᛶᲈ ᲁᲈᲁᛶ;

    public ᛸᲁᛱᲇ(Activity activity, String str, ᛱᛶᛶᲈ r5, ᛱᲈᲁᲀ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161117652914176L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161156307619840L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161173487489024L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161225027096576L);
        this.ᛴᛱᛲᛵ = activity;
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = r5;
        this.ᛸᛳᛱᛷ = r6;
        r5.addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161276566704128L);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-161298041540608L);
        ᛶᛴᛵᲁ();
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᲀᛵᛵᲁ) {
            return;
        }
        this.ᲀᛵᛵᲁ = true;
        ᛱᛶᛶᲈ r0 = this.ᲁᲈᲁᛶ;
        r0.removeOnAttachStateChangeListener(this);
        ᛶᛴᛶᛳ.ᛶᛴᛵᲁ.getClass();
        WeakHashMap weakHashMap = ᛶᛴᛶᛳ.ᲈᛵᲇᛶ;
        Activity activity = this.ᛴᛱᛲᛵ;
        Map map = (Map) weakHashMap.get(activity);
        if (map != null) {
            String str = this.ᛲᛲᛸᲈ;
            if (map.get(str) == this) {
                map.remove(str);
                if (map.isEmpty()) {
                    weakHashMap.remove(activity);
                }
            }
        }
        try {
            r0.ᛴᛱᛲᛵ();
        } catch (Throwable unused) {
        }
        try {
            ViewParent parent = r0.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(r0);
            }
        } catch (Throwable unused2) {
        }
        ᛶᛴᛶᛳ.ᛶᛴᛵᲁ.getClass();
        ᛶᛴᛶᛳ.ᛸᛲᛵᲁ(this.ᛸᛳᛱᛷ, activity);
    }
}

package yyds;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.android.app.CustomRecyclerView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᲇᲇ {
    public static final ᛵᲁᛳᲀ ᛸᛲᛵᲁ = new ᛵᲁᛳᲀ((byte) 1);
    public static final ᛵᲁᛳᲀ ᲇᛸᛵᛶ = new ᛵᲁᛳᲀ((byte) 0);
    public final CustomRecyclerView ᛶᛴᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public boolean ᲈᛵᲇᛶ = true;

    public ᲈᛸᲇᲇ(CustomRecyclerView customRecyclerView) {
        this.ᛶᛴᛵᲁ = customRecyclerView;
    }

    public final void ᛶᛴᛵᲁ(View view, View view2) {
        if (this.ᲈᛵᲇᛶ) {
            return;
        }
        this.ᲈᛵᲇᛶ = true;
        ViewPropertyAnimator duration = view.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        ᛵᲁᛳᲀ r3 = ᛸᛲᛵᲁ;
        duration.setInterpolator(r3).start();
        view2.animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(r3).start();
    }
}

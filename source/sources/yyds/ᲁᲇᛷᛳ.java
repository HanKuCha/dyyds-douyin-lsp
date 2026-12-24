package yyds;

import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.app.CustomRecyclerView;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲇᛷᛳ extends ᛳᲀᛳᛲ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ LinkedHashSet ᛲᛴᲁᛷ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᛶᛴᛵᲁ;
    public final /* synthetic */ TextView ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛲᛵᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲀᛵᛵᲁ;
    public final /* synthetic */ List ᲁᛱᲇᛳ;
    public final /* synthetic */ CustomRecyclerView ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛲᲁᲇᛱ ᲁᲈᲁᛶ;
    public final /* synthetic */ ᲀᛴᛳᛷ ᲇᛲᛲᛳ;
    public final /* synthetic */ Handler ᲇᛸᛵᛶ;
    public final /* synthetic */ GridLayoutManager ᲈᛵᲇᛶ;

    public ᲁᲇᛷᛳ(ᛳᲇᲁᛱ r1, GridLayoutManager gridLayoutManager, ᲀᛴᛳᛷ r3, ᛶᲀᛳᛲ r4, Handler handler, ᲇᲇᛱᛱ r6, ᛶᲀᛳᛲ r7, ᛲᲁᲇᛱ r8, ᛶᲀᛳᛲ r9, ᲇᲇᛱᛱ r10, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, List list, LinkedHashSet linkedHashSet) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = gridLayoutManager;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = handler;
        this.ᛴᛱᛲᛵ = r6;
        this.ᛲᛲᛸᲈ = r7;
        this.ᲁᲈᲁᛶ = r8;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = r10;
        this.ᛷᲈᛸᲀ = textView;
        this.ᲁᲈᛳᛸ = customRecyclerView;
        this.ᛶᛲᲁᲀ = textView2;
        this.ᲁᛱᲇᛳ = list;
        this.ᛲᛴᲁᛷ = linkedHashSet;
    }

    @Override // yyds.ᛳᲀᛳᛲ
    public final void ᲈᛵᲇᛶ(ᛶᲇᛸᛵ r17, int i, int i2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87231330521088L);
        ᛳᲇᲁᛱ r10 = this.ᛶᛴᛵᲁ;
        int size = r10.ᲁᲈᲁᛶ.size();
        if (size != 0) {
            GridLayoutManager gridLayoutManager = this.ᲈᛵᲇᛶ;
            View view = gridLayoutManager.ᲇᲇᛸᲁ(gridLayoutManager.ᛸᛴᲈᛳ() - 1, -1, false);
            if ((view != null ? ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view) : -1) >= size - 12) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ᲀᛴᛳᛷ r3 = this.ᲇᛲᛲᛳ;
                if (jElapsedRealtime - r3.ᛴᛱᛲᛵ < 900) {
                    return;
                }
                r3.ᛴᛱᛲᛵ = jElapsedRealtime;
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                ᛵᛸᛶᛳ.ᛷᲀᛴᛱ(true);
                ᛶᲀᛳᛲ r4 = this.ᛸᛲᛵᲁ;
                Runnable runnable = (Runnable) r4.ᛴᛱᛲᛵ;
                Handler handler = this.ᲇᛸᛵᛶ;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                ᲈᲇᛶᲁ r5 = new ᲈᲇᛶᲁ(r4, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, r10, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ);
                handler.postDelayed(r5, 6000L);
                r4.ᛴᛱᛲᛵ = r5;
            }
        }
    }
}

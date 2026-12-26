package yyds;

import android.os.Handler;
import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᛸᛵᲁ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᲇᲇᛱᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᛲᛴᲁᛷ;
    public final /* synthetic */ Handler ᛴᛱᛲᛵ;
    public final /* synthetic */ CustomRecyclerView ᛵᛷᛶ;
    public final /* synthetic */ TextView ᛵᲇᛴᲇ;
    public final /* synthetic */ LinkedHashSet ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛷᲈᛱᲈ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛸᛳᛱᛷ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᛱᲇᛳ;
    public final /* synthetic */ EditText ᲁᛵᲀᛵ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᛳᛸ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᲈᲁᛶ;
    public final /* synthetic */ TextView ᲇᲈᛱᛵ;
    public final /* synthetic */ TextView ᲈᛶᛱᛳ;

    public /* synthetic */ ᲁᛸᛵᲁ(Handler handler, EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4, CustomRecyclerView customRecyclerView, LinkedHashSet linkedHashSet, ᛷᲈᛱᲈ r9, ᛳᲇᲁᛱ r10, ᲇᲇᛱᛱ r11, ᲇᲇᛱᛱ r12, ᛶᲀᛳᛲ r13, ᛶᲀᛳᛲ r14, ᛶᲀᛳᛲ r15, ᛶᲀᛳᛲ r16) {
        this.ᛴᛱᛲᛵ = handler;
        this.ᛲᛲᛸᲈ = r11;
        this.ᲁᲈᲁᛶ = r12;
        this.ᛸᛳᛱᛷ = r13;
        this.ᲀᛵᛵᲁ = r14;
        this.ᛷᲈᛸᲀ = r9;
        this.ᲁᲈᛳᛸ = r15;
        this.ᛶᛲᲁᲀ = linkedHashSet;
        this.ᲁᛱᲇᛳ = r16;
        this.ᛲᛴᲁᛷ = r10;
        this.ᲇᲈᛱᛵ = textView;
        this.ᛵᛷᛶ = customRecyclerView;
        this.ᛸᛳᛶᲁ = textView2;
        this.ᲁᛵᲀᛵ = editText;
        this.ᲈᛶᛱᛳ = textView3;
        this.ᛵᲇᛴᲇ = textView4;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        final Handler handler = this.ᛴᛱᛲᛵ;
        final EditText editText = this.ᲁᛵᲀᛵ;
        final TextView textView = this.ᲇᲈᛱᛵ;
        final TextView textView2 = this.ᛸᛳᛶᲁ;
        final TextView textView3 = this.ᲈᛶᛱᛳ;
        final TextView textView4 = this.ᛵᲇᛴᲇ;
        final CustomRecyclerView customRecyclerView = this.ᛵᛷᛶ;
        final LinkedHashSet linkedHashSet = this.ᛶᛲᲁᲀ;
        final ᛷᲈᛱᲈ r9 = this.ᛷᲈᛸᲀ;
        final ᛳᲇᲁᛱ r10 = this.ᛲᛴᲁᛷ;
        final ᲇᲇᛱᛱ r11 = this.ᛲᛲᛸᲈ;
        final ᲇᲇᛱᛱ r12 = this.ᲁᲈᲁᛶ;
        final ᛶᲀᛳᛲ r13 = this.ᛸᛳᛱᛷ;
        final ᛶᲀᛳᛲ r14 = this.ᲀᛵᛵᲁ;
        final ᛶᲀᛳᛲ r15 = this.ᲁᲈᛳᛸ;
        final ᛶᲀᛳᛲ r0 = this.ᲁᛱᲇᛳ;
        handler.post(new Runnable() { // from class: yyds.ᲀᲀᲀᛷ
            @Override // java.lang.Runnable
            public final void run() {
                ᲇᲇᛱᛱ r2 = r11;
                if (r2.ᛴᛱᛲᛵ) {
                    return;
                }
                ᲇᲇᛱᛱ r3 = r12;
                if (r3.ᛴᛱᛲᛵ) {
                    return;
                }
                ᛶᲀᛳᛲ r1 = r13;
                Runnable runnable = (Runnable) r1.ᛴᛱᛲᛵ;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                r1.ᛴᛱᛲᛵ = null;
                ᛴᛵᲈᛷ.ᛵᛷᛶ(r14, r9, r2, r3, r15, linkedHashSet, r0, r10, textView, customRecyclerView, textView2, editText, textView3, textView4, true);
            }
        });
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}

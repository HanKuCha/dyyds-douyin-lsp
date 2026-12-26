package yyds;

import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᲇᛲᛷ implements Runnable {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ EditText ᛲᛴᲁᛷ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛴᛱᛲᛵ;
    public final /* synthetic */ TextView ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ TextView ᲁᛱᲇᛳ;
    public final /* synthetic */ CustomRecyclerView ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᛸᲇᛲᛷ(ᲇᲇᛱᛱ r1, ᛶᲀᛳᛲ r2, ᛶᲀᛳᛲ r3, ᲇᲇᛱᛱ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, CustomRecyclerView customRecyclerView, TextView textView, TextView textView2, EditText editText) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = customRecyclerView;
        this.ᛶᛲᲁᲀ = textView;
        this.ᲁᛱᲇᛳ = textView2;
        this.ᛲᛴᲁᛷ = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᲇᲇᛱᛱ r1 = this.ᛴᛱᛲᛵ;
        if (r1.ᛴᛱᛲᛵ) {
            return;
        }
        ᛶᲀᛳᛲ r2 = this.ᛲᛲᛸᲈ;
        if (((List) r2.ᛴᛱᛲᛵ).isEmpty()) {
            ᛶᲀᛳᛲ r12 = this.ᲁᲈᲁᛶ;
            ᛵᛳᛵᛶ r0 = (ᛵᛳᛵᛶ) r12.ᛴᛱᛲᛵ;
            if (r0 != null) {
                r0.ᲇᛲᛲᛳ(null);
            }
            ᛷᲈᛱᲈ r13 = ᲁᲇᲇᛵ.ᲈᛵᲇᛶ();
            ᛳᛶᲈᲇ r3 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            r12.ᛴᛱᛲᛵ = ᛸᲁᲇᛱ.ᛵᛷᛶ(2, ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, r13, new ᛵᛴᛸᛱ(r1, r2, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, null, (byte) 0));
        }
    }
}

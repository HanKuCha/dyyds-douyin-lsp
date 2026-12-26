package yyds;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᛴᲈᛵ implements View.OnClickListener {
    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛴᲈᛵ(ᛲᲀᛳᛶ r2, Context context, boolean z) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = context;
        this.ᛲᛲᛸᲈ = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        boolean z = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛲᲀᛳᛶ) obj2).ᛴᛱᛲᛵ((Context) obj, Boolean.valueOf(z));
                break;
            default:
                ᲇᲇᛸᛷ r1 = (ᲇᲇᛸᛷ) obj2;
                ᲀᛱᛷ r0 = (ᲀᛱᛷ) obj;
                if (z && (i = r1.ᲇᛲᛲᛳ()) != -1) {
                    ArrayList arrayList = r0.ᲇᛲᛲᛳ;
                    LinkedHashSet linkedHashSet = r0.ᛸᛲᛵᲁ;
                    String str = ᲀᛱᛷ.ᲀᛵᛵᲁ((Aweme) arrayList.get(i));
                    if (!linkedHashSet.add(str)) {
                        linkedHashSet.remove(str);
                    }
                    r0.ᛸᛲᛵᲁ(i);
                    r0.ᛸᛳᛱᛷ();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ᲁᛴᲈᛵ(boolean z, ᲇᲇᛸᛷ r3, ᲀᛱᛷ r4) {
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
    }
}

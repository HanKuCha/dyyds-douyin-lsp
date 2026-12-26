package yyds;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᲁ implements ᛱᲀᲀᛱ, ᲇᛸᲁᛷ {
    public final /* synthetic */ ᲇᛷᲀᛳ ᛴᛱᛲᛵ;

    public /* synthetic */ ᛴᛲᲁ(ᲇᛷᲀᛳ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final boolean ᲇᛸᛵᛶ(ᛳᛱᛶᲈ r2) {
        Window.Callback callback;
        if (r2 != r2.ᛷᲈᛸᲀ()) {
            return true;
        }
        ᲇᛷᲀᛳ r1 = this.ᛴᛱᛲᛵ;
        if (!r1.ᛵᛱᛲᛴ || (callback = r1.ᛵᛷᛶ.getCallback()) == null || r1.ᛳᛱᲈᛳ) {
            return true;
        }
        callback.onMenuOpened(108, r2);
        return true;
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r9, boolean z) {
        ᛳᛳᛲᲈ r6;
        ᛳᛱᛶᲈ r0 = r9.ᛷᲈᛸᲀ();
        int i = 0;
        boolean z2 = r0 != r9;
        if (z2) {
            r9 = r0;
        }
        ᲇᛷᲀᛳ r8 = this.ᛴᛱᛲᛵ;
        ᛳᛳᛲᲈ[] r4 = r8.ᛳᲁᲇ;
        int length = r4 != null ? r4.length : 0;
        while (true) {
            if (i < length) {
                r6 = r4[i];
                if (r6 != null && r6.ᲁᲈᲁᛶ == r9) {
                    break;
                } else {
                    i++;
                }
            } else {
                r6 = null;
                break;
            }
        }
        if (r6 != null) {
            if (!z2) {
                r8.ᛲᛴᲁᛷ(r6, z);
            } else {
                r8.ᛶᛲᲁᲀ(r6.ᛶᛴᛵᲁ, r6, r0);
                r8.ᛲᛴᲁᛷ(r6, true);
            }
        }
    }
}

package yyds;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᛳᛶ extends DataSetObserver {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᲈᲇᛳᛶ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛴᛲᛶ r1 = (ᛵᛴᛲᛶ) obj;
                r1.ᛴᛱᛲᛵ = true;
                r1.notifyDataSetChanged();
                break;
            default:
                ᛴᛱᛲᛷ r2 = (ᛴᛱᛲᛷ) obj;
                if (r2.ᛱᛸᛷᛸ.isShowing()) {
                    r2.show();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛴᛲᛶ r1 = (ᛵᛴᛲᛶ) obj;
                r1.ᛴᛱᛲᛵ = false;
                r1.notifyDataSetInvalidated();
                break;
            default:
                ((ᛴᛱᛲᛷ) obj).dismiss();
                break;
        }
    }
}

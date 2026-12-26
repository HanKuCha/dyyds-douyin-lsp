package yyds;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛲᲇ implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᛶᛲᲇ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    private final void ᛶᛴᛵᲁ(AdapterView adapterView) {
    }

    private final void ᲈᛵᲇᛶ(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        ᲀᛳᛴᛷ r0;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (i != -1 && (r0 = ((ᛴᛱᛲᛷ) obj).ᲁᲈᲁᛶ) != null) {
                    r0.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) obj).ᛶᛲᲁᲀ(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        byte b = this.ᛴᛱᛲᛵ;
    }
}

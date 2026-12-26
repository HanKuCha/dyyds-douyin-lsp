package yyds;

import android.view.View;
import android.widget.AdapterView;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᲀᲀ implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ Serializable ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛳᲀᲀ(Serializable serializable, Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = serializable;
        this.ᲁᲈᲁᛶ = obj;
    }

    private final void ᛶᛴᛵᲁ(AdapterView adapterView) {
    }

    private final void ᲈᛵᲇᛶ(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲁᲈᲁᛶ;
        Serializable serializable = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛶᲀᛳᛲ) serializable).ᛴᛱᛲᛵ = ((ArrayList) obj).get(i);
                break;
            case 1:
                ((ᛶᲀᛳᛲ) serializable).ᛴᛱᛲᛵ = ((ArrayList) obj).get(i);
                break;
            default:
                ᲈᲀᛳᛷ.ᛳᲈᲁᛲ((ᛴᛱᛳᲁ) serializable, (ᛶᛸᲁᛳ) obj);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 1:
                break;
            default:
                ᲈᲀᛳᛷ.ᛳᲈᲁᛲ((ᛴᛱᛳᲁ) this.ᛲᛲᛸᲈ, (ᛶᛸᲁᛳ) this.ᲁᲈᲁᛶ);
                break;
        }
    }
}

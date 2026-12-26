package yyds;

import android.app.AlertDialog;
import android.widget.Button;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲇᛷᲈ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ AlertDialog ᛲᛴᲁᛷ;
    public final /* synthetic */ boolean ᛶᛲᲁᲀ;
    public final /* synthetic */ String ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛱᛸᲁᛳ ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛳᛵᛳ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᲇᛷᲈ(String str, ᛳᛵᛳ r2, boolean z, ᛱᛸᲁᛳ r4, AlertDialog alertDialog, ᛲᛲᛷ r6) {
        super(2, r6);
        this.ᛷᲈᛸᲀ = str;
        this.ᲁᲈᛳᛸ = r2;
        this.ᛶᛲᲁᲀ = z;
        this.ᲁᛱᲇᛳ = r4;
        this.ᛲᛴᲁᛷ = alertDialog;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        boolean z = this.ᲀᛵᛵᲁ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛵᛸᛶᛳ r5 = ᛵᛸᛶᛳ.ᛶᛴᛵᲁ;
            this.ᲀᛵᛵᲁ = true;
            obj = r5.ᛵᛱᛲᛴ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this);
            ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r0) {
                return r0;
            }
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        ᲇᲀᛶᛲ r6 = (ᲇᲀᛶᛲ) obj;
        boolean zBooleanValue = ((Boolean) r6.ᛴᛱᛲᛵ).booleanValue();
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ((String) r6.ᛲᛲᛸᲈ);
        ((Button) this.ᲁᛱᲇᛳ.ᲁᲈᛳᛸ).setEnabled(true);
        if (zBooleanValue) {
            this.ᛲᛴᲁᛷ.dismiss();
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛲᲇᛷᲈ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        return new ᛲᲇᛷᲈ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, r9);
    }
}

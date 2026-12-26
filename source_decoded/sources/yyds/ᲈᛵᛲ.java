package yyds;

import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛲ extends ᛴᲈᲁᲁ implements ᲈᛱᛱᛲ {
    public final ᛲᛳᛵᛱ ᛲᛲᛸᲈ;
    public final ᲁᲀᛵᲀ ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public final AutofillId ᛷᲈᛸᲀ;
    public final ᛱᛳᛲᛲ ᛸᛳᛱᛷ;
    public final String ᲀᛵᛵᲁ;
    public final ᲇᲈᲈᲇ ᲁᲈᛳᛸ;
    public final ᲈᛲᛵᛷ ᲁᲈᲁᛶ;

    public ᲈᛵᛲ(ᲁᲀᛵᲀ r1, ᛲᛳᛵᛱ r2, ᲈᛲᛵᛷ r3, ᛱᛳᛲᛲ r4, String str) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = str;
        r3.setImportantForAutofill(1);
        AutofillId autofillId = r3.getAutofillId();
        if (autofillId == null) {
            throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("Required value was null.");
        }
        this.ᛷᲈᛸᲀ = autofillId;
        this.ᲁᲈᛳᛸ = new ᲇᲈᲈᲇ();
    }

    @Override // yyds.ᲈᛱᛱᛲ
    public final void ᛶᛴᛵᲁ(ᛴᛵᛳᛷ r3, ᛴᛵᛳᛷ r4) {
        ᲀᛷᲈᲁ r5;
        ᛵᲁᛲᲇ r6;
        ᲀᛷᲈᲁ r7;
        ᛵᲁᛲᲇ r0;
        if (r3 != null && (r7 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r3)) != null && (r0 = r7.ᛵᲇᛴᲇ()) != null) {
            ᛴᲀᛶᛷ r1 = r0.ᛴᛱᛲᛵ;
            if (r1.ᲈᛵᲇᛶ(ᲈᛸᲇᲈ.ᛴᛱᛲᛵ) || r1.ᲈᛵᲇᛶ(ᲈᛸᲇᲈ.ᛲᛲᛸᲈ)) {
                ((AutofillManager) this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ).notifyViewExited(this.ᲁᲈᲁᛶ, r7.ᛲᛲᛸᲈ);
            }
        }
        if (r4 == null || (r5 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r4)) == null || (r6 = r5.ᛵᲇᛴᲇ()) == null) {
            return;
        }
        ᛴᲀᛶᛷ r8 = r6.ᛴᛱᛲᛵ;
        if (r8.ᲈᛵᲇᛶ(ᲈᛸᲇᲈ.ᛴᛱᛲᛵ) || r8.ᲈᛵᲇᛶ(ᲈᛸᲇᲈ.ᛲᛲᛸᲈ)) {
            int i = r5.ᛲᛲᛸᲈ;
            this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(i, new ᛸᛳᛷᛳ(this, i));
        }
    }
}

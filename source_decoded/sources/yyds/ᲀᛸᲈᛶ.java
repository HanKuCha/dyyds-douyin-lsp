package yyds;

import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛸᲈᛶ extends ᛵᛳᛶᲀ {
    public final /* synthetic */ ᛱᲀᛲᛶ ᛸᛲᛵᲁ;
    public final /* synthetic */ DialogXBaseRelativeLayout ᲇᛸᛵᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᛸᲈᛶ(DialogXBaseRelativeLayout dialogXBaseRelativeLayout, ᛱᲀᛲᛶ r2) {
        super(true);
        this.ᲇᛸᛵᛶ = dialogXBaseRelativeLayout;
        this.ᛸᛲᛵᲁ = r2;
    }

    @Override // yyds.ᛵᛳᛶᲀ
    public final void ᛶᛴᛵᲁ() {
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.ᲇᛸᛵᛶ;
        ᛱᛴᲀᲁ parentDialog = dialogXBaseRelativeLayout.getParentDialog();
        if (dialogXBaseRelativeLayout.ᛶᛴᛵᲁ()) {
            return;
        }
        ᲁᲁᛴᛸ r0 = dialogXBaseRelativeLayout.ᛶᛲᲁᲀ;
        if (r0 != null && parentDialog != null) {
            r0.ᛲᛲᛸᲈ();
            return;
        }
        this.ᛶᛴᛵᲁ = false;
        ᲁᲈᛳᛴ r1 = this.ᲇᛲᛲᛳ;
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ();
        }
        try {
            this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ();
        } finally {
            this.ᛶᛴᛵᲁ = true;
            ᲁᲈᛳᛴ r3 = this.ᲇᛲᛲᛳ;
            if (r3 != null) {
                r3.ᲈᛵᲇᛶ();
            }
        }
    }
}

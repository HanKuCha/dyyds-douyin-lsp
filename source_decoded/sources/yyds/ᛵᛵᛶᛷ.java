package yyds;

import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᛶᛷ extends ᲇᲀᛱᲁ {
    public final /* synthetic */ ᛶᲈᲈᛶ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛷᲈᛵᛲ ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛵᛶᛷ(ᛷᲈᛵᛲ r1, ᛶᲈᲈᛶ r2) {
        super(1);
        this.ᲀᛵᛵᲁ = r1;
        this.ᛸᛳᛱᛷ = r2;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛲᛲᛸᲈ(ᛵᛵᛳᲁ r1) {
        int i = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
        this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ = false;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛸᛳᛱᛷ() {
        this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ = true;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final ᲀᲇᲈᲇ ᲀᛵᛵᲁ(ᲀᲇᲈᲇ r2, List list) {
        Objects.toString(r2);
        int i = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
        this.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ(r2, new ᛶᲈᲈᛶ(this.ᛸᛳᛱᛷ));
        return r2;
    }
}

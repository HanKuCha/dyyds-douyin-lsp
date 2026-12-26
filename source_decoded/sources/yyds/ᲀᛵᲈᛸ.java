package yyds;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᲈᛸ extends ᲇᲇᛳᛳ {
    @Override // yyds.ᲇᲇᛳᛳ
    public final void ᲀᛵᛵᲁ(int i) {
        Bundle arguments = ((ᲁᲇᛷᲀ) this.ᲇᛸᛵᛶ).getArguments();
        if (i != (arguments == null ? 0 : arguments.getInt("request_code"))) {
            return;
        }
        ArrayList arrayList = ᛸᲇᛳᲈ.ᛶᛴᛵᲁ;
        synchronized (ᛸᲇᛳᲈ.class) {
            ᛸᲇᛳᲈ.ᛶᛴᛵᲁ.remove(Integer.valueOf(i));
        }
        ᛲᛲᛸᲈ();
    }
}

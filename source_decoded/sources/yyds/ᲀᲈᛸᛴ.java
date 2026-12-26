package yyds;

import android.R;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛸᛴ {
    public final PendingIntent ᛴᛱᛲᛵ;
    public final Bundle ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final CharSequence ᲇᛸᛵᛶ;
    public IconCompat ᲈᛵᲇᛶ;

    public ᲀᲈᛸᛴ(String str, PendingIntent pendingIntent) {
        IconCompat iconCompat = IconCompat.ᛶᛴᛵᲁ(R.drawable.ic_delete);
        Bundle bundle = new Bundle();
        this.ᲇᛲᛲᛳ = true;
        this.ᲈᛵᲇᛶ = iconCompat;
        int i = iconCompat.ᛶᛴᛵᲁ;
        if ((i == -1 ? ((Icon) iconCompat.ᲈᛵᲇᛶ).getType() : i) == 2) {
            this.ᛸᛲᛵᲁ = iconCompat.ᲈᛵᲇᛶ();
        }
        this.ᲇᛸᛵᛶ = ᛲᛴᲈᛴ.ᲇᛲᛲᛳ(str);
        this.ᛴᛱᛲᛵ = pendingIntent;
        this.ᛶᛴᛵᲁ = bundle;
        this.ᲇᛲᛲᛳ = true;
    }
}

package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;
import yyds.ᛸᛸᛵᛸ;
import yyds.ᲁᛱᛸᛷ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int ᛴᛱᛲᛵ;
    public final LinkedHashMap ᛲᛲᛸᲈ = new LinkedHashMap();
    public final ᛸᛸᛵᛸ ᲁᲈᲁᛶ = new ᛸᛸᛵᛸ(this);
    public final ᲁᛱᛸᛷ ᛸᛳᛱᛷ = new ᲁᛱᛸᛷ(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.ᛸᛳᛱᛷ;
    }
}

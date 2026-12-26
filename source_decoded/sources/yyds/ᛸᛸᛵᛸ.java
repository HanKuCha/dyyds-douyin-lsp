package yyds;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᛵᛸ extends RemoteCallbackList {
    public final /* synthetic */ MultiInstanceInvalidationService ᛶᛴᛵᲁ;

    public ᛸᛸᛵᛸ(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.ᛶᛴᛵᲁ = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.remove((Integer) obj);
    }
}

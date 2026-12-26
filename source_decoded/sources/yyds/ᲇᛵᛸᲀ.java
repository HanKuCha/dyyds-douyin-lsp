package yyds;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᛸᲀ extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ ᲀᲇᲈ ᛶᛴᛵᲁ;

    public ᲇᛵᛸᲀ(ᲀᲇᲈ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        ᲀᛵᛴᛶ.ᲈᛶᛱᛳ().post(new ᲁᛸᛱ(this, true));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ᲀᛵᛴᛶ.ᲈᛶᛱᛳ().post(new ᲁᛸᛱ(this, false));
    }
}

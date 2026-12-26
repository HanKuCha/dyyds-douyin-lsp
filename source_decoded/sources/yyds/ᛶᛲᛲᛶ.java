package yyds;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛲᛶ implements ᲇᛸᲀᛸ {
    public static volatile ᛶᛲᛲᛶ ᲀᛵᛵᲁ;
    public boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᛸᛳᛱᛷ;
    public final Object ᲁᲈᲁᛶ;

    public ᛶᛲᛲᛶ(Context context) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛸᛳᛱᛷ = new HashSet();
        this.ᲁᲈᲁᛶ = new ᲀᲇᲈ(new ᛳᲈᲁᛴ(new ᛳᛷᛵᛶ(context, (byte) 6)), new ᲀᲈᲈ(this));
    }

    public static ᛶᛲᛲᛶ ᛶᛴᛵᲁ(String str) {
        if (str != null) {
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (Character.isWhitespace(iCodePointAt)) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            str = "unknown native error";
        } else {
            str = "unknown native error";
        }
        return new ᛶᛲᛲᛶ((Object) null, str, false);
    }

    @Override // yyds.ᲇᛸᲀᛸ
    public final Object get() {
        if (this.ᛲᛲᛸᲈ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("Glide registry");
        this.ᛲᛲᛸᲈ = true;
        try {
            return ᛷᛵᛷᛳ.ᛷᲈᛸᲀ((com.bumptech.glide.ᛶᛴᛵᲁ) this.ᲁᲈᲁᛶ, (ArrayList) this.ᛸᛳᛱᛷ);
        } finally {
            this.ᛲᛲᛸᲈ = false;
            Trace.endSection();
        }
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 3:
                return super.toString() + "{numRequests=" + ((Set) this.ᲁᲈᲁᛶ).size() + ", isPaused=" + this.ᛲᛲᛸᲈ + "}";
            default:
                return super.toString();
        }
    }

    public final void ᲈᛵᲇᛶ() {
        if (this.ᛲᛲᛸᲈ || ((HashSet) this.ᛸᛳᛱᛷ).isEmpty()) {
            return;
        }
        ᲀᲇᲈ r0 = (ᲀᲇᲈ) this.ᲁᲈᲁᛶ;
        ᛳᲈᲁᛴ r1 = (ᛳᲈᲁᛴ) r0.ᲇᛲᛲᛳ;
        boolean z = false;
        r0.ᛶᛴᛵᲁ = ((ConnectivityManager) r1.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) r1.get()).registerDefaultNetworkCallback((ᲇᛵᛸᲀ) r0.ᛸᛲᛵᲁ);
            z = true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
        }
        this.ᛲᛲᛸᲈ = z;
    }

    public ᛶᛲᛲᛶ() {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᲁᲈᲁᛶ = Collections.newSetFromMap(new WeakHashMap());
        this.ᛸᛳᛱᛷ = new HashSet();
    }

    public ᛶᛲᛲᛶ(Object obj, String str, boolean z) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = obj;
    }

    public ᛶᛲᛲᛶ(com.bumptech.glide.ᛶᛴᛵᲁ r1, ArrayList arrayList, ᛷᛵᛷᛳ r3) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = arrayList;
    }
}

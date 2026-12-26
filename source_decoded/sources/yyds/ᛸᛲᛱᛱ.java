package yyds;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛱᛱ implements SharedPreferences {
    public final ᛶᛵᲀᛱ ᛶᛴᛵᲁ;
    public volatile Map ᛸᛲᛵᲁ;
    public final Map ᲇᛲᛲᛳ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public final String ᲈᛵᲇᛶ;
    public static final Object ᲇᛸᛵᛶ = new Object();
    public static final ExecutorService ᛴᛱᛲᛵ = Executors.newSingleThreadExecutor();
    public static volatile boolean ᛲᛲᛸᲈ = false;

    public ᛸᛲᛱᛱ(ᛶᛵᲀᛱ r2, String str) {
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = str;
    }

    public static ᛸᛲᛱᛱ ᛶᛴᛵᲁ(ᛶᛵᲀᛱ r5, String str) throws RemoteException {
        ᛵᛶᛴᲁ r0 = (ᛵᛶᛴᲁ) r5.ᛶᛴᛵᲁ;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("io.github.libxposed.service.IXposedService");
            parcelObtain.writeString(str);
            r0.ᲇᛲᛲᛳ.transact(21, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            Bundle bundle = (Bundle) (parcelObtain2.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcelObtain2) : null);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            if (bundle == null) {
                throw new RemoteException("Framework returns null");
            }
            ᛸᛲᛱᛱ r1 = new ᛸᛲᛱᛱ(r5, str);
            Map map = (Map) bundle.getSerializable("map");
            if (map != null) {
                r1.ᛸᛲᛵᲁ = Collections.unmodifiableMap(map);
                return r1;
            }
            r1.ᛸᛲᛵᲁ = Collections.EMPTY_MAP;
            return r1;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.ᛸᛲᛵᲁ.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new ᛶᛴᛳᛶ(this);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        return new TreeMap(this.ᛸᛲᛵᲁ);
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        Object obj = this.ᛸᛲᛵᲁ.get(str);
        return obj != null ? ((Boolean) obj).booleanValue() : z;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        Object obj = this.ᛸᛲᛵᲁ.get(str);
        return obj != null ? ((Float) obj).floatValue() : f;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        Object obj = this.ᛸᛲᛵᲁ.get(str);
        return obj != null ? ((Integer) obj).intValue() : i;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        Object obj = this.ᛸᛲᛵᲁ.get(str);
        return obj != null ? ((Long) obj).longValue() : j;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return (String) this.ᛸᛲᛵᲁ.getOrDefault(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        return (Set) this.ᛸᛲᛵᲁ.getOrDefault(str, set);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.ᲇᛲᛲᛳ.put(onSharedPreferenceChangeListener, ᲇᛸᛵᛶ);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.ᲇᛲᛲᛳ.remove(onSharedPreferenceChangeListener);
    }
}

package yyds;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛳᛶ implements SharedPreferences.Editor {
    public final /* synthetic */ ᛸᛲᛱᛱ ᛸᛲᛵᲁ;
    public final HashSet ᛶᛴᛵᲁ = new HashSet();
    public final HashMap ᲈᛵᲇᛶ = new HashMap();
    public boolean ᲇᛲᛲᛳ = false;

    public ᛶᛴᛳᛶ(ᛸᛲᛱᛱ r1) {
        this.ᛸᛲᛵᲁ = r1;
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        Bundle bundle = ᛶᛴᛵᲁ();
        if (bundle == null) {
            return;
        }
        ᲇᛲᛲᛳ();
        ᛸᛲᛱᛱ.ᛴᛱᛲᛵ.execute(new ᲈᲈᲁᲀ(this, bundle, (byte) 17));
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.ᲇᛲᛲᛳ = true;
        this.ᛶᛴᛵᲁ.clear();
        this.ᲈᛵᲇᛶ.clear();
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        Bundle bundle = ᛶᛴᛵᲁ();
        if (bundle == null) {
            return true;
        }
        ᲇᛲᛲᛳ();
        return ᲈᛵᲇᛶ(bundle);
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        ᛸᛲᛵᲁ(Boolean.valueOf(z), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f) {
        ᛸᛲᛵᲁ(Float.valueOf(f), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        ᛸᛲᛵᲁ(Integer.valueOf(i), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        ᛸᛲᛵᲁ(Long.valueOf(j), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        if (str2 == null) {
            remove(str);
            return this;
        }
        ᛸᛲᛵᲁ(str2, str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        if (set == null) {
            remove(str);
            return this;
        }
        ᛸᛲᛵᲁ(set, str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.ᛶᛴᛵᲁ.add(str);
        this.ᲈᛵᲇᛶ.remove(str);
        return this;
    }

    public final Bundle ᛶᛴᛵᲁ() {
        boolean z = this.ᲇᛲᛲᛳ;
        HashMap map = this.ᲈᛵᲇᛶ;
        HashSet hashSet = this.ᛶᛴᛵᲁ;
        if (!z && hashSet.isEmpty() && map.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("clear", this.ᲇᛲᛲᛳ);
        bundle.putSerializable("delete", new HashSet(hashSet));
        bundle.putSerializable("put", new HashMap(map));
        return bundle;
    }

    public final void ᛸᛲᛵᲁ(Object obj, String str) {
        this.ᛶᛴᛵᲁ.remove(str);
        this.ᲈᛵᲇᛶ.put(str, obj);
    }

    public final void ᲇᛲᛲᛳ() {
        ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> arrayList;
        synchronized (this.ᛸᛲᛵᲁ) {
            HashMap map = new HashMap(this.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ);
            if (this.ᲇᛲᛲᛳ) {
                map.clear();
            }
            this.ᛶᛴᛵᲁ.forEach(new ᛴᛵᛷᲈ(map, (byte) 0));
            map.putAll(this.ᲈᛵᲇᛶ);
            this.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ = Collections.unmodifiableMap(map);
        }
        synchronized (this.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ) {
            arrayList = new ArrayList(this.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ.keySet());
        }
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : arrayList) {
            if (this.ᲇᛲᛲᛳ && ᛸᛲᛱᛱ.ᛲᛲᛸᲈ) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.ᛸᛲᛵᲁ, null);
            }
            Iterator it = this.ᛶᛴᛵᲁ.iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.ᛸᛲᛵᲁ, (String) it.next());
            }
            Iterator it2 = this.ᲈᛵᲇᛶ.keySet().iterator();
            while (it2.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.ᛸᛲᛵᲁ, (String) it2.next());
            }
        }
    }

    public final boolean ᲈᛵᲇᛶ(Bundle bundle) {
        try {
            ᛸᛲᛱᛱ r1 = this.ᛸᛲᛵᲁ;
            ((ᛵᛶᛴᲁ) r1.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ).ᲇᛲᛲᛳ(bundle, r1.ᲈᛵᲇᛶ);
            return true;
        } catch (RemoteException e) {
            Log.e("RemotePreferences", "Failed to commit changes to framework", e);
            return false;
        }
    }
}

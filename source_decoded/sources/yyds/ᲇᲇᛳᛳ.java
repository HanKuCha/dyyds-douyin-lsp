package yyds;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲇᲇᛳᛳ {
    public Object ᛴᛱᛲᛵ;
    public boolean ᛶᛴᛵᲁ;
    public final Object ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public boolean ᲈᛵᲇᛶ;

    public ᲇᲇᛳᛳ(ᛶᲇᛱᛲ r1) {
        this.ᛸᛲᛵᲁ = r1;
        this.ᛶᛴᛵᲁ = true;
        this.ᛴᛱᛲᛵ = new HashMap();
    }

    public final void ᛲᛲᛸᲈ() {
        ArrayList parcelableArrayList;
        ᲁᲇᛷᲀ r0 = (ᲁᲇᛷᲀ) this.ᲇᛸᛵᛶ;
        if (ᲈᲀᛳᛷ.ᛵᛷᛶ(r0.getActivity())) {
            return;
        }
        ᲀᛱᛶ r1 = new ᲀᛱᛶ(this, (byte) 16);
        Bundle arguments = r0.getArguments();
        if (arguments == null) {
            parcelableArrayList = null;
        } else {
            parcelableArrayList = Build.VERSION.SDK_INT >= 33 ? arguments.getParcelableArrayList("request_permissions", ᲁᛱᛴᛵ.class) : arguments.getParcelableArrayList("request_permissions");
        }
        if (parcelableArrayList != null) {
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                ((ᲁᛱᛴᛵ) it.next()).getClass();
            }
        }
        Handler handler = ᛸᛳᛸᛴ.ᛶᛴᛵᲁ;
        ᛸᛳᛸᛴ.ᛶᛴᛵᲁ.postAtTime(r1, this.ᛸᛲᛵᲁ, SystemClock.uptimeMillis());
    }

    public final boolean ᛴᛱᛲᛵ() {
        ᲁᲈᛳᛸ();
        return ((ᛶᲇᛱᛲ) this.ᲇᛸᛵᛶ) != null;
    }

    public void ᛶᛲᲁᲀ(Activity activity, ArrayList arrayList, int i) {
        String[] strArr;
        if (arrayList.isEmpty()) {
            strArr = new String[0];
        } else {
            strArr = new String[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                strArr[i2] = ((ᲁᛱᛴᛵ) arrayList.get(i2)).ᲀᛵᛵᲁ();
            }
        }
        ᲁᲇᛷᲀ r2 = (ᲁᲇᛷᲀ) this.ᲇᛸᛵᛶ;
        try {
            r2.requestPermissions(strArr, i);
        } catch (Exception e) {
            e.printStackTrace();
            Activity activity2 = r2.getActivity();
            if (!(activity2 instanceof FragmentActivity) && !ᲈᲀᛳᛷ.ᛵᛷᛶ(activity2)) {
                try {
                    activity2.requestPermissions(strArr, i);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        ᲁᲈᛱᛷ.ᛶᛴᛵᲁ(arrayList);
    }

    public final void ᛶᛴᛵᲁ(ᛳᛵᛳᛷ r10, int i, ᛴᛶᛴᲀ r12) {
        HashMap map = (HashMap) this.ᛴᛱᛲᛵ;
        float f = i;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        while (true) {
            jFloatToRawIntBits = ᲈᛵᲇᛶ(r12, jFloatToRawIntBits);
            r12 = r12.ᛵᲇᛴᲇ;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12, ((ᛶᲇᛱᛲ) this.ᛸᛲᛵᲁ).ᛶᛲᲁᲀ())) {
                break;
            } else if (ᲇᛲᛲᛳ(r12).containsKey(r10)) {
                float f2 = ᛸᛲᛵᲁ(r12, r10);
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
            }
        }
        int iRound = Math.round(r10 instanceof ᛳᛵᛳᛷ ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        if (map.containsKey(r10)) {
            int iIntValue = ((Number) ᛲᲈᛴᛵ.ᛲᛲᛸᲈ(map, r10)).intValue();
            ᛳᛵᛳᛷ r13 = ᛳᛴᛷᛲ.ᛶᛴᛵᲁ;
            iRound = ((Number) r10.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(r10, Integer.valueOf(iRound));
    }

    public final void ᛷᲈᛸᲀ() {
        HashMap map = (HashMap) this.ᛴᛱᛲᛵ;
        map.clear();
        ᛶᲇᛱᛲ r1 = (ᛶᲇᛱᛲ) this.ᛸᛲᛵᲁ;
        r1.ᛵᲇᛴᲇ(new ᲁᛷᛸᲇ(this, (byte) 0));
        map.putAll(ᲇᛲᛲᛳ(r1.ᛶᛲᲁᲀ()));
        this.ᛶᛴᛵᲁ = false;
    }

    public abstract int ᛸᛲᛵᲁ(ᛴᛶᛴᲀ r1, ᛳᛵᛳᛷ r2);

    public void ᛸᛳᛱᛷ(int i) {
    }

    public void ᲀᛵᛵᲁ(int i) {
    }

    public final void ᲁᲈᛳᛸ() {
        ᲇᲇᛳᛳ r0;
        ᲇᲇᛳᛳ r1;
        boolean z = ᲇᛸᛵᛶ();
        ᛶᲇᛱᛲ r2 = (ᛶᲇᛱᛲ) this.ᛸᛲᛵᲁ;
        if (!z) {
            ᛶᲇᛱᛲ r3 = r2.ᛳᲈᲁᛲ();
            if (r3 == null) {
                return;
            }
            r2 = (ᛶᲇᛱᛲ) r3.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ;
            if (r2 == null || !r2.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ()) {
                ᛶᲇᛱᛲ r4 = (ᛶᲇᛱᛲ) this.ᲇᛸᛵᛶ;
                if (r4 == null || r4.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ()) {
                    return;
                }
                ᛶᲇᛱᛲ r5 = r4.ᛳᲈᲁᛲ();
                if (r5 != null && (r1 = r5.ᛶᛴᛵᲁ()) != null) {
                    r1.ᲁᲈᛳᛸ();
                }
                ᛶᲇᛱᛲ r6 = r4.ᛳᲈᲁᛲ();
                r2 = (r6 == null || (r0 = r6.ᛶᛴᛵᲁ()) == null) ? null : (ᛶᲇᛱᛲ) r0.ᲇᛸᛵᛶ;
            }
        }
        this.ᲇᛸᛵᛶ = r2;
    }

    public final void ᲁᲈᲁᛶ() {
        this.ᛶᛴᛵᲁ = true;
        ᛶᲇᛱᛲ r0 = (ᛶᲇᛱᛲ) this.ᛸᛲᛵᲁ;
        ᛶᲇᛱᛲ r1 = r0.ᛳᲈᲁᛲ();
        if (r1 == null) {
            return;
        }
        if (this.ᲈᛵᲇᛶ) {
            r0.ᲁᛱᲀᲈ();
        }
        if (this.ᲇᛲᛲᛳ) {
            r0.requestLayout();
        }
        r1.ᛶᛴᛵᲁ().ᲁᲈᲁᛶ();
    }

    public abstract Map ᲇᛲᛲᛳ(ᛴᛶᛴᲀ r1);

    public final boolean ᲇᛸᛵᛶ() {
        return this.ᲈᛵᲇᛶ || this.ᲇᛲᛲᛳ;
    }

    public abstract long ᲈᛵᲇᛶ(ᛴᛶᛴᲀ r1, long j);

    public ᲇᲇᛳᛳ(ᲁᲇᛷᲀ r2) {
        this.ᛸᛲᛵᲁ = new Object();
        this.ᲇᛸᛵᛶ = r2;
    }
}

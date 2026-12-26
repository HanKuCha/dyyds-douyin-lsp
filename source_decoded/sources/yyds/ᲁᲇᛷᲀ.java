package yyds;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᲇᛷᲀ extends Fragment implements ᛸᛷᲀᲇ {
    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ᲈᛵᲇᛶ().ᛸᛳᛱᛷ(i);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ᲇᲇᛳᛳ r2 = ᲈᛵᲇᛶ();
        ᛸᛳᛸᛴ.ᛶᛴᛵᲁ.removeCallbacksAndMessages(r2.ᛸᛲᛵᲁ);
        ᲇᛱᛳᛶ r0 = (ᲇᛱᛳᛶ) r2.ᛴᛱᛲᛵ;
        if (r0 != null) {
            ((ᛴᛳᛳᛵ) r0.ᛲᛲᛸᲈ).getClass();
            r2.ᛴᛱᛲᛵ = null;
        }
        if (r2.ᲇᛲᛲᛳ) {
            return;
        }
        Activity activity = ((ᲁᲇᛷᲀ) r2.ᲇᛸᛵᛶ).getActivity();
        if (ᲈᲀᛳᛷ.ᛵᛷᛶ(activity)) {
            return;
        }
        ᛵᛸᛸᲀ.ᛶᛴᛵᲁ(activity);
    }

    @Override // android.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        ᲈᛵᲇᛶ().ᲀᛵᛵᲁ(i);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        ArrayList parcelableArrayList;
        super.onResume();
        ᲇᲇᛳᛳ r5 = ᲈᛵᲇᛶ();
        ᲁᲇᛷᲀ r0 = (ᲁᲇᛷᲀ) r5.ᲇᛸᛵᛶ;
        if (!r5.ᛶᛴᛵᲁ) {
            r0.ᛶᛴᛵᲁ();
            return;
        }
        if (r5.ᲈᛵᲇᛶ) {
            return;
        }
        r5.ᲈᛵᲇᛶ = true;
        Activity activity = r0.getActivity();
        if (ᲈᲀᛳᛷ.ᛵᛷᛶ(activity)) {
            return;
        }
        Bundle arguments = r0.getArguments();
        int i = arguments == null ? 0 : arguments.getInt("request_code");
        if (i > 0) {
            Bundle arguments2 = r0.getArguments();
            if (arguments2 == null) {
                parcelableArrayList = null;
            } else {
                parcelableArrayList = Build.VERSION.SDK_INT >= 33 ? arguments2.getParcelableArrayList("request_permissions", ᲁᛱᛴᛵ.class) : arguments2.getParcelableArrayList("request_permissions");
            }
            if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                return;
            }
            r5.ᛶᛲᲁᲀ(activity, parcelableArrayList, i);
            ᲇᛱᛳᛶ r6 = (ᲇᛱᛳᛶ) r5.ᛴᛱᛲᛵ;
            if (r6 != null) {
                ((ᛴᛳᛳᛵ) r6.ᛲᛲᛸᲈ).getClass();
            }
        }
    }

    public final void ᛶᛴᛵᲁ() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().remove(this).commitAllowingStateLoss();
    }

    public abstract ᲇᲇᛳᛳ ᲈᛵᲇᛶ();
}

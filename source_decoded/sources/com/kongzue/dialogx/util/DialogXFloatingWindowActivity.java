package com.kongzue.dialogx.util;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class DialogXFloatingWindowActivity extends AppCompatActivity {
    public static WeakReference ᲁᲈᲁᛶ;

    @Override // android.app.Activity
    public final void finish() {
        WeakReference weakReference = ᲁᲈᲁᛶ;
        if (weakReference != null) {
            weakReference.clear();
        }
        ᲁᲈᲁᛶ = null;
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ᲁᲈᲁᛶ = new WeakReference(this);
        throw null;
    }
}

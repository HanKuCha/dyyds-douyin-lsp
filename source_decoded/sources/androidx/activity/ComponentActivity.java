package androidx.activity;

import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import yyds.ᛱᛵᲀᛸ;
import yyds.ᛱᛶᲀᲁ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛱᛷᛶ;
import yyds.ᛱᲀᛲᛶ;
import yyds.ᛱᲇᛵ;
import yyds.ᛳᲀᲈᛵ;
import yyds.ᛶᛱᛱᛶ;
import yyds.ᛶᛴᛶᛱ;
import yyds.ᛷᛵᲇᲁ;
import yyds.ᲀᛶᲇᲁ;
import yyds.ᲀᲇᛷᛶ;
import yyds.ᲁᛷᛸᛲ;
import yyds.ᲇᛱᛳᛶ;
import yyds.ᲇᛸᛲᛷ;
import yyds.ᲇᲇᲈᲀ;
import yyds.ᲇᲈᛱᲁ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements ᛷᛵᲇᲁ, ᲀᛶᲇᲁ, ᲇᲇᲈᲀ, ᛱᲀᛲᛶ {
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ᛴᛱᛲᛵ();
        getWindow().getDecorView();
        throw null;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        throw null;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        throw null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        throw null;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.ᛴᛱᛲᛵ = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            throw null;
        } finally {
            this.ᛴᛱᛲᛵ = false;
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        throw null;
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.ᛲᛲᛸᲈ = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            throw null;
        } finally {
            this.ᛲᛲᛸᲈ = false;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        throw null;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr);
        throw null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        return new ᛱᲇᛵ((byte) 23);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        throw null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        throw null;
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (ᲇᲈᛱᲁ.ᛶᛴᛵᲁ()) {
                ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            throw null;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        ᛴᛱᛲᛵ();
        getWindow().getDecorView();
        throw null;
    }

    public final void ᛴᛱᛲᛵ() {
        getWindow().getDecorView().setTag(1711867431, this);
        getWindow().getDecorView().setTag(1711867435, this);
        getWindow().getDecorView().setTag(1711867434, this);
        getWindow().getDecorView().setTag(1711867433, this);
        getWindow().getDecorView().setTag(1711866859, this);
    }

    @Override // yyds.ᛱᲀᛲᛶ
    public final ᲇᛸᛲᛷ ᛶᛴᛵᲁ() {
        return null;
    }

    @Override // yyds.ᛷᛵᲇᲁ
    public final ᛳᲀᲈᛵ ᛸᛲᛵᲁ() {
        if (getApplication() != null) {
            return null;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override // yyds.ᲀᛶᲇᲁ
    public final ᛶᛱᛱᛶ ᲇᛲᛲᛳ() {
        ᲁᛷᛸᛲ r0 = new ᲁᛷᛸᛲ(ᛶᛴᛶᛱ.ᲈᛵᲇᛶ);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = r0.ᛶᛴᛵᲁ;
        if (application != null) {
            linkedHashMap.put(ᛱᛷᛶ.ᲁᲈᲁᛶ, getApplication());
        }
        linkedHashMap.put(ᛱᛶᲀᲁ.ᲁᲈᲁᛶ, this);
        linkedHashMap.put(ᛱᛶᲀᲁ.ᛸᛳᛱᛷ, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(ᛱᛶᲀᲁ.ᲀᛵᛵᲁ, getIntent().getExtras());
        }
        return r0;
    }

    @Override // androidx.core.app.ComponentActivity, yyds.ᛴᛶᛲᛲ
    public final ᲀᲇᛷᛶ ᲇᛸᛵᛶ() {
        return null;
    }

    @Override // yyds.ᲇᲇᲈᲀ
    public final ᲇᛱᛳᛶ ᲈᛵᲇᛶ() {
        throw null;
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        ᛴᛱᛲᛵ();
        getWindow().getDecorView();
        throw null;
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ᛴᛱᛲᛵ();
        getWindow().getDecorView();
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (!this.ᛴᛱᛲᛵ) {
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (!this.ᛲᛲᛸᲈ) {
            throw null;
        }
    }
}

package yyds;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.view.ContextMenu;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛵᛱᛳ implements ComponentCallbacks, View.OnCreateContextMenuListener, ᛴᛶᛲᛲ, ᛷᛵᲇᲁ, ᲀᛶᲇᲁ, ᲇᲇᲈᲀ {
    public static final Object ᲇᲈᛱᛵ = new Object();
    public final ᛷᛲᛴᛵ ᛲᛴᲁᛷ;
    public ᲇᛱᛳᛶ ᛶᛲᲁᲀ;
    public final ᲀᲈᛳᛸ ᛷᲈᛸᲀ;
    public ᛸᲀᲈᛷ ᲀᛵᛵᲁ;
    public final ArrayList ᲁᛱᲇᛳ;
    public ᲀᲇᛷᛶ ᲁᲈᛳᛸ;
    public final int ᛴᛱᛲᛵ = -1;
    public final String ᛲᛲᛸᲈ = UUID.randomUUID().toString();
    public final ᲇᛴᲀᛲ ᲁᲈᲁᛶ = new ᲇᛴᲀᛲ((byte) 0);
    public final boolean ᛸᛳᛱᛷ = true;

    public ᛵᛵᛱᛳ() {
        new ᛵᲁᲈᲁ(this, (byte) 9);
        this.ᛷᲈᛸᲀ = ᲀᲈᛳᛸ.ᲀᛵᛵᲁ;
        new ᛷᛳᲀᛲ();
        this.ᲁᛱᲇᛳ = new ArrayList();
        this.ᛲᛴᲁᛷ = new ᛷᛲᛴᛵ((Object) this, (byte) 17);
        this.ᲁᲈᛳᛸ = new ᲀᲇᛷᛶ(this);
        this.ᛶᛲᲁᲀ = new ᲇᛱᛳᛶ(new ᲇᲀᛲᛱ(this, new ᛷᲀᛴᛱ(this, (byte) 23)), (byte) 15);
        ArrayList arrayList = this.ᲁᛱᲇᛳ;
        ᛷᛲᛴᛵ r1 = this.ᛲᛴᲁᛷ;
        if (arrayList.contains(r1)) {
            return;
        }
        if (this.ᛴᛱᛲᛵ < 0) {
            arrayList.add(r1);
            return;
        }
        ᛵᛵᛱᛳ r4 = (ᛵᛵᛱᛳ) r1.ᛲᛲᛸᲈ;
        ((ᲇᲀᛲᛱ) r4.ᛶᛲᲁᲀ.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ();
        ᲀᲈᛳᛸ r0 = r4.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ;
        if (r0 != ᲀᲈᛳᛸ.ᛲᛲᛸᲈ && r0 != ᲀᲈᛳᛸ.ᲁᲈᲁᛶ) {
            ᛶᲀᲁᛲ.ᲁᲈᛳᛸ("Failed to enable `SavedStateHandle` for `", r4, "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `", r0, "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.");
            return;
        }
        if (((ᲇᛱᛳᛶ) r4.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ).ᛱᛸᛷᛸ("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            ᲈᛵᛸᛱ r2 = new ᲈᛵᛸᛱ((ᲇᛱᛳᛶ) r4.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ, r4);
            ((ᲇᛱᛳᛶ) r4.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ).ᛶᛱᛸᛲ("androidx.lifecycle.internal.SavedStateHandlesProvider", r2);
            r4.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ(new ᛳᲈᛵᛴ(r2, (byte) 3));
        }
        r4.ᛶᛲᲁᲀ.ᲁᛳᛵᲀ(null);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final FragmentActivity getActivity() {
        return null;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            ᛶᲀᲁᛲ.ᛸᛳᛱᛷ(this, "Fragment ", " not attached to an activity.");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(")");
        return sb.toString();
    }

    public final ᲇᛴᲀᛲ ᛴᛱᛲᛵ() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // yyds.ᛷᛵᲇᲁ
    public final ᛳᲀᲈᛵ ᛸᛲᛵᲁ() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // yyds.ᲀᛶᲇᲁ
    public final ᛶᛱᛱᛶ ᲇᛲᛲᛳ() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Override // yyds.ᛴᛶᛲᛲ
    public final ᲀᲇᛷᛶ ᲇᛸᛵᛶ() {
        return this.ᲁᲈᛳᛸ;
    }

    @Override // yyds.ᲇᲇᲈᲀ
    public final ᲇᛱᛳᛶ ᲈᛵᲇᛶ() {
        return (ᲇᛱᛳᛶ) this.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ;
    }
}

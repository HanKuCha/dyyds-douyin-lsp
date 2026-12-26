package yyds;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛴᛴᛸ implements ActionMode.Callback {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public native /* synthetic */ ᛳᛴᛴᛸ(byte b);

    private final native void ᛶᛴᛵᲁ(ActionMode actionMode);

    private final native void ᲈᛵᲇᛶ(ActionMode actionMode);

    @Override // android.view.ActionMode.Callback
    public final native boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem);

    @Override // android.view.ActionMode.Callback
    public final native boolean onCreateActionMode(ActionMode actionMode, Menu menu);

    @Override // android.view.ActionMode.Callback
    public final native void onDestroyActionMode(ActionMode actionMode);

    @Override // android.view.ActionMode.Callback
    public final native boolean onPrepareActionMode(ActionMode actionMode, Menu menu);
}

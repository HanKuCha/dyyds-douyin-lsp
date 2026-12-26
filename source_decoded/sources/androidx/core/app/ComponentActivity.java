package androidx.core.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import java.util.WeakHashMap;
import yyds.ᛳᛴᛳᛵ;
import yyds.ᛳᛴᛶᛷ;
import yyds.ᛴᛶᛲᛲ;
import yyds.ᛴᲀᛴᲀ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᲀᲇᛷᛶ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ComponentActivity extends Activity implements ᛴᛶᛲᛲ, ᛴᲀᛴᲀ {
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = ᛳᛴᛶᛷ.ᛴᛱᛲᛵ;
        ᛳᛴᛳᛵ.ᲈᛵᲇᛶ(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        throw null;
    }

    public ᲀᲇᛷᛶ ᲇᛸᛵᛶ() {
        return null;
    }
}

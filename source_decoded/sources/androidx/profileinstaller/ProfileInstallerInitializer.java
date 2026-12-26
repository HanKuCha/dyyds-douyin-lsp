package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import yyds.ᛴᲇᛶᲀ;
import yyds.ᛶᛸᲇᲈ;
import yyds.ᲁᛷᛱᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ProfileInstallerInitializer implements ᛶᛸᲇᲈ {
    @Override // yyds.ᛶᛸᲇᲈ
    public final List ᛶᛴᛵᲁ() {
        return Collections.EMPTY_LIST;
    }

    @Override // yyds.ᛶᛸᲇᲈ
    public final Object ᲈᛵᲇᛶ(Context context) {
        Choreographer.getInstance().postFrameCallback(new ᛴᲇᛶᲀ(this, context.getApplicationContext()));
        return new ᲁᛷᛱᲀ((byte) 12);
    }
}

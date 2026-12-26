package yyds;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛷᛵᛴ extends InputConnectionWrapper {
    public final /* synthetic */ ᛵᛱᛵ ᛶᛴᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛷᛵᛴ(InputConnection inputConnection, ᛵᛱᛵ r2) {
        super(inputConnection, false);
        this.ᛶᛴᛵᲁ = r2;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        ᛱᲁᲁᛷ r4;
        ᛶᲀᛸᛱ r0 = inputContentInfo == null ? null : new ᛶᲀᛸᛱ((Object) new ᛷᛲᛴᛵ((Object) inputContentInfo, (byte) 22), (byte) 21);
        ᲇᛶᛵᛴ r1 = (ᲇᛶᛵᛴ) this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
        if ((i & 1) != 0) {
            try {
                ((InputContentInfo) ((ᛷᛲᛴᛵ) r0.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ).requestPermission();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((ᛷᛲᛴᛵ) r0.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ;
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
            }
        } else {
            bundle2 = bundle;
        }
        InputContentInfo inputContentInfo3 = (InputContentInfo) ((ᛷᛲᛴᛵ) r0.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ;
        ClipData clipData = new ClipData(inputContentInfo3.getDescription(), new ClipData.Item(inputContentInfo3.getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            r4 = new ᛲᛷᲁᲈ(clipData, 2);
        } else {
            ᛷᛵᛸ r5 = new ᛷᛵᛸ();
            r5.ᲈᛵᲇᛶ = clipData;
            r5.ᲇᛲᛲᛳ = (byte) 2;
            r4 = r5;
        }
        r4.ᛸᛲᛵᲁ(inputContentInfo3.getLinkUri());
        r4.setExtras(bundle2);
        if (ᛶᛷᛶᛵ.ᲇᛲᛲᛳ(r1, r4.build()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}

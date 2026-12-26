package yyds;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᛷᲈ {
    public ᛲᛵᛳᲈ[] ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ = false;
    public final Executor ᛶᛴᛵᲁ;
    public final File ᛸᛲᛵᲁ;
    public byte[] ᲁᲈᲁᛶ;
    public final byte[] ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final ᛳᛶᛲᛱ ᲈᛵᲇᛶ;

    public ᛴᲈᛷᲈ(AssetManager assetManager, Executor executor, ᛳᛶᛲᛱ r3, String str, File file) {
        this.ᛶᛴᛵᲁ = executor;
        this.ᲈᛵᲇᛶ = r3;
        this.ᲇᛸᛵᛶ = str;
        this.ᛸᛲᛵᲁ = file;
        int i = Build.VERSION.SDK_INT;
        this.ᲇᛲᛲᛳ = i >= 31 ? ᛷᛵᛷᛳ.ᲇᛲᛲᛳ : i != 30 ? null : ᛷᛵᛷᛳ.ᛸᛲᛵᲁ;
    }

    public final FileInputStream ᛶᛴᛵᲁ(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.ᲈᛵᲇᛶ.ᲁᲈᛳᛸ();
            return null;
        }
    }

    public final void ᲈᛵᲇᛶ(final int i, final Serializable serializable) {
        this.ᛶᛴᛵᲁ.execute(new Runnable() { // from class: yyds.ᲈᲀᛷᛷ
            @Override // java.lang.Runnable
            public final void run() {
                this.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ(i, serializable);
            }
        });
    }
}

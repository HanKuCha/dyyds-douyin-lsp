package yyds;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᲈᛳ implements ᛴᛴᲁᛲ {
    public final AssetManager ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᛸᛳᛱᛷ;
    public Object ᲁᲈᲁᛶ;

    public ᲈᛸᲈᛳ(AssetManager assetManager, String str, byte b) {
        this.ᛸᛳᛱᛷ = b;
        this.ᛲᛲᛸᲈ = assetManager;
        this.ᛴᛱᛲᛵ = str;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        switch (this.ᛸᛳᛱᛷ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r3, ᲁᛴᲁᛱ r4) {
        Object objOpenFd;
        try {
            AssetManager assetManager = this.ᛲᛲᛸᲈ;
            String str = this.ᛴᛱᛲᛵ;
            switch (this.ᛸᛳᛱᛷ) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    objOpenFd = assetManager.openFd(str);
                    break;
                default:
                    objOpenFd = assetManager.open(str);
                    break;
            }
            this.ᲁᲈᲁᛶ = objOpenFd;
            r4.ᛴᛱᛲᛵ(objOpenFd);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            r4.ᲇᛲᛲᛳ(e);
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        return 1;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        Object obj = this.ᲁᲈᲁᛶ;
        if (obj == null) {
            return;
        }
        try {
            switch (this.ᛸᛳᛱᛷ) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    ((AssetFileDescriptor) obj).close();
                    break;
                default:
                    ((InputStream) obj).close();
                    break;
            }
        } catch (IOException unused) {
        }
    }
}

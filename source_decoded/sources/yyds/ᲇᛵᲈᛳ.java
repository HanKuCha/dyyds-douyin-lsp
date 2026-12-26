package yyds;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᲈᛳ implements ᛴᛴᲁᛲ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᛵᲈᛳ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    private final void ᛲᛲᛸᲈ() {
    }

    private final void ᛴᛱᛲᛵ() {
    }

    private final void ᲁᲈᲁᛶ() {
    }

    private final void ᲇᛲᛲᛳ() {
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
        byte b = this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ByteBuffer.class;
            default:
                return this.ᛲᛲᛸᲈ.getClass();
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r2, ᲁᛴᲁᛱ r3) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                try {
                    r3.ᛴᛱᛲᛵ(ᛲᛱᛱᲀ.ᛶᛴᛵᲁ((File) obj));
                } catch (IOException e) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                    }
                    r3.ᲇᛲᛲᛳ(e);
                    return;
                }
                break;
            default:
                r3.ᛴᛱᛲᛵ(obj);
                break;
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        return 1;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
    }
}

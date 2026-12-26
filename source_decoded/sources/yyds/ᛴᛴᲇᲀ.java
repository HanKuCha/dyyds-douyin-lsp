package yyds;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᲇᲀ implements Callable {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ int ᛸᛲᛵᲁ;
    public final /* synthetic */ Context ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲇᛸᛵᛶ;
    public final /* synthetic */ String ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛴᲇᲀ(String str, Context context, Object obj, int i, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = context;
        this.ᲇᛸᛵᛶ = obj;
        this.ᛸᛲᛵᲁ = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.ᛶᛴᛵᲁ;
        int i = this.ᛸᛲᛵᲁ;
        Object obj = this.ᲇᛸᛵᛶ;
        Context context = this.ᲇᛲᛲᛳ;
        String str = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛱᛵᛴᛳ.ᲈᛵᲇᛶ(str, context, List.of((ᲈᛵᛱᛷ) obj), i);
            default:
                try {
                    return ᛱᛵᛴᛳ.ᲈᛵᲇᛶ(str, context, (ArrayList) obj, i);
                } catch (Throwable unused) {
                    return new ᛸᛶᲈᛲ(-3);
                }
        }
    }
}

package yyds;

import android.widget.ImageView;
import com.android.NativeUtil;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛶᛱ implements ᛴᛵᛳᛸ {
    public final /* synthetic */ long ᛲᛲᛸᲈ;
    public final /* synthetic */ ImageView ᛴᛱᛲᛵ;
    public final /* synthetic */ String ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛸᛴᛵᲈ ᛸᛲᛵᲁ;
    public final /* synthetic */ byte ᲁᲈᲁᛶ;
    public final /* synthetic */ int ᲇᛲᛲᛳ;
    public final /* synthetic */ ᛷᲈᛳᛸ ᲇᛸᛵᛶ;
    public final /* synthetic */ ᛵᛲᛸᛶ ᲈᛵᲇᛶ;

    static {
        NativeUtil.classesInit0(70);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ᲇᛲᛶᛱ(String str, ᛵᛲᛸᛶ r2, int i, ᛸᛴᛵᲈ r4, ᛷᲈᛳᛸ r5, ImageView imageView, long j, int i2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = imageView;
        this.ᛲᛲᛸᲈ = j;
        this.ᲁᲈᲁᛶ = i2;
    }

    @Override // yyds.ᛴᛵᛳᛸ
    public final native void ᲇᛲᛲᛳ(ᛳᲈᲇᛶ r1);

    @Override // yyds.ᛴᛵᛳᛸ
    public final native boolean ᲈᛵᲇᛶ(Object obj);
}

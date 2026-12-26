package yyds;

import com.android.NativeUtil;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲀᛴᛵᲇ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ boolean ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(270);
    }

    public /* synthetic */ ᲀᛴᛵᲇ(ᛸᛵᛳᛳ r2, boolean z, ᛱᲀᛴᛵ r4) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = z;
        this.ᛸᛳᛱᛷ = r4;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final native Object ᲁᲈᲁᛶ(Object obj);

    public /* synthetic */ ᲀᛴᛵᲇ(boolean z, Field field, Field field2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = field;
        this.ᛸᛳᛱᛷ = field2;
    }
}

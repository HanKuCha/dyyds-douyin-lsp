package yyds;

import android.content.Context;
import android.os.Environment;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᛳᛸᛲ implements View.OnLongClickListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲇᛲᛲᛳ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛷᛳᛸᛲ(Object obj, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r7v3 */
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Object obj;
        byte b = this.ᛶᛴᛵᲁ;
        int i = 0;
        ?? weakReference = 0;
        obj = null;
        Object obj2 = null;
        Object obj3 = this.ᲇᛲᛲᛳ;
        Object obj4 = this.ᲈᛵᲇᛶ;
        byte b2 = 1;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String str = (String) obj4;
                ᲁᛸᛲᛶ r8 = (ᲁᛸᛲᛶ) obj3;
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109066944253952L) + str;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str2.length() != 0) {
                    int length = str2.length();
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str2.substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                ᛱᲇᛵ r13 = ᛱᲇᛵ.ᛲᛲᛸᲈ;
                Context context = r8.ᲇᛸᛵᛶ.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109097009025024L);
                r13.ᛲᛲᛸᲈ(context, str, null);
                return true;
            case 1:
                WeakReference weakReference2 = (WeakReference) obj4;
                WeakReference weakReference3 = (WeakReference) obj3;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!ᛷᛸᛵᛴ.ᲁᛵᛵᛶ()) {
                    return false;
                }
                ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                try {
                    Field field = (Field) ᛳᛵᛵᛵ.ᛶᛲᲁᲀ.getValue();
                    if (field != null) {
                        if (weakReference2 != null && (obj = weakReference2.get()) != null) {
                            obj2 = field.get(obj);
                        }
                        if (obj2 == null) {
                            throw new IllegalArgumentException(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1005357899452416L).toString());
                        }
                        weakReference = new WeakReference(obj2);
                    }
                    File externalFilesDir = view.getContext().getExternalFilesDir(Environment.DIRECTORY_MUSIC);
                    Context context2 = view.getContext();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1005400849125376L);
                    String absolutePath = externalFilesDir.getAbsolutePath();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1005469568602112L);
                    ᛴᛳᛳᛵ.ᛶᛷᛷᛶ(context2, absolutePath, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1005559762915328L), new ᛸᛲᛶᛷ(weakReference, view, weakReference3, weakReference2), 1);
                } catch (Exception e) {
                    String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1005581237751808L) + e;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1005624187424768L) + e.getMessage());
                }
                return true;
            case 2:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛷᲁᲇᛱ((Message) obj3, weakReference, b2));
                Object obj5 = ((ᲀᛶᲀᛶ) obj4).ᛶᛴᛵᲁ;
                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1260285683306496L);
                Object[] objArr = new Object[0];
                if (obj5 != null) {
                    try {
                        int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r12 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj5);
                        ((ᛷᛵᲁᛶ) r12.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r14 = r12.ᛳᲈᲁᛲ();
                        r14.ᛸᛲᛵᲁ();
                        r14.ᲈᛵᲇᛶ = str4;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r15 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r14.ᛶᛴᛵᲁ());
                        if (r15 != null) {
                            r15.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        }
                    } catch (Exception e2) {
                        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1260320043044864L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e2);
                    }
                    break;
                }
                return true;
            case 3:
                ᛱᲇᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ((Context) obj3, ((ᲈᛶᛶᛱ) obj4).ᛷᲈᛸᲀ(), null);
                return true;
            case 4:
                ᛳᛵᛳ r9 = (ᛳᛵᛳ) obj3;
                ᲀᛸᲁᛱ r16 = ((ᛳᲇᲁᛱ) obj4).ᛴᛱᛲᛵ;
                if (r16 != null) {
                    r16.ᲁᲈᲁᛶ(r9);
                }
                return r16 != null;
            case 5:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛶᛴᛷᲀ((Aweme) obj4, (Context) obj3, weakReference, (byte) 6));
                return true;
            default:
                ((ᛳᛲᛸᛳ) obj4).ᛸᛲᛵᲁ.ᲁᲈᲁᛶ((ᛲᲁᛶᛱ) obj3);
                return true;
        }
    }
}

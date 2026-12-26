package yyds;

import android.content.Context;
import android.os.Environment;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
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
                String str2 = "长按目录: " + str;
                if (str2.length() != 0) {
                    int length = str2.length();
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = str2.substring(i, i2);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                ᛱᲇᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(r8.ᲇᛸᛵᛶ.getContext(), str, null);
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
                            throw new IllegalArgumentException("当前评论面板未就绪".toString());
                        }
                        weakReference = new WeakReference(obj2);
                    }
                    ᛴᛳᛳᛵ.ᛶᛷᛷᛶ(view.getContext(), view.getContext().getExternalFilesDir(Environment.DIRECTORY_MUSIC).getAbsolutePath(), "选择音频", new ᛸᛲᛶᛷ(weakReference, view, weakReference3, weakReference2), 1);
                } catch (Exception e) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("评论语音入口长按 " + e, e);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ("打开失败 " + e.getMessage());
                }
                return true;
            case 2:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛷᲁᲇᛱ((Message) obj3, weakReference, b2));
                Object obj5 = ((ᲀᛶᲀᛶ) obj4).ᛶᛴᛵᲁ;
                Object[] objArr = new Object[0];
                if (obj5 != null) {
                    try {
                        int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r12 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj5);
                        ((ᛷᛵᲁᛶ) r12.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r13 = r12.ᛳᲈᲁᛲ();
                        r13.ᛸᛲᛵᲁ();
                        r13.ᲈᛵᲇᛶ = "dismiss";
                        ᛴᛳᲁᛳ r14 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᛶᛴᛵᲁ());
                        if (r14 != null) {
                            r14.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        }
                    } catch (Exception e2) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e2);
                    }
                    break;
                }
                return true;
            case 3:
                ᛱᲇᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ((Context) obj3, ((ᲈᛶᛶᛱ) obj4).ᛷᲈᛸᲀ(), null);
                return true;
            case 4:
                ᛳᛵᛳ r9 = (ᛳᛵᛳ) obj3;
                ᲀᛸᲁᛱ r15 = ((ᛳᲇᲁᛱ) obj4).ᛴᛱᛲᛵ;
                if (r15 != null) {
                    r15.ᲁᲈᲁᛶ(r9);
                }
                return r15 != null;
            case 5:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛶᛴᛷᲀ((Aweme) obj4, (Context) obj3, weakReference, (byte) 6));
                return true;
            default:
                ((ᛳᛲᛸᛳ) obj4).ᛸᛲᛵᲁ.ᲁᲈᲁᛶ((ᛲᲁᛶᛱ) obj3);
                return true;
        }
    }
}

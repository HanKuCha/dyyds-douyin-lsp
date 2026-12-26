package yyds;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.io.File;
import java.util.Collections;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᲀᛳᛶ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᲀᛳᛶ(ᲀᛶᲀᛶ r1, Dialog dialog, Object obj) {
        this.ᛴᛱᛲᛵ = (byte) 10;
        this.ᛲᛲᛸᲈ = dialog;
        this.ᲁᲈᲁᛶ = obj;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        byte b = 2;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲇᛱᲁ r0 = (ᲈᲇᛱᲁ) this.ᛲᛲᛸᲈ;
                ᛶᲀᛳᛲ r9 = (ᛶᲀᛳᛲ) this.ᲁᲈᲁᛶ;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ᛸᛳᛶᲁ r11 = ᛸᛳᛶᲁ.ᛶᛴᛵᲁ;
                String str = ((ᲇᛸᛵᛶ) obj).ᛶᛴᛵᲁ;
                r11.getClass();
                synchronized (ᛸᛳᛶᲁ.ᛴᛱᛲᛵ) {
                    ᛸᛲᛵᲁ r1 = (ᛸᛲᛵᲁ) ᛸᛳᛶᲁ.ᲈᛵᲇᛶ().get(str);
                    if (r1 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(ᛸᛳᛶᲁ.ᲈᛵᲇᛶ());
                        linkedHashMap.put(str, ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r1, null, zBooleanValue, System.currentTimeMillis(), 7));
                        ᛸᛳᛶᲁ.ᲀᛵᛵᲁ(linkedHashMap);
                    }
                }
                Object obj5 = r9.ᛴᛱᛲᛵ;
                ᲈᲀᛳᛷ.ᛸᛴᲈᛳ(r0, obj5 == null ? null : (ᛸᛳᛱᛷ) obj5);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(zBooleanValue ? -374882470203392L : -374951189680128L));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᲁᲇᲀᲀ r10 = (ᲁᲇᲀᲀ) obj;
                ᛴᲁᛸᛵ r12 = (ᛴᲁᛸᛵ) obj2;
                return ((ᲁᛱᲈᛷ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ(r10, r10.ᲇᲀᛴᛸ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, new ᲁᛷᛷᛴ(-431986394, true, new ᛲᲀᛳᛶ((ᲁᛷᛷᛴ) this.ᲁᲈᲁᛶ, new ᛳᲁᛸᛳ(r10, r12.ᛶᛴᛵᲁ), b))), r12.ᛶᛴᛵᲁ);
            case 2:
                ᲁᛷᛷᛴ r2 = (ᲁᛷᛷᛴ) this.ᛲᛲᛸᲈ;
                ᛳᲁᛸᛳ r13 = (ᛳᲁᛸᛳ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r14 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (r14.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r2.ᲇᛸᛵᛶ(r13, r14, 0);
                } else {
                    r14.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 3:
                ᛶᲁᛵᛸ r3 = (ᛶᲁᛵᛸ) this.ᛲᛲᛸᲈ;
                ᲁᛷᛷᛴ r15 = (ᲁᛷᛷᛴ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r16 = (ᛶᲁᲀᲁ) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (r16.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ᲇᛶᛵᲁ r17 = ᛶᛴᲀᲀ.ᛶᛴᛵᲁ(ᛳᛲᛵᲁ.ᲇᛲᛲᛳ, ᛶᲀᲇᛶ.ᲁᛵᲀᛵ, r16, 54);
                    int iHashCode = Long.hashCode(r16.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r4 = r16.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r5 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r16, r3);
                    ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                    ᛸᛴᲁᛱ r6 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                    r16.ᛷᲇᛲᛷ();
                    if (r16.ᛸᛲᲁᲀ) {
                        r16.ᛷᲈᛸᲀ(r6);
                    } else {
                        r16.ᛳᛵᲀᛶ();
                    }
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r17, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r16);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r4, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r16);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r16);
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r16, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r5, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r16);
                    r15.ᲇᛸᛵᛶ(ᲇᛴᛲᛱ.ᛶᛴᛵᲁ, r16, 6);
                    r16.ᲇᲈᛱᛵ(true);
                } else {
                    r16.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 4:
                ((Integer) obj2).getClass();
                ᲈᛳᛷᛷ.ᛶᛴᛵᲁ((ᛶᲁᛵᛸ) this.ᛲᛲᛸᲈ, (ᲀᛸᲁᛱ) this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(7));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 5:
                String str2 = (String) this.ᛲᛲᛸᲈ;
                ᲀᛲᲁᛸ r18 = (ᲀᛲᲁᛸ) this.ᲁᲈᲁᛶ;
                File file = (File) obj;
                Dialog dialog = (Dialog) obj2;
                try {
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ("selected file: " + file.getAbsolutePath() + " audio file: " + str2);
                    File file2 = new File(str2);
                    ᲁᲇᲈᛷ.ᲇᛵᲀᛷ(file, file2);
                    ᲀᛵᛴᛶ.ᲁᲈᛳᛸ("替换语音 " + file2);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("替换成功");
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ(r18);
                    dialog.dismiss();
                    break;
                } catch (Exception e) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("AudioUI Exception " + e, e);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ("替换失败 " + e.getMessage());
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 6:
                ᛸᛳᛱᛸ r7 = (ᛸᛳᛱᛸ) this.ᛲᛲᛸᲈ;
                View view = (View) this.ᲁᲈᲁᛶ;
                File file3 = (File) obj;
                ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ((Dialog) obj2).dismiss();
                try {
                    r7.ᲁᛳᛵᲀ(view.getContext(), file3);
                    obj3 = r8;
                } catch (Throwable th) {
                    obj3 = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                if (th2 != null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("直接发送聊天语音失败 " + th2, th2);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ("发送失败 " + th2.getMessage());
                }
                return r8;
            case 7:
                ((Integer) obj2).getClass();
                ᛷᛵᛷᛳ.ᛶᛴᛵᲁ((ᛱᛶᛷᛳ) this.ᛲᛲᛸᲈ, (ᲁᛷᛷᛴ) this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(57));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 8:
                ᲈᲁᛴᛳ r19 = (ᲈᲁᛴᛳ) this.ᛲᛲᛸᲈ;
                ᛱᛵᲇᛱ r20 = (ᛱᛵᲇᛱ) this.ᲁᲈᲁᛶ;
                int iIntValue3 = ((Integer) obj).intValue();
                if (obj2 instanceof ᛸᛱᛲᲁ) {
                    ((ᛵᲈᛴᛳ) r19.ᛷᲈᛸᲀ).ᲈᛵᲇᛶ((ᛸᛱᛲᲁ) obj2);
                } else if (!(obj2 instanceof ᛷᛱᛶᲇ)) {
                    if (obj2 instanceof ᛷᲇᛸᛲ) {
                        ᲈᛳᛷᛷ.ᲁᛵᛵᛶ(r20, iIntValue3, obj2);
                        r19.ᛸᛲᛵᲁ((ᛷᲇᛸᛲ) obj2);
                    } else if (obj2 instanceof ᛸᛳᲇᲇ) {
                        ᲈᛳᛷᛷ.ᲁᛵᛵᛶ(r20, iIntValue3, obj2);
                        ((ᛸᛳᲇᲇ) obj2).ᲇᛲᛲᛳ();
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 9:
                ᲁᛷᛷᛴ r21 = (ᲁᛷᛷᛴ) this.ᛲᛲᛸᲈ;
                ᛸᛱᛵᛲ r22 = (ᛸᛱᛵᛲ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r110 = (ᛶᲁᲀᲁ) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (r110.ᛶᛵ(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    r21.ᲇᛸᛵᛶ(r22, r110, 0);
                } else {
                    r110.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                Dialog dialog2 = (Dialog) this.ᛲᛲᛸᲈ;
                Object obj6 = this.ᲁᲈᲁᛶ;
                Context context = (Context) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                try {
                    obj4 = ᲁᛵᛵᲈ.ᛲᛲᛸᲈ.ᛶᲈᛸ(obj6);
                    break;
                } catch (Throwable th3) {
                    obj4 = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                if (th4 != null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("读取直播间信息失败", th4);
                }
                Throwable th5 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                if (th5 != null) {
                    String message = th5.getMessage();
                    if (message == null) {
                        message = th5.getClass().getName();
                    }
                    obj4 = new ᛶᛷᛶᛸ("直播间信息", "读取失败", Collections.singletonList(new ᛳᛱᛴᛸ("错误", Collections.singletonList(new ᲇᲀᛶᛲ("原因", message)))), "");
                }
                ᛶᛷᛶᛸ r23 = (ᛶᛷᛶᛸ) obj4;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                new Handler(Looper.getMainLooper()).post(new ᲀᛲᛳᲁ(context, r23, zBooleanValue2));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 11:
                ᲁᛷᛷᛴ r24 = (ᲁᛷᛷᛴ) this.ᛲᛲᛸᲈ;
                ᛳᛱᛵᲀ r25 = (ᛳᛱᛵᲀ) this.ᲁᲈᲁᛶ;
                ᛶᲁᲀᲁ r111 = (ᛶᲁᲀᲁ) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (r111.ᛶᛵ(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ᲇᛲᲁᛸ r112 = ᲇᛲᲁᛸ.ᛶᛴᛵᲁ;
                    ᲁᛱᲈᛷ r26 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(ᛶᲀᲇᛶ.ᛸᛳᛱᛷ, false);
                    int iHashCode2 = Long.hashCode(r111.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r27 = r111.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r113 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r111, r112);
                    ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                    ᛸᛴᲁᛱ r28 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                    r111.ᛷᲇᛲᛷ();
                    if (r111.ᛸᛲᲁᲀ) {
                        r111.ᛷᲈᛸᲀ(r28);
                    } else {
                        r111.ᛳᛵᲀᛶ();
                    }
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r26, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r111);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r27, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r111);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode2), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r111);
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r111, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r113, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r111);
                    r24.ᲇᛸᛵᛶ(r25, r111, 6);
                    r111.ᲇᲈᛱᛵ(true);
                } else {
                    r111.ᛶᛱᛸᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 12:
                ((Integer) obj2).getClass();
                ((ᲀᛳᛶᲁ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(1));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            default:
                ᛶᲀᛳᛲ r29 = (ᛶᲀᛳᛲ) this.ᲁᲈᲁᛶ;
                ᛶᲈᲇᛸ r30 = (ᛶᲈᲇᛸ) this.ᛲᛲᛸᲈ;
                String str3 = (String) obj2;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r29.ᛴᛱᛲᛵ, (String) obj)) {
                    r29.ᛴᛱᛲᛵ = str3;
                }
                r30.ᲈᛵᲇᛶ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }

    public /* synthetic */ ᛲᲀᛳᛶ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public /* synthetic */ ᛲᲀᛳᛶ(byte b, int i, Object obj, Object obj2) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public /* synthetic */ ᛲᲀᛳᛶ(ᛶᲀᛳᛲ r2, ᛶᲈᲇᛸ r3) {
        this.ᛴᛱᛲᛵ = (byte) 13;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = r3;
    }
}

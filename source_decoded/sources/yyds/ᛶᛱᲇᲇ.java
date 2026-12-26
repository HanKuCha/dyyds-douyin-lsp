package yyds;

import android.content.Context;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛱᲇᲇ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛶᛱᲇᲇ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        ᛶᛴᛶᛵ r7;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj3 = this.ᛸᛳᛱᛷ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        Object obj5 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛴᛶᛵ r0 = (ᛶᛴᛶᛵ) obj5;
                ᛶᛴᛶᛵ r8 = (ᛶᛴᛶᛵ) obj4;
                ᛶᛴᛶᛵ r6 = (ᛶᛴᛶᛵ) obj3;
                ᛶᲁᲀᲁ r1 = (ᛶᲁᲀᲁ) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!r1.ᛶᛵ(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r1.ᛶᛱᛸᛲ();
                } else {
                    ᛵᛲᲁᲈ r11 = ᛷᛴᛱᲀ.ᛸᛲᛵᲁ;
                    ᛸᲈᛲᛶ r9 = ᛸᲁᛵᲈ.ᛶᛴᛵᲁ;
                    ᛵᛲᛷ r10 = ᛱᲁᛵᛷ.ᛶᛴᛵᲁ(new ᲈᛳᛵᛱ(16.0f, new ᛱᛶᲁᛸ((byte) 0)), r1, 0);
                    int iHashCode = Long.hashCode(r1.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r12 = r1.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r13 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r1, r11);
                    ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
                    ᛸᛴᲁᛱ r14 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165073317793792L);
                    r1.ᛷᲇᛲᛷ();
                    if (r1.ᛸᛲᲁᲀ) {
                        r1.ᛷᲈᛸᲀ(r14);
                    } else {
                        r1.ᛳᛵᲀᛶ();
                    }
                    ᛷᛴᛸᛳ r15 = ᛲᛵᛶᲇ.ᲇᛸᛵᛶ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r10, r15, r1);
                    ᛷᛴᛸᛳ r16 = ᛲᛵᛶᲇ.ᛸᛲᛵᲁ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r12, r16, r1);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ᛷᛴᛸᛳ r17 = ᛲᛵᛶᲇ.ᛴᛱᛲᛵ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(numValueOf, r17, r1);
                    ᲀᛷᛱᲁ r18 = ᛲᛵᛶᲇ.ᛲᛲᛸᲈ;
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r1, r18);
                    ᛷᛴᛸᛳ r2 = ᛲᛵᛶᲇ.ᲇᛲᛲᛳ;
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r13, r2, r1);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165425505112064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165545764196352L);
                    long j = ((ᲀᛷᛳᲇ) r0.getValue()).ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-165842116939776L);
                    boolean z = r1.ᛴᛱᛲᛵ(r0);
                    Object obj6 = r1.ᛶᛲᲈᲈ();
                    ᛴᛶᛲᲀ r19 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
                    if (z || obj6 == r19) {
                        obj6 = new ᲈᛲᛸᲇ(r0, (byte) 2);
                        r1.ᲇᛴᲈᲈ(obj6);
                    }
                    ᛳᲁᛲᲁ.ᛶᛴᛵᲁ(j, (ᲀᛸᲁᛱ) obj6, r11, 0, 0, false, false, 0.0f, 0.0f, r1, 384);
                    ᲇᛶᛵᲁ r20 = ᛶᛴᲀᲀ.ᛶᛴᛵᲁ(new ᲈᛳᛵᛱ(16.0f, new ᛱᛶᲁᛸ((byte) 0)), ᛶᲀᲇᛶ.ᛸᛳᛶᲁ, r1, 0);
                    int iHashCode2 = Long.hashCode(r1.ᛶᛷᛷᛶ);
                    ᲁᲁᛶ r110 = r1.ᲁᲈᛳᛸ();
                    ᛶᲁᛵᛸ r111 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r1, r11);
                    r1.ᛷᲇᛲᛷ();
                    if (r1.ᛸᛲᲁᲀ) {
                        r1.ᛷᲈᛸᲀ(r14);
                    } else {
                        r1.ᛳᛵᲀᛶ();
                    }
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r20, r15, r1);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r110, r16, r1);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode2), r17, r1);
                    ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r1, r18);
                    ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r111, r2, r1);
                    ᛶᲁᛵᛸ r112 = ᲇᛴᛲᛱ.ᛶᛴᛵᲁ();
                    Object obj7 = r1.ᛶᛲᲈᲈ();
                    if (obj7 == r19) {
                        r7 = r8;
                        obj7 = new ᛷᛶᛴᛶ(r7, (byte) 4);
                        r1.ᲇᛴᲈᲈ(obj7);
                    } else {
                        r7 = r8;
                    }
                    ᛱᛵᲀᛸ.ᛴᛱᛲᛵ("取消", (ᛷᛲᲁᛶ) obj7, r112, false, 0.0f, 0.0f, 0.0f, null, null, null, r1, 54);
                    boolean z2 = r1.ᛴᛱᛲᛵ(r0);
                    Object obj8 = r1.ᛶᛲᲈᲈ();
                    if (z2 || obj8 == r19) {
                        obj8 = new ᛱᛴᛴᛵ(r0, r6, r7, (byte) 7);
                        r1.ᲇᛴᲈᲈ(obj8);
                    }
                    ᛷᛲᲁᛶ r3 = (ᛷᛲᲁᛶ) obj8;
                    ᛶᲁᛵᛸ r21 = ᲇᛴᛲᛱ.ᛶᛴᛵᲁ();
                    ᲈᲈᲀ r4 = ᛶᛶᛷᛶ.ᛶᛴᛵᲁ;
                    long j2 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᛶᛴᛵᲁ.getValue()).ᛶᛴᛵᲁ;
                    long j3 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᛷᲈᛸᲀ.getValue()).ᛶᛴᛵᲁ;
                    long j4 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᲈᛵᲇᛶ.getValue()).ᛶᛴᛵᲁ;
                    long j5 = ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r1.ᲀᛵᛵᲁ(r4)).ᲁᲈᛳᛸ.getValue()).ᛶᛴᛵᲁ;
                    boolean z3 = r1.ᲇᛸᛵᛶ(j2) | r1.ᲇᛸᛵᛶ(j3) | r1.ᲇᛸᛵᛶ(j4) | r1.ᲇᛸᛵᛶ(j5);
                    Object obj9 = r1.ᛶᛲᲈᲈ();
                    if (z3 || obj9 == r19) {
                        ᛳᲇᛲᛴ r113 = new ᛳᲇᛲᛴ(j2, j3, j4, j5);
                        r1.ᲇᛴᲈᲈ(r113);
                        obj9 = r113;
                    }
                    ᛱᛵᲀᛸ.ᛶᛴᛵᲁ(r3, r21, false, 0.0f, 0.0f, 0.0f, (ᛳᲇᛲᛴ) obj9, null, null, ᛷᛵᛷᛳ.ᛶᛴᛵᲁ, r1, 0, 956);
                    r1.ᲇᲈᛱᛵ(true);
                    r1.ᲇᲈᛱᛵ(true);
                }
                break;
            case 1:
                Context context = (Context) obj5;
                Spinner spinner = (Spinner) obj4;
                ᛶᲀᛳᛲ r22 = (ᛶᲀᛳᛲ) obj3;
                String str = (String) obj2;
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                ArrayList arrayList = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context);
                ArrayAdapter arrayAdapter = new ArrayAdapter(context, 1712062640, arrayList);
                arrayAdapter.setDropDownViewResource(1712062639);
                spinner.setAdapter((SpinnerAdapter) arrayAdapter);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r22.ᛴᛱᛲᛵ, (String) obj)) {
                    r22.ᛴᛱᛲᛵ = str;
                }
                int iIndexOf = arrayList.indexOf(r22.ᛴᛱᛲᛵ);
                if (iIndexOf >= 0) {
                    spinner.setSelection(iIndexOf);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                ᛳᛲᛵᲁ.ᛶᛴᛵᲁ((ᛶᲁᛵᛸ) obj5, (ᛳᛸᛷᛴ) obj4, (ᲁᛷᛷᛴ) obj3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(3073));
                break;
            case 3:
                ᛱᲈᲁᲀ r23 = (ᛱᲈᲁᲀ) obj5;
                ᲁᛷᛷᛴ r24 = (ᲁᛷᛷᛴ) obj4;
                ᛸᛱᛵᛲ r25 = (ᛸᛱᛵᛲ) obj3;
                ᛶᲁᲀᲁ r26 = (ᛶᲁᲀᲁ) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!r26.ᛶᛵ(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r26.ᛶᛱᛸᛲ();
                } else {
                    ᛴᛷᛲᲈ r27 = ᲀᛵᛲᛳ.ᛶᛴᛵᲁ;
                    ᛷᛵᛷᛳ.ᛶᛴᛵᲁ(ᲀᛵᛲᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r23.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(882926226, new ᛲᲀᛳᛶ((Object) r24, (Object) r25, (byte) 9), r26), r26, 56);
                }
                break;
            case 4:
                MainActivity mainActivity = (MainActivity) obj5;
                TextView textView = (TextView) obj3;
                View view = (View) obj2;
                List list = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᲇᛲᛲᛳ((ᛷᲀᛶᲇ) obj);
                Iterator it = ((ArrayList) obj4).iterator();
                while (it.hasNext()) {
                    mainActivity.ᲁᛱᲀᲈ((ᛸᛴᛴᲈ) it.next());
                }
                textView.setBackground(mainActivity.ᛷᲈᛸᲀ());
                textView.setTextColor(MainActivity.ᛲᲀᛳᛶ(mainActivity));
                view.animate().scaleX(0.96f).scaleY(0.96f).setDuration(90L).withEndAction(new ᛴᛴᛱᛳ(view, (byte) 2)).start();
                break;
            case 5:
                ((Integer) obj2).getClass();
                ᛷᛵᛷᛳ.ᲇᛲᛲᛳ((ᛲᛷᛴᛵ) obj5, (ᲈᛴᛸᛱ) obj4, (ᲁᛷᛷᛴ) obj3, (ᛶᲁᲀᲁ) obj, ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(391));
                break;
            case 6:
                String str2 = (String) obj5;
                Context context2 = (Context) obj4;
                ᛷᛲᛸᛶ r114 = (ᛷᛲᛸᛶ) obj3;
                String str3 = (String) obj;
                ᲀᛸᲁᛱ r28 = (ᲀᛸᲁᛱ) obj2;
                if (str3 == null) {
                    str3 = "";
                }
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString();
                if (string.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("分类名称不能为空");
                    r28.ᲁᲈᲁᛶ(Boolean.FALSE);
                } else if (!string.equals(str2)) {
                    ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                    ArrayList arrayList2 = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context2);
                    if (!arrayList2.contains(str2)) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("原分类已不存在");
                        r28.ᲁᲈᲁᛶ(Boolean.FALSE);
                    } else if (!arrayList2.contains(string)) {
                        ᛸᛴᲇ r29 = ᛸᛴᲇ.ᲈᛶᛱᛳ.ᲇᛸᛵᛶ(context2);
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) r29.ᲁᲈᲁᛶ, new ᛲᛱᲁᲈ(r29, str2, string, new ᛷᛱᲁᛳ(r28, context2, str2, string, r114), null, (byte) 8));
                    } else {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("分类已存在");
                        r28.ᲁᲈᲁᛶ(Boolean.FALSE);
                    }
                } else {
                    r28.ᲁᲈᲁᛶ(Boolean.TRUE);
                }
                break;
            default:
                Context context3 = (Context) obj5;
                ᛱᲈᛲᲈ r30 = (ᛱᲈᛲᲈ) obj3;
                ᲀᛸᲁᛱ r31 = (ᲀᛸᲁᛱ) obj2;
                ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
                ArrayList arrayList3 = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context3);
                if (!arrayList3.remove((String) obj4)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("删除失败");
                    r31.ᲁᲈᲁᛶ(Boolean.FALSE);
                } else {
                    ᲈᛶᛸᛱ.ᛴᛱᛲᛵ(context3, arrayList3);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("删除成功 ✓");
                    ᲇᲈᲀᛸ r32 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context3);
                    r30.ᲈᛵᲇᛶ();
                    r31.ᲁᲈᲁᛶ(Boolean.TRUE);
                }
                break;
        }
        return r5;
    }

    public /* synthetic */ ᛶᛱᲇᲇ(Object obj, Object obj2, ᲁᛷᛷᛴ r3, int i, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = r3;
    }
}

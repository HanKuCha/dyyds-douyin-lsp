package yyds;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᲈᲁᛷ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᲈᲁᛷ(Context context, List list, Dialog dialog, ᛶᲀᛳᛲ r5) {
        this.ᛴᛱᛲᛵ = (byte) 20;
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = list;
        this.ᲀᛵᛵᲁ = dialog;
        this.ᛸᛳᛱᛷ = r5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int color;
        int color2;
        byte b = this.ᛴᛱᛲᛵ;
        boolean z = true;
        int i = 0;
        Object obj = this.ᲀᛵᛵᲁ;
        Object obj2 = this.ᛸᛳᛱᛷ;
        Object obj3 = this.ᛲᛲᛸᲈ;
        Object obj4 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                List list = (List) obj3;
                Context context = (Context) obj4;
                ᛶᲀᛳᛲ r10 = (ᛶᲀᛳᛲ) obj2;
                ᲈᲇᛱᲁ r9 = (ᲈᲇᛱᲁ) obj;
                ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ᲀᛷᛶᛳ) it.next()).ᲁᲈᛳᛸ());
                }
                new AlertDialog.Builder(context).setTitle("选择分组").setItems((String[]) arrayList.toArray(new String[0]), new ᛲᛸᲇᲇ(r10, list, r9, (byte) 0)).show();
                return;
            case 1:
                RadioGroup radioGroup = (RadioGroup) obj4;
                AlertDialog alertDialog = (AlertDialog) obj2;
                ᲁᛸᛲᛶ r11 = (ᲁᛸᛲᛶ) obj;
                String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(((EditText) obj3).getText().toString(), "\r", ""), "\n", "")).toString();
                if (string.length() <= 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("API密钥不能为空");
                    return;
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᲈᲀᲈᲀ r3 = ᛷᛸᛵᛴ.ᛲᛸᛱᲇ;
                ᛳᛲᲇᲇ[] r4 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                r3.ᲇᛲᛲᛳ(r4[217], string);
                ᛷᛸᛵᛴ.ᲇᛳᛷ.ᲇᛲᛲᛳ(r4[219], Integer.valueOf(radioGroup.getCheckedRadioButtonId() != 1711866849 ? 1 : 2));
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("API密钥已保存");
                alertDialog.dismiss();
                r11.ᛶᛴᛵᲁ();
                return;
            case 2:
                ((Dialog) obj3).dismiss();
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲇᛱᲈᛵ(obj4, obj2, obj, (ᛲᛲᛷ) null, (byte) 3));
                return;
            case 3:
                View view2 = (View) obj3;
                EditText editText = (EditText) obj4;
                View view3 = (View) obj2;
                ᛴᛵᛵᛶ r12 = (ᛴᛵᛵᛶ) obj;
                try {
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    color = ᛷᛸᛵᛴ.ᛸᛴᲈᛳ().length() > 0 ? Color.parseColor(ᛷᛸᛵᛴ.ᛸᛴᲈᛳ()) : -1;
                    break;
                } catch (Exception unused) {
                }
                ᲈᛳᛲᲁ r1 = ᲈᛳᛲᲁ.ᛶᛴᛵᲁ;
                Context context2 = view2.getContext();
                ᛳᲈᲁᛲ r5 = new ᛳᲈᲁᛲ(editText, view2, view3, r12);
                r1.getClass();
                ᲈᛳᛲᲁ.ᛶᛴᛵᲁ(context2, color, r5);
                return;
            case 4:
                final List list2 = (List) obj3;
                View view4 = (View) obj4;
                View view5 = (View) obj2;
                ᛷᲇᛷᛴ r13 = (ᛷᲇᛷᛴ) obj;
                ArrayList arrayList2 = new ArrayList();
                int i2 = 0;
                for (Object obj5 : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    if (!((Set) ᛷᛸᛵᛴ.ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[142])).contains(String.valueOf(((Number) ((ᲇᲀᛶᛲ) obj5).ᛴᛱᛲᛵ).intValue()))) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        arrayList2.add(numValueOf);
                    }
                    i2 = i3;
                }
                ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Context context3 = view4.getContext();
                r2.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context3);
                ᛴᲈᲁᛷ r0 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(view4.getContext());
                ArrayList arrayList3 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((String) ((ᲇᲀᛶᛲ) it2.next()).ᛲᛲᛸᲈ);
                }
                r0.ᛳᛵᲀᛶ(arrayList3);
                r0.ᛱᛸᛷᛸ = "评论区菜单项隐藏";
                r0.ᛸᲀᲇᛲ();
                final byte b2 = 0;
                r0.ᛸᛷᛶᛳ("全选", new ᛵᛷᛳᲁ() { // from class: yyds.ᲈᲀᲁᛶ
                    static {
                        NativeUtil.classesInit0(21);
                    }

                    @Override // yyds.ᛵᛷᛳᲁ
                    public final native boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r6);
                });
                r0.ᛵᛵᛴ();
                r0.ᲈᲇᛱᲀ = 3;
                r0.ᛷᲇᛲᛷ = -1;
                r0.ᛲᲁᛷᛶ = new ArrayList(arrayList2);
                r0.ᛶᛵᛵᛷ = null;
                r0.ᛸᲀᲇᛲ();
                r0.ᲈᛵᛷᛶ("保存", new ᛳᲀᛲᛳ(list2, r13, (byte) 0));
                r0.ᲀᲈᛳᲁ = "关闭";
                r0.ᛸᲀᲇᛲ();
                r0.ᛷᲀᛸᛶ(view5.getContext());
                return;
            case 5:
                final ᲇᲀᛶᛲ[] r14 = (ᲇᲀᛶᛲ[]) obj3;
                View view6 = (View) obj4;
                View view7 = (View) obj2;
                ᛷᲇᛷᛴ r15 = (ᛷᲇᛷᛴ) obj;
                ArrayList arrayList4 = new ArrayList();
                int length = r14.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    ᲇᲀᛶᛲ r8 = r14[i4];
                    int i6 = i5 + 1;
                    Integer numValueOf2 = Integer.valueOf(i5);
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    if (!ᛷᛸᛵᛴ.ᛵᲇᛴᲇ().contains(r8.ᛴᛱᛲᛵ)) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        arrayList4.add(numValueOf2);
                    }
                    i4++;
                    i5 = i6;
                }
                ᛴᲁᲀᛱ r6 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Context context4 = view6.getContext();
                r6.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context4);
                ᛴᲈᲁᛷ r7 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(view6.getContext());
                ArrayList arrayList5 = new ArrayList(r14.length);
                for (ᲇᲀᛶᛲ r16 : r14) {
                    arrayList5.add((String) r16.ᛲᛲᛸᲈ);
                }
                r7.ᛳᛵᲀᛶ(arrayList5);
                r7.ᛱᛸᛷᛸ = "评论弹窗显示项";
                r7.ᛸᲀᲇᛲ();
                r7.ᛵᛵᛴ();
                final byte b3 = 0;
                r7.ᛸᛷᛶᛳ("全选", new ᛵᛷᛳᲁ() { // from class: yyds.ᲁᛲᛴᲈ
                    static {
                        NativeUtil.classesInit0(170);
                    }

                    @Override // yyds.ᛵᛷᛳᲁ
                    public final native boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r17);
                });
                r7.ᲈᲇᛱᲀ = 3;
                r7.ᛷᲇᛲᛷ = -1;
                r7.ᛲᲁᛷᛶ = new ArrayList(arrayList4);
                r7.ᛶᛵᛵᛷ = null;
                r7.ᛸᲀᲇᛲ();
                r7.ᲈᛵᛷᛶ("保存", new ᛳᲀᛲᛳ(r14, r15, (byte) 1));
                r7.ᲀᲈᛳᲁ = "关闭";
                r7.ᛸᲀᲇᛲ();
                r7.ᛷᲀᛸᛶ(view7.getContext());
                return;
            case 6:
                String str = (String) obj3;
                TextView textView = (TextView) obj2;
                Context context5 = (Context) obj4;
                AlertDialog alertDialog2 = (AlertDialog) obj;
                if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("没有可保存的资源链接");
                    return;
                }
                textView.setEnabled(false);
                textView.setText("正在保存…");
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲈᲈᛳᛵ(context5, str, alertDialog2, textView, (ᛲᛲᛷ) null));
                return;
            case 7:
                ᲈᲇᛱᲁ r17 = (ᲈᲇᛱᲁ) obj3;
                ᲇᲇᛱᛱ r18 = (ᲇᲇᛱᛱ) obj4;
                AlertDialog alertDialog3 = (AlertDialog) obj2;
                ᛶᲈᛱᛸ r19 = (ᛶᲈᛱᛸ) obj;
                String str2 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ((EditText) r17.ᲁᲈᛳᛸ);
                String str3 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ((EditText) r17.ᛷᲈᛸᲀ);
                if (str2.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请输入文件夹路径");
                    return;
                }
                if (str3.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请输入文件名称");
                    return;
                } else {
                    if (Pattern.compile("[\\\\/:*?\"<>|]").matcher(str3).find()) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("文件名不能包含特殊字符: \\ / : * ? \" < > |");
                        return;
                    }
                    r18.ᛴᛱᛲᛵ = true;
                    alertDialog3.dismiss();
                    r19.ᛴᛱᛲᛵ(str2, str3);
                    return;
                }
            case 8:
                ᲈᛶᛶᛱ r110 = (ᲈᛶᛶᛱ) obj3;
                new AlertDialog.Builder((Context) obj4).setTitle("确认移除").setMessage("确定要移除「" + r110.ᛸᛳᛱᛷ() + "」的续火吗？\n\n连续" + r110.ᛸᛲᛵᲁ() + "天的记录将被清除。").setPositiveButton("确定移除", new ᛲᛸᲇᲇ(r110, (AlertDialog) obj2, (ᛷᛲᲁᛶ) obj, (byte) 1)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                return;
            case 9:
                ᲀᛸᲁᛱ r111 = (ᲀᛸᲁᛱ) obj3;
                Dialog dialog = (Dialog) obj2;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                List list3 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(((ᛳᲇᲁᛱ) obj4).ᲁᲈᲁᛶ);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : list3) {
                    if (linkedHashSet.contains(((ᛳᛵᛳ) obj6).ᲇᛲᛲᛳ())) {
                        arrayList6.add(obj6);
                    }
                }
                r111.ᲁᲈᲁᛶ(arrayList6);
                dialog.dismiss();
                return;
            case 10:
                Map map = (Map) obj3;
                final ᛶᲀᛳᛲ r112 = (ᛶᲀᛳᛲ) obj2;
                Context context6 = (Context) obj4;
                ᲁᲀᛵᲇ r20 = (ᲁᲀᛵᲇ) obj;
                final List<String> list4 = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(map.keySet());
                ArrayList arrayList7 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list4, 10));
                for (String str4 : list4) {
                    String str5 = (String) map.get(str4);
                    if (str5 != null) {
                        str4 = str5;
                    }
                    arrayList7.add(str4);
                }
                String[] strArr = (String[]) arrayList7.toArray(new String[0]);
                Iterable iterable = (Iterable) r112.ᛴᛱᛲᛵ;
                ArrayList arrayList8 = new ArrayList();
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    int iIndexOf = list4.indexOf((String) it3.next());
                    Integer numValueOf3 = Integer.valueOf(iIndexOf);
                    if (iIndexOf < 0) {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        arrayList8.add(numValueOf3);
                    }
                }
                int[] iArr = ᲈᛴᛱᛵ.ᲈᛸᲇᛴ(arrayList8);
                AlertDialog.Builder title = new AlertDialog.Builder(context6).setTitle("选择句子分类");
                String[] strArr2 = strArr;
                int length2 = strArr.length;
                boolean[] zArr = new boolean[length2];
                int i7 = 0;
                while (i7 < length2) {
                    int length3 = iArr.length;
                    int i8 = i;
                    while (true) {
                        if (i8 >= length3) {
                            i8 = -1;
                        } else if (i7 != iArr[i8]) {
                            i8++;
                        }
                    }
                    zArr[i7] = i8 >= 0;
                    i7++;
                    i = 0;
                }
                title.setMultiChoiceItems(strArr2, zArr, new DialogInterface.OnMultiChoiceClickListener() { // from class: yyds.ᛱᲁᛶᛱ
                    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
                    public final void onClick(DialogInterface dialogInterface, int i9, boolean z2) {
                        String str6 = (String) list4.get(i9);
                        ᛶᲀᛳᛲ r21 = r112;
                        Object obj7 = r21.ᛴᛱᛲᛵ;
                        if (!z2) {
                            ((List) obj7).remove(str6);
                        } else {
                            if (((List) obj7).contains(str6)) {
                                return;
                            }
                            ((List) r21.ᛴᛱᛲᛵ).add(str6);
                        }
                    }
                }).setPositiveButton("确定", new ᛲᛵᛵᛶ(r112, r20, context6, map)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                return;
            case 11:
                Context context7 = (Context) obj4;
                ᲀᛷᛶᛳ r113 = (ᲀᛷᛶᛳ) obj3;
                Dialog dialog2 = (Dialog) obj2;
                ᛷᛲᲁᛶ r21 = (ᛷᛲᲁᛶ) obj;
                AlertDialog.Builder title2 = new AlertDialog.Builder(context7).setTitle("确认删除");
                StringBuilder sb = new StringBuilder("确定要删除分组「");
                sb.append(r113 != null ? r113.ᲁᲈᛳᛸ() : null);
                sb.append("」吗？\n该分组的续火项将移至默认分组");
                title2.setMessage(sb.toString()).setPositiveButton("删除", new ᛲᛵᛵᛶ(r113, context7, dialog2, r21)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                return;
            case 12:
                Context context8 = (Context) obj4;
                ᛳᛷᲁᲈ.ᲇᛲᛲᛳ(context8, null, new ᛱᛷᛲᛴ((byte) 0, context8, (LinearLayout) obj, (TextView) obj3, (CustomRecyclerView) obj2));
                return;
            case 13:
                Context context9 = (Context) obj4;
                new AlertDialog.Builder(context9).setTitle("移除图片").setMessage("确定把这张图片从续火图库中移除吗？").setPositiveButton("移除", new ᛲᛵᛵᛶ(context9, (ᲁᲀᛵᲇ) obj, (ᛷᲇᲁᲇ) obj3, (ᛶᲀᛳᛲ) obj2)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                return;
            case 14:
                Context context10 = (Context) obj4;
                List list5 = (List) obj3;
                Dialog dialog3 = (Dialog) obj2;
                Aweme aweme = (Aweme) obj;
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context10);
                if (list5.isEmpty()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到文章图片链接");
                    return;
                } else {
                    dialog3.dismiss();
                    ᛴᛳᛳᛵ.ᛸᲁᲈᲀ(context10, list5, aweme);
                    return;
                }
            case 15:
                ᛸᛴᲇ r22 = (ᛸᛴᲇ) obj4;
                User user = (User) obj2;
                ᛶᛴᛲᲀ r23 = (ᛶᛴᛲᲀ) obj;
                Map map2 = ᛷᛱᛱ.ᛶᛴᛵᲁ;
                Context context11 = ((ViewGroup) obj3).getContext();
                String str6 = user.uid;
                if (str6 == null) {
                    str6 = "-1";
                }
                ᛷᛱᛱ.ᛷᲈᛸᲀ(context11, null, null, r22.ᲁᛵᛵᛶ(str6, "-1"), user, new ᛱᛴᛴᛵ(r22, user, r23, (byte) 10), 6);
                return;
            case 16:
                ᲇᲇᛱᛱ r114 = (ᲇᲇᛱᛱ) obj3;
                ᛶᲀᛳᛲ r115 = (ᛶᲀᛳᛲ) obj2;
                ᲀᛱᛷ r24 = (ᲀᛱᛷ) obj4;
                ᛲᛷᛷᲈ r25 = (ᛲᛷᛷᲈ) obj;
                if (r114.ᛴᛱᛲᛵ) {
                    return;
                }
                ᛶᛷᛳᲀ r26 = (ᛶᛷᛳᲀ) r115.ᛴᛱᛲᛵ;
                if (r26.ᲈᛵᲇᛶ) {
                    r114.ᛴᛱᛲᛵ = true;
                    ᛴᛸᛳᛶ.ᛸᛴᲈᛳ(r115, r24, r25, r114, r26);
                    ᛶᲀᛸᲁ r27 = ᛶᲀᛸᲁ.ᛲᛲᛸᲈ;
                    ᲇᛳᛱᲀ r28 = new ᲇᛳᛱᲀ(r25, r24, r114, r115);
                    ᲇᲁᛶᛷ r29 = new ᲇᲁᛶᛷ(r25, r24, r114, r115);
                    r27.getClass();
                    if (ᛶᲀᛸᲁ.ᛳᲁᲇ == null || ᛶᲀᛸᲁ.ᛶᛱᛸᛲ == null || ᛶᲀᛸᲁ.ᛸᛲᲁᲀ == null || ᛶᲀᛸᲁ.ᛶᛷᛷᛶ == null || ᛶᲀᛸᲁ.ᲀᛱᛶ == null) {
                        r29.ᲁᲈᲁᛶ("作品列表接口未适配");
                        return;
                    }
                    ᲁᲇᲁᛷ r30 = ᛶᲀᛸᲁ.ᛶᛲᲈᲈ(null);
                    Object obj7 = r30 != null ? r30.ᛶᛴᛵᲁ.get() : null;
                    if (obj7 == null) {
                        r29.ᲁᲈᲁᛶ("未找到当前主页作品列表");
                        return;
                    }
                    if (ᛶᲀᛸᲁ.ᲁᛵᲀᛵ) {
                        ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r27, null, 2);
                    }
                    ᛶᲀᛸᲁ.ᲁᛵᛵᛶ = false;
                    Handler handler = ᛶᲀᛸᲁ.ᲁᲈᲁᛶ;
                    ᲈᛳᲈᛳ r31 = ᛶᲀᛸᲁ.ᛸᲀᲇᛲ;
                    handler.removeCallbacks(r31);
                    ᛶᲀᛸᲁ.ᲁᛳᛵᲀ.clear();
                    ᛶᲀᛸᲁ.ᛶᛵ = null;
                    ᛶᲀᛸᲁ.ᛴᛸᲁᛷ = null;
                    ᛶᲀᛸᲁ.ᲀᛱᛶ();
                    ᛶᲀᛸᲁ.ᲀᛱᛶ();
                    ᛶᛷᛳᲀ r32 = ᛶᲀᛸᲁ.ᛶᛱᛸᛲ(obj7, true);
                    if (r32 == null) {
                        r29.ᲁᲈᲁᛶ("读取作品列表失败");
                        return;
                    }
                    ᛶᲀᛸᲁ.ᲁᛳᛵᲀ = new WeakReference(obj7);
                    ᛶᲀᛸᲁ.ᛶᛵ = r28;
                    ᛶᲀᛸᲁ.ᛴᛸᲁᛷ = r29;
                    ᛶᲀᛸᲁ.ᲁᛵᛵᛶ = true;
                    ᛶᲀᛸᲁ.ᲇᲀᛴᛸ = r32.ᛶᛴᛵᲁ.size();
                    ᛶᲀᛸᲁ.ᛱᛸᛷᛸ = SystemClock.elapsedRealtime();
                    ᛶᲀᛸᲁ.ᲇᛵᲀᛷ = 0L;
                    ᛶᲀᛸᲁ.ᲇᛱᲈᛵ = null;
                    ᛶᲀᛸᲁ.ᛶᲈᛸ(r32);
                    if (!r32.ᲈᛵᲇᛶ) {
                        ᛶᲀᛸᲁ.ᲇᛱᲈᛵ(null);
                        return;
                    } else {
                        handler.removeCallbacks(r31);
                        handler.post(r31);
                        return;
                    }
                }
                return;
            case 17:
                Context context12 = (Context) obj4;
                ᛸᲀᛱᛳ.ᲁᲈᛳᛸ((EditText) obj3, false);
                ᛲᲈᛴᛵ.ᲈᛶᛱᛳ(context12, ᛸᲀᛱᛳ.ᲀᛵᛵᲁ(context12), new ᛲᛳᛱ((View) obj, context12, (ᛸᲀᛱᛳ) obj2));
                return;
            case 18:
                Context context13 = (Context) obj4;
                final List list6 = (List) obj3;
                final ᛴᛵᛶᛸ r116 = (ᛴᛵᛶᛸ) obj2;
                final View view8 = (View) obj;
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                boolean z2 = ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context13);
                Context topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    topActivity = context13;
                }
                if (topActivity != context13 && !ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(topActivity)) {
                    z = false;
                }
                if (!z2 || !z) {
                    Toast.makeText(topActivity, "模块资源加载失败，请重启抖音后重试", 0).show();
                    topActivity = null;
                }
                if (topActivity != null) {
                    ᛱᲈᲈ r33 = ᛱᲈᲈ.ᛷᲀᛸᛶ(topActivity);
                    r33.ᛸᲀᲇᛲ = list6;
                    r33.ᛸᛲᛱᲀ = null;
                    r33.ᛷᲇᛲᛷ();
                    r33.ᲁᛱᲀᲈ = "主题模式";
                    r33.ᛷᲇᛲᛷ();
                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                    int iIntValue = ((Number) ᛷᛸᛵᛴ.ᛷᲈᲈᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[160])).intValue();
                    r33.ᲈᛵᛷᛶ = 2;
                    r33.ᛷᲇᛲᛷ = iIntValue;
                    r33.ᛲᲁᛷᛶ = null;
                    r33.ᛸᛲᛱᲀ = null;
                    r33.ᛷᲇᛲᛷ();
                    r33.ᛷᲀᛴᛱ = "选择界面主题模式，自动将跟随系统设置";
                    r33.ᛷᲇᛲᛷ();
                    ᛵᛷᛳᲁ r34 = new ᛵᛷᛳᲁ() { // from class: yyds.ᲇᛶᲀᛴ
                        @Override // yyds.ᛵᛷᛳᲁ
                        public final boolean ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r35) {
                            int i9 = ((ᛱᲈᲈ) r35).ᛷᲇᛲᛷ;
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            ᛷᛸᛵᛴ.ᛷᲈᲈᛳ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[160], Integer.valueOf(i9));
                            r116.ᲇᛱᲈᛵ.setText((CharSequence) list6.get(i9));
                            view8.getContext();
                            int i10 = 1;
                            if (i9 != 1) {
                                i10 = 2;
                                if (i9 != 2) {
                                    i10 = 3;
                                }
                            }
                            try {
                                ᛱᲇᲇᲈ.ᛷᲈᛸᲀ = i10;
                            } catch (Exception e) {
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("applyThemeMode error", e);
                            }
                            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("主题已切换，部分界面可能需要重新打开生效");
                            return false;
                        }
                    };
                    r33.ᛵᛱᛲᛴ = "保存";
                    r33.ᛸᛲᲁᲀ = r34;
                    r33.ᛶᛲᲈᲈ = "关闭";
                    r33.ᛷᲇᛲᛷ();
                    r33.ᲀᛱᛶ(topActivity);
                    return;
                }
                return;
            case 19:
                ((Dialog) obj3).dismiss();
                ᛸᛴᛷᛷ.ᛲᲀᛳᛶ((Context) obj4, (Aweme) ((ᛶᲀᛳᛲ) obj2).ᛴᛱᛲᛵ, (ᲀᛳᛱᲈ) obj);
                return;
            case 20:
                Context context14 = (Context) obj4;
                List list7 = (List) obj3;
                Dialog dialog4 = (Dialog) obj;
                ᛶᲀᛳᛲ r117 = (ᛶᲀᛳᛲ) obj2;
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context14);
                if (list7.isEmpty()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到文章图片链接");
                    return;
                } else {
                    dialog4.dismiss();
                    ᛴᛳᛳᛵ.ᛸᲁᲈᲀ(context14, list7, (Aweme) r117.ᛴᛱᛲᛵ);
                    return;
                }
            case 21:
                ᛷᛷᲈᛸ r118 = (ᛷᛷᲈᛸ) obj3;
                Context context15 = (Context) obj4;
                View view9 = (View) obj2;
                TextView textView2 = (TextView) obj;
                r118.ᛶᛴᛵᲁ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                try {
                    color2 = Color.parseColor(ᛷᛸᛵᛴ.ᛲᛶᲀᲀ());
                    break;
                } catch (Exception unused2) {
                    color2 = -1;
                }
                ᛲᲈᛴᛵ.ᲈᛶᛱᛳ(context15, color2, new ᛳᲈᲁᛲ((Object) r118, (Object) view9, (Object) textView2, (byte) 13));
                return;
            case 22:
                TextView textView3 = (TextView) obj3;
                EditText editText2 = (EditText) obj4;
                ᛶᲀᲇᲁ r119 = (ᛶᲀᲇᲁ) obj2;
                Dialog dialog5 = (Dialog) obj;
                if (textView3.isEnabled()) {
                    String string2 = editText2.getVisibility() == 0 ? editText2.getText().toString() : null;
                    textView3.setEnabled(false);
                    textView3.setAlpha(0.6f);
                    r119.ᛴᛱᛲᛵ(string2, new ᛳᲈᲁᛲ((Object) new ᲇᲇᛱᛱ(), (Object) dialog5, (Object) textView3, (byte) 14));
                    return;
                }
                return;
            default:
                Context context16 = (Context) obj4;
                ᛶᲀᲇᛶ.ᲇᲈᛷᲈ(context16, new ᛸᛲᛶᛷ(context16, (Spinner) obj3, (ᛶᲀᛳᛲ) obj2, (ᛲᲀᛳᛶ) obj, (byte) 3), new ᲈᲇᲀᛶ((byte) 3));
                return;
        }
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Context context, Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᲀᛵᛵᲁ = obj3;
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Context context, ᲁᲀᛵᲇ r3, ᛷᲇᲁᲇ r4, ᛶᲀᛳᛲ r5) {
        this.ᛴᛱᛲᛵ = (byte) 13;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = r5;
        this.ᛲᛲᛸᲈ = r4;
        this.ᲀᛵᛵᲁ = r3;
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
    }

    public /* synthetic */ ᛲᲈᲁᛷ(Object obj, Object obj2, Object obj3, Object obj4, byte b, boolean z) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᲁᲈᲁᛶ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
    }
}

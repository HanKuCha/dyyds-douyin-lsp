package yyds;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.Editable;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemes.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛶᛱᛳ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛶᛱᛳ(MainActivity mainActivity, ᛶᲀᛳᛲ r3, AlertDialog alertDialog) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = mainActivity;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲁᲈᲁᛶ = alertDialog;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:95:0x028d  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Object obj;
        String string;
        String str;
        String string2;
        Object obj2;
        Emoji emoji;
        boolean z;
        byte b = 2;
        byte b2 = 1;
        ?? next = 0;
        Object obj3 = null;
        int i = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲈᛷᲈ((Context) this.ᛲᛲᛸᲈ, null, new ᲁᛵᲀᛵ((ᲈᲇᛱᲁ) this.ᲁᲈᲁᛶ, (ᛶᲀᛳᛲ) this.ᛸᛳᛱᛷ, false ? 1 : 0));
                return;
            case 1:
                ᛸᛲᛵᲁ r1 = (ᛸᛲᛵᲁ) this.ᛲᛲᛸᲈ;
                ᛷᛲᲁᛶ r2 = (ᛷᛲᲁᛶ) this.ᲁᲈᲁᛶ;
                Dialog dialog = (Dialog) this.ᛸᛳᛱᛷ;
                if (r1 != null) {
                    String str2 = r1.ᛶᛴᛵᲁ;
                    ᛸᛳᛶᲁ.ᛶᛴᛵᲁ.getClass();
                    synchronized (ᛸᛳᛶᲁ.ᛴᛱᛲᛵ) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(ᛸᛳᛶᲁ.ᲈᛵᲇᛶ());
                        if (linkedHashMap.remove(str2) != null) {
                            ᛸᛳᛶᲁ.ᲀᛵᛵᲁ(linkedHashMap);
                        }
                        break;
                    }
                    r2.ᲈᛵᲇᛶ();
                    dialog.dismiss();
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已删除覆盖，宿主值将在重启后恢复");
                    return;
                }
                return;
            case 2:
                MainActivity mainActivity = (MainActivity) this.ᛲᛲᛸᲈ;
                new ᛳᛱᛳᛲ(mainActivity, new ᛲᛷᛳᲇ("卸载模块确认", "由于您未同意相关使用规则，请卸载模块。", "卸载模块", "", "我在想想", -1754827, new ᛱᛴᛴᛵ((ᛶᲀᛳᛲ) this.ᛸᛳᛱᛷ, (AlertDialog) this.ᲁᲈᲁᛶ, mainActivity, (byte) 0), false)).show();
                return;
            case 3:
                EditText editText = (EditText) this.ᛲᛲᛸᲈ;
                ᲁᛸᛲᛶ r3 = (ᲁᛸᛲᛶ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog = (AlertDialog) this.ᛸᛳᛱᛷ;
                String string3 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(editText.getText().toString(), "\r", ""), "\n", "")).toString();
                if (string3.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("目录路径不能为空");
                    return;
                }
                File file = new File(string3);
                if (!file.exists()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("目录不存在");
                    return;
                }
                if (!file.isDirectory()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("路径不是目录");
                    return;
                }
                if (!file.canRead()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("目录无读取权限");
                    return;
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛷᛸᛵᛴ.ᲁᲁᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[220], string3);
                r3.ᛷᲈᛸᲀ(string3);
                alertDialog.dismiss();
                return;
            case 4:
                Context context = (Context) this.ᛲᛲᛸᲈ;
                Spinner spinner = (Spinner) this.ᲁᲈᲁᛶ;
                ᛶᲀᛳᛲ r0 = (ᛶᲀᛳᛲ) this.ᛸᛳᛱᛷ;
                ᲇᛱᛳᛷ r4 = ᲇᛱᛳᛷ.ᛲᛲᛸᲈ;
                ᛶᛱᲇᲇ r5 = new ᛶᛱᲇᲇ(context, spinner, r0, b2);
                ᛶᲇᲁᲇ r6 = new ᛶᲇᲁᲇ((byte) 0);
                r4.getClass();
                ᛶᲀᲇᛶ.ᲇᲈᛷᲈ(context, r5, r6);
                return;
            case 5:
                ArrayList arrayList = (ArrayList) this.ᛲᛲᛸᲈ;
                String str3 = (String) this.ᲁᲈᲁᛶ;
                Spinner spinner2 = (Spinner) this.ᛸᛳᛱᛷ;
                int iIndexOf = arrayList.indexOf(str3);
                if (iIndexOf >= 0) {
                    spinner2.setSelection(iIndexOf);
                    return;
                }
                return;
            case 6:
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.ᛲᛲᛸᲈ;
                ᲇᲁᲁᲀ r7 = (ᲇᲁᲁᲀ) this.ᲁᲈᲁᛶ;
                Dialog dialog2 = (Dialog) this.ᛸᛳᛱᛷ;
                if (linkedHashMap2.isEmpty()) {
                    return;
                }
                r7.ᲁᲈᲁᛶ(ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(linkedHashMap2.values()));
                dialog2.dismiss();
                return;
            case 7:
                ᛱᛷᲇᛸ r8 = (ᛱᛷᲇᛸ) this.ᛲᛲᛸᲈ;
                View view2 = (View) this.ᲁᲈᲁᛶ;
                TextView textView = (TextView) this.ᛸᛳᛱᛷ;
                r8.ᛶᛵ();
                ᛱᛴᛲᲀ r9 = ᛱᛴᛲᲀ.ᛶᛴᛵᲁ;
                Context context2 = view2.getContext();
                ᛷᲀᛴᛱ r10 = new ᛷᲀᛴᛱ(textView, (byte) 4);
                r9.getClass();
                if (ᛵᛱᛶᲀ.ᲈᛵᲇᛶ("commentBgDialog").isEmpty()) {
                    View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context2, context2).inflate(1712062533, (ViewGroup) null, false);
                    int i2 = 1711866052;
                    TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866052);
                    if (textView2 != null) {
                        i2 = 1711866053;
                        ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866053);
                        if (imageView != null) {
                            i2 = 1711866054;
                            TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866054);
                            if (textView3 != null) {
                                i2 = 1711866055;
                                TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866055);
                                if (textView4 != null) {
                                    i2 = 1711866077;
                                    TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866077);
                                    if (textView5 != null) {
                                        i2 = 1711866081;
                                        TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866081);
                                        if (textView6 != null) {
                                            i2 = 1711866082;
                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866082);
                                            if (textView7 != null) {
                                                i2 = 1711866083;
                                                TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866083);
                                                if (textView8 != null) {
                                                    i2 = 1711866084;
                                                    TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866084);
                                                    if (textView9 != null) {
                                                        i2 = 1711866376;
                                                        EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866376);
                                                        if (editText2 != null) {
                                                            i2 = 1711866561;
                                                            ImageView imageView2 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866561);
                                                            if (imageView2 != null) {
                                                                i2 = 1711866616;
                                                                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866616);
                                                                if (linearLayout != null) {
                                                                    i2 = 1711866934;
                                                                    SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866934);
                                                                    if (seekBar != null) {
                                                                        i2 = 1711867054;
                                                                        Switch r20 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867054);
                                                                        if (r20 != null) {
                                                                            i2 = 1711867055;
                                                                            Switch r21 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867055);
                                                                            if (r21 != null) {
                                                                                i2 = 1711867170;
                                                                                TextView textView10 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867170);
                                                                                if (textView10 != null) {
                                                                                    i2 = 1711867425;
                                                                                    View view3 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867425);
                                                                                    if (view3 != null) {
                                                                                        LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                                                                                        ᲇᛱᲇᛱ r11 = new ᲇᛱᲇᛱ(linearLayout2, textView2, imageView, textView3, textView4, textView5, textView6, textView7, textView8, textView9, editText2, imageView2, linearLayout, seekBar, r20, r21, textView10, view3);
                                                                                        ᛷᛷᲈᛸ r12 = new ᛷᛷᲈᛸ(ActivityStack.getTopActivity());
                                                                                        r12.ᛲᛲᛸᲈ = "commentBgDialog";
                                                                                        r12.ᛴᛱᛲᛵ(linearLayout2);
                                                                                        r12.ᛸᛳᛱᛷ(new ᛴᲀᲁᛴ());
                                                                                        r12.ᲁᲈᲁᛶ();
                                                                                        r12.ᛲᛲᛸᲈ();
                                                                                        r12.ᲀᛵᛵᲁ = new ᛴᛷᲇᲈ(r11, context2, r10);
                                                                                        r12.ᛷᲈᛸᲀ();
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
                    return;
                }
                return;
            case 8:
                ᛷᛷᛳᛸ r13 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᛲᛲᲁᲀ r14 = (ᛲᛲᲁᲀ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog2 = (AlertDialog) this.ᛸᛳᛱᛷ;
                int i3 = r13.ᛴᛱᛲᛵ;
                if (i3 < 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先选择一个手势");
                    return;
                } else {
                    r14.ᲁᲈᲁᛶ(Integer.valueOf(i3));
                    alertDialog2.dismiss();
                    return;
                }
            case 9:
                ᛷᛷᛳᛸ r15 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᛲᛲᲁᲀ r16 = (ᛲᛲᲁᲀ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog3 = (AlertDialog) this.ᛸᛳᛱᛷ;
                int i4 = r15.ᛴᛱᛲᛵ;
                if (i4 == -1) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请先选择一个点数");
                    return;
                } else {
                    r16.ᲁᲈᲁᛶ(Integer.valueOf(i4));
                    alertDialog3.dismiss();
                    return;
                }
            case 10:
                ᲇᲇᛱᛱ r17 = (ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ;
                MainActivity mainActivity2 = (MainActivity) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog4 = (AlertDialog) this.ᛸᛳᛱᛷ;
                List list = MainActivity.ᛴᛸᲁᛷ;
                r17.ᛴᛱᛲᛵ = true;
                mainActivity2.getPreferences(0).edit().putString("app_theme", mainActivity2.ᲁᛵᛵᛶ.ᛶᛴᛵᲁ).apply();
                alertDialog4.dismiss();
                return;
            case 11:
                ᛶᛱᲇᲇ r18 = (ᛶᛱᲇᲇ) this.ᛲᛲᛸᲈ;
                ᛷᲀᛶᲇ r19 = (ᛷᲀᛶᲇ) this.ᲁᲈᲁᛶ;
                LinearLayout linearLayout3 = (LinearLayout) this.ᛸᛳᛱᛷ;
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                r18.ᛴᛱᛲᛵ(r19, linearLayout3);
                return;
            case 12:
                MainActivity mainActivity3 = (MainActivity) this.ᛲᛲᛸᲈ;
                ᛴᛳᛲᛶ r22 = (ᛴᛳᛲᛶ) this.ᲁᲈᲁᛶ;
                Intent intent = (Intent) this.ᛸᛳᛱᛷ;
                TextView textView11 = r22.ᛶᛱᛳᛸ;
                List list3 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity3.ᛲᛲᛸᲈ(textView11);
                try {
                    mainActivity3.startActivity(intent);
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    break;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj) != null) {
                    Toast.makeText(r22.getContext(), "无法打开应用", 0).show();
                    return;
                }
                return;
            case 13:
                ᲀᛱᛷ r23 = (ᲀᛱᛷ) this.ᲁᲈᲁᛶ;
                Dialog dialog3 = (Dialog) this.ᛸᛳᛱᛷ;
                Context context3 = (Context) this.ᛲᛲᛸᲈ;
                ArrayList arrayList2 = r23.ᲇᛲᛲᛳ;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : arrayList2) {
                    Aweme aweme = (Aweme) obj4;
                    if (r23.ᛸᛲᛵᲁ.contains(ᲀᛱᛷ.ᲀᛵᛵᲁ(aweme)) && r23.ᲁᲈᲁᛶ(aweme)) {
                        arrayList3.add(obj4);
                    }
                }
                if (arrayList3.isEmpty()) {
                    arrayList3 = new ArrayList();
                    for (Object obj5 : arrayList2) {
                        if (r23.ᲁᲈᲁᛶ((Aweme) obj5)) {
                            arrayList3.add(obj5);
                        }
                    }
                }
                if (arrayList3.isEmpty()) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("当前没有可下载的视频作品");
                    return;
                } else {
                    dialog3.dismiss();
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛶᲇᛴᲀ(arrayList3, context3, null));
                    return;
                }
            case 14:
                EditText editText3 = (EditText) this.ᲁᲈᲁᛶ;
                String str4 = (String) this.ᛸᛳᛱᛷ;
                Context context4 = (Context) this.ᛲᛲᛸᲈ;
                String string4 = editText3.getText().toString();
                int i5 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(editText3.getSelectionStart(), 0, string4.length());
                editText3.setText(new StringBuilder(string4).insert(i5, str4).toString());
                editText3.setSelection(str4.length() + i5);
                editText3.requestFocus();
                ᲇᲈᲀᛸ r24 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᲇᲈᲀᛸ.ᛶᛲᲁᲀ(context4);
                return;
            case 15:
                String[] strArr = (String[]) this.ᲁᲈᲁᛶ;
                Context context5 = (Context) this.ᛲᛲᛸᲈ;
                String[] strArr2 = (String[]) this.ᛸᛳᛱᛷ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                List list4 = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛸᛵᛴ.ᛲᛵᛱᛲ(), new String[]{"|"}, 6);
                ArrayList arrayList4 = new ArrayList();
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    int i6 = ᲁᲇᲁᲈ.ᛷᲇᛲᛷ((String) it.next(), strArr2);
                    Integer numValueOf = Integer.valueOf(i6);
                    if (i6 < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        arrayList4.add(numValueOf);
                    }
                }
                int[] iArr = ᲈᛴᛱᛵ.ᲈᛸᲇᛴ(arrayList4);
                ᛴᲈᲁᛷ r25 = ᛴᲈᲁᛷ.ᛲᲁᛷᛶ();
                r25.ᛱᲀᛲᲀ(strArr);
                r25.ᛵᛵᛴ();
                r25.ᛱᛸᛷᛸ = "主页视频控件";
                r25.ᛸᲀᲇᛲ();
                r25.ᛸᛸᛶᲈ(iArr);
                r25.ᲁᛱᲀᲈ = false;
                r25.ᛸᲀᲇᛲ();
                r25.ᲇᛵᲀᛷ = "选择要隐藏的主页视频控件";
                r25.ᛸᲀᲇᛲ();
                r25.ᲈᛵᛷᛶ = true;
                r25.ᛶᛵᛵᛷ = null;
                r25.ᲇᛴᲈᲈ();
                r25.ᛸᲀᲇᛲ();
                r25.ᛶᛱᲇᛶ = "搜索控件名称";
                r25.ᛸᲀᲇᛲ();
                r25.ᛸᛷᛶᛳ("全选", new ᛱᲁᲁᛸ(strArr, b2));
                r25.ᲈᛵᛷᛶ("保存", new ᛱᲁᲁᛸ(strArr2, b));
                ᛱᛶᛸᛷ r26 = new ᛱᛶᛸᛷ(false ? 1 : 0);
                r25.ᲀᲈᛳᲁ = "关闭";
                r25.ᛷᲀᛴᛱ = r26;
                r25.ᛸᲀᲇᛲ();
                r25.ᛷᲀᛸᛶ(context5);
                return;
            case 16:
                ᛷᲀᛴᛱ r27 = (ᛷᲀᛴᛱ) this.ᛲᛲᛸᲈ;
                ᛱᛷᲇᛸ r28 = (ᛱᛷᲇᛸ) this.ᲁᲈᲁᛶ;
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.ᛸᛳᛱᛷ;
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : linkedHashMap3.entrySet()) {
                    String str5 = (String) entry.getKey();
                    ᛵᛷᛲᛶ r29 = (ᛵᛷᛲᛶ) entry.getValue();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("mode", r29.ᛴᛱᛲᛵ);
                    Editable text = r29.ᛶᛴᛵᲁ.getText();
                    String string5 = (text == null || (string = text.toString()) == null) ? null : ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString();
                    if (string5 == null) {
                        string5 = "";
                    }
                    jSONObject2.put("value", string5);
                    jSONObject.put(str5, jSONObject2);
                }
                ᛷᛸᛵᛴ r30 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String string6 = jSONObject.toString();
                r30.getClass();
                ᛷᛸᛵᛴ.ᛷᛷᛷᛶ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[209], string6);
                ᲈᛴᛸᛸ.ᛲᛲᛸᲈ.getClass();
                WeakHashMap weakHashMap = ᲈᛴᛸᛸ.ᲁᲈᲁᛶ;
                if (!weakHashMap.isEmpty()) {
                    ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                    String str6 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
                    for (Map.Entry entry2 : weakHashMap.entrySet()) {
                        TextView textView12 = (TextView) entry2.getKey();
                        ᛲᛸᛳᛱ r31 = (ᛲᛸᛳᛱ) entry2.getValue();
                        if (r31.ᛶᛴᛵᲁ(str6)) {
                            ᲈᛴᛸᛸ r32 = ᲈᛴᛸᛸ.ᛲᛲᛸᲈ;
                            ᲁᛴᛱᛵ r33 = r31.ᛶᛴᛵᲁ;
                            r32.getClass();
                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                            String str7 = ᛷᛸᛵᛴ.ᲇᛵᲀᛷ();
                            ᲀᛱᛱᛶ r34 = ᲀᛱᛱᛶ.ᛶᛴᛵᲁ;
                            String str8 = (String) r33.ᛴᛱᛲᛵ;
                            Long l = (Long) r33.ᛲᛲᛸᲈ;
                            r34.getClass();
                            Long l2 = ᲀᛱᛱᛶ.ᲈᛵᲇᛶ(str7, str8, l);
                            String string7 = l2 != null ? l2.toString() : null;
                            r33.ᲁᲈᲁᛶ = string7;
                            if (string7 != null && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(textView12.getText().toString(), string7)) {
                                textView12.setText(string7);
                            }
                        }
                    }
                }
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("保存成功");
                if (r27 != null) {
                    r27.ᲈᛵᲇᛶ();
                }
                r28.ᛶᛵ();
                return;
            case 17:
                ᛷᛷᛳᛸ r35 = (ᛷᛷᛳᛸ) this.ᲁᲈᲁᛶ;
                ᛴᛶᛱᛵ r36 = (ᛴᛶᛱᛵ) this.ᛸᛳᛱᛷ;
                Context context6 = (Context) this.ᛲᛲᛸᲈ;
                ᛴᲈᲁᛷ r37 = ᛴᲈᲁᛷ.ᛲᲁᛷᛶ();
                r37.ᛳᛶᲇᛵ(r35.ᛴᛱᛲᛵ);
                r37.ᛳᛵᲀᛶ(r36.ᲈᛵᲇᛶ);
                r37.ᲀᲈᛳᲁ = "关闭";
                r37.ᛸᲀᲇᛲ();
                r37.ᲈᛵᛷᛶ("保存", new ᲈᛲᲁᛳ(r35, r36, false ? 1 : 0));
                r37.ᛷᲀᛸᛶ(context6);
                return;
            case 18:
                final Context context7 = (Context) this.ᛲᛲᛸᲈ;
                final TextView textView13 = (TextView) this.ᲁᲈᲁᛶ;
                final FrameLayout frameLayout = (FrameLayout) this.ᛸᛳᛱᛷ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                final int i7 = ᛷᛸᛵᛴ.ᛶᛲᲈᲈ() == 4 ? 9 : 4;
                final String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(i7 == 4 ? -390580575670272L : -390597755539456L);
                new AlertDialog.Builder(context7).setTitle("切换手势类型").setMessage("确定要切换到" + str9 + "吗？\n切换后将清空原有的手势配置，需要重新设置。").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: yyds.ᛷᲈᲈᛶ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i8) {
                        byte b3 = i7;
                        String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(b3 == 4 ? -390297107828736L : -390331467567104L);
                        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛷᛸᛵᛴ.ᲁᛵᛷᛳ(str10);
                        ᛷᛸᛵᛴ.ᛲᛸᛱᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(b3 == 4 ? -390408776978432L : -390443136716800L));
                        ᛷᛸᛵᛴ.ᛶᲈᛴ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[101], Integer.valueOf(b3));
                        TextView textView14 = textView13;
                        String str11 = str9;
                        textView14.setText(str11);
                        FrameLayout frameLayout2 = frameLayout;
                        frameLayout2.animate().alpha(0.0f).setDuration(200L).withEndAction(new ᲈᲈᲁᲀ(frameLayout2, context7, (byte) 19)).start();
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已切换到" + str11 + "，请重新设置手势");
                    }
                }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                return;
            case 19:
                View view4 = (View) this.ᛲᛲᛸᲈ;
                List list5 = (List) this.ᲁᲈᲁᛶ;
                TextView textView14 = (TextView) this.ᛸᛳᛱᛷ;
                Context context8 = view4.getContext();
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context8);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                float f = ᛷᛸᛵᛴ.ᛳᛷᲀᛵ();
                if (list5.isEmpty()) {
                    list5 = ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(list5, Float.valueOf(f)));
                } else {
                    Iterator it2 = list5.iterator();
                    do {
                        if (!it2.hasNext()) {
                            list5 = ᲈᛴᛱᛵ.ᛲᛸᛱᛷ(ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(list5, Float.valueOf(f)));
                        }
                    } while (Math.abs(((Number) it2.next()).floatValue() - f) >= 1.0E-4f);
                }
                List list6 = list5;
                ᲈᲈᛵᛱ r38 = (ᲈᲈᛵᛱ) ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(list6).iterator();
                if (r38.ᲁᲈᲁᛶ) {
                    next = r38.next();
                    if (r38.ᲁᲈᲁᛶ) {
                        float fAbs = Math.abs(((Number) list6.get(((Number) next).intValue())).floatValue() - f);
                        do {
                            Object next2 = r38.next();
                            float fAbs2 = Math.abs(((Number) list6.get(((Number) next2).intValue())).floatValue() - f);
                            next = next;
                            if (Float.compare(fAbs, fAbs2) > 0) {
                                next = next2;
                                fAbs = fAbs2;
                            }
                        } while (r38.ᲁᲈᲁᛶ);
                    }
                }
                Integer num = (Integer) next;
                int iIntValue = num != null ? num.intValue() : 2;
                ᛴᲈᲁᛷ r39 = ᛴᲈᲁᛷ.ᲀᛷᛲᲈ(context8);
                r39.ᛱᛸᛷᛸ = "长按倍速";
                r39.ᛸᲀᲇᛲ();
                r39.ᲇᛵᲀᛷ = "选择按住视频两侧时的临时播放速度";
                r39.ᛸᲀᲇᛲ();
                ArrayList arrayList5 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list6, 10));
                Iterator it3 = list6.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(((Number) it3.next()).floatValue())}, 1, "%.1f", -330227695226880L).concat("x"));
                }
                r39.ᛳᛵᲀᛶ(arrayList5);
                r39.ᛳᛶᲇᛵ(iIntValue);
                r39.ᲈᛵᛷᛶ("保存", new ᛳᲀᛲᛳ(list6, textView14, (byte) 2));
                r39.ᲀᲈᛳᲁ = "取消";
                r39.ᛸᲀᲇᛲ();
                r39.ᛷᲀᛸᛶ(context8);
                return;
            case 20:
                ᲇᲇᛱᛱ r40 = (ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ;
                Set set = (Set) this.ᲁᲈᲁᛶ;
                ᛷᛸᛲᲁ r41 = (ᛷᛸᛲᲁ) this.ᛸᛳᛱᛷ;
                ᛶᲁᛷᲇ r42 = r41.ᛶᛴᛵᲁ;
                if (r40.ᛴᛱᛲᛵ) {
                    return;
                }
                boolean zContains = set.contains(r42.ᛶᛴᛵᲁ);
                String str10 = r42.ᛶᛴᛵᲁ;
                if (zContains) {
                    set.remove(str10);
                } else {
                    set.add(str10);
                }
                ᛷᛸᛵᛴ r43 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String str11 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(set, "|", null, null, null, 62);
                r43.getClass();
                ᛷᛸᛵᛴ.ᛲᲁᲈᛵ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[226], str11);
                ViewParent parent = r41.ᲈᛵᲇᛶ.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    TransitionManager.beginDelayedTransition(viewGroup, new AutoTransition().setDuration(200L));
                }
                ᛱᛶᲀᲁ.ᲇᲀᛴᛸ(set, r41);
                return;
            case 21:
                ᲁᲁᲁᛷ r44 = (ᲁᲁᲁᛷ) this.ᲁᲈᲁᛶ;
                AlertDialog alertDialog5 = (AlertDialog) this.ᛸᛳᛱᛷ;
                Context context9 = (Context) this.ᛲᛲᛸᲈ;
                String str12 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ((EditText) r44.ᲀᛵᛵᲁ);
                if (str12.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(((RadioButton) r44.ᲁᲈᛳᛸ).isChecked() ? -372765051326464L : -372795116097536L));
                    return;
                }
                if (((RadioButton) r44.ᛶᛲᲁᲀ).isChecked()) {
                    alertDialog5.dismiss();
                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(context9, str12, "");
                    return;
                }
                ᛶᛸᛵᛶ.ᛵᛸᛵᛴ(r44, true);
                ᲈᛶᛱᲈ r45 = ᲈᛶᛱᲈ.ᛶᛴᛵᲁ;
                ᛳᲈᲁᛲ r46 = new ᛳᲈᲁᛲ((Object) alertDialog5, context9, (Object) r44, (byte) 11);
                r45.getClass();
                String string8 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str12).toString();
                for (Object obj6 : ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("抖音号：", "抖音号:")) {
                    if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string8, (String) obj6, false)) {
                        obj3 = obj6;
                        str = (String) obj3;
                        if (str != null) {
                            string8 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string8, str)).toString();
                        }
                        string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string8, "@")).toString();
                        if (string2.length() == 0) {
                            r46.ᲁᲈᲁᛶ(ᲇᛲᲇᛴ.ᛶᛴᛵᲁ);
                            return;
                        } else {
                            ᲈᛶᛱᲈ.ᲇᛲᛲᛳ.execute(new ᲈᲈᲁᲀ(r46, string2, (byte) 22));
                            return;
                        }
                    }
                }
                str = (String) obj3;
                if (str != null) {
                    string8 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string8, str)).toString();
                }
                string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(ᛷᛶᲈᛳ.ᲇᛴᲈᲈ(string8, "@")).toString();
                if (string2.length() == 0) {
                    r46.ᲁᲈᲁᛶ(ᲇᛲᲇᛴ.ᛶᛴᛵᲁ);
                    return;
                } else {
                    ᲈᛶᛱᲈ.ᲇᛲᛲᛳ.execute(new ᲈᲈᲁᲀ(r46, string2, (byte) 22));
                    return;
                }
            case 22:
                ᲀᛶᲀᛶ r47 = (ᲀᛶᲀᛶ) this.ᲁᲈᲁᛶ;
                Object obj7 = this.ᛸᛳᛱᛷ;
                Context context10 = (Context) this.ᛲᛲᛸᲈ;
                int i8 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛱᛱᛷᛲ r48 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(r47.ᛶᛴᛵᲁ).ᛳᲈᲁᛲ();
                r48.ᛱᛸᛷᛸ = new ᛴᲈᛶᛱ((byte) 29);
                r48.ᛴᛱᛲᛵ();
                ᛴᛳᲁᛳ r49 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r48.ᛶᛴᛵᲁ());
                PopupWindow popupWindow = r49 != null ? (PopupWindow) r49.ᲁᛱᲀᲈ(new Object[0]) : null;
                ᲈᛳᛳᛲ r50 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj7).ᛵᲇᛴᲇ();
                r50.ᲁᲈᲁᛶ = "com.ss.android.ugc.aweme.emoji.base.BaseEmoji";
                ᲀᛱᲀᲈ r51 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r50.ᛶᛴᛵᲁ());
                Object obj8 = r51 != null ? r51.ᛶᲈᛸ() : null;
                Object[] objArr = new Object[0];
                if (obj8 != null) {
                    try {
                        ᛷᛲᛴᛵ r52 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj8);
                        ((ᛷᛵᲁᛶ) r52.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r53 = r52.ᛳᲈᲁᛲ();
                        r53.ᛸᛲᛵᲁ();
                        r53.ᲈᛵᲇᛶ = "getDetailEmoji";
                        ᛴᛳᲁᛳ r54 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r53.ᛶᛴᛵᲁ());
                        if (r54 != null) {
                            obj2 = r54.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj2 = null;
                        }
                        if (!(obj2 instanceof Emoji)) {
                            obj2 = null;
                        }
                        emoji = (Emoji) obj2;
                    } catch (Exception e) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e);
                        emoji = null;
                    }
                    break;
                } else {
                    obj2 = null;
                    if (!(obj2 instanceof Emoji)) {
                        obj2 = null;
                    }
                    emoji = (Emoji) obj2;
                    break;
                }
                if (emoji != null) {
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    String str13 = "emoji = " + emoji;
                    if (str13.length() != 0) {
                        int length = str13.length();
                        while (i < length) {
                            int i9 = i + 2000;
                            if (i9 > length) {
                                i9 = length;
                            }
                            String strSubstring = str13.substring(i, i9);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i9;
                        }
                    }
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛶᛴᛷᲀ(emoji, context10, next, b));
                    return;
                }
                return;
            case 23:
                ᛷᛷᛳᛸ r55 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᲀᛸᛶᛱ r56 = (ᲀᛸᛶᛱ) this.ᲁᲈᲁᛶ;
                ᛷᛷᛳᛸ r57 = (ᛷᛷᛳᛸ) this.ᛸᛳᛱᛷ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                b2 = ᛷᛸᛵᛴ.ᛶᛶᛴᛶ() != 5 ? (byte) 0 : (byte) 1;
                if (b2 != 0) {
                    ᛷᛸᛵᛴ.ᲁᛱᲀᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[32], 0);
                    if (r55.ᛴᛱᛲᛵ == 5) {
                        r55.ᛴᛱᛲᛵ = 0;
                        ᛲᲈᲈᛱ.ᲇᛸᛵᛶ(r56, r55);
                    }
                }
                ᛲᛱᲈᲁ r58 = ᛲᛱᲈᲁ.ᛶᛴᛵᲁ;
                synchronized (ᛲᛱᲈᲁ.ᲈᛵᲇᛶ) {
                    ᛲᛱᲈᲁ.ᲇᛲᛲᛳ++;
                    z = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(ᛷᛸᛵᛴ.ᛲᛱᛴᛸ());
                    ᛷᛸᛵᛴ.ᲁᛲᲈᛶ("");
                    ᛷᛸᛵᛴ.ᛶᲈᛴ(UUID.randomUUID().toString());
                    ᛲᛱᲈᲁ.ᛸᛲᛵᲁ = null;
                    ᛲᛱᲈᲁ.ᲇᛸᛵᛶ = null;
                }
                if (z) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("当前没有自定义背景图片");
                } else {
                    ᛲᛱᲈᲁ.ᛴᛱᛲᛵ();
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("自定义背景图片已清除");
                }
                if (b2 != 0) {
                    ᲁᛷᛸᲀ.ᛸᲀᲇᛲ();
                }
                ᛲᲈᲈᛱ.ᛸᛲᛵᲁ(r56, r57);
                return;
            case 24:
                ᛷᛷᛳᛸ r59 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                TextView textView15 = (TextView) this.ᲁᲈᲁᛶ;
                ᛶᲈᲇᛸ r60 = (ᛶᲈᲇᛸ) this.ᛸᛳᛱᛷ;
                int i10 = (r59.ᛴᛱᛲᛵ + 1) % 3;
                r59.ᛴᛱᛲᛵ = i10;
                textView15.setText(i10 != 1 ? i10 != 2 ? "保存时间" : "分类" : "评论时间");
                r60.ᲈᛵᲇᛶ();
                return;
            default:
                ᛱᛱᛴᲇ r61 = (ᛱᛱᛴᲇ) this.ᲁᲈᲁᛶ;
                Context context11 = (Context) this.ᛲᛲᛸᲈ;
                ᛱᛷᲇᛸ r62 = (ᛱᛷᲇᛸ) this.ᛸᛳᛱᛷ;
                String str14 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r61.ᲀᛵᛵᲁ);
                String str15 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r61.ᲁᲈᛳᛸ);
                String str16 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r61.ᛲᛲᛸᲈ);
                if (str14.length() == 0 || str15.length() == 0 || str16.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请填写完整信息");
                    return;
                }
                ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                SharedPreferences.Editor editorEdit = ᛸᛶᛴᛶ.ᲈᛵᲇᛶ(context11).edit();
                editorEdit.putString("server_url", str14);
                editorEdit.putString("username", str15);
                editorEdit.putString("password", str16);
                editorEdit.apply();
                editorEdit.commit();
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString("server_url", str14);
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString("username", str15);
                ᲈᛶᲇᛷ.ᛶᛴᛵᲁ().putString("password", str16);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("配置已保存");
                r62.ᛶᛵ();
                return;
        }
    }

    public /* synthetic */ ᲈᛶᛱᛳ(Object obj, Context context, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = obj2;
    }

    public /* synthetic */ ᲈᛶᛱᛳ(Object obj, Object obj2, Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = obj2;
        this.ᛲᛲᛸᲈ = context;
    }

    public /* synthetic */ ᲈᛶᛱᛳ(Object obj, Object obj2, Object obj3, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
    }
}

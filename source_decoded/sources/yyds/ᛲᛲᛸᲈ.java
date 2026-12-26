package yyds;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemes.MainActivity;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᛲᛸᲈ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᛲᛸᲈ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0235  */
    /* JADX WARN: Code duplicated, block: B:59:0x026b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0270  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        View view2;
        Object objInvoke;
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        ᛸᛳᛱᛷ r5 = 0;
        File file = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛸᛳᛱᛷ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ.ᲁᲈᲁᛶ((ᲇᛸᛵᛶ) this.ᲁᲈᲁᛶ);
                break;
            case 1:
                ᲈᲇᛱᲁ r1 = (ᲈᲇᛱᲁ) this.ᛲᛲᛸᲈ;
                Object obj5 = ((ᛶᲀᛳᛲ) this.ᲁᲈᲁᛶ).ᛴᛱᛲᛵ;
                ᲈᲀᛳᛷ.ᛸᛴᲈᛳ(r1, obj5 != null ? (ᛸᛳᛱᛷ) obj5 : 0);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已刷新运行时捕获结果");
                break;
            case 2:
                ᛳᛵᲁᲇ r2 = (ᛳᛵᲁᲇ) this.ᛲᛲᛸᲈ;
                ᲈᛱᲇᛲ r0 = (ᲈᛱᲇᛲ) this.ᲁᲈᲁᛶ;
                ArrayList arrayList = r0.ᲈᛵᲇᛶ;
                int i = r2.ᲇᛲᛲᛳ();
                if (i != -1 && i < arrayList.size()) {
                    r0.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ(Integer.valueOf(i), arrayList.get(i));
                    break;
                }
                break;
            case 3:
                ((ᛶᛸᲁᛴ) ((ᲀᲀᛳᲁ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ).ᲁᲈᲁᛶ((ᛲᲁᲇᛶ) this.ᲁᲈᲁᛶ);
                break;
            case 4:
                TextView textView = (TextView) this.ᛲᛲᛸᲈ;
                Message message = (Message) this.ᲁᲈᲁᛶ;
                ᲁᛳᛳᲁ r3 = ᲁᛳᛳᲁ.ᛲᛲᛸᲈ;
                Context context = textView.getContext();
                r3.getClass();
                ᲁᛳᛳᲁ.ᲀᲈᛳᲁ(context, message);
                break;
            case 5:
                ((ᛳᲁᲀᛲ) this.ᛲᛲᛸᲈ).ᲇᛸᛵᛶ.ᲁᲈᲁᛶ((ᛱᛴᛱᛱ) this.ᲁᲈᲁᛶ);
                break;
            case 6:
                ᲇᛶᛱ r4 = (ᲇᛶᛱ) this.ᛲᛲᛸᲈ;
                ᛲᛴᲁᲁ r6 = (ᛲᛴᲁᲁ) this.ᲁᲈᲁᛶ;
                boolean z = r4.ᛲᛲᛸᲈ;
                LinkedHashMap linkedHashMap = r4.ᲈᛵᲇᛶ;
                if (z && !r4.ᲁᲈᲁᛶ && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r6.ᲇᛲᛲᛳ) && (obj = r6.ᛸᛲᛵᲁ) != null) {
                    if (linkedHashMap.remove(r6.ᲇᛲᛲᛳ) == null) {
                        linkedHashMap.put(r6.ᲇᛲᛲᛳ, obj);
                    }
                    ᛵᛷ.ᛲᛲᛸᲈ.getClass();
                    ᛵᛷ.ᛷᲀᛸᛶ(r4);
                    ᛵᛷ.ᛶᛱᛸᛲ(r4, r6);
                    break;
                }
                break;
            case 7:
                ᛷᛷᲈᛸ r7 = (ᛷᛷᲈᛸ) this.ᛲᛲᛸᲈ;
                ᛷᲀᛴᛱ r8 = (ᛷᲀᛴᛱ) this.ᲁᲈᲁᛶ;
                ᛱᛴᛲᲀ r9 = ᛱᛴᛲᲀ.ᛶᛴᛵᲁ;
                ᛱᛴᛲᲀ.ᲈᛵᲇᛶ = null;
                r7.ᛸᛲᛵᲁ();
                r8.ᲈᛵᲇᛶ();
                break;
            case 8:
                Field field = (Field) this.ᛲᛲᛸᲈ;
                WeakReference weakReference = (WeakReference) this.ᲁᲈᲁᛶ;
                try {
                    if (field != null) {
                        file = (File) ᛳᛵᛵᛵ.ᲁᲈᛳᛸ.get(weakReference.get());
                    } else {
                        String str = ᲈᛵᛵᲇ.ᛷᲀᛴᛱ;
                        if (str != null) {
                            file = new File(str);
                        }
                    }
                    File file2 = file;
                    if (file2 != null) {
                        ᛴᛳᛳᛵ.ᛶᛷᛷᛶ(view.getContext(), view.getContext().getExternalFilesDir(Environment.DIRECTORY_MUSIC).getAbsolutePath(), "选择音频", new ᛸᛲᛶᛷ(field, view, weakReference, file2, (byte) 0), 1);
                    } else {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("当前语音预览未就绪");
                    }
                } catch (Exception e) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("CommentAudioView " + e, e);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ("打开失败 " + e.getMessage());
                    return;
                }
                break;
            case 9:
                View view3 = (View) this.ᛲᛲᛸᲈ;
                TextView textView2 = (TextView) this.ᲁᲈᲁᛶ;
                Context context2 = view3.getContext();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛸᲁᲇᛱ.ᛳᲈᲁᛲ(context2, "评论文字过滤", "包含这些关键词的评论将被隐藏，一行一个关键词", (Set) ᛷᛸᛵᛴ.ᛶᛴᛵᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[85]), new ᛴᲈᛶᲈ(textView2, (byte) 0));
                break;
            case 10:
                ᛲᲈᛴᛵ.ᛵᲇᛴᲇ(((FrameLayout) this.ᛲᛲᛸᲈ).getContext(), (Aweme) this.ᲁᲈᲁᛶ);
                break;
            case 11:
                List list = (List) this.ᛲᛲᛸᲈ;
                Context context3 = (Context) this.ᲁᲈᲁᛶ;
                if (!list.isEmpty()) {
                    Object systemService = context3.getSystemService("clipboard");
                    ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("表情资源链接", ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list, "\n", null, null, null, 62)));
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已复制 " + list.size() + " 条资源链接");
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("没有可复制的资源链接");
                }
                break;
            case 12:
                String str2 = (String) this.ᛲᛲᛸᲈ;
                ᲈᲇᛱᲁ r10 = (ᲈᲇᛱᲁ) this.ᲁᲈᲁᛶ;
                String str3 = ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(str2, '/');
                EditText editText = (EditText) r10.ᲁᲈᛳᛸ;
                editText.setText(str3);
                editText.setSelection(str3.length());
                break;
            case 13:
                Context context4 = (Context) this.ᛲᛲᛸᲈ;
                EditText editText2 = (EditText) ((ᲈᲇᛱᲁ) this.ᲁᲈᲁᛶ).ᲁᲈᛳᛸ;
                Activity topActivity = context4 instanceof Activity ? (Activity) context4 : null;
                if (topActivity == null) {
                    topActivity = ActivityStack.getTopActivity();
                }
                if (topActivity == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法获取当前页面");
                } else {
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                    intent.addFlags(195);
                    try {
                        ᛶᲀᲇᛶ.ᲁᲈᲁᛶ = new WeakReference(editText2);
                        topActivity.startActivityForResult(Intent.createChooser(intent, "选择保存文件夹"), 6609);
                    } catch (ActivityNotFoundException e2) {
                        ᛶᲀᲇᛶ.ᲁᲈᲁᛶ = null;
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请安装文件管理器");
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("文件夹选择器未找到", e2);
                        return;
                    }
                }
                break;
            case 14:
                ᛷᲁᲈᛳ r11 = (ᛷᲁᲈᛳ) this.ᛲᛲᛸᲈ;
                ᲀᲀᛴᲁ r12 = (ᲀᲀᛴᲁ) this.ᲁᲈᲁᛶ;
                int i2 = r11.ᲇᛲᛲᛳ();
                if (i2 != -1) {
                    boolean zContains = r12.ᛸᛲᛵᲁ.contains(Integer.valueOf(i2));
                    boolean z2 = !zContains;
                    ᲀᲀᛴᲁ r13 = r11.ᛵᲇᛴᲇ;
                    LinkedHashSet linkedHashSet = r13.ᛸᛲᛵᲁ;
                    if (!zContains ? linkedHashSet.add(Integer.valueOf(i2)) : linkedHashSet.remove(Integer.valueOf(i2))) {
                        r13.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(Integer.valueOf(linkedHashSet.size()));
                    }
                    r11.ᛸᛳᛶᲁ(z2);
                }
                break;
            case 15:
                ((ᲁᛲᲁᛲ) this.ᛲᛲᛸᲈ).ᛵᲇᛴᲇ.ᲁᲈᲁᛶ((ᲈᛶᛶᛱ) this.ᲁᲈᲁᛶ);
                break;
            case 16:
                Context context5 = (Context) this.ᛲᛲᛸᲈ;
                ᛷᲇᲁᲇ r14 = (ᛷᲇᲁᲇ) this.ᲁᲈᲁᛶ;
                ImageView imageView = new ImageView(context5);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) ((320.0f * context5.getResources().getDisplayMetrics().density) + 0.5f)));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setAdjustViewBounds(true);
                ᛵᛵᛱᲈ r15 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView);
                File file3 = new File(r14.ᲇᛲᛲᛳ());
                r15.getClass();
                new ᛱᲁᛸᲇ(r15.ᛴᛱᛲᛵ, r15, Drawable.class, r15.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(file3).ᛳᲈᲁᛲ(imageView);
                new AlertDialog.Builder(context5).setTitle("续火图片 " + r14.ᲇᛸᛵᛶ() + 'x' + r14.ᛶᛴᛵᲁ()).setView(imageView).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).show();
                break;
            case 17:
                ᛳᲇᲁᛱ r16 = (ᛳᲇᲁᛱ) this.ᛲᛲᛸᲈ;
                ᛳᛵᛳ r17 = (ᛳᛵᛳ) this.ᲁᲈᲁᛶ;
                ᲀᛸᲁᛱ r18 = r16.ᛴᛱᛲᛵ;
                if (r18 != null) {
                    r18.ᲁᲈᲁᛶ(r17);
                }
                break;
            case 18:
                MainActivity mainActivity = (MainActivity) this.ᛲᛲᛸᲈ;
                ᛴᛳᛲᛶ r19 = (ᛴᛳᛲᛶ) this.ᲁᲈᲁᛶ;
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᛲᛲᛸᲈ(r19);
                break;
            case 19:
                ᛴᛳᛲᛶ r20 = (ᛴᛳᛲᛶ) this.ᛲᛲᛸᲈ;
                ᲈᛶᛴᛵ r21 = (ᲈᛶᛴᛵ) this.ᲁᲈᲁᛶ;
                TextView textView3 = r20.ᲈᛴᛱᲇ;
                MainActivity mainActivity2 = r20.ᲇᲀᛴᛸ;
                ᛶᛵᲀᛱ r22 = mainActivity2.ᛱᛸᛷᛸ;
                if (r22 != null) {
                    mainActivity2.ᛲᛲᛸᲈ(textView3);
                    textView3.setEnabled(false);
                    textView3.setText("申请中…");
                    try {
                        r22.ᲁᲈᲁᛶ(Collections.singletonList(r21.ᲈᛵᲇᛶ), new ᛴᛲᛳᛴ(mainActivity2, r20, r21));
                        obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } catch (Throwable th) {
                        obj2 = new ᛴᲇᛴᛶ(th);
                    }
                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                    if (th2 != null) {
                        textView3.setEnabled(true);
                        textView3.setText("申请作用域");
                        Context context6 = r20.getContext();
                        String message2 = th2.getMessage();
                        if (message2 == null) {
                            message2 = "未知错误";
                        }
                        Toast.makeText(context6, "申请作用域失败：".concat(message2), 0).show();
                    }
                } else {
                    Toast.makeText(r20.getContext(), "未连接到 Xposed 服务", 0).show();
                }
                break;
            case 20:
                String str4 = (String) this.ᛲᛲᛸᲈ;
                ViewGroup viewGroup = (ViewGroup) this.ᲁᲈᲁᛶ;
                ᲇᛱᲇᛴ.ᛶᛴᛵᲁ.getClass();
                String str5 = ᲇᛱᲇᛴ.ᛶᛴᛵᲁ(null, null, "user", str4);
                if (str5 != null) {
                    ᛱᲇᛵ.ᲁᲈᲁᛶ(ᛱᲇᛵ.ᛲᛲᛸᲈ, viewGroup.getContext(), "DYXPOSED_COMMENT_SHARE", str5, "主页口令已复制", 24);
                    ᛱᛸᛲᲀ r23 = ᛱᛸᛲᲀ.ᛲᛲᛸᲈ;
                    Context context7 = viewGroup.getContext();
                    r23.getClass();
                    ᛱᛸᛲᲀ.ᲀᲈᛳᲁ(context7);
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("主页信息不完整，无法分享");
                }
                break;
            case 21:
                Object obj6 = this.ᛲᛲᛸᲈ;
                ViewGroup viewGroup2 = (ViewGroup) this.ᲁᲈᲁᛶ;
                ᛶᲇᛷᛳ.ᛲᛲᛸᲈ.getClass();
                Object[] objArr = new Object[0];
                if (obj6 != null) {
                    try {
                        int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj6);
                        ((ᛷᛵᲁᛶ) r110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r111 = r110.ᛳᲈᲁᛲ();
                        r111.ᛸᛲᛵᲁ();
                        r111.ᲈᛵᲇᛶ = "getParentFragment";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r24 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r111.ᛶᛴᛵᲁ());
                        if (r24 != null) {
                            obj3 = r24.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj3 = null;
                        }
                    } catch (Exception e3) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e3);
                    }
                } else {
                    obj3 = null;
                }
                if (obj3 == null) {
                    obj3 = null;
                }
                Object[] objArr2 = new Object[0];
                if (obj3 != null) {
                    try {
                        int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r25 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj3);
                        ((ᛷᛵᲁᛶ) r25.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r26 = r25.ᛳᲈᲁᛲ();
                        r26.ᛸᛲᛵᲁ();
                        r26.ᲈᛵᲇᛶ = "getView";
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r27 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r26.ᛶᛴᛵᲁ());
                        if (r27 != null) {
                            obj4 = r27.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj4 = null;
                        }
                        if (!(obj4 instanceof View)) {
                            obj4 = null;
                        }
                        view2 = (View) obj4;
                    } catch (Exception e4) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("callMethod error", e4);
                        view2 = null;
                    }
                } else {
                    obj4 = null;
                    if (!(obj4 instanceof View)) {
                        obj4 = null;
                    }
                    view2 = (View) obj4;
                }
                if (view2 != null && view2.isAttachedToWindow()) {
                    try {
                        objInvoke = obj6.getClass().getMethod("dismissAllowingStateLoss", null).invoke(obj6, null);
                    } catch (Throwable th3) {
                        objInvoke = new ᛴᲇᛴᛶ(th3);
                    }
                    Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                    if (th4 != null) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("主页作品到底: 关闭更多面板失败", th4);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("关闭面板失败，请重试");
                    } else if (viewGroup2.isAttachedToWindow()) {
                        viewGroup2.addOnAttachStateChangeListener(new ᲁᛸᛳᲁ((View) viewGroup2, (Object) view2, b));
                    } else if (view2.isAttachedToWindow()) {
                        view2.post(new ᛵᲁᲈᲁ(view2, (byte) 15));
                    }
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("未找到当前主页作品列表");
                }
                break;
            case 22:
                Context context8 = (Context) this.ᛲᛲᛸᲈ;
                EditText editText3 = (EditText) this.ᲁᲈᲁᛶ;
                Activity topActivity2 = context8 instanceof Activity ? (Activity) context8 : null;
                if (topActivity2 == null) {
                    topActivity2 = ActivityStack.getTopActivity();
                }
                if (topActivity2 == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("无法获取当前页面");
                } else {
                    Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                    intent2.addFlags(195);
                    try {
                        ᛲᲈᛴᛵ.ᲇᛸᛵᛶ = new WeakReference(editText3);
                        topActivity2.startActivityForResult(Intent.createChooser(intent2, "选择保存文件夹"), 6608);
                    } catch (ActivityNotFoundException e5) {
                        ᛲᲈᛴᛵ.ᲇᛸᛵᛶ = null;
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("请安装文件管理器");
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("文件夹选择器未找到", e5);
                        return;
                    }
                }
                break;
            case 23:
                Context context9 = (Context) this.ᛲᛲᛸᲈ;
                ᛴᛵᛶᛸ r28 = (ᛴᛵᛶᛸ) this.ᲁᲈᲁᛶ;
                ᲁᛳᲇᛳ r29 = new ᲁᛳᲇᛳ();
                r29.ᛶᛲᲁᲀ = context9;
                r29.ᲁᛱᲀᲈ = "全局 DPI";
                r29.ᛶᛱᛸᛲ();
                r29.ᛷᲀᛴᛱ = "输入 0 跟随系统；可输入 160-960。数值越大界面越大，越小界面越紧凑，重启抖音后生效。";
                r29.ᛶᛱᛸᛲ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                int i5 = ᛷᛸᛵᛴ.ᲇᛱᲈᛵ();
                Integer numValueOf = Integer.valueOf(i5);
                if (i5 == 0) {
                    numValueOf = null;
                }
                String string = numValueOf != null ? numValueOf.toString() : null;
                if (string == null) {
                    string = "";
                }
                r29.ᲁᛳᛵᲀ = string;
                r29.ᛶᛱᛸᛲ();
                r29.ᛶᛵ = "0 或 420";
                r29.ᛶᛱᛸᛲ();
                ᛳᲈᛵᛱ r30 = new ᛳᲈᛵᛱ();
                r30.ᲈᛵᲇᛶ = (byte) 2;
                r30.ᛶᛴᛵᲁ = 3;
                r30.ᛸᛲᛵᲁ = true;
                r29.ᛶᛱᛸᛲ = r30;
                r29.ᛶᛱᛸᛲ();
                ᲈᛱᲁᛷ r31 = new ᲈᛱᲁᛷ(r28, b);
                r29.ᛵᛱᛲᛴ = "保存";
                r29.ᛸᛲᲁᲀ = r31;
                r29.ᛶᛱᛸᛲ();
                r29.ᛶᛲᲈᲈ = "取消";
                r29.ᛶᛱᛸᛲ();
                r29.ᛳᛱᲈᛳ();
                break;
            case 24:
                ᛷᛷᛳᛸ r32 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᛴᛶᛱᛵ r33 = (ᛴᛶᛱᛵ) this.ᲁᲈᲁᛶ;
                ᛴᲈᲁᛷ r34 = ᛴᲈᲁᛷ.ᛲᲁᛷᛶ();
                r34.ᛳᛶᲇᛵ(r32.ᛴᛱᛲᛵ);
                r34.ᛳᛵᲀᛶ(r33.ᲈᛵᲇᛶ);
                r34.ᲀᲈᛳᲁ = "关闭";
                r34.ᛸᲀᲇᛲ();
                r34.ᲈᛵᛷᛶ("保存", new ᲈᛲᲁᛳ(r32, r33, b3));
                r34.ᛷᲀᛸᛶ(view.getContext());
                break;
            case 25:
                ArrayList arrayList2 = (ArrayList) this.ᛲᛲᛸᲈ;
                ᲁᛲᛵᛲ r35 = (ᲁᛲᛵᛲ) this.ᲁᲈᲁᛶ;
                List list3 = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ r36 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String str6 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᲁᲇᲇᛴ.ᛶᛴᛵᲁ, "|", null, null, new ᛴᲈᛶᛱ((byte) 18), 30);
                r36.getClass();
                ᲈᲀᲈᲀ r37 = ᛷᛸᛵᛴ.ᛲᛸᲇᲇ;
                ᛳᛲᲇᲇ[] r38 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                r37.ᲇᛲᛲᛳ(r38[132], str6);
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15591276023808L);
                ᛷᛸᛵᛴ.ᛲᲈᲁᛷ.ᲇᛲᛲᛳ(r38[133], linkedHashSet2);
                arrayList2.clear();
                arrayList2.addAll(ᲁᲇᲇᛴ.ᛶᛴᛵᲁ());
                r35.ᲇᛲᛲᛳ();
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已恢复默认");
                break;
            case 26:
                ᲀᛲᲇᛸ r39 = (ᲀᛲᲇᛸ) this.ᛲᛲᛸᲈ;
                ᛵᲁᲇᛵ r40 = (ᛵᲁᲇᛵ) this.ᲁᲈᲁᛶ;
                List list4 = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                Set set = ᛷᛸᛵᛴ.ᛲᲈᛳᲀ();
                String str7 = r39.ᛶᛴᛵᲁ;
                boolean zContains2 = set.contains(str7);
                Set set2 = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(ᛷᛸᛵᛴ.ᛲᲈᛳᲀ());
                if (zContains2) {
                    set2.remove(str7);
                } else {
                    set2.add(str7);
                }
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15591276023808L);
                ᛷᛸᛵᛴ.ᛲᲈᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[133], set2);
                r40.ᛸᛳᛶᲁ(zContains2);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("已保存");
                break;
            case 27:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛷᛵᛳᛲ((Context) this.ᛲᛲᛸᲈ, (Aweme) this.ᲁᲈᲁᛶ, r5, b2));
                break;
            case 28:
                ᛷᛷᲈᛸ r41 = (ᛷᛷᲈᛸ) this.ᛲᛲᛸᲈ;
                ᛷᛲᲁᛶ r42 = (ᛷᛲᲁᛶ) this.ᲁᲈᲁᛶ;
                r41.ᛸᛲᛵᲁ();
                r42.ᲈᛵᲇᛶ();
                break;
            default:
                ᲇᲇᛱᛱ r43 = (ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ;
                ᛱᛱᛴᲇ r44 = (ᛱᛱᛴᲇ) this.ᲁᲈᲁᛶ;
                r43.ᛴᛱᛲᛵ = !r43.ᛴᛱᛲᛵ;
                ᛸᲀᛱᛳ.ᛲᛴᲁᛷ(r44, r43);
                break;
        }
    }
}

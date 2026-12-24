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
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᛲᛸᲈ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛲᛲᛸᲈ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x0300  */
    /* JADX WARN: Code duplicated, block: B:62:0x0305  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r5v36 */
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
                if (obj5 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-375011319222272L);
                } else {
                    r5 = (ᛸᛳᛱᛷ) obj5;
                }
                ᲈᲀᛳᛷ.ᛸᛴᲈᛳ(r1, r5);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-375045678960640L));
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1254929859088384L);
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
                        File externalFilesDir = view.getContext().getExternalFilesDir(Environment.DIRECTORY_MUSIC);
                        Context context2 = view.getContext();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1014325791166464L);
                        String absolutePath = externalFilesDir.getAbsolutePath();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1014394510643200L);
                        ᛴᛳᛳᛵ.ᛶᛷᛷᛶ(context2, absolutePath, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1014484704956416L), new ᛸᛲᛶᛷ(field, view, weakReference, file2, (byte) 0), 1);
                    } else {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1014282841493504L));
                    }
                } catch (Exception e) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1014506179792896L) + e;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
                    ᛱᛶᲀᲁ.ᲇᛵᲀᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1014583489204224L) + e.getMessage());
                    return;
                }
                break;
            case 9:
                View view3 = (View) this.ᛲᛲᛸᲈ;
                TextView textView2 = (TextView) this.ᲁᲈᲁᛶ;
                Context context3 = view3.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1325917078556672L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                Set set = (Set) ᛷᛸᛵᛴ.ᛶᛴᛵᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[85]);
                ᛴᲈᛶᲈ r10 = new ᛴᲈᛶᲈ(textView2, (byte) 0);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349340299694080L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349374659432448L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349439083941888L);
                ᛸᲁᲇᛱ.ᛳᲈᲁᛲ(context3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349512098385920L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349542163156992L), set, r10);
                break;
            case 10:
                FrameLayout frameLayout = (FrameLayout) this.ᛲᛲᛸᲈ;
                Aweme aweme = (Aweme) this.ᲁᲈᲁᛶ;
                Context context4 = frameLayout.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1247104428675072L);
                ᛲᲈᛴᛵ.ᛵᲇᛴᲇ(context4, aweme);
                break;
            case 11:
                List list = (List) this.ᛲᛲᛸᲈ;
                Context context5 = (Context) this.ᲁᲈᲁᛶ;
                if (!list.isEmpty()) {
                    Object systemService = context5.getSystemService(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331894142537728L));
                    ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331937092210688L), ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331967156981760L), null, null, null, 62)));
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331975746916352L) + list.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331997221752832L));
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-331846897897472L));
                }
                break;
            case 12:
                String str3 = (String) this.ᛲᛲᛸᲈ;
                ᲈᲇᛱᲁ r11 = (ᲈᲇᛱᲁ) this.ᲁᲈᲁᛶ;
                String str4 = ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(str3, '/');
                EditText editText = (EditText) r11.ᲁᲈᛳᛸ;
                editText.setText(str4);
                editText.setSelection(str4.length());
                break;
            case 13:
                Context context6 = (Context) this.ᛲᛲᛸᲈ;
                EditText editText2 = (EditText) ((ᲈᲇᛱᲁ) this.ᲁᲈᲁᛶ).ᲁᲈᛳᛸ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-363384842752000L);
                Activity topActivity = context6 instanceof Activity ? (Activity) context6 : null;
                if (topActivity == null) {
                    topActivity = ActivityStack.getTopActivity();
                }
                if (topActivity == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-362689058050048L));
                } else {
                    Intent intent = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-362727712755712L));
                    intent.addFlags(195);
                    try {
                        ᛶᲀᲇᛶ.ᲁᲈᲁᛶ = new WeakReference(editText2);
                        topActivity.startActivityForResult(Intent.createChooser(intent, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-362903806414848L)), 6609);
                    } catch (ActivityNotFoundException e2) {
                        ᛶᲀᲇᛶ.ᲁᲈᲁᛶ = null;
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-362938166153216L));
                        String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-362976820858880L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e2);
                        return;
                    }
                }
                break;
            case 14:
                ᛷᲁᲈᛳ r12 = (ᛷᲁᲈᛳ) this.ᛲᛲᛸᲈ;
                ᲀᲀᛴᲁ r13 = (ᲀᲀᛴᲁ) this.ᲁᲈᲁᛶ;
                int i2 = r12.ᲇᛲᛲᛳ();
                if (i2 != -1) {
                    boolean zContains = r13.ᛸᛲᛵᲁ.contains(Integer.valueOf(i2));
                    boolean z2 = !zContains;
                    ᲀᲀᛴᲁ r14 = r12.ᛵᲇᛴᲇ;
                    LinkedHashSet linkedHashSet = r14.ᛸᛲᛵᲁ;
                    if (!zContains ? linkedHashSet.add(Integer.valueOf(i2)) : linkedHashSet.remove(Integer.valueOf(i2))) {
                        r14.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(Integer.valueOf(linkedHashSet.size()));
                    }
                    r12.ᛸᛳᛶᲁ(z2);
                }
                break;
            case 15:
                ((ᲁᛲᲁᛲ) this.ᛲᛲᛸᲈ).ᛵᲇᛴᲇ.ᲁᲈᲁᛶ((ᲈᛶᛶᛱ) this.ᲁᲈᲁᛶ);
                break;
            case 16:
                Context context7 = (Context) this.ᛲᛲᛸᲈ;
                ᛷᲇᲁᲇ r15 = (ᛷᲇᲁᲇ) this.ᲁᲈᲁᛶ;
                ImageView imageView = new ImageView(context7);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) ((320.0f * context7.getResources().getDisplayMetrics().density) + 0.5f)));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setAdjustViewBounds(true);
                ᛵᛵᛱᲈ r16 = com.bumptech.glide.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(imageView);
                File file3 = new File(r15.ᲇᛲᛲᛳ());
                r16.getClass();
                new ᛱᲁᛸᲇ(r16.ᛴᛱᛲᛵ, r16, Drawable.class, r16.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(file3).ᛳᲈᲁᛲ(imageView);
                new AlertDialog.Builder(context7).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-334870554873856L) + r15.ᲇᛸᛵᛶ() + 'x' + r15.ᛶᛴᛵᲁ()).setView(imageView).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-334896324677632L), (DialogInterface.OnClickListener) null).show();
                break;
            case 17:
                ᛳᲇᲁᛱ r17 = (ᛳᲇᲁᛱ) this.ᛲᛲᛸᲈ;
                ᛳᛵᛳ r18 = (ᛳᛵᛳ) this.ᲁᲈᲁᛶ;
                ᲀᛸᲁᛱ r19 = r17.ᛴᛱᛲᛵ;
                if (r19 != null) {
                    r19.ᲁᲈᲁᛶ(r18);
                }
                break;
            case 18:
                MainActivity mainActivity = (MainActivity) this.ᛲᛲᛸᲈ;
                ᛴᛳᛲᛶ r20 = (ᛴᛳᛲᛶ) this.ᲁᲈᲁᛶ;
                List list2 = MainActivity.ᛴᛸᲁᛷ;
                mainActivity.ᛲᛲᛸᲈ(r20);
                break;
            case 19:
                ᛴᛳᛲᛶ r21 = (ᛴᛳᛲᛶ) this.ᛲᛲᛸᲈ;
                ᲈᛶᛴᛵ r22 = (ᲈᛶᛴᛵ) this.ᲁᲈᲁᛶ;
                TextView textView3 = r21.ᲈᛴᛱᲇ;
                MainActivity mainActivity2 = r21.ᲇᲀᛴᛸ;
                ᛶᛵᲀᛱ r23 = mainActivity2.ᛱᛸᛷᛸ;
                if (r23 != null) {
                    mainActivity2.ᛲᛲᛸᲈ(textView3);
                    textView3.setEnabled(false);
                    textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344398322831360L));
                    try {
                        r23.ᲁᲈᲁᛶ(Collections.singletonList(r22.ᲈᛵᲇᛶ), new ᛴᛲᛳᛴ(mainActivity2, r21, r22));
                        obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    } catch (Throwable th) {
                        obj2 = new ᛴᲇᛴᛶ(th);
                    }
                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                    if (th2 != null) {
                        textView3.setEnabled(true);
                        textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344419797667840L));
                        Context context8 = r21.getContext();
                        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344445567471616L);
                        String message2 = th2.getMessage();
                        if (message2 == null) {
                            message2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344484222177280L);
                        }
                        Toast.makeText(context8, str6.concat(message2), 0).show();
                    }
                } else {
                    Toast.makeText(r21.getContext(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1344333898321920L), 0).show();
                }
                break;
            case 20:
                String str7 = (String) this.ᛲᛲᛸᲈ;
                ViewGroup viewGroup = (ViewGroup) this.ᲁᲈᲁᛶ;
                ᲇᛱᲇᛴ r24 = ᲇᛱᲇᛴ.ᛶᛴᛵᲁ;
                String str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064508189052928L);
                r24.getClass();
                String str9 = ᲇᛱᲇᛴ.ᛶᛴᛵᲁ(null, null, str8, str7);
                if (str9 != null) {
                    ᛱᲇᛵ r25 = ᛱᲇᛵ.ᛲᛲᛸᲈ;
                    Context context9 = viewGroup.getContext();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064585498464256L);
                    ᛱᲇᛵ.ᲁᲈᲁᛶ(r25, context9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064654217940992L), str9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064753002188800L), 24);
                    ᛱᛸᛲᲀ r26 = ᛱᛸᛲᲀ.ᛲᛲᛸᲈ;
                    Context context10 = viewGroup.getContext();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064787361927168L);
                    r26.getClass();
                    ᛱᛸᛲᲀ.ᲀᲈᛳᲁ(context10);
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064529663889408L));
                }
                break;
            case 21:
                Object obj6 = this.ᛲᛲᛸᲈ;
                ViewGroup viewGroup2 = (ViewGroup) this.ᲁᲈᲁᛶ;
                ᛶᲇᛷᛳ.ᛲᛲᛸᲈ.getClass();
                String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053745001009152L);
                Object[] objArr = new Object[0];
                if (obj6 != null) {
                    try {
                        int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r110 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj6);
                        ((ᛷᛵᲁᛶ) r110.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r111 = r110.ᛳᲈᲁᛲ();
                        r111.ᛸᛲᛵᲁ();
                        r111.ᲈᛵᲇᛶ = str10;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r27 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r111.ᛶᛴᛵᲁ());
                        if (r27 != null) {
                            obj3 = r27.ᛶᲈᛸ(Arrays.copyOf(objArr, 0));
                        } else {
                            obj3 = null;
                        }
                    } catch (Exception e3) {
                        String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053822310420480L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str11, e3);
                    }
                } else {
                    obj3 = null;
                }
                if (obj3 == null) {
                    obj3 = null;
                }
                String str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053895324864512L);
                Object[] objArr2 = new Object[0];
                if (obj3 != null) {
                    try {
                        int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                        ᛷᛲᛴᛵ r28 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj3);
                        ((ᛷᛵᲁᛶ) r28.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                        ᛱᛱᛷᛲ r29 = r28.ᛳᲈᲁᛲ();
                        r29.ᛸᛲᛵᲁ();
                        r29.ᲈᛵᲇᛶ = str12;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1027240757825536L);
                        ᛴᛳᲁᛳ r30 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r29.ᛶᛴᛵᲁ());
                        if (r30 != null) {
                            obj4 = r30.ᛶᲈᛸ(Arrays.copyOf(objArr2, 0));
                        } else {
                            obj4 = null;
                        }
                        if (!(obj4 instanceof View)) {
                            obj4 = null;
                        }
                        view2 = (View) obj4;
                    } catch (Exception e4) {
                        String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1053929684602880L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str13, e4);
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
                        objInvoke = obj6.getClass().getMethod(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1054054238654464L), null).invoke(obj6, null);
                    } catch (Throwable th3) {
                        objInvoke = new ᛴᲇᛴᛶ(th3);
                    }
                    Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                    if (th4 != null) {
                        String str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1054161612836864L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str14, th4);
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1054234627280896L));
                    } else if (viewGroup2.isAttachedToWindow()) {
                        viewGroup2.addOnAttachStateChangeListener(new ᲁᛸᛳᲁ((View) viewGroup2, (Object) view2, b));
                    } else if (view2.isAttachedToWindow()) {
                        view2.post(new ᛵᲁᲈᲁ(view2, (byte) 15));
                    }
                } else {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1054002699046912L));
                }
                break;
            case 22:
                Context context11 = (Context) this.ᛲᛲᛸᲈ;
                EditText editText3 = (EditText) this.ᲁᲈᲁᛶ;
                Activity topActivity2 = context11 instanceof Activity ? (Activity) context11 : null;
                if (topActivity2 == null) {
                    topActivity2 = ActivityStack.getTopActivity();
                }
                if (topActivity2 == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-127324850229248L));
                } else {
                    Intent intent2 = new Intent(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-127363504934912L));
                    intent2.addFlags(195);
                    try {
                        ᛲᲈᛴᛵ.ᲇᛸᛵᛶ = new WeakReference(editText3);
                        topActivity2.startActivityForResult(Intent.createChooser(intent2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-127539598594048L)), 6608);
                    } catch (ActivityNotFoundException e5) {
                        ᛲᲈᛴᛵ.ᲇᛸᛵᛶ = null;
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-127573958332416L));
                        String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-127612613038080L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str15, e5);
                        return;
                    }
                }
                break;
            case 23:
                Context context12 = (Context) this.ᛲᛲᛸᲈ;
                ᛴᛵᛶᛸ r31 = (ᛴᛵᛶᛸ) this.ᲁᲈᲁᛶ;
                ᲁᛳᲇᛳ r32 = new ᲁᛳᲇᛳ();
                r32.ᛶᛲᲁᲀ = context12;
                r32.ᲁᛱᲀᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-116501532643328L);
                r32.ᛶᛱᛸᛲ();
                r32.ᛷᲀᛴᛱ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-116531597414400L);
                r32.ᛶᛱᛸᛲ();
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                int i5 = ᛷᛸᛵᛴ.ᲇᛱᲈᛵ();
                Integer numValueOf = Integer.valueOf(i5);
                if (i5 == 0) {
                    numValueOf = null;
                }
                String string = numValueOf != null ? numValueOf.toString() : null;
                if (string == null) {
                    string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-116737755844608L);
                }
                r32.ᲁᛳᛵᲀ = string;
                r32.ᛶᛱᛸᛲ();
                r32.ᛶᛵ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-116742050811904L);
                r32.ᛶᛱᛸᛲ();
                ᛳᲈᛵᛱ r33 = new ᛳᲈᛵᛱ();
                r33.ᲈᛵᲇᛶ = (byte) 2;
                r33.ᛶᛴᛵᲁ = 3;
                r33.ᛸᛲᛵᲁ = true;
                r32.ᛶᛱᛸᛲ = r33;
                r32.ᛶᛱᛸᛲ();
                String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-116776410550272L);
                ᲈᛱᲁᛷ r34 = new ᲈᛱᲁᛷ(r31, (byte) 2);
                r32.ᛵᛱᛲᛴ = str16;
                r32.ᛸᛲᲁᲀ = r34;
                r32.ᛶᛱᛸᛲ();
                r32.ᛶᛲᲈᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-116789295452160L);
                r32.ᛶᛱᛸᛲ();
                r32.ᛳᛱᲈᛳ();
                break;
            case 24:
                ᛷᛷᛳᛸ r35 = (ᛷᛷᛳᛸ) this.ᛲᛲᛸᲈ;
                ᛴᛶᛱᛵ r36 = (ᛴᛶᛱᛵ) this.ᲁᲈᲁᛶ;
                ᛴᲈᲁᛷ r37 = ᛴᲈᲁᛷ.ᛲᲁᛷᛶ();
                r37.ᛳᛶᲇᛵ(r35.ᛴᛱᛲᛵ);
                r37.ᛳᛵᲀᛶ(r36.ᲈᛵᲇᛶ);
                r37.ᲀᲈᛳᲁ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99983088422912L);
                r37.ᛸᲀᲇᛲ();
                r37.ᲈᛵᛷᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99995973324800L), new ᲈᛲᲁᛳ(r35, r36, b3));
                r37.ᛷᲀᛸᛶ(view.getContext());
                break;
            case 25:
                ArrayList arrayList2 = (ArrayList) this.ᛲᛲᛸᲈ;
                ᲁᛲᛵᛲ r38 = (ᲁᛲᛵᛲ) this.ᲁᲈᲁᛶ;
                List list3 = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ r39 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String str17 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(ᲁᲇᲇᛴ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-673215193550848L), null, null, new ᛴᲈᛶᛱ((byte) 18), 30);
                r39.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15556916285440L);
                ᲈᲀᲈᲀ r40 = ᛷᛸᛵᛴ.ᛲᛸᲇᲇ;
                ᛳᛲᲇᲇ[] r41 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
                r40.ᲇᛲᛲᛳ(r41[132], str17);
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15591276023808L);
                ᛷᛸᛵᛴ.ᛲᲈᲁᛷ.ᲇᛲᛲᛳ(r41[133], linkedHashSet2);
                arrayList2.clear();
                arrayList2.addAll(ᲁᲇᲇᛴ.ᛶᛴᛵᲁ());
                r38.ᲇᛲᛲᛳ();
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-386521831575552L));
                break;
            case 26:
                ᲀᛲᲇᛸ r42 = (ᲀᛲᲇᛸ) this.ᛲᛲᛸᲈ;
                ᛵᲁᲇᛵ r43 = (ᛵᲁᲇᛵ) this.ᲁᲈᲁᛶ;
                List list4 = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                Set set2 = ᛷᛸᛵᛴ.ᛲᲈᛳᲀ();
                String str18 = r42.ᛶᛴᛵᲁ;
                boolean zContains2 = set2.contains(str18);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-673185128779776L);
                Set set3 = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(ᛷᛸᛵᛴ.ᛲᲈᛳᲀ());
                if (zContains2) {
                    set3.remove(str18);
                } else {
                    set3.add(str18);
                }
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15591276023808L);
                ᛷᛸᛵᛴ.ᛲᲈᲁᛷ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[133], set3);
                r43.ᛸᛳᛶᲁ(zContains2);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-329205493010432L));
                break;
            case 27:
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛷᛵᛳᛲ((Context) this.ᛲᛲᛸᲈ, (Aweme) this.ᲁᲈᲁᛶ, r5, b2));
                break;
            case 28:
                ᛷᛷᲈᛸ r44 = (ᛷᛷᲈᛸ) this.ᛲᛲᛸᲈ;
                ᛷᛲᲁᛶ r45 = (ᛷᛲᲁᛶ) this.ᲁᲈᲁᛶ;
                r44.ᛸᛲᛵᲁ();
                r45.ᲈᛵᲇᛶ();
                break;
            default:
                ᲇᲇᛱᛱ r46 = (ᲇᲇᛱᛱ) this.ᛲᛲᛸᲈ;
                ᛱᛱᛴᲇ r47 = (ᛱᛱᛴᲇ) this.ᲁᲈᲁᛶ;
                r46.ᛴᛱᛲᛵ = !r46.ᛴᛱᛲᛵ;
                ᛸᲀᛱᛳ.ᛲᛴᲁᛷ(r47, r46);
                break;
        }
    }
}

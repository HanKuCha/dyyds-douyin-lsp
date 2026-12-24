package yyds;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLSocket;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛳᛳᛵ implements ᛱᛶᛸᲀ, ᛳᛳᛶᛸ, ᛳᛵᛷᛵ, ᲇᛸᲁᛷ, ᛶᛶᲈᛱ, ᛳᛱᛲᲇ, ᛳᛶᛲ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public static final ᛴᛳᛳᛵ ᛲᛲᛸᲈ = new ᛴᛳᛳᛵ(0);
    public static final ᲁᛲᛲᛷ ᲁᲈᲁᛶ = new ᲁᛲᛲᛷ(1);
    public static final ᲁᛲᛲᛷ ᛸᛳᛱᛷ = new ᲁᛲᛲᛷ(2);
    public static final ᛴᛳᛳᛵ ᲀᛵᛵᲁ = new ᛴᛳᛳᛵ(4);
    public static final ᛴᛳᛳᛵ ᛷᲈᛸᲀ = new ᛴᛳᛳᛵ(6);
    public static final ᛴᛳᛳᛵ ᲁᲈᛳᛸ = new ᛴᛳᛳᛵ(7);
    public static final ᛴᛳᛳᛵ ᛶᛲᲁᲀ = new ᛴᛳᛳᛵ(8);
    public static final /* synthetic */ ᛴᛳᛳᛵ ᲁᛱᲇᛳ = new ᛴᛳᛳᛵ(9);
    public static final /* synthetic */ ᛴᛳᛳᛵ ᛲᛴᲁᛷ = new ᛴᛳᛳᛵ(10);
    public static final ᛴᛳᛳᛵ ᲇᲈᛱᛵ = new ᛴᛳᛳᛵ(11);
    public static final ᛴᛳᛳᛵ ᛵᛷᛶ = new ᛴᛳᛳᛵ(12);
    public static final ᛴᛳᛳᛵ ᛸᛳᛶᲁ = new ᛴᛳᛳᛵ(14);

    public /* synthetic */ ᛴᛳᛳᛵ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    public static String ᛱᛸᛷᛸ() {
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) ᛷᛸᛵᛴ.ᛱᛳᲀᛳ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[111])).toString();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
            return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700505415749632L);
        }
        String strReplace = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString().replace('\\', '/');
        return ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(strReplace, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700608494964736L), false) ? strReplace.concat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700617084899328L)) : strReplace;
    }

    public static double ᛱᲀᛲᲀ(ᛴᛵᲈ r13, double d, double d2) {
        return ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(ᲈᛴᛱᲇ(r13.ᛶᛴᛵᲁ, r13.ᲈᛵᲇᛶ * 1.0d, 100.0d, true), d, d2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    public static void ᛲᛲᛱᲀ(final Context context, String str, ᛱᛴᛱᛱ r50, ᛸᲁᛷᲀ r51, ᲀᛸᲁᛱ r52, int i) {
        ᛸᲁᛷᲀ r1;
        ᛳᲁᲀᛲ r6;
        ᛳᲁᲀᛲ r3;
        ᛱᛴᛱᛱ r0 = (i & 4) != 0 ? null : r50;
        if ((i & 8) == 0) {
            r1 = r51;
        } else if (r0 == null) {
            r1 = ᛸᲁᛷᲀ.ᛴᛱᛲᛵ;
        } else {
            if (r0.ᲇᛲᛲᛳ) {
                r1 = r0.ᲈᛶᛱᛳ == ᛷᲇᲁᛴ.ᛲᛲᛸᲈ ? ᛸᲁᛷᲀ.ᛲᛲᛸᲈ : ᛸᲁᛷᲀ.ᛴᛱᛲᛵ;
            } else {
                r1 = ᛸᲁᛷᲀ.ᲁᲈᲁᛶ;
            }
            if (r1 == null) {
                r1 = ᛸᲁᛷᲀ.ᛴᛱᛲᛵ;
            }
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301936745648128L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301971105386496L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301996875190272L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302044119830528L);
        final ᛱᛴᛱᲇ r27 = ᛱᛴᛱᲇ.ᛴᛱᛲᛵ;
        ᛶᛳᛲᲇ r2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        List listSingletonList = r0 != null ? Collections.singletonList(r0) : r2;
        ᲇᲁᲁᲀ r9 = new ᲇᲁᲁᲀ(r52, (byte) 0);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302383422246912L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302417781985280L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302443551789056L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302503681331200L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302580990742528L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302628235382784L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062530, (ViewGroup) null);
        final Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setWindowAnimations(R.style.Animation.InputMethod);
            window.setSoftInputMode(16);
            window.addFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.42f;
            window.setAttributes(attributes);
        }
        TextView textView = (TextView) viewInflate.findViewById(1711867310);
        ImageView imageView = (ImageView) viewInflate.findViewById(1711866581);
        final TextView textView2 = (TextView) viewInflate.findViewById(1711867078);
        final TextView textView3 = (TextView) viewInflate.findViewById(1711867076);
        final TextView textView4 = (TextView) viewInflate.findViewById(1711867077);
        final EditText editText = (EditText) viewInflate.findViewById(1711866404);
        TextView textView5 = (TextView) viewInflate.findViewById(1711867315);
        final TextView textView6 = (TextView) viewInflate.findViewById(1711867318);
        final ᛶᲇᛸᛵ r7 = (ᛶᲇᛸᛵ) viewInflate.findViewById(1711866884);
        final View viewFindViewById = viewInflate.findViewById(1711866649);
        final TextView textView7 = (TextView) viewInflate.findViewById(1711867312);
        final TextView textView8 = (TextView) viewInflate.findViewById(1711867311);
        final TextView textView9 = (TextView) viewInflate.findViewById(1711867316);
        TextView textView10 = (TextView) viewInflate.findViewById(1711866134);
        final TextView textView11 = (TextView) viewInflate.findViewById(1711866135);
        final Handler handler = new Handler(Looper.getMainLooper());
        List list = ᲈᛴᛱᛵ.ᲇᲀᛵᛴ(listSingletonList, 1);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ᛱᛴᛱᛱ r11 = (ᛱᛴᛱᛱ) it.next();
            Iterator it2 = it;
            if (r11.ᲈᛵᲇᛶ()) {
                linkedHashMap.put(r11.ᛶᛴᛵᲁ(), r11);
            }
            it = it2;
        }
        final ᛶᲀᛳᛲ r12 = new ᛶᲀᛳᛲ();
        r12.ᛴᛱᛲᛵ = r2;
        final ᛶᲀᛳᛲ r13 = new ᛶᲀᛳᛲ();
        r13.ᛴᛱᛲᛵ = r2;
        final ᛶᲀᛳᛲ r4 = new ᛶᲀᛳᛲ();
        r4.ᛴᛱᛲᛵ = r1;
        final ᛶᲀᛳᛲ r5 = new ᛶᲀᛳᛲ();
        r5.ᛴᛱᛲᛵ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302757084401664L);
        final ᛷᛷᛳᛸ r31 = new ᛷᛷᛳᛸ();
        final ᛷᛷᛳᛸ r25 = new ᛷᛷᛳᛸ();
        final ᲇᲇᛱᛱ r26 = new ᲇᲇᛱᛱ();
        final ᛶᲀᛳᛲ r32 = new ᛶᲀᛳᛲ();
        final ᛷᛷᛳᛸ r33 = new ᛷᛷᛳᛸ();
        final ᲇᲇᛱᛱ r14 = new ᲇᲇᛱᛱ();
        final ᲇᲇᛱᛱ r34 = new ᲇᲇᛱᛱ();
        final ᲇᲇᛱᛱ r35 = new ᲇᲇᛱᛱ();
        final ᛶᲀᛳᛲ r15 = new ᛶᲀᛳᛲ();
        final ᛶᲀᛳᛲ r37 = new ᛶᲀᛳᛲ();
        final ᛶᲀᛳᛲ r8 = new ᛶᲀᛳᛲ();
        r8.ᛴᛱᛲᛵ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302761379368960L);
        final ᛶᲀᛳᛲ r10 = new ᛶᲀᛳᛲ();
        r10.ᛴᛱᛲᛵ = new ᛳᲁᲀᛲ(context, r27, new ᲁᛵᲇᛳ((Object) r27, (Object) linkedHashMap, (Object) context, (Object) r10, (Object) textView9, (Object) textView11, (byte) 1));
        r7.setLayoutManager(new LinearLayoutManager(1));
        Object obj = r10.ᛴᛱᛲᛵ;
        if (obj == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302804329041920L);
            r6 = null;
        } else {
            r6 = (ᛳᲁᲀᛲ) obj;
        }
        r7.setAdapter(r6);
        textView.setText(str);
        final byte b = 0;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲇᛶᛱᲀ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᛴᛱᛲᛵ);
                        break;
                    case 1:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᛲᛲᛸᲈ);
                        break;
                    default:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᲁᲈᲁᛶ);
                        break;
                }
            }
        });
        final byte b2 = 1;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲇᛶᛱᲀ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᛴᛱᛲᛵ);
                        break;
                    case 1:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᛲᛲᛸᲈ);
                        break;
                    default:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᲁᲈᲁᛶ);
                        break;
                }
            }
        });
        final byte b3 = 2;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲇᛶᛱᲀ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᛴᛱᛲᛵ);
                        break;
                    case 1:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᛲᛲᛸᲈ);
                        break;
                    default:
                        ᛴᛳᛳᛵ.ᛲᲁᛷᛶ(r4, editText, context, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, ᛸᲁᛷᲀ.ᲁᲈᲁᛶ);
                        break;
                }
            }
        });
        editText.addTextChangedListener(new ᛵᲇᛱᛱ(r5, r12, textView2, textView3, r35, r13, textView4, context, r4, r10, r34, r14, r37, r15, r7, viewFindViewById, textView6, r8, textView7, textView8));
        textView5.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲁᲈᛲᛲ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ᛶᲀᛳᛲ r16 = r4;
                Object obj2 = r16.ᛴᛱᛲᛵ;
                ᛸᲁᛷᲀ r17 = ᛸᲁᛷᲀ.ᛲᛲᛸᲈ;
                ᲇᲇᛱᛱ r18 = r34;
                ᛶᲀᛳᛲ r19 = r37;
                ᛶᲀᛳᛲ r20 = r12;
                TextView textView12 = textView2;
                TextView textView13 = textView3;
                ᲇᲇᛱᛱ r21 = r35;
                ᛶᲀᛳᛲ r22 = r13;
                TextView textView14 = textView4;
                Context context2 = context;
                ᛶᲀᛳᛲ r110 = r10;
                ᲇᲇᛱᛱ r111 = r14;
                ᛶᲀᛳᛲ r112 = r15;
                ᛶᲇᛸᛵ r113 = r7;
                View view2 = viewFindViewById;
                TextView textView15 = textView6;
                ᛶᲀᛳᛲ r23 = r8;
                ᛶᲀᛳᛲ r24 = r5;
                TextView textView16 = textView7;
                TextView textView17 = textView8;
                Handler handler2 = handler;
                ᲇᲇᛱᛱ r28 = r26;
                Dialog dialog2 = dialog;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                ᛱᛴᛱᲇ r29 = r27;
                TextView textView18 = textView9;
                TextView textView19 = textView11;
                if (obj2 == r17) {
                    ᛴᛳᛳᛵ.ᛷᲀᛸᛶ(r18, r25, r19, r20, textView12, textView13, r21, r22, textView14, context2, r16, r110, r111, r112, r113, view2, textView15, r23, r24, textView16, textView17, handler2, r28, dialog2, linkedHashMap2, r29, textView18, textView19, true);
                } else {
                    ᛴᛳᛳᛵ.ᛳᛱᲈᛳ(r32, r33, r112, r31, r111, r23, r20, textView12, textView13, r21, r22, textView14, context2, r16, r110, r18, r19, r113, view2, textView15, r24, textView16, textView17, handler2, r28, dialog2, linkedHashMap2, r29, textView18, textView19, 0, 0, 1);
                }
            }
        });
        imageView.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 3));
        textView10.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 4));
        textView11.setOnClickListener(new ᲈᛶᛱᛳ((Object) linkedHashMap, (Object) r9, (Object) dialog, (byte) 6));
        r7.ᛸᛴᲈᛳ.add(new ᛷᛴᲁᛸ(ViewConfiguration.get(context).getScaledTouchSlop(), context, r4, editText, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11));
        final ᲁᛱᛲ r16 = new ᲁᛱᛲ();
        final ᲁᛱᛲ r17 = new ᲁᛱᛲ();
        viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: yyds.ᛴᲇᲀᲀ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                ᲁᛱᛲ r18 = r16;
                ᲁᛱᛲ r19 = r17;
                if (actionMasked == 0) {
                    r18.ᛴᛱᛲᛵ = motionEvent.getX();
                    r19.ᛴᛱᛲᛵ = motionEvent.getY();
                    return true;
                }
                if (actionMasked == 1) {
                    float x = motionEvent.getX() - r18.ᛴᛱᛲᛵ;
                    float y = motionEvent.getY() - r19.ᛴᛱᛲᛵ;
                    float fAbs = Math.abs(x);
                    Context context2 = context;
                    if (fAbs >= ((int) ((56.0f * context2.getResources().getDisplayMetrics().density) + 0.5f)) && Math.abs(x) > Math.abs(y) * 1.25f) {
                        ᛴᛳᛳᛵ.ᛷᲇᛲᛷ(r4, editText, context2, r35, r34, r25, r37, r12, textView2, textView3, r13, textView4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, x < 0.0f);
                        return true;
                    }
                }
                return true;
            }
        });
        dialog.setOnDismissListener(new ᛴᛳᛸᛴ(r26, r31, r25, handler));
        dialog.show();
        if (window != null) {
            window.setLayout(-1, (int) (context.getResources().getDisplayMetrics().heightPixels * 0.85f));
        }
        Object obj2 = r10.ᛴᛱᛲᛵ;
        if (obj2 == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302838688780288L);
            r3 = null;
        } else {
            r3 = (ᛳᲁᲀᛲ) obj2;
        }
        ᲈᛵᛷᛶ(context, linkedHashMap, r27, r3, r28, r29);
        ᲇᛳᛸᛱ(r12, textView2, textView3, r35, r13, textView4, context, r4, r10, r34, r14, r37, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, false);
        ᛳᛱᲈᛳ(r32, r33, r15, r31, r14, r8, r12, textView2, textView3, r35, r13, textView4, context, r4, r10, r34, r37, r7, viewFindViewById, textView6, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, 0, Integer.MIN_VALUE, 1);
        ᛷᲀᛸᛶ(r34, r25, r37, r12, textView2, textView3, r35, r13, textView4, context, r4, r10, r14, r15, r7, viewFindViewById, textView6, r8, r5, textView7, textView8, handler, r26, dialog, linkedHashMap, r27, textView9, textView11, false);
    }

    public static void ᛲᛴᲁᛷ(View view, int i, ᛶᛲᛱᲁ r3, ᲀᛸᲁᛱ r4) {
        Switch r1 = (Switch) view.findViewById(i);
        r1.setChecked(((Boolean) r3.ᛸᛳᛱᛷ()).booleanValue());
        r1.setOnCheckedChangeListener(new ᛴᛱᛲᛵ(r3, r4, (byte) 2));
    }

    public static String ᛲᲀᛳᛶ(String str, Aweme aweme, Comment comment, Integer num) {
        String strSubstring;
        String strConcat;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700273487515648L);
        String strConcat2 = ᛵᛱᛲᛴ(ᛵᛸᛵᛴ(ᛱᛸᛷᛸ(), aweme, comment));
        int i = 0;
        if (num != null) {
            int i2 = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(strConcat2, '/', 0, 6);
            if (i2 >= 0) {
                int i3 = i2 + 1;
                strSubstring = strConcat2.substring(0, i3);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700707279212544L);
                strConcat2 = strConcat2.substring(i3);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700775998689280L);
            } else {
                strSubstring = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700771703721984L);
            }
            int i4 = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(strConcat2, '.', 0, 6);
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                String strSubstring2 = strConcat2.substring(0, numValueOf.intValue());
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700840423198720L);
                String strSubstring3 = strConcat2.substring(numValueOf.intValue());
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700904847708160L);
                strConcat = ᛶᛲᲁᲀ(num.intValue(), strSubstring2).concat(strSubstring3);
            } else {
                strConcat = ᛶᛲᲁᲀ(num.intValue(), strConcat2);
            }
            strConcat2 = strSubstring.concat(strConcat);
        }
        String str2 = ᛷᛶᲈᛳ.ᛳᛶᲇᛵ(16, Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700647149670400L)).matcher(ᛷᛶᲈᛳ.ᛷᛵᲈᛱ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString(), '.')).replaceAll(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700702984245248L)));
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2) && !ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(strConcat2, '/', strConcat2), ".".concat(str2), true)) {
            strConcat2 = strConcat2 + '.' + str2;
        }
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700333617057792L) + strConcat2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940701461778432L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (ᛷᛸᛵᛴ.ᛶᛱᛳᛸ()) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
            if (str3.length() != 0) {
                int length = str3.length();
                while (i < length) {
                    int i5 = i + 2000;
                    if (i5 > length) {
                        i5 = length;
                    }
                    String strSubstring4 = str3.substring(i, i5);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                    i = i5;
                }
            }
        }
        return strConcat2;
    }

    public static final void ᛲᲁᛷᛶ(ᛶᲀᛳᛲ r29, EditText editText, Context context, ᲇᲇᛱᛱ r32, ᲇᲇᛱᛱ r33, ᛷᛷᛳᛸ r34, ᛶᲀᛳᛲ r35, ᛶᲀᛳᛲ r36, TextView textView, TextView textView2, ᛶᲀᛳᛲ r39, TextView textView3, ᛶᲀᛳᛲ r41, ᲇᲇᛱᛱ r42, ᛶᲀᛳᛲ r43, ᛶᲇᛸᛵ r44, View view, TextView textView4, ᛶᲀᛳᛲ r47, ᛶᲀᛳᛲ r48, TextView textView5, TextView textView6, Handler handler, ᲇᲇᛱᛱ r52, Dialog dialog, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r55, TextView textView7, TextView textView8, ᛸᲁᛷᲀ r58) {
        Context context2;
        boolean z = r29.ᛴᛱᛲᛵ != r58;
        r29.ᛴᛱᛲᛵ = r58;
        if (z) {
            editText.clearFocus();
            context2 = context;
            Object systemService = context2.getSystemService(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304556675698688L));
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        } else {
            context2 = context;
        }
        if (r58 != ᛸᲁᛷᲀ.ᛲᛲᛸᲈ || r32.ᛴᛱᛲᛵ || r33.ᛴᛱᛲᛵ) {
            ᲇᛳᛸᛱ(r36, textView, textView2, r32, r39, textView3, context, r29, r41, r33, r42, r35, r43, r44, view, textView4, r47, r48, textView5, textView6, z);
        } else {
            ᛷᲀᛸᛶ(r33, r34, r35, r36, textView, textView2, r32, r39, textView3, context2, r29, r41, r42, r43, r44, view, textView4, r47, r48, textView5, textView6, handler, r52, dialog, linkedHashMap, r55, textView7, textView8, false);
        }
    }

    public static void ᛳᛱᲈᛳ(ᛶᲀᛳᛲ r35, ᛷᛷᛳᛸ r36, final ᛶᲀᛳᛲ r37, final ᛷᛷᛳᛸ r38, final ᲇᲇᛱᛱ r39, final ᛶᲀᛳᛲ r40, final ᛶᲀᛳᛲ r41, final TextView textView, final TextView textView2, final ᲇᲇᛱᛱ r44, final ᛶᲀᛳᛲ r45, final TextView textView3, final Context context, final ᛶᲀᛳᛲ r48, final ᛶᲀᛳᛲ r49, final ᲇᲇᛱᛱ r50, final ᛶᲀᛳᛲ r51, final ᛶᲇᛸᛵ r52, final View view, final TextView textView4, final ᛶᲀᛳᛲ r55, final TextView textView5, final TextView textView6, final Handler handler, final ᲇᲇᛱᛱ r59, final Dialog dialog, final LinkedHashMap linkedHashMap, final ᛱᛴᛱᲇ r62, final TextView textView7, final TextView textView8, int i, int i2, int i3) {
        final ᛶᲀᛳᛲ r8;
        final ᛷᛷᛳᛸ r9;
        ᛶᲀᛳᛲ r2;
        String str;
        boolean z = (i2 & Integer.MIN_VALUE) == 0;
        final int i4 = (i3 & 1) != 0 ? 1 : i;
        if (i4 == 1) {
            r8 = r35;
            r8.ᛴᛱᛲᛵ = null;
            r9 = r36;
            r9.ᛴᛱᛲᛵ = 0;
            r2 = r37;
            r2.ᛴᛱᛲᛵ = null;
        } else {
            r8 = r35;
            r9 = r36;
            r2 = r37;
        }
        final int i5 = r38.ᛴᛱᛲᛵ + 1;
        r38.ᛴᛱᛲᛵ = i5;
        r39.ᛴᛱᛲᛵ = true;
        if (z) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304427826679808L);
        } else {
            str = i4 > 1 ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304470776352768L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304513726025728L);
        }
        r40.ᛴᛱᛲᛵ = str;
        ᲇᛳᛸᛱ(r41, textView, textView2, r44, r45, textView3, context, r48, r49, r50, r39, r51, r2, r52, view, textView4, r40, r55, textView5, textView6, false);
        final boolean z2 = z;
        new Thread(new Runnable() { // from class: yyds.ᛲᲁᲀᛷ
            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                boolean z3 = z2;
                final int i6 = i4;
                if (z3 || i6 == 1) {
                    try {
                        ᛵᛸᛶᛳ.ᲁᛱᲀᲈ(ᛵᛸᛶᛳ.ᛶᛴᛵᲁ);
                    } catch (Throwable th) {
                        obj = new ᛴᲇᛴᛶ(th);
                    }
                }
                ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                obj = ᛵᛸᛶᛳ.ᲁᲈᲁᛶ();
                final Serializable serializable = (Serializable) obj;
                final ᲇᲇᛱᛱ r3 = r59;
                final int i7 = i5;
                final ᛷᛷᛳᛸ r4 = r38;
                final Dialog dialog2 = dialog;
                final ᛶᲀᛳᛲ r7 = r8;
                final ᛷᛷᛳᛸ r10 = r9;
                final ᛶᲀᛳᛲ r11 = r41;
                final ᛶᲀᛳᛲ r12 = r40;
                final Handler handler2 = handler;
                final ᲇᲇᛱᛱ r13 = r39;
                final Context context2 = context;
                final LinkedHashMap linkedHashMap2 = linkedHashMap;
                final ᛱᛴᛱᲇ r0 = r62;
                final ᛶᲀᛳᛲ r1 = r49;
                final TextView textView9 = textView7;
                final TextView textView10 = textView8;
                final TextView textView11 = textView;
                final TextView textView12 = textView2;
                final ᲇᲇᛱᛱ r5 = r44;
                final ᛶᲀᛳᛲ r6 = r45;
                final TextView textView13 = textView3;
                final ᛶᲀᛳᛲ r14 = r48;
                final ᲇᲇᛱᛱ r15 = r50;
                final ᛶᲀᛳᛲ r16 = r51;
                final ᛶᲀᛳᛲ r17 = r37;
                final ᛶᲇᛸᛵ r18 = r52;
                final View view2 = view;
                final TextView textView14 = textView4;
                final ᛶᲀᛳᛲ r19 = r55;
                final TextView textView15 = textView5;
                final TextView textView16 = textView6;
                handler2.post(new Runnable() { // from class: yyds.ᛸᛳᲀᲇ
                    @Override // java.lang.Runnable
                    public final void run() {
                        Serializable serializable2;
                        ᛶᲀᛳᛲ r20;
                        TextView textView17;
                        final ᛶᲀᛳᛲ r110;
                        boolean z4;
                        final ᲇᲇᛱᛱ r111;
                        List listSingletonList;
                        List list;
                        TextView textView18;
                        final ᛱᛴᛱᲇ r30;
                        final ᲇᲇᛱᛱ r21 = r3;
                        if (r21.ᛴᛱᛲᛵ) {
                            return;
                        }
                        ᛷᛷᛳᛸ r22 = r4;
                        int i8 = r22.ᛴᛱᛲᛵ;
                        final int i9 = i7;
                        if (i9 == i8) {
                            final Dialog dialog3 = dialog2;
                            if (dialog3.isShowing()) {
                                Serializable serializable3 = serializable;
                                boolean z5 = serializable3 instanceof ᛴᲇᛴᛶ;
                                final ᛶᲀᛳᛲ r23 = r11;
                                final ᛶᲀᛳᛲ r112 = r12;
                                final ᲇᲇᛱᛱ r24 = r13;
                                Context context3 = context2;
                                final ᛶᲀᛳᛲ r113 = r1;
                                TextView textView19 = textView11;
                                final TextView textView20 = textView12;
                                ᲇᲇᛱᛱ r114 = r5;
                                ᛶᲀᛳᛲ r115 = r6;
                                final TextView textView21 = textView13;
                                final ᛶᲀᛳᛲ r25 = r14;
                                final ᲇᲇᛱᛱ r26 = r15;
                                ᛶᲀᛳᛲ r27 = r16;
                                final TextView textView22 = textView19;
                                final ᛶᲀᛳᛲ r28 = r17;
                                final ᛶᲀᛳᛲ r29 = r27;
                                final ᛶᲇᛸᛵ r210 = r18;
                                final View view3 = view2;
                                final TextView textView23 = textView14;
                                final ᛶᲀᛳᛲ r211 = r19;
                                final TextView textView24 = textView15;
                                final TextView textView25 = textView16;
                                if (z5) {
                                    serializable2 = serializable3;
                                    r20 = r28;
                                    textView17 = textView20;
                                    r110 = r115;
                                    r25 = r25;
                                    r26 = r26;
                                    textView22 = textView22;
                                    r29 = r29;
                                    r210 = r210;
                                    view3 = view3;
                                    textView23 = textView23;
                                    r211 = r211;
                                    textView24 = textView24;
                                    textView25 = textView25;
                                    z4 = false;
                                    r112 = r112;
                                    r111 = r114;
                                    textView21 = textView21;
                                } else {
                                    ᛷᲁᲁᛷ r31 = new ᛷᲁᲁᛷ(new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ((List) serializable3, (byte) 1), new ᲈᲁᛲᛵ((byte) 10))), new ᲈᲁᛲᛵ((byte) 11));
                                    if (r31.hasNext()) {
                                        Object next = r31.next();
                                        if (r31.hasNext()) {
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(next);
                                            while (r31.hasNext()) {
                                                arrayList.add(r31.next());
                                            }
                                            listSingletonList = arrayList;
                                        } else {
                                            listSingletonList = Collections.singletonList(next);
                                        }
                                    } else {
                                        listSingletonList = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                                    }
                                    Integer numValueOf = Integer.valueOf(listSingletonList.size());
                                    Integer numValueOf2 = 1;
                                    Iterator it = listSingletonList.iterator();
                                    while (it.hasNext()) {
                                        ᛷᛷᛳᛸ r33 = r22;
                                        ᛱᛴᛱᛱ r32 = (ᛱᛴᛱᛱ) it.next();
                                        numValueOf2 = Integer.valueOf(Long.hashCode(r32.ᲁᛱᲇᛳ) + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(r32.ᛶᛴᛵᲁ, numValueOf2.intValue() * 31, 31));
                                        it = it;
                                        r22 = r33;
                                        serializable3 = serializable3;
                                    }
                                    final ᛷᛷᛳᛸ r34 = r22;
                                    serializable2 = serializable3;
                                    ᲇᲀᛶᛲ r42 = new ᲇᲀᛶᛲ(numValueOf, numValueOf2);
                                    final ᛶᲀᛳᛲ r43 = r7;
                                    boolean zEquals = r42.equals(r43.ᛴᛱᛲᛵ);
                                    final ᛷᛷᛳᛸ r46 = r10;
                                    if (zEquals) {
                                        r46.ᛴᛱᛲᛵ++;
                                    } else {
                                        r43.ᛴᛱᛲᛵ = r42;
                                        r46.ᛴᛱᛲᛵ = 0;
                                    }
                                    boolean zIsEmpty = listSingletonList.isEmpty();
                                    final int i10 = i6;
                                    r111 = r114;
                                    final LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                    ᛱᛴᛱᲇ r116 = r0;
                                    r110 = r115;
                                    final TextView textView26 = textView9;
                                    TextView textView27 = textView10;
                                    if (!zIsEmpty || i10 >= 4) {
                                        r23.ᛴᛱᛲᛵ = listSingletonList;
                                        list = listSingletonList;
                                        textView18 = textView27;
                                        ᛴᛳᛳᛵ.ᲀᛷᛲᲈ(context3, linkedHashMap3, r116, r113, textView26, textView18, list);
                                        context3 = context3;
                                        r30 = r116;
                                    } else {
                                        list = listSingletonList;
                                        r30 = r116;
                                        context3 = context3;
                                        textView18 = textView27;
                                    }
                                    if (i10 < 4) {
                                        if (list.isEmpty() || r46.ᛴᛱᛲᛵ == 0) {
                                            r112.ᛴᛱᛲᛵ = list.isEmpty() ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304127178969088L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304204488380416L);
                                            final Handler handler3 = handler2;
                                            final Context context4 = context3;
                                            final TextView textView28 = textView18;
                                            Runnable runnable = new Runnable() { // from class: yyds.ᛵᛶᛳᛲ
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    ᲇᲇᛱᛱ r47 = r21;
                                                    if (r47.ᛴᛱᛲᛵ) {
                                                        return;
                                                    }
                                                    Dialog dialog4 = dialog3;
                                                    if (dialog4.isShowing()) {
                                                        ᛷᛷᛳᛸ r53 = r34;
                                                        if (i9 == r53.ᛴᛱᛲᛵ) {
                                                            ᛴᛳᛳᛵ.ᛳᛱᲈᛳ(r43, r46, r28, r53, r24, r112, r23, textView22, textView20, r111, r110, textView21, context4, r25, r113, r26, r29, r210, view3, textView23, r211, textView24, textView25, handler3, r47, dialog4, linkedHashMap3, r30, textView26, textView28, i10 + 1, Integer.MIN_VALUE, 0);
                                                        }
                                                    }
                                                }
                                            };
                                            r112 = r112;
                                            r111 = r111;
                                            r25 = r25;
                                            r29 = r29;
                                            view3 = view3;
                                            r23 = r23;
                                            textView20 = textView20;
                                            r110 = r110;
                                            context3 = context4;
                                            r113 = r113;
                                            r28 = r28;
                                            textView22 = textView22;
                                            textView21 = textView21;
                                            r26 = r26;
                                            r210 = r210;
                                            textView23 = textView23;
                                            r211 = r211;
                                            textView24 = textView24;
                                            textView25 = textView25;
                                            handler3.postDelayed(runnable, 900L);
                                            z4 = false;
                                        } else {
                                            z4 = false;
                                        }
                                        TextView textView29 = textView20;
                                        ᛴᛳᛳᛵ.ᲇᛳᛸᛱ(r23, textView22, textView29, r111, r110, textView21, context3, r25, r113, r26, r24, r29, r28, r210, view3, textView23, r112, r211, textView24, textView25, false);
                                        textView17 = textView29;
                                        r24 = r24;
                                        r20 = r28;
                                    } else {
                                        z4 = false;
                                    }
                                    r24.ᛴᛱᛲᛵ = z4;
                                    TextView textView210 = textView20;
                                    ᛴᛳᛳᛵ.ᲇᛳᛸᛱ(r23, textView22, textView210, r111, r110, textView21, context3, r25, r113, r26, r24, r29, r28, r210, view3, textView23, r112, r211, textView24, textView25, false);
                                    textView17 = textView210;
                                    r24 = r24;
                                    r20 = r28;
                                }
                                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(serializable2);
                                if (th2 != null) {
                                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304247438053376L) + th2.getMessage();
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th2);
                                    r24.ᛴᛱᛲᛵ = z4;
                                    String message = th2.getMessage();
                                    if (message == null) {
                                        message = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304406351843328L);
                                    }
                                    r20.ᛴᛱᛲᛵ = message;
                                    ᛴᛳᛳᛵ.ᲇᛳᛸᛱ(r23, textView22, textView17, r111, r110, textView21, context3, r25, r113, r26, r24, r29, r20, r210, view3, textView23, r112, r211, textView24, textView25, false);
                                }
                            }
                        }
                    }
                });
            }
        }).start();
    }

    public static double ᛳᛵᲀᛶ(ᛴᛵᲈ r4) {
        return ᛱᲀᛲᲀ(r4, 0.0d, 100.0d);
    }

    public static double ᛳᲈᲁᛲ(ᛷᛷᲇᛵ r2) {
        return ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r2, new double[]{0.0d, 71.0d, 124.0d, 253.0d, 278.0d, 300.0d, 360.0d}, new double[]{10.0d, 0.0d, 10.0d, 0.0d, 10.0d, 0.0d});
    }

    public static /* synthetic */ Object ᛴᛸᲁᛷ(Context context, String str, String str2, String str3, Aweme aweme, Comment comment, Integer num, ᛸᛶᛶᛳ r9, int i) {
        if ((i & 16) != 0) {
            aweme = null;
        }
        if ((i & 32) != 0) {
            comment = null;
        }
        return ᛶᛲᲁᲀ.ᛶᛵ(context, str, str2, str3, aweme, comment, num, r9);
    }

    public static String ᛵᛱᛲᛴ(String str) {
        String strReplace = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString().replace('\\', '/');
        int i = 0;
        boolean z = ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(strReplace, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702180452995072L), false);
        List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(strReplace, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702189042929664L)}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                if (arrayList.isEmpty()) {
                    return ᛵᛱᛲᛴ(ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702223402668032L), null, null));
                }
                String str3 = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702326481883136L), null, null, null, 62);
                return z ? "/".concat(str3) : str3;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            }
            String str4 = (String) next;
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4) && i == ᛸᲁᛴᛵ.ᛵᛷᛶ(list)) {
                str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702197632864256L) + System.currentTimeMillis();
            } else if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                String str5 = ᛷᲀᛴᛱ(str4);
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5)) {
                    str2 = str5;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
    }

    public static double ᛵᛵᛴ(ᛴᛵᲈ r13, double d, double d2) {
        return ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(ᲈᛴᛱᲇ(r13.ᛶᛴᛵᲁ, r13.ᲈᛵᲇᛶ, 0.0d, false), d, d2);
    }

    public static Object ᛵᛷᛶ(Context context, String str, boolean z, ᲀᛶᛲᲀ r10) {
        if (z) {
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            if (ᛷᛸᛵᛴ.ᲈᛴᛱᲇ()) {
                File file = new File(str);
                String parent = file.getParent();
                if (parent == null) {
                    parent = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-668099887501312L);
                }
                String str2 = parent;
                String name = file.getName();
                String str3 = ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(file.getName(), '.', "");
                ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                return ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛲᲀᛷᛲ.ᛶᛴᛵᲁ, new ᛱᲀᛸᲈ(context, str2, name, str3, null, (byte) 6), r10);
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02d1 A[PHI: r2
  0x02d1: PHI (r2v39 java.lang.String) = (r2v38 java.lang.String), (r2v46 java.lang.String) binds: [B:129:0x02b0, B:135:0x02cf] A[DONT_GENERATE, DONT_INLINE]] */
    public static String ᛵᛸᛵᛴ(String str, Aweme aweme, Comment comment) {
        String str2;
        long j;
        String str3;
        String str4;
        String str5;
        User user;
        String str6;
        User user2;
        String str7;
        User user3;
        User user4;
        Object obj;
        String str8;
        Method method;
        User user5;
        User user6;
        User user7;
        String str9 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701012221890560L);
        if (aweme == null || (str2 = aweme.aid) == null) {
            str2 = comment != null ? comment.awemeId : null;
        }
        String str10 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str, str9, ᛶᛲᲈᲈ(str2)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701037991694336L), ᛶᛲᲈᲈ(comment != null ? comment.cid : null));
        if (comment != null) {
            j = comment.createTime;
        } else {
            j = aweme != null ? aweme.createTime : 0L;
        }
        String str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701063761498112L);
        try {
            if (j <= 0) {
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701823970709504L);
            } else {
                Date date = new Date(1000 * j);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                String str12 = (String) ᛷᛸᛵᛴ.ᛳᲁᛳᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[114]);
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str12)) {
                    str12 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701828265676800L);
                }
                str3 = new SimpleDateFormat(str12, Locale.getDefault()).format(date);
            }
        } catch (Exception e) {
            String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701914165022720L) + j;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str13, e);
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701961409662976L);
        }
        String str14 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str10, str11, ᛶᛲᲈᲈ(str3));
        String str15 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701119596072960L);
        try {
            Date date2 = new Date();
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            String str16 = (String) ᛷᛸᛵᛴ.ᛳᲁᛳᲇ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[114]);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str16)) {
                str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701965704630272L);
            }
            str4 = new SimpleDateFormat(str16, Locale.getDefault()).format(date2);
        } catch (Exception e2) {
            String str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702051603976192L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str17, e2);
            str4 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702094553649152L), Locale.getDefault()).format(new Date());
        }
        String str18 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str14, str15, ᛶᛲᲈᲈ(str4)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701184020582400L), ᛶᛲᲈᲈ(String.valueOf(aweme != null ? Integer.valueOf(aweme.awemeType) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701179725615104L))));
        if (((comment == null || (user7 = comment.user) == null) ? null : user7.uid) != null) {
            str5 = comment.user.uid;
        } else {
            str5 = ((aweme == null || (user = aweme.author) == null) ? null : user.uid) != null ? aweme.author.uid : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701235560189952L);
        }
        String str19 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str18, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701239855157248L), ᛶᛲᲈᲈ(str5));
        if (((comment == null || (user6 = comment.user) == null) ? null : user6.uniqueId) != null) {
            str6 = comment.user.uniqueId;
        } else {
            str6 = ((aweme == null || (user2 = aweme.author) == null) ? null : user2.uniqueId) != null ? aweme.author.uniqueId : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701265624961024L);
        }
        String str20 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str19, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701269919928320L), ᛶᛲᲈᲈ(str6));
        if (((comment == null || (user5 = comment.user) == null) ? null : user5.nickname) != null) {
            str7 = comment.user.nickname;
        } else {
            str7 = ((aweme == null || (user3 = aweme.author) == null) ? null : user3.nickname) != null ? aweme.author.nickname : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701317164568576L);
        }
        String str21 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str20, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701321459535872L), ᛶᛲᲈᲈ(str7));
        if ((comment != null ? comment.user : null) != null) {
            user4 = comment.user;
        } else {
            user4 = (aweme != null ? aweme.author : null) != null ? aweme.author : null;
        }
        if (user4 == null) {
            str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701484668293120L);
        } else {
            try {
                Method[] methods = user4.getClass().getMethods();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701488963260416L);
                int length = methods.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        method = null;
                        break;
                    }
                    method = methods[i];
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701557682737152L))) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701617812279296L);
                        if (parameterTypes.length == 0) {
                            break;
                        }
                    }
                    i++;
                }
                Object objInvoke = method != null ? method.invoke(user4, null) : null;
                obj = objInvoke instanceof String ? (String) objInvoke : null;
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            if (obj instanceof ᛴᲇᛴᛶ) {
                obj = null;
            }
            String str22 = (String) obj;
            if (str22 == null) {
                str22 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701716596527104L);
            }
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str22)) {
                ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                String str23 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701720891494400L);
                r2.getClass();
                str22 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(user4, str23);
                if (str22 != null) {
                    if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str22)) {
                        str22 = null;
                    }
                    if (str22 != null) {
                        str8 = str22;
                    }
                }
                str8 = (String) ᛴᲁᲀᛱ.ᲈᛶᛱᛳ(user4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701768136134656L));
                if (str8 == null) {
                    str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701819675742208L);
                }
            } else {
                str8 = str22;
            }
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8)) {
            str7 = str8;
        }
        String str24 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str21, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701368704176128L), ᛶᛲᲈᲈ(str7)), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701424538750976L), ᛶᛲᲈᲈ(aweme != null ? aweme.desc : null));
        String str25 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701454603522048L);
        String string = UUID.randomUUID().toString();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700200473071616L);
        return ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str24, str25, ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700260602613760L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700269192548352L)));
    }

    public static ᛵᲈᲁᛵ ᛶᛱᛳᛸ(double d) {
        if (d == 1.5d) {
            return new ᛵᲈᲁᛵ(1.5d, 1.5d, 3.0d, 5.5d);
        }
        if (d == 3.0d) {
            return new ᛵᲈᲁᛵ(3.0d, 3.0d, 4.5d, 7.0d);
        }
        if (d == 4.5d) {
            return new ᛵᲈᲁᛵ(4.5d, 4.5d, 7.0d, 11.0d);
        }
        if (d == 6.0d) {
            return new ᛵᲈᲁᛵ(6.0d, 6.0d, 7.0d, 11.0d);
        }
        if (d == 7.0d) {
            return new ᛵᲈᲁᛵ(7.0d, 7.0d, 11.0d, 21.0d);
        }
        if (d == 9.0d) {
            return new ᛵᲈᲁᛵ(9.0d, 9.0d, 11.0d, 21.0d);
        }
        if (d == 11.0d) {
            return new ᛵᲈᲁᛵ(11.0d, 11.0d, 21.0d, 21.0d);
        }
        return d == 21.0d ? new ᛵᲈᲁᛵ(21.0d, 21.0d, 21.0d, 21.0d) : new ᛵᲈᲁᛵ(d, d, 7.0d, 21.0d);
    }

    public static String ᛶᛲᲁᲀ(int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700969272217600L) + System.currentTimeMillis();
        }
        sb.append(str);
        if (!ᛷᛶᲈᛳ.ᛸᛲᲁᲀ(sb, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-700995042021376L))) {
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-701003631955968L));
        }
        sb.append(i);
        return sb.toString();
    }

    public static String ᛶᛲᲈᲈ(String str) {
        return (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702335071817728L) : ᛷᲀᛴᛱ(str);
    }

    public static void ᛶᛵᛵᛷ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308666959400960L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-372193820676096L);
        View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062563, (ViewGroup) new RelativeLayout(context), false);
        int i = 1711866093;
        Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866093);
        if (button != null) {
            i = 1711866128;
            Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866128);
            if (button2 != null) {
                i = 1711866413;
                EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866413);
                if (editText != null) {
                    i = 1711866533;
                    TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866533);
                    if (textView != null) {
                        i = 1711866534;
                        RadioGroup radioGroup = (RadioGroup) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866534);
                        if (radioGroup != null) {
                            i = 1711866724;
                            RadioButton radioButton = (RadioButton) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866724);
                            if (radioButton != null) {
                                i = 1711866725;
                                RadioButton radioButton2 = (RadioButton) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866725);
                                if (radioButton2 != null) {
                                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                                    final ᲁᲁᲁᛷ r3 = new ᲁᲁᲁᛷ(linearLayout, button, button2, editText, textView, radioGroup, radioButton, radioButton2);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-372228180414464L);
                                    AlertDialog alertDialogCreate = new AlertDialog.Builder(context, 1712259276).setView(linearLayout).create();
                                    alertDialogCreate.setCancelable(true);
                                    Window window = alertDialogCreate.getWindow();
                                    if (window != null) {
                                        window.setBackgroundDrawableResource(R.color.transparent);
                                    }
                                    alertDialogCreate.show();
                                    radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: yyds.ᛴᛵᛵᲇ
                                        @Override // android.widget.RadioGroup.OnCheckedChangeListener
                                        public final void onCheckedChanged(RadioGroup radioGroup2, int i2) {
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-372494468386816L);
                                            ᛶᛸᛵᛶ.ᲁᛱᲀᲈ(r3);
                                        }
                                    });
                                    ᛶᛸᛵᛶ.ᲁᛱᲀᲈ(r3);
                                    button.setOnClickListener(new ᲈᲁᲀᛶ(alertDialogCreate, (byte) 8));
                                    button2.setOnClickListener(new ᲈᛶᛱᛳ((Object) r3, (Object) alertDialogCreate, context, (byte) 21));
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1433192476708864L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static ᲁᛸᛲᛶ ᛶᛷᛷᛶ(Context context, String str, String str2, ᛶᲀᲇᲁ r45, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315165244919808L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315199604658176L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315242554331136L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315268324134912L);
        if (!ᲁᛵᛶᛵ.ᲇᛲᛲᛳ().ᲁᲈᛳᛸ(context, true)) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315332748644352L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str3, -940568317792256L) != 0) {
                int length = str3.length();
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 2000;
                    if (i3 > length) {
                        i3 = length;
                    }
                    String strSubstring = str3.substring(i2, i3);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i2 = i3;
                }
            }
            ᛲᛷᛷᲈ r0 = new ᛲᛷᛷᲈ(context);
            ᲁᛱᛴᛵ r3 = ᲁᛵᛶᛵ.ᲇᛲᛲᛳ();
            ArrayList arrayList = (ArrayList) r0.ᛲᛲᛸᲈ;
            arrayList.remove(r3);
            arrayList.add(r3);
            r0.ᲁᲈᛳᛸ(new ᛶᲀᲇᛶ((byte) 18));
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062526, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(1711867332);
        TextView textView2 = (TextView) viewInflate.findViewById(1711867240);
        TextView textView3 = (TextView) viewInflate.findViewById(1711867267);
        ᛶᲇᛸᛵ r7 = (ᛶᲇᛸᛵ) viewInflate.findViewById(1711866877);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(1711866634);
        TextView textView4 = (TextView) viewInflate.findViewById(1711866093);
        TextView textView5 = (TextView) viewInflate.findViewById(1711866098);
        ImageView imageView = (ImageView) viewInflate.findViewById(1711866568);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(1711866646);
        TextView textView6 = (TextView) viewInflate.findViewById(1711866105);
        final LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(1711866625);
        final int paddingBottom = linearLayout3.getPaddingBottom();
        EditText editText = (EditText) viewInflate.findViewById(1711866407);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(1711866567);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(1711866585);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(1711866582);
        TextView textView7 = (TextView) viewInflate.findViewById(1711867301);
        TextView textView8 = (TextView) viewInflate.findViewById(1711867302);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(1711866647);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(1711866652);
        ImageView imageView5 = (ImageView) viewInflate.findViewById(1711866565);
        ImageView imageView6 = (ImageView) viewInflate.findViewById(1711866586);
        Spinner spinner = (Spinner) viewInflate.findViewById(1711867029);
        EditText editText2 = (EditText) viewInflate.findViewById(1711866412);
        TextView textView9 = (TextView) viewInflate.findViewById(1711867331);
        LinearLayout linearLayout6 = (LinearLayout) viewInflate.findViewById(1711866651);
        TextView textView10 = (TextView) viewInflate.findViewById(1711866117);
        LinearLayout linearLayout7 = (LinearLayout) viewInflate.findViewById(1711866637);
        LinearLayout linearLayout8 = (LinearLayout) viewInflate.findViewById(1711866627);
        ImageView imageView7 = (ImageView) viewInflate.findViewById(1711866579);
        SeekBar seekBar = (SeekBar) viewInflate.findViewById(1711866933);
        TextView textView11 = (TextView) viewInflate.findViewById(1711867238);
        TextView textView12 = (TextView) viewInflate.findViewById(1711867333);
        TextView textView13 = (TextView) viewInflate.findViewById(1711866137);
        TextView textView14 = (TextView) viewInflate.findViewById(1711867340);
        TextView textView15 = (TextView) viewInflate.findViewById(1711867216);
        textView.setText(str2);
        Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        int i4 = (int) (context.getResources().getDisplayMetrics().heightPixels * 0.85f);
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setLayout(-1, i4);
            window2.setWindowAnimations(R.style.Animation.InputMethod);
            window2.addFlags(2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = i4;
            attributes.gravity = 80;
            attributes.dimAmount = 0.32f;
            window2.setAttributes(attributes);
            window2.setSoftInputMode(16);
        }
        ᛵᛴᛴᛷ r1 = new ᛵᛴᛴᛷ() { // from class: yyds.ᛱᲇᛱᲈ
            @Override // yyds.ᛵᛴᛴᛷ
            public final ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, ᲀᲇᲈᲇ r6) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315869619556352L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315925454131200L);
                ᛱᛲᛱᛴ r5 = r6.ᛶᛴᛵᲁ;
                int iMax = Math.max(r5.ᲁᲈᲁᛶ(519).ᛸᛲᛵᲁ, r5.ᲁᲈᲁᛶ(8).ᛸᛲᛵᲁ);
                LinearLayout linearLayout9 = linearLayout3;
                linearLayout9.setPaddingRelative(linearLayout9.getPaddingStart(), linearLayout9.getPaddingTop(), linearLayout9.getPaddingEnd(), paddingBottom + iMax);
                return r6;
            }
        };
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(viewInflate, r1);
        ᲁᛸᛲᛶ r2 = new ᲁᛸᛲᛶ(context, r44, r7, linearLayout, textView2, textView3, textView4, textView5, imageView, linearLayout2, textView6, editText, imageView2, imageView3, imageView4, textView7, textView8, linearLayout4, linearLayout5, imageView5, imageView6, spinner, editText2, textView9, linearLayout6, textView10, linearLayout7, linearLayout8, imageView7, seekBar, textView11, textView12, textView13, textView14, textView15, i == 1 ? 30999L : null);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-107391907008512L);
        r2.ᲀᲈᛳᲁ = r45;
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        String str4 = (String) ᛷᛸᛵᛴ.ᲁᲁᲁᛷ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[220]);
        if (str4.length() <= 0 || !new File(str4).exists()) {
            str4 = str;
        }
        r2.ᛷᲈᛸᲀ(str4);
        textView4.setOnClickListener(new ᛳᛵᛶᛴ(r2, (byte) 13));
        imageView.setOnClickListener(new ᛳᛵᛶᛴ(r2, (byte) 14));
        textView5.setOnClickListener(new ᛳᛵᛶᛴ(r2, (byte) 15));
        r44.setOnDismissListener(new ᲁᲈᛶᛸ(r2, (byte) 1));
        dialog.show();
        viewInflate.requestApplyInsets();
        return r2;
    }

    public static long ᛶᲈᛸ(String str) {
        Long l;
        if (str == null || (l = ᲇᛱᛴᛱ.ᛶᛵ(10, str)) == null) {
            return 0L;
        }
        if (l.longValue() <= 0) {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00ac  */
    public static String ᛷᲀᛴᛱ(String str) {
        int i;
        String strReplaceAll = Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702339366785024L)).matcher(str).replaceAll(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702446740967424L));
        String str2 = ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(Pattern.compile(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702455330902016L)).matcher(strReplaceAll).replaceAll(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702511165476864L))).toString(), '.', ' ');
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702519755411456L) + System.currentTimeMillis();
        }
        byte[] bytes = str2.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702571295019008L);
        if (bytes.length > 220) {
            int length = str2.length();
            int i2 = 0;
            while (i2 < length) {
                int i3 = ((i2 + length) + 1) >>> 1;
                if (i3 >= str2.length() || i3 <= 0) {
                    i = i3;
                } else {
                    i = i3 - 1;
                    if (!Character.isHighSurrogate(str2.charAt(i)) || !Character.isLowSurrogate(str2.charAt(i3))) {
                        i = i3;
                    }
                }
                String strSubstring = str2.substring(0, i);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702631424561152L);
                byte[] bytes2 = strSubstring.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702695849070592L);
                if (bytes2.length <= 220) {
                    i2 = i3;
                } else {
                    length = i3 - 1;
                }
            }
            int length2 = str2.length();
            if (i2 > length2) {
                i2 = length2;
            }
            if (i2 < str2.length() && i2 > 0 && Character.isHighSurrogate(str2.charAt(i2 - 1)) && Character.isLowSurrogate(str2.charAt(i2))) {
                i2--;
            }
            String strSubstring2 = str2.substring(0, i2);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702755978612736L);
            str2 = ᛷᛶᲈᛳ.ᛲᛶᲀᲀ(strSubstring2, '.', ' ');
        }
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            return str2;
        }
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-702545525215232L) + System.currentTimeMillis();
    }

    public static final void ᛷᲀᛸᛶ(ᲇᲇᛱᛱ r31, ᛷᛷᛳᛸ r32, ᛶᲀᛳᛲ r33, ᛶᲀᛳᛲ r34, TextView textView, TextView textView2, ᲇᲇᛱᛱ r37, ᛶᲀᛳᛲ r38, TextView textView3, Context context, ᛶᲀᛳᛲ r41, ᛶᲀᛳᛲ r42, ᲇᲇᛱᛱ r43, ᛶᲀᛳᛲ r44, ᛶᲇᛸᛵ r45, View view, TextView textView4, ᛶᲀᛳᛲ r48, ᛶᲀᛳᛲ r49, TextView textView5, TextView textView6, Handler handler, ᲇᲇᛱᛱ r53, Dialog dialog, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r56, TextView textView7, TextView textView8, boolean z) {
        if (!r31.ᛴᛱᛲᛵ || z) {
            int i = r32.ᛴᛱᛲᛵ + 1;
            r32.ᛴᛱᛲᛵ = i;
            r31.ᛴᛱᛲᛵ = true;
            r33.ᛴᛱᛲᛵ = null;
            ᲇᛳᛸᛱ(r34, textView, textView2, r37, r38, textView3, context, r41, r42, r31, r43, r33, r44, r45, view, textView4, r48, r49, textView5, textView6, false);
            new Thread(new ᛷᛳᛶᲀ(handler, r53, i, r32, dialog, r31, r37, r38, context, linkedHashMap, r56, r42, textView7, textView8, r33, r34, textView, textView2, textView3, r41, r43, r44, r45, view, textView4, r48, r49, textView5, textView6)).start();
        }
    }

    public static final void ᛷᲇᛲᛷ(ᛶᲀᛳᛲ r31, EditText editText, Context context, ᲇᲇᛱᛱ r34, ᲇᲇᛱᛱ r35, ᛷᛷᛳᛸ r36, ᛶᲀᛳᛲ r37, ᛶᲀᛳᛲ r38, TextView textView, TextView textView2, ᛶᲀᛳᛲ r41, TextView textView3, ᛶᲀᛳᛲ r43, ᲇᲇᛱᛱ r44, ᛶᲀᛳᛲ r45, ᛶᲇᛸᛵ r46, View view, TextView textView4, ᛶᲀᛳᛲ r49, ᛶᲀᛳᛲ r50, TextView textView5, TextView textView6, Handler handler, ᲇᲇᛱᛱ r54, Dialog dialog, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r57, TextView textView7, TextView textView8, boolean z) {
        ᛸᲁᛷᲀ[] r0 = ᛸᲁᛷᲀ.values();
        int iOrdinal = ((ᛸᲁᛷᲀ) r31.ᛴᛱᛲᛵ).ordinal() + (z ? 1 : -1);
        ᲁᛴᛲᲇ r4 = new ᲁᛴᛲᲇ(0, r0.length - 1, 1);
        if (r4.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + r4 + '.');
        }
        Integer num = 0;
        if (iOrdinal < num.intValue()) {
            Integer num2 = 0;
            iOrdinal = num2.intValue();
        } else {
            int i = r4.ᛲᛲᛸᲈ;
            if (iOrdinal > Integer.valueOf(i).intValue()) {
                iOrdinal = Integer.valueOf(i).intValue();
            }
        }
        ᛲᲁᛷᛶ(r31, editText, context, r34, r35, r36, r37, r38, textView, textView2, r41, textView3, r43, r44, r45, r46, view, textView4, r49, r50, textView5, textView6, handler, r54, dialog, linkedHashMap, r57, textView7, textView8, r0[iOrdinal]);
    }

    public static void ᛸᛲᛱᲀ(Context context, ArrayList arrayList, Aweme aweme, String str) {
        if (arrayList.isEmpty()) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97977338695680L));
            return;
        }
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062598, (ViewGroup) null, false);
        int i = 1711866047;
        Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866047);
        if (button != null) {
            i = 1711866065;
            Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866065);
            if (button2 != null) {
                i = 1711866085;
                Button button3 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866085);
                if (button3 != null) {
                    i = 1711866556;
                    ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866556);
                    if (imageView != null) {
                        i = 1711866854;
                        CustomRecyclerView customRecyclerView = (CustomRecyclerView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866854);
                        if (customRecyclerView != null) {
                            i = 1711867126;
                            TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867126);
                            if (textView != null) {
                                i = 1711867195;
                                TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867195);
                                if (textView2 != null) {
                                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                                    ᛶᛴᛲᲀ r5 = new ᛶᛴᛲᲀ(linearLayout, button, button2, button3, imageView, customRecyclerView, textView, textView2);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98015993401344L);
                                    int iMin = Math.min(3, arrayList.size());
                                    final byte b = 1;
                                    if (iMin < 1) {
                                        iMin = 1;
                                    }
                                    customRecyclerView.setLayoutManager(new GridLayoutManager(iMin));
                                    Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
                                    final ᛶᲀᛳᛲ r11 = new ᛶᲀᛳᛲ();
                                    ᲀᲀᛴᲁ r14 = new ᲀᲀᛴᲁ(arrayList, new ᲁᛱᲀᲈ((Object) r5, (Object) arrayList, (byte) 19));
                                    r11.ᛴᛱᛲᛵ = r14;
                                    customRecyclerView.setAdapter(r14);
                                    customRecyclerView.setHasFixedSize(true);
                                    textView.setText(str);
                                    final byte b2 = 0;
                                    ᛸᲀᲇᛲ(r5, arrayList, 0);
                                    if (arrayList.size() > 1) {
                                        button3.setVisibility(0);
                                        button2.setVisibility(0);
                                        button3.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛷᲇᛲᛲ
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ᲀᲀᛴᲁ r8;
                                                byte b3 = b2;
                                                ᲀᲀᛴᲁ r1 = null;
                                                ᛶᲀᛳᛲ r7 = r11;
                                                switch (b3) {
                                                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                        Object obj = r7.ᛴᛱᛲᛵ;
                                                        if (obj == null) {
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98956591239168L);
                                                            r8 = null;
                                                        } else {
                                                            r8 = (ᲀᲀᛴᲁ) obj;
                                                        }
                                                        ArrayList arrayList2 = r8.ᲈᛵᲇᛶ;
                                                        boolean z = !arrayList2.isEmpty() && r8.ᛸᛲᛵᲁ.size() == arrayList2.size();
                                                        Object obj2 = r7.ᛴᛱᛲᛵ;
                                                        if (!z) {
                                                            if (obj2 == null) {
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99068260388864L);
                                                            } else {
                                                                r1 = (ᲀᲀᛴᲁ) obj2;
                                                            }
                                                            ArrayList arrayList3 = r1.ᲈᛵᲇᛶ;
                                                            LinkedHashSet linkedHashSet = r1.ᛸᛲᛵᲁ;
                                                            if (arrayList3.isEmpty() || linkedHashSet.size() != arrayList3.size()) {
                                                                ᲁᛱᛶᛶ.ᛳᲁᲇ(ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList3), linkedHashSet);
                                                                r1.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(0, arrayList3.size());
                                                                ᲁᛱᲀᲈ r9 = r1.ᲇᛲᛲᛳ;
                                                                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) r9.ᛲᛲᛸᲈ, (ArrayList) r9.ᲁᲈᲁᛶ, linkedHashSet.size());
                                                            }
                                                        } else {
                                                            if (obj2 == null) {
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99012425814016L);
                                                            } else {
                                                                r1 = (ᲀᲀᛴᲁ) obj2;
                                                            }
                                                            LinkedHashSet linkedHashSet2 = r1.ᛸᛲᛵᲁ;
                                                            if (!linkedHashSet2.isEmpty()) {
                                                                linkedHashSet2.clear();
                                                                r1.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(0, r1.ᲈᛵᲇᛶ.size());
                                                                ᲁᛱᲀᲈ r10 = r1.ᲇᛲᛲᛳ;
                                                                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) r10.ᛲᛲᛸᲈ, (ArrayList) r10.ᲁᲈᲁᛶ, 0);
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        Object obj3 = r7.ᛴᛱᛲᛵ;
                                                        if (obj3 == null) {
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99124094963712L);
                                                        } else {
                                                            r1 = (ᲀᲀᛴᲁ) obj3;
                                                        }
                                                        LinkedHashSet linkedHashSet3 = r1.ᛸᛲᛵᲁ;
                                                        Set set = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(linkedHashSet3);
                                                        linkedHashSet3.clear();
                                                        ArrayList arrayList4 = r1.ᲈᛵᲇᛶ;
                                                        ᲁᛴᛲᲇ r3 = ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList4);
                                                        ArrayList arrayList5 = new ArrayList();
                                                        Iterator it = r3.iterator();
                                                        while (true) {
                                                            ᲈᲈᛵᛱ r6 = (ᲈᲈᛵᛱ) it;
                                                            if (!r6.ᲁᲈᲁᛶ) {
                                                                linkedHashSet3.addAll(arrayList5);
                                                                r1.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(0, arrayList4.size());
                                                                ᲁᛱᲀᲈ r12 = r1.ᲇᛲᛲᛳ;
                                                                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) r12.ᛲᛲᛸᲈ, (ArrayList) r12.ᲁᲈᲁᛶ, linkedHashSet3.size());
                                                                break;
                                                            } else {
                                                                Object next = r6.next();
                                                                if (!set.contains(Integer.valueOf(((Number) next).intValue()))) {
                                                                    arrayList5.add(next);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        button2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛷᲇᛲᛲ
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ᲀᲀᛴᲁ r8;
                                                byte b3 = b;
                                                ᲀᲀᛴᲁ r1 = null;
                                                ᛶᲀᛳᛲ r7 = r11;
                                                switch (b3) {
                                                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                        Object obj = r7.ᛴᛱᛲᛵ;
                                                        if (obj == null) {
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98956591239168L);
                                                            r8 = null;
                                                        } else {
                                                            r8 = (ᲀᲀᛴᲁ) obj;
                                                        }
                                                        ArrayList arrayList2 = r8.ᲈᛵᲇᛶ;
                                                        boolean z = !arrayList2.isEmpty() && r8.ᛸᛲᛵᲁ.size() == arrayList2.size();
                                                        Object obj2 = r7.ᛴᛱᛲᛵ;
                                                        if (!z) {
                                                            if (obj2 == null) {
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99068260388864L);
                                                            } else {
                                                                r1 = (ᲀᲀᛴᲁ) obj2;
                                                            }
                                                            ArrayList arrayList3 = r1.ᲈᛵᲇᛶ;
                                                            LinkedHashSet linkedHashSet = r1.ᛸᛲᛵᲁ;
                                                            if (arrayList3.isEmpty() || linkedHashSet.size() != arrayList3.size()) {
                                                                ᲁᛱᛶᛶ.ᛳᲁᲇ(ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList3), linkedHashSet);
                                                                r1.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(0, arrayList3.size());
                                                                ᲁᛱᲀᲈ r9 = r1.ᲇᛲᛲᛳ;
                                                                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) r9.ᛲᛲᛸᲈ, (ArrayList) r9.ᲁᲈᲁᛶ, linkedHashSet.size());
                                                            }
                                                        } else {
                                                            if (obj2 == null) {
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99012425814016L);
                                                            } else {
                                                                r1 = (ᲀᲀᛴᲁ) obj2;
                                                            }
                                                            LinkedHashSet linkedHashSet2 = r1.ᛸᛲᛵᲁ;
                                                            if (!linkedHashSet2.isEmpty()) {
                                                                linkedHashSet2.clear();
                                                                r1.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(0, r1.ᲈᛵᲇᛶ.size());
                                                                ᲁᛱᲀᲈ r10 = r1.ᲇᛲᛲᛳ;
                                                                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) r10.ᛲᛲᛸᲈ, (ArrayList) r10.ᲁᲈᲁᛶ, 0);
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        Object obj3 = r7.ᛴᛱᛲᛵ;
                                                        if (obj3 == null) {
                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-99124094963712L);
                                                        } else {
                                                            r1 = (ᲀᲀᛴᲁ) obj3;
                                                        }
                                                        LinkedHashSet linkedHashSet3 = r1.ᛸᛲᛵᲁ;
                                                        Set set = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(linkedHashSet3);
                                                        linkedHashSet3.clear();
                                                        ArrayList arrayList4 = r1.ᲈᛵᲇᛶ;
                                                        ᲁᛴᛲᲇ r3 = ᛸᲁᛴᛵ.ᲇᲈᛱᛵ(arrayList4);
                                                        ArrayList arrayList5 = new ArrayList();
                                                        Iterator it = r3.iterator();
                                                        while (true) {
                                                            ᲈᲈᛵᛱ r6 = (ᲈᲈᛵᛱ) it;
                                                            if (!r6.ᲁᲈᲁᛶ) {
                                                                linkedHashSet3.addAll(arrayList5);
                                                                r1.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(0, arrayList4.size());
                                                                ᲁᛱᲀᲈ r12 = r1.ᲇᛲᛲᛳ;
                                                                ᛴᛳᛳᛵ.ᛸᲀᲇᛲ((ᛶᛴᛲᲀ) r12.ᛲᛲᛸᲈ, (ArrayList) r12.ᲁᲈᲁᛶ, linkedHashSet3.size());
                                                                break;
                                                            } else {
                                                                Object next = r6.next();
                                                                if (!set.contains(Integer.valueOf(((Number) next).intValue()))) {
                                                                    arrayList5.add(next);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() > 12) {
                                        ᛸᲀᲈᛷ r2 = new ᛸᲀᲈᛷ(customRecyclerView);
                                        Context context2 = customRecyclerView.getContext();
                                        r2.ᲁᲈᲁᛶ = ᛶᛵᲈ.ᲁᛱᲇᛳ(context2, 1711800406);
                                        r2.ᛲᛲᛸᲈ = ᛶᛵᲈ.ᲁᛱᲇᛳ(context2, 1711800405);
                                        r2.ᛸᛳᛱᛷ = ᲈᛳᛷᛷ.ᲇᛸᛵᛶ;
                                        new ᛶᛶᛳᛱ(customRecyclerView, new ᲇᛱᛳᛶ((ᛶᲇᛸᛵ) customRecyclerView), (Drawable) r2.ᲁᲈᲁᛶ, (Drawable) r2.ᛲᛲᛸᲈ, (ᲇᛵᛶᲁ) r2.ᛸᛳᛱᛷ, new ᲈᛸᲇᲇ(customRecyclerView));
                                    }
                                    dialog.setContentView(linearLayout);
                                    dialog.setCancelable(true);
                                    dialog.setCanceledOnTouchOutside(true);
                                    Window window = dialog.getWindow();
                                    if (window != null) {
                                        window.setBackgroundDrawableResource(R.color.transparent);
                                        window.setGravity(80);
                                        window.setLayout(-1, (int) (((double) context.getResources().getDisplayMetrics().heightPixels) * 0.85d));
                                        window.setWindowAnimations(R.style.Animation.InputMethod);
                                    }
                                    imageView.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 11));
                                    button.setOnClickListener(new ᲇᲈᛷᲈ(dialog, context, (Object) arrayList, (Serializable) r11, (Object) aweme, (byte) 6));
                                    dialog.show();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1427480170205184L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static void ᛸᛲᲁᲀ(Context context, List list, Aweme aweme) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97616561442816L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97650921181184L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97693870854144L);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ImageUrlStruct imageUrlStruct = (ImageUrlStruct) it.next();
            List list2 = imageUrlStruct.urlList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                String str = (String) obj;
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98660238495744L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98686008299520L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98707483136000L), false)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                list2 = arrayList2;
            }
            Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
            List list3 = ᛷᛱᛱ.ᛸᛳᛱᛷ(imageUrlStruct.video);
            if (list3 == null) {
                list3 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            }
            arrayList.add(new ᲇᲈᛸᛱ(list2, list3, imageUrlStruct));
        }
        ᛸᛲᛱᲀ(context, arrayList, aweme, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97719640657920L));
    }

    public static /* synthetic */ Object ᛸᛴᲈᛳ(Context context, String str, String str2, boolean z, ᛴᛲᲀᲈ r12, ᛸᛶᛶᛳ r13, int i) {
        if ((i & 16) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 64) != 0) {
            r12 = null;
        }
        return ᛶᛲᲁᲀ.ᛵᲇᛴᲇ(context, null, str, str2, z2, r12, r13);
    }

    public static final void ᛸᲀᲇᛲ(ᛶᛴᛲᲀ r5, ArrayList arrayList, int i) {
        String str;
        String str2;
        Button button = (Button) r5.ᲁᲈᲁᛶ;
        if (i > 0) {
            str = ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98733252939776L)), i, ')');
        } else {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98763317710848L) + arrayList.size() + ')';
        }
        button.setText(str);
        ((Button) r5.ᛸᛳᛱᛷ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(i == arrayList.size() ? -98793382481920L : -98814857318400L));
        TextView textView = (TextView) r5.ᲀᛵᛵᲁ;
        if (i > 0) {
            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98827742220288L));
            sb.append(i);
            sb.append('/');
            sb.append(arrayList.size());
            str2 = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-98849217056768L, sb);
        } else {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98862101958656L) + arrayList.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98874986860544L);
        }
        textView.setText(str2);
    }

    public static void ᛸᲁᲈᲀ(Context context, List list, Aweme aweme) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97741115494400L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97775475232768L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97818424905728L);
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ᲇᲈᛸᛱ(((ᛵᲀᲀᲀ) it.next()).ᛶᛴᛵᲁ, (List) null, 6));
        }
        ᛸᛲᛱᲀ(context, arrayList, aweme, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97844194709504L));
    }

    public static void ᲀᛱᛶ(Context context) {
        ᲈᲇᲀᛶ r0 = new ᲈᲇᲀᛶ((byte) 2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312442235654144L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312476595392512L);
        ArrayList arrayList = ᛵᛱᛶᲀ.ᲈᛵᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312506660163584L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312566789705728L);
        if (((ᛷᛷᲈᛸ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(arrayList)) != null) {
            return;
        }
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062570, (ViewGroup) null, false);
        int i = 1711865960;
        Switch r6 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865960);
        if (r6 != null) {
            i = 1711866053;
            ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866053);
            if (imageView != null) {
                i = 1711866067;
                TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866067);
                if (textView != null) {
                    i = 1711866068;
                    TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866068);
                    if (textView2 != null) {
                        i = 1711866069;
                        TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866069);
                        if (textView3 != null) {
                            i = 1711866070;
                            TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866070);
                            if (textView4 != null) {
                                i = 1711866071;
                                TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866071);
                                if (textView5 != null) {
                                    i = 1711866072;
                                    TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866072);
                                    if (textView6 != null) {
                                        i = 1711866073;
                                        TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866073);
                                        if (textView7 != null) {
                                            i = 1711866074;
                                            TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866074);
                                            if (textView8 != null) {
                                                i = 1711866654;
                                                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866654);
                                                if (linearLayout != null) {
                                                    i = 1711866935;
                                                    SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866935);
                                                    if (seekBar != null) {
                                                        i = 1711866936;
                                                        SeekBar seekBar2 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866936);
                                                        if (seekBar2 != null) {
                                                            i = 1711866937;
                                                            SeekBar seekBar3 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866937);
                                                            if (seekBar3 != null) {
                                                                i = 1711866938;
                                                                SeekBar seekBar4 = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866938);
                                                                if (seekBar4 != null) {
                                                                    i = 1711867056;
                                                                    Switch r21 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867056);
                                                                    if (r21 != null) {
                                                                        i = 1711867057;
                                                                        Switch r22 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867057);
                                                                        if (r22 != null) {
                                                                            i = 1711867183;
                                                                            TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867183);
                                                                            if (textView9 != null) {
                                                                                i = 1711867184;
                                                                                TextView textView10 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867184);
                                                                                if (textView10 != null) {
                                                                                    i = 1711867185;
                                                                                    TextView textView11 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867185);
                                                                                    if (textView11 != null) {
                                                                                        i = 1711867186;
                                                                                        TextView textView12 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867186);
                                                                                        if (textView12 != null) {
                                                                                            i = 1711867187;
                                                                                            TextView textView13 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867187);
                                                                                            if (textView13 != null) {
                                                                                                i = 1711867426;
                                                                                                View view = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867426);
                                                                                                if (view != null) {
                                                                                                    LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                                                                                                    ᛴᲀᛷᛵ r4 = new ᛴᲀᛷᛵ(linearLayout2, r6, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, linearLayout, seekBar, seekBar2, seekBar3, seekBar4, r21, r22, textView9, textView10, textView11, textView12, textView13, view);
                                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312695638724608L);
                                                                                                    ᛷᛷᲈᛸ r2 = new ᛷᛷᲈᛸ(ActivityStack.getTopActivity());
                                                                                                    r2.ᛲᛲᛸᲈ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312751473299456L);
                                                                                                    r2.ᛴᛱᛲᛵ(linearLayout2);
                                                                                                    r2.ᛸᛳᛱᛷ(new ᛴᲀᲁᛴ());
                                                                                                    r2.ᲁᲈᲁᛶ();
                                                                                                    r2.ᛲᛲᛸᲈ();
                                                                                                    r2.ᲀᛵᛵᲁ = new ᲁᛴᛱᛵ(r4, context, r0);
                                                                                                    r2.ᛷᲈᛸᲀ();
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
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1435017837809664L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static final void ᲀᛷᛲᲈ(Context context, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r8, ᛶᲀᛳᛲ r9, TextView textView, TextView textView2, List list) {
        ᛳᲁᲀᛲ r10;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ᛱᛴᛱᛱ r0 = (ᛱᛴᛱᛱ) it.next();
            String str = r0.ᛶᛴᛵᲁ();
            ᛱᛴᛱᛱ r2 = (ᛱᛴᛱᛱ) linkedHashMap.get(str);
            if (r2 != null && (r2.ᲈᛶᛱᛳ == r0.ᲈᛶᛱᛳ || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛸᛲᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303869480931328L)))) {
                linkedHashMap.put(str, r0);
            }
        }
        Object obj = r9.ᛴᛱᛲᛵ;
        if (obj == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303908135636992L);
            r10 = null;
        } else {
            r10 = (ᛳᲁᲀᛲ) obj;
        }
        ᲈᛵᛷᛶ(context, linkedHashMap, r8, r10, textView, textView2);
    }

    public static double ᲀᲈᛳᲁ(ᛷᛷᲇᛵ r2) {
        return ᲀᛷᛷᛱ.ᛶᛱᛳᛸ(r2, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d});
    }

    public static GradientDrawable ᲁᛱᲀᲈ(int i, float f, Integer num) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        if (num != null) {
            gradientDrawable.setStroke(ᛴᛵᛲᲈ.ᲀᛵᛵᲁ(1), num.intValue());
        }
        return gradientDrawable;
    }

    public static void ᲁᛱᲇᛳ(Context context, TextView textView, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((int) ((10.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
        gradientDrawable.setColor(context.getResources().getColor(z ? 1711669384 : 1711669522, context.getTheme()));
        textView.setBackground(gradientDrawable);
        textView.setTextColor(context.getResources().getColor(z ? 1711669401 : 1711669509, context.getTheme()));
        textView.setTypeface(null, z ? 1 : 0);
    }

    public static /* synthetic */ String ᲁᛵᛵᛶ(String str, Aweme aweme, Comment comment, Integer num, int i) {
        if ((i & 2) != 0) {
            aweme = null;
        }
        if ((i & 4) != 0) {
            comment = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        return ᛲᲀᛳᛶ(str, aweme, comment, num);
    }

    public static String ᲁᲈᛳᛸ(String str, String str2) {
        int i = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(str, '/', 0, 6);
        int i2 = ᛷᛶᲈᛳ.ᲀᛷᛲᲈ(str, '.', 0, 6);
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= i) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return str.concat(str2);
        }
        String strSubstring = str.substring(0, numValueOf.intValue());
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-668147132141568L);
        StringBuilder sb = new StringBuilder(strSubstring);
        sb.append(str2);
        String strSubstring2 = str.substring(numValueOf.intValue());
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-668211556651008L);
        sb.append(strSubstring2);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r30v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v6, types: [yyds.ᛱᛵᛴᛶ] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void ᲇᛳᛸᛱ(ᛶᲀᛳᛲ r16, TextView textView, TextView textView2, ᲇᲇᛱᛱ r19, ᛶᲀᛳᛲ r20, TextView textView3, Context context, ᛶᲀᛳᛲ r23, ᛶᲀᛳᛲ r24, ᲇᲇᛱᛱ r25, ᲇᲇᛱᛱ r26, ᛶᲀᛳᛲ r27, ᛶᲀᛳᛲ r28, ᛶᲇᛸᛵ r29, View view, TextView textView4, ᛶᲀᛳᛲ r32, ᛶᲀᛳᛲ r33, TextView textView5, TextView textView6, boolean z) {
        int i;
        ?? arrayList;
        ᲇᲇᛱᛱ r0;
        String str;
        CharSequence charSequenceConcat;
        String str2;
        String str3;
        Iterable iterable = (Iterable) r16.ᛴᛱᛲᛵ;
        ᛳᲁᲀᛲ r11 = null;
        byte b = 0;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            i = 0;
        } else {
            Iterator it = iterable.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((ᛱᛴᛱᛱ) it.next()).ᲇᛲᛲᛳ && (i = i + 1) < 0) {
                    ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                    throw null;
                }
            }
        }
        int size = ((List) r16.ᛴᛱᛲᛵ).size() - i;
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303156516360192L) + i);
        textView2.setText(r19.ᛴᛱᛲᛵ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303173696229376L) + ((List) r20.ᛴᛱᛲᛵ).size() : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303190876098560L));
        textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303212350935040L) + size);
        ᲁᛱᲇᛳ(context, textView, r23.ᛴᛱᛲᛵ == ᛸᲁᛷᲀ.ᛴᛱᛲᛵ);
        ᲁᛱᲇᛳ(context, textView2, r23.ᛴᛱᛲᛵ == ᛸᲁᛷᲀ.ᛲᛲᛸᲈ);
        ᲁᛱᲇᛳ(context, textView3, r23.ᛴᛱᛲᛵ == ᛸᲁᛷᲀ.ᲁᲈᲁᛶ);
        int iOrdinal = ((ᛸᲁᛷᲀ) r23.ᛴᛱᛲᛵ).ordinal();
        if (iOrdinal == 0) {
            Iterable iterable2 = (Iterable) r16.ᛴᛱᛲᛵ;
            arrayList = new ArrayList();
            for (Object obj : iterable2) {
                if (((ᛱᛴᛱᛱ) obj).ᲇᛲᛲᛳ) {
                    arrayList.add(obj);
                }
            }
        } else if (iOrdinal == 1) {
            arrayList = (List) r20.ᛴᛱᛲᛵ;
        } else {
            if (iOrdinal != 2) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            Iterable iterable3 = (Iterable) r16.ᛴᛱᛲᛵ;
            arrayList = new ArrayList();
            for (Object obj2 : iterable3) {
                if (!((ᛱᛴᛱᛱ) obj2).ᲇᛲᛲᛳ) {
                    arrayList.add(obj2);
                }
            }
        }
        ?? r1 = arrayList;
        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((CharSequence) r33.ᛴᛱᛲᛵ)) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                ᛱᛴᛱᛱ r4 = (ᛱᛴᛱᛱ) obj3;
                if (ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᛸᛲᛵᲁ, (CharSequence) r33.ᛴᛱᛲᛵ, true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᲇᛸᛵᛶ, (CharSequence) r33.ᛴᛱᛲᛵ, true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᛲᛲᛸᲈ, (CharSequence) r33.ᛴᛱᛲᛵ, true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᲁᲈᲁᛶ, (CharSequence) r33.ᛴᛱᛲᛵ, true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᛸᛳᛱᛷ, (CharSequence) r33.ᛴᛱᛲᛵ, true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᛶᛴᛵᲁ, (CharSequence) r33.ᛴᛱᛲᛵ, true) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(r4.ᛲᛴᲁᛷ, (CharSequence) r33.ᛴᛱᛲᛵ, true)) {
                    arrayList2.add(obj3);
                }
            }
            r1 = arrayList2;
        }
        Object obj4 = r24.ᛴᛱᛲᛵ;
        if (obj4 == null) {
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303229530804224L);
        } else {
            r11 = (ᛳᲁᲀᛲ) obj4;
        }
        r11.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(r1, new ᲀᛲᛳᲁ(b, r1, r29, z));
        int iOrdinal2 = ((ᛸᲁᛷᲀ) r23.ᛴᛱᛲᛵ).ordinal();
        if (iOrdinal2 == 0) {
            r0 = r26;
        } else if (iOrdinal2 != 1) {
            if (iOrdinal2 != 2) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            r0 = r26;
        } else {
            r0 = r25;
        }
        boolean z2 = r0.ᛴᛱᛲᛵ;
        int iOrdinal3 = ((ᛸᲁᛷᲀ) r23.ᛴᛱᛲᛵ).ordinal();
        if (iOrdinal3 == 0) {
            str = (String) r28.ᛴᛱᛲᛵ;
        } else if (iOrdinal3 != 1) {
            if (iOrdinal3 != 2) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            str = (String) r28.ᛴᛱᛲᛵ;
        } else {
            str = (String) r27.ᛴᛱᛲᛵ;
        }
        r29.setVisibility(r1.isEmpty() ? 8 : 0);
        view.setVisibility((!r1.isEmpty() || z2) ? (byte) 8 : (byte) 0);
        if (z2) {
            charSequenceConcat = r23.ᛴᛱᛲᛵ == ᛸᲁᛷᲀ.ᛲᛲᛸᲈ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303263890542592L) : (CharSequence) r32.ᛴᛱᛲᛵ;
        } else if (str != null) {
            charSequenceConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303306840215552L).concat(str);
        } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((CharSequence) r33.ᛴᛱᛲᛵ)) {
            charSequenceConcat = r23.ᛴᛱᛲᛵ == ᛸᲁᛷᲀ.ᛲᛲᛸᲈ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303375559692288L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303444279169024L);
        } else {
            charSequenceConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303332610019328L) + r1.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303354084855808L);
        }
        textView4.setText(charSequenceConcat);
        if (str != null) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303508703678464L);
        } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((CharSequence) r33.ᛴᛱᛲᛵ)) {
            Object obj5 = r23.ᛴᛱᛲᛵ;
            str2 = obj5 == ᛸᲁᛷᲀ.ᛴᛱᛲᛵ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303573128187904L) : obj5 == ᛸᲁᛷᲀ.ᛲᛲᛸᲈ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303616077860864L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303646142631936L);
        } else {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303530178514944L);
        }
        textView5.setText(str2);
        if (str != null) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303689092304896L);
        } else if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((CharSequence) r33.ᛴᛱᛲᛵ)) {
            str3 = r23.ᛴᛱᛲᛵ == ᛸᲁᛷᲀ.ᛲᛲᛸᲈ ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303762106748928L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303813646356480L);
        } else {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303727747010560L);
        }
        textView6.setText(str3);
    }

    public static void ᲇᛴᲈᲈ(final Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308370606657536L);
        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
        if (ᛵᛸᛶᛳ.ᲁᛱᲇᛳ().equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-832700214153216L))) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308404966395904L));
            return;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308258937507840L);
        ᛴᲁᲀᛱ r0 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        r0.getClass();
        boolean z = ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = context;
        }
        boolean z2 = topActivity == context || ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(topActivity);
        if (!z || !z2) {
            Toast.makeText(topActivity, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308293297246208L), 0).show();
            topActivity = null;
        }
        if (topActivity == null) {
            return;
        }
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(topActivity).inflate(1712062559, (ViewGroup) null, false);
        int i = 1711865891;
        RelativeLayout relativeLayout = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865891);
        if (relativeLayout != null) {
            i = 1711865961;
            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865961)) != null) {
                i = 1711865976;
                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865976)) != null) {
                    i = 1711865984;
                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865984)) != null) {
                        i = 1711865985;
                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865985)) != null) {
                            i = 1711865986;
                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865986)) != null) {
                                i = 1711865987;
                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865987)) != null) {
                                    i = 1711865988;
                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865988)) != null) {
                                        i = 1711865989;
                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865989)) != null) {
                                            i = 1711865990;
                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865990)) != null) {
                                                i = 1711865995;
                                                ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865995);
                                                if (imageView != null) {
                                                    i = 1711865996;
                                                    LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865996);
                                                    if (linearLayout != null) {
                                                        i = 1711866009;
                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866009)) != null) {
                                                            i = 1711866010;
                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866010)) != null) {
                                                                i = 1711866013;
                                                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866013)) != null) {
                                                                    i = 1711866014;
                                                                    RelativeLayout relativeLayout2 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866014);
                                                                    if (relativeLayout2 != null) {
                                                                        i = 1711866015;
                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866015)) != null) {
                                                                            i = 1711866016;
                                                                            RelativeLayout relativeLayout3 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866016);
                                                                            if (relativeLayout3 != null) {
                                                                                i = 1711866195;
                                                                                ImageView imageView2 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866195);
                                                                                if (imageView2 != null) {
                                                                                    i = 1711866196;
                                                                                    LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866196);
                                                                                    if (linearLayout2 != null) {
                                                                                        i = 1711866197;
                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866197)) != null) {
                                                                                            i = 1711866198;
                                                                                            if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866198)) != null) {
                                                                                                i = 1711866213;
                                                                                                TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866213);
                                                                                                if (textView != null) {
                                                                                                    i = 1711866230;
                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866230)) != null) {
                                                                                                        i = 1711866231;
                                                                                                        TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866231);
                                                                                                        if (textView2 != null) {
                                                                                                            i = 1711866276;
                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866276)) != null) {
                                                                                                                i = 1711866277;
                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866277)) != null) {
                                                                                                                    i = 1711866278;
                                                                                                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866278)) != null) {
                                                                                                                        i = 1711866279;
                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866279)) != null) {
                                                                                                                            i = 1711866311;
                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866311)) != null) {
                                                                                                                                i = 1711866318;
                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866318)) != null) {
                                                                                                                                    i = 1711866320;
                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866320)) != null) {
                                                                                                                                        i = 1711866322;
                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866322)) != null) {
                                                                                                                                            i = 1711866351;
                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866351)) != null) {
                                                                                                                                                i = 1711866352;
                                                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866352)) != null) {
                                                                                                                                                    i = 1711866360;
                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866360)) != null) {
                                                                                                                                                        i = 1711866368;
                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866368)) != null) {
                                                                                                                                                            i = 1711866361;
                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866361)) != null) {
                                                                                                                                                                i = 1711866363;
                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866363)) != null) {
                                                                                                                                                                    i = 1711866364;
                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866364)) != null) {
                                                                                                                                                                        i = 1711866365;
                                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866365)) != null) {
                                                                                                                                                                            i = 1711866366;
                                                                                                                                                                            if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866366)) != null) {
                                                                                                                                                                                i = 1711866367;
                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866367)) != null) {
                                                                                                                                                                                    i = 1711866414;
                                                                                                                                                                                    EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866414);
                                                                                                                                                                                    if (editText != null) {
                                                                                                                                                                                        i = 1711866415;
                                                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866415)) != null) {
                                                                                                                                                                                            i = 1711866419;
                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866419)) != null) {
                                                                                                                                                                                                i = 1711866427;
                                                                                                                                                                                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866427)) != null) {
                                                                                                                                                                                                    i = 1711866444;
                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866444)) != null) {
                                                                                                                                                                                                        i = 1711866445;
                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866445)) != null) {
                                                                                                                                                                                                            i = 1711866449;
                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866449)) != null) {
                                                                                                                                                                                                                i = 1711866450;
                                                                                                                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866450)) != null) {
                                                                                                                                                                                                                    i = 1711866454;
                                                                                                                                                                                                                    RelativeLayout relativeLayout4 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866454);
                                                                                                                                                                                                                    if (relativeLayout4 != null) {
                                                                                                                                                                                                                        i = 1711866455;
                                                                                                                                                                                                                        TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866455);
                                                                                                                                                                                                                        if (textView3 != null) {
                                                                                                                                                                                                                            i = 1711866466;
                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866466)) != null) {
                                                                                                                                                                                                                                i = 1711866467;
                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866467)) != null) {
                                                                                                                                                                                                                                    i = 1711866469;
                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866469)) != null) {
                                                                                                                                                                                                                                        i = 1711866473;
                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866473)) != null) {
                                                                                                                                                                                                                                            i = 1711866474;
                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866474)) != null) {
                                                                                                                                                                                                                                                i = 1711866475;
                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866475)) != null) {
                                                                                                                                                                                                                                                    i = 1711866476;
                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866476)) != null) {
                                                                                                                                                                                                                                                        i = 1711866477;
                                                                                                                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866477)) != null) {
                                                                                                                                                                                                                                                            i = 1711866478;
                                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866478)) != null) {
                                                                                                                                                                                                                                                                i = 1711866479;
                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866479)) != null) {
                                                                                                                                                                                                                                                                    i = 1711866480;
                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866480)) != null) {
                                                                                                                                                                                                                                                                        i = 1711866482;
                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866482)) != null) {
                                                                                                                                                                                                                                                                            i = 1711866483;
                                                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866483)) != null) {
                                                                                                                                                                                                                                                                                i = 1711866484;
                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866484)) != null) {
                                                                                                                                                                                                                                                                                    i = 1711866485;
                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866485)) != null) {
                                                                                                                                                                                                                                                                                        i = 1711866486;
                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866486)) != null) {
                                                                                                                                                                                                                                                                                            i = 1711866487;
                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866487)) != null) {
                                                                                                                                                                                                                                                                                                i = 1711866488;
                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866488)) != null) {
                                                                                                                                                                                                                                                                                                    i = 1711866489;
                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866489)) != null) {
                                                                                                                                                                                                                                                                                                        i = 1711866494;
                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866494)) != null) {
                                                                                                                                                                                                                                                                                                            i = 1711866496;
                                                                                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866496)) != null) {
                                                                                                                                                                                                                                                                                                                i = 1711866505;
                                                                                                                                                                                                                                                                                                                EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866505);
                                                                                                                                                                                                                                                                                                                if (editText2 != null) {
                                                                                                                                                                                                                                                                                                                    i = 1711866591;
                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866591)) != null) {
                                                                                                                                                                                                                                                                                                                        i = 1711866592;
                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866592)) != null) {
                                                                                                                                                                                                                                                                                                                            i = 1711866593;
                                                                                                                                                                                                                                                                                                                            RelativeLayout relativeLayout5 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866593);
                                                                                                                                                                                                                                                                                                                            if (relativeLayout5 != null) {
                                                                                                                                                                                                                                                                                                                                i = 1711866602;
                                                                                                                                                                                                                                                                                                                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866602)) != null) {
                                                                                                                                                                                                                                                                                                                                    i = 1711866594;
                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866594)) != null) {
                                                                                                                                                                                                                                                                                                                                        i = 1711866595;
                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866595)) != null) {
                                                                                                                                                                                                                                                                                                                                            i = 1711866671;
                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866671)) != null) {
                                                                                                                                                                                                                                                                                                                                                i = 1711866663;
                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866663)) != null) {
                                                                                                                                                                                                                                                                                                                                                    i = 1711866672;
                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866672)) != null) {
                                                                                                                                                                                                                                                                                                                                                        i = 1711866664;
                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866664)) != null) {
                                                                                                                                                                                                                                                                                                                                                            i = 1711866673;
                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866673)) != null) {
                                                                                                                                                                                                                                                                                                                                                                i = 1711866665;
                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866665)) != null) {
                                                                                                                                                                                                                                                                                                                                                                    i = 1711866674;
                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866674)) != null) {
                                                                                                                                                                                                                                                                                                                                                                        i = 1711866666;
                                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866666)) != null) {
                                                                                                                                                                                                                                                                                                                                                                            i = 1711866675;
                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866675)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                i = 1711866667;
                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866667)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866676;
                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866676)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866668;
                                                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866668)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866677;
                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866677)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866669;
                                                                                                                                                                                                                                                                                                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866669)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866678;
                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866678)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866670;
                                                                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866670)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866683;
                                                                                                                                                                                                                                                                                                                                                                                                            RelativeLayout relativeLayout6 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866683);
                                                                                                                                                                                                                                                                                                                                                                                                            if (relativeLayout6 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866685;
                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866685)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866686;
                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866686)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866687;
                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866687)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866688;
                                                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866688)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866689;
                                                                                                                                                                                                                                                                                                                                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866689)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866690;
                                                                                                                                                                                                                                                                                                                                                                                                                                    EditText editText3 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866690);
                                                                                                                                                                                                                                                                                                                                                                                                                                    if (editText3 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866691;
                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866691)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866693;
                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866693)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866694;
                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866694)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866701;
                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866701)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866720;
                                                                                                                                                                                                                                                                                                                                                                                                                                                        View view = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866720);
                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (view != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866721;
                                                                                                                                                                                                                                                                                                                                                                                                                                                            RelativeLayout relativeLayout7 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866721);
                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (relativeLayout7 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866722;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                Switch r26 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866722);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (r26 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866723;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866723)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866743;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        RelativeLayout relativeLayout8 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866743);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (relativeLayout8 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866744;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866744)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866745;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866745)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866759;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866759)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866760;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866760)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866763;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            RelativeLayout relativeLayout9 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866763);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (relativeLayout9 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866764;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866764) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866778;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866778)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866779;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866779)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866804;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866804)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866805;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866805)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866810;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866810);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (textView4 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866811;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866811)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866812;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866812)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866813;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866813)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866814;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866814)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866815;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866815)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866827;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ImageView imageView3 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866827);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (imageView3 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866828;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                LinearLayout linearLayout3 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866828);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (linearLayout3 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866845;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866845)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866846;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866846)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866850;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866850)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866851;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866851)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866867;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866867)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866868;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866868)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866900;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866900);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView5 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866921;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866921)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866922;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866922)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866923;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866923)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866914;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ImageView imageView4 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866914);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (imageView4 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866915;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                LinearLayout linearLayout4 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866915);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (linearLayout4 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866954;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    View view2 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866954);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (view2 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866955;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        RelativeLayout relativeLayout10 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866955);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (relativeLayout10 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866958;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866958)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866959;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866959)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866960;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866960)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866961;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866961)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866962;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866962);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView6 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711866964;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866964)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866965;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866965)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866966;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866966)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866967;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866967)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867005;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867005)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866988;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866988)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711866989;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866989)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866990;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866990)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867006;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867006)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711866992;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866992)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867007;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867007)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711866995;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866995)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867008;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867008)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867064;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ImageView imageView5 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867064);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (imageView5 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867065;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        LinearLayout linearLayout5 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867065);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (linearLayout5 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867066;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867066)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867116;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867116);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (textView7 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867120;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867120)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867121;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867121)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867131;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867131)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867132;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867132)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867351;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ImageView imageView6 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867351);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (imageView6 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867352;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        LinearLayout linearLayout6 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867352);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (linearLayout6 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867358;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867358)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867359;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867359)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867394;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867394)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867382;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867382)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867395;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867395);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867396;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867396)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867397;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867397)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867398;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867398)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867386;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            RelativeLayout relativeLayout11 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867386);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (relativeLayout11 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867387;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867387)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867400;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867400)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867401;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867401)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867388;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867388)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867402;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867402)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867389;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (((Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867389)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867419;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867419)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867390;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867390)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867391;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (((RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867391)) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = 1711867392;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ImageView imageView7 = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867392);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (imageView7 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = 1711867393;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        LinearLayout linearLayout7 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867393);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (linearLayout7 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = 1711867423;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867423);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView9 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = 1711867454;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                RelativeLayout relativeLayout12 = (RelativeLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867454);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (relativeLayout12 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    LinearLayout linearLayout8 = (LinearLayout) viewInflate;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    final ᛴᛵᛶᛸ r6 = new ᛴᛵᛶᛸ(linearLayout8, relativeLayout, imageView, linearLayout, relativeLayout2, relativeLayout3, imageView2, linearLayout2, textView, textView2, editText, relativeLayout4, textView3, editText2, relativeLayout5, relativeLayout6, editText3, view, relativeLayout7, r26, relativeLayout8, relativeLayout9, textView4, imageView3, linearLayout3, textView5, imageView4, linearLayout4, view2, relativeLayout10, textView6, imageView5, linearLayout5, textView7, imageView6, linearLayout6, textView8, relativeLayout11, imageView7, linearLayout7, textView9, relativeLayout12);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308435031166976L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    linearLayout8.getContext();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308490865741824L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    int i2 = ᛴᛶᛲᲀ.ᛵᲇᛴᲇ();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r0.getClass();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(linearLayout8);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    Activity topActivity2 = ActivityStack.getTopActivity();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    final long j = ᲈᲀᲈᲀ.ᛸᛲᛵᲁ;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    final String strValueOf = String.valueOf(ᛷᛸᛵᛴ.ᛸᲀᲇᛲ());
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    final String strValueOf2 = String.valueOf(ᛷᛸᛵᛴ.ᛱᛸᛷᛸ());
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    final String strValueOf3 = String.valueOf(ᛷᛸᛵᛴ.ᛷᲇᛲᛷ());
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308559585218560L).concat(ᛵᛸᛶᛳ.ᲁᛱᲇᛳ());
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᛱᛷᲇᛸ r11 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(topActivity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᲈᛴᛱᲇ = i2;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᛱᛸᛷᛸ = strConcat;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᛶᛷᛷᛶ();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᲇᲀᛴᛸ = new ᲇᲁᲇᲁ(r6, strValueOf2, strValueOf, strValueOf3, context, topActivity, topActivity2);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᛶᛷᛷᛶ();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᲀᛵᛵᲁ = new ᲀᛲᛷᛴ() { // from class: yyds.ᲁᛴᛱᛲ
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        @Override // yyds.ᲀᛲᛷᛴ
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        public final void ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r27) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j2;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j3;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j4;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j5 = ᲈᲀᲈᲀ.ᛸᛲᛵᲁ;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᛴᛵᛶᛸ r3 = r6;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            Editable text = r3.ᛸᛴᲈᛳ.getText();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            String string = text != null ? text.toString() : null;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            Editable text2 = r3.ᲇᲈᛱᛵ.getText();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            String string2 = text2 != null ? text2.toString() : null;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            Editable text3 = r3.ᲁᛵᲀᛵ.getText();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            String string3 = text3 != null ? text3.toString() : null;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j6 = j;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            boolean z3 = j5 != j6;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j7 = ᛷᛸᛵᛴ.ᛸᲀᲇᛲ();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j8 = ᛷᛸᛵᛴ.ᛱᛸᛷᛸ();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            long j9 = ᛷᛸᛵᛴ.ᛷᲇᛲᛷ();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string, strValueOf)) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                j2 = j7;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                j2 = ᛴᛳᛳᛵ.ᛶᲈᛸ(string);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ᛷᛸᛵᛴ.ᛳᲈᲁᛲ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[23], Long.valueOf(j2));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string2, strValueOf2)) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                j3 = j8;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                j3 = ᛴᛳᛳᛵ.ᛶᲈᛸ(string2);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ᛷᛸᛵᛴ.ᲇᲈᛷᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[22], Long.valueOf(j3));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(string3, strValueOf3)) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                j4 = j9;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                j4 = ᛴᛳᛳᛵ.ᛶᲈᛸ(string3);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ᛷᛸᛵᛴ.ᛵᛵᛵᛱ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[119], Long.valueOf(j4));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᛲᛲᛸᛴ r4 = ᛲᛲᛸᛴ.ᛶᛴᛵᲁ;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            LinearLayout linearLayout9 = r3.ᛴᛱᛲᛵ;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308817283256320L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            r4.getClass();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-658487750692864L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-658509225529344L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᛲᛲᛸᛴ.ᛸᛳᛶᲁ(linearLayout9, r3);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (j2 != j7 || j3 != j8 || j4 != j9) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                z3 = true;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308873117831168L));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, j5, -308950427242496L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, j6, -309049211490304L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            sb.append(z3);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            String string4 = sb.toString();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (string4.length() != 0) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                int length = string4.length();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                int i3 = 0;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                while (i3 < length) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    int i4 = i3 + 2000;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (i4 > length) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i4 = length;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    String strSubstring = string4.substring(i3, i4);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i3 = i4;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (z3) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᲇᛶᛳᛳ(context, null, (byte) 1));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    };
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᛶᲈᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308585355022336L);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᛶᛷᛷᛶ();
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    r11.ᛷᲀᛸᛶ(context);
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
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1435919780941824L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static double ᲇᛵᲀᛷ(ᛷᛷᲇᛵ r2) {
        ᲀᲈᛳᲁ(r2);
        return 28.0d;
    }

    public static File ᲇᲀᛴᛸ(Aweme aweme, Comment comment, Integer num) {
        return new File(ᲁᲈᛳᛸ(ᛲᲀᛳᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-668104182468608L), aweme, comment, num), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-668121362337792L)));
    }

    public static double ᲇᲈᛷᲈ(ᛷᛷᲇᛵ r2, boolean z) {
        int i;
        double d = ᛳᲈᲁᛲ(r2);
        if (z) {
            i = (d < 105.0d || d >= 125.0d) ? 14 : 6;
        } else {
            i = 18;
        }
        return i;
    }

    public static double ᲈᛴᛱᲇ(double d, double d2, double d3, boolean z) {
        ᛷᛷᲇᛵ r2 = ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(d, d2, d3);
        double d4 = d3;
        while (true) {
            double d5 = r2.ᲇᛲᛲᛳ;
            if (d5 >= d2 || 0.0d > d3 || d3 > 100.0d) {
                break;
            }
            d3 += z ? -1.0d : 1.0d;
            ᛷᛷᲇᛵ r5 = ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(d, d2, d3);
            if (d5 < r5.ᲇᛲᛲᛳ) {
                d4 = d3;
                r2 = r5;
            }
        }
        return d4;
    }

    public static void ᲈᛴᛸᲀ(Context context, ᛷᲀᛴᛱ r30) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308598239924224L);
        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132594775101440L);
        View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062541, (ViewGroup) new RelativeLayout(context), false);
        int i = 1711866048;
        Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866048);
        if (button != null) {
            i = 1711866078;
            Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866078);
            if (button2 != null) {
                i = 1711866304;
                TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866304);
                if (textView != null) {
                    i = 1711866305;
                    TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866305);
                    if (textView2 != null) {
                        i = 1711866306;
                        TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866306);
                        if (textView3 != null) {
                            i = 1711866307;
                            TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866307);
                            if (textView4 != null) {
                                i = 1711866308;
                                EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866308);
                                if (editText != null) {
                                    i = 1711866420;
                                    TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866420);
                                    if (textView5 != null) {
                                        i = 1711866421;
                                        TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866421);
                                        if (textView6 != null) {
                                            i = 1711866422;
                                            TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866422);
                                            if (textView7 != null) {
                                                i = 1711866423;
                                                TextView textView8 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866423);
                                                if (textView8 != null) {
                                                    i = 1711866424;
                                                    EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866424);
                                                    if (editText2 != null) {
                                                        i = 1711866439;
                                                        TextView textView9 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866439);
                                                        if (textView9 != null) {
                                                            i = 1711866440;
                                                            TextView textView10 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866440);
                                                            if (textView10 != null) {
                                                                i = 1711866441;
                                                                TextView textView11 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866441);
                                                                if (textView11 != null) {
                                                                    i = 1711866442;
                                                                    TextView textView12 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866442);
                                                                    if (textView12 != null) {
                                                                        i = 1711866443;
                                                                        EditText editText3 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866443);
                                                                        if (editText3 != null) {
                                                                            i = 1711866738;
                                                                            TextView textView13 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866738);
                                                                            if (textView13 != null) {
                                                                                i = 1711866739;
                                                                                TextView textView14 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866739);
                                                                                if (textView14 != null) {
                                                                                    i = 1711866740;
                                                                                    TextView textView15 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866740);
                                                                                    if (textView15 != null) {
                                                                                        i = 1711866741;
                                                                                        TextView textView16 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866741);
                                                                                        if (textView16 != null) {
                                                                                            i = 1711866742;
                                                                                            EditText editText4 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866742);
                                                                                            if (editText4 != null) {
                                                                                                ᲀᛴᛵᲈ r1 = new ᲀᛴᛵᲈ((LinearLayout) viewInflate, button, button2, textView, textView2, textView3, textView4, editText, textView5, textView6, textView7, textView8, editText2, textView9, textView10, textView11, textView12, editText3, textView13, textView14, textView15, textView16, editText4);
                                                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132629134839808L);
                                                                                                ᲇᲀᛶᛲ[] r0 = {new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132770868760576L), new ᛸᲀᛱᛶ()), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132792343597056L), new ᛸᲀᛱᛶ()), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132822408368128L), new ᛸᲀᛱᛶ()), new ᲇᲀᛶᛲ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132865358041088L), new ᛸᲀᛱᛶ())};
                                                                                                LinkedHashMap linkedHashMap = new LinkedHashMap(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(4));
                                                                                                ᛲᲈᛴᛵ.ᛸᛳᛶᲁ(linkedHashMap, r0);
                                                                                                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                                                                                                String str = ᛷᛸᛵᛴ.ᲇᛵᲀᛷ();
                                                                                                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                                                                                                    try {
                                                                                                        JSONObject jSONObject = new JSONObject(str);
                                                                                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                                                                        for (Object obj : linkedHashMap.entrySet()) {
                                                                                                            Object key = ((Map.Entry) obj).getKey();
                                                                                                            Map.Entry entry = (Map.Entry) obj;
                                                                                                            String str2 = (String) entry.getKey();
                                                                                                            ᛸᲀᛱᛶ r7 = (ᛸᲀᛱᛶ) entry.getValue();
                                                                                                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
                                                                                                            ᛶᛲᛴᲁ r10 = ᛶᛲᛴᲁ.ᛶᛴᛵᲁ;
                                                                                                            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132886832877568L)) : null;
                                                                                                            String str3 = r7.ᛶᛴᛵᲁ;
                                                                                                            r10.getClass();
                                                                                                            if (strOptString == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString)) {
                                                                                                                strOptString = str3;
                                                                                                            }
                                                                                                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133161710784512L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133178890653696L))) {
                                                                                                                strOptString = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133217545359360L);
                                                                                                            }
                                                                                                            String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132908307714048L)) : null;
                                                                                                            String str4 = r7.ᲈᛵᲇᛶ;
                                                                                                            if (strOptString2 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(strOptString2)) {
                                                                                                                strOptString2 = str4;
                                                                                                            }
                                                                                                            String str5 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132934077517824L)) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132972732223488L) : strOptString;
                                                                                                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132989912092672L))) {
                                                                                                                long j = ᛶᛲᛴᲁ.ᲈᛵᲇᛶ(strOptString2);
                                                                                                                if (j < 0) {
                                                                                                                    j = 0;
                                                                                                                }
                                                                                                                strOptString2 = String.valueOf(-j);
                                                                                                            }
                                                                                                            linkedHashMap2.put(key, new ᛸᲀᛱᛶ(str5, strOptString2));
                                                                                                        }
                                                                                                        linkedHashMap = linkedHashMap2;
                                                                                                    } catch (Exception e) {
                                                                                                        String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133028566798336L);
                                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                                                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                                                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, e);
                                                                                                    }
                                                                                                }
                                                                                                ᛱᛷᲇᛸ r6 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(context);
                                                                                                r6.ᲇᛱᲈᛵ = new ᛶᲀᲁᛲ();
                                                                                                r6.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132684969414656L);
                                                                                                r6.ᛶᛷᛷᛶ();
                                                                                                r6.ᲁᛱᲀᲈ = false;
                                                                                                r6.ᲇᲀᛴᛸ = new ᲈᲀᛶ(r1, context, linkedHashMap, r30, (byte) 3);
                                                                                                r6.ᛶᛷᛷᛶ();
                                                                                                r6.ᛷᲀᛸᛶ(context);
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
                        }
                    }
                }
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1435331370422272L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static void ᲈᛵᛷᛶ(Context context, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r5, ᛳᲁᲀᛲ r6, TextView textView, TextView textView2) {
        Set setKeySet = linkedHashMap.keySet();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302903113289728L);
        r6.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-322659962851328L);
        ᛳᛱᛳᛷ r0 = new ᛳᛱᛳᛷ(new ᛷᲀᛴᛱ(setKeySet, (byte) 3), (byte) 0);
        int i = ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(ᛶᛸᲁᲈ.ᛶᛵ(r0, 10));
        if (i < 16) {
            i = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
        Iterator it = r0.iterator();
        while (true) {
            ᛱᛷᲀᛵ r1 = (ᛱᛷᲀᛵ) it;
            if (!r1.ᛲᛲᛸᲈ.hasNext()) {
                break;
            }
            ᛲᛳᲈᛴ r2 = (ᛲᛳᲈᛴ) r1.next();
            linkedHashMap2.put((String) r2.ᲈᛵᲇᛶ, Integer.valueOf(r2.ᛶᛴᛵᲁ + 1));
        }
        r6.ᛴᛱᛲᛵ = linkedHashMap2;
        r6.ᲇᛲᛲᛳ();
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302971832766464L) + linkedHashMap.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-302993307602944L);
        ᛱᛴᛱᲇ r7 = ᛱᛴᛱᲇ.ᛴᛱᛲᛵ;
        textView.setText(str);
        textView2.setEnabled(!linkedHashMap.isEmpty());
        textView2.setAlpha(!linkedHashMap.isEmpty() ? 1.0f : 0.42f);
        textView2.setTextColor(context.getResources().getColor(1711669401, context.getTheme()));
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 6:
                return "{}";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛳᛱᛲᲇ
    public final Object ᛲᛲᛸᲈ(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9 A[PHI: r0 r3
  0x00f9: PHI (r0v10 android.content.Context) = (r0v9 android.content.Context), (r0v19 android.content.Context) binds: [B:39:0x00f7, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00f9: PHI (r3v9 java.lang.Object) = (r3v8 java.lang.Object), (r3v1 java.lang.Object) binds: [B:39:0x00f7, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013c, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r0, r1, r4) == r12) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛳᲁᲇ(Context context, String str, String str2, String str3, ᛴᛲᲀᲈ r21, ᲀᛶᛲᲀ r22) {
        ᛵᲇᲈᲇ r4;
        ᛴᛲᲀᲈ r3;
        Object obj;
        String str4;
        ᛶᛴᛴᲇ r9;
        ᛵᲁᛵᲈ r13;
        Context context2;
        String str5;
        String str6;
        ᛴᛲᲀᲈ r1;
        Context context3;
        ᲈᛵᛴᛴ r2;
        ᛶᛴᛴᲇ r5;
        ᛷᲁᛷᛷ r6;
        ᲈᛵᛴᛴ r0;
        Context context4 = context;
        String str7 = str;
        String str8 = str2;
        if (r22 instanceof ᛵᲇᲈᲇ) {
            r4 = (ᛵᲇᲈᲇ) r22;
            int i = r4.ᛵᛷᛶ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r4.ᛵᛷᛶ = i - Integer.MIN_VALUE;
            } else {
                r4 = new ᛵᲇᲈᲇ(this, r22);
            }
        } else {
            r4 = new ᛵᲇᲈᲇ(this, r22);
        }
        Object obj2 = r4.ᛲᛴᲁᛷ;
        int i2 = r4.ᛵᛷᛶ;
        int i3 = 2;
        ᛲᛲᛷ r11 = null;
        ᛱᲇᛶ r12 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            if (str7 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str7) || str8 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str8)) {
                ᛳᛶᲈᲇ r7 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r8 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛵᲁᛵᲈ r10 = new ᛵᲁᛵᲈ(i3, r11, (byte) 11);
                r4.ᛸᛳᛱᛷ = null;
                r4.ᲀᛵᛵᲁ = null;
                r4.ᛷᲈᛸᲀ = null;
                r4.ᲁᲈᛳᛸ = null;
                r4.ᛵᛷᛶ = 1;
            } else {
                r4.ᛸᛳᛱᛷ = context4;
                r4.ᲀᛵᛵᲁ = str7;
                r4.ᛷᲈᛸᲀ = str8;
                r3 = r21;
                r4.ᲁᲈᛳᛸ = r3;
                r4.ᛵᛷᛶ = 2;
                obj = ᛵᛷᛶ(context4, str3, true, r4);
                if (obj != r12) {
                    str4 = (String) obj;
                    if (str4 == null) {
                        return Boolean.FALSE;
                    }
                    ᛳᛶᲈᲇ r14 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r9 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    r13 = new ᛵᲁᛵᲈ(i3, r11, (byte) 12);
                    r4.ᛸᛳᛱᛷ = context4;
                    r4.ᲀᛵᛵᲁ = str7;
                    r4.ᛷᲈᛸᲀ = str8;
                    r4.ᲁᲈᛳᛸ = r3;
                    r4.ᛶᛲᲁᲀ = str4;
                    r4.ᛵᛷᛶ = 3;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r13, r4) != r12) {
                        context2 = context4;
                        str5 = str4;
                        str6 = str7;
                        r1 = r3;
                        r4.ᛸᛳᛱᛷ = context2;
                        r4.ᲀᛵᛵᲁ = null;
                        r4.ᛷᲈᛸᲀ = null;
                        r4.ᲁᲈᛳᛸ = null;
                        r4.ᛶᛲᲁᲀ = null;
                        r4.ᛵᛷᛶ = 4;
                        ᛳᛶᲈᲇ r15 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛷᲀᛸᛱ r16 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                        String str9 = str6;
                        Context context5 = context2;
                        ᛲᛷᲈᲀ r17 = new ᛲᛷᲈᲀ(str9, str8, str5, context5, r1, null);
                        context3 = context5;
                        obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r16, r17, r4);
                        if (obj2 != r12) {
                            r2 = (ᲈᛵᛴᛴ) obj2;
                            ᛳᛶᲈᲇ r18 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            r5 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                            r6 = new ᛷᲁᛷᛷ(r2, context3, null, (byte) 14);
                            r4.ᛸᛳᛱᛷ = null;
                            r4.ᲀᛵᛵᲁ = null;
                            r4.ᛷᲈᛸᲀ = null;
                            r4.ᲁᲈᛳᛸ = null;
                            r4.ᛶᛲᲁᲀ = null;
                            r4.ᲁᛱᲇᛳ = r2;
                            r4.ᛵᛷᛶ = 5;
                            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r6, r4) != r12) {
                                r0 = r2;
                                return Boolean.valueOf(r0.ᛶᛴᛵᲁ);
                            }
                        }
                    }
                }
            }
            return r12;
        }
        if (i2 == 1) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            return Boolean.FALSE;
        }
        if (i2 == 2) {
            ᛴᛲᲀᲈ r19 = r4.ᲁᲈᛳᛸ;
            String str10 = r4.ᛷᲈᛸᲀ;
            String str11 = r4.ᲀᛵᛵᲁ;
            Context context6 = r4.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            r3 = r19;
            context4 = context6;
            obj = obj2;
            str8 = str10;
            str7 = str11;
            str4 = (String) obj;
            if (str4 == null) {
                return Boolean.FALSE;
            }
            ᛳᛶᲈᲇ r110 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            r9 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            r13 = new ᛵᲁᛵᲈ(i3, r11, (byte) 12);
            r4.ᛸᛳᛱᛷ = context4;
            r4.ᲀᛵᛵᲁ = str7;
            r4.ᛷᲈᛸᲀ = str8;
            r4.ᲁᲈᛳᛸ = r3;
            r4.ᛶᛲᲁᲀ = str4;
            r4.ᛵᛷᛶ = 3;
            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r13, r4) != r12) {
                context2 = context4;
                str5 = str4;
                str6 = str7;
                r1 = r3;
                r4.ᛸᛳᛱᛷ = context2;
                r4.ᲀᛵᛵᲁ = null;
                r4.ᛷᲈᛸᲀ = null;
                r4.ᲁᲈᛳᛸ = null;
                r4.ᛶᛲᲁᲀ = null;
                r4.ᛵᛷᛶ = 4;
                ᛳᛶᲈᲇ r111 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛷᲀᛸᛱ r112 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                String str12 = str6;
                Context context7 = context2;
                ᛲᛷᲈᲀ r113 = new ᛲᛷᲈᲀ(str12, str8, str5, context7, r1, null);
                context3 = context7;
                obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r112, r113, r4);
                if (obj2 != r12) {
                    r2 = (ᲈᛵᛴᛴ) obj2;
                    ᛳᛶᲈᲇ r114 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r5 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    r6 = new ᛷᲁᛷᛷ(r2, context3, null, (byte) 14);
                    r4.ᛸᛳᛱᛷ = null;
                    r4.ᲀᛵᛵᲁ = null;
                    r4.ᛷᲈᛸᲀ = null;
                    r4.ᲁᲈᛳᛸ = null;
                    r4.ᛶᛲᲁᲀ = null;
                    r4.ᲁᛱᲇᛳ = r2;
                    r4.ᛵᛷᛶ = 5;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r6, r4) != r12) {
                        r0 = r2;
                    }
                }
            }
            return r12;
        }
        if (i2 == 3) {
            str5 = r4.ᛶᛲᲁᲀ;
            r1 = r4.ᲁᲈᛳᛸ;
            str8 = r4.ᛷᲈᛸᲀ;
            str6 = r4.ᲀᛵᛵᲁ;
            context2 = r4.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            r4.ᛸᛳᛱᛷ = context2;
            r4.ᲀᛵᛵᲁ = null;
            r4.ᛷᲈᛸᲀ = null;
            r4.ᲁᲈᛳᛸ = null;
            r4.ᛶᛲᲁᲀ = null;
            r4.ᛵᛷᛶ = 4;
            ᛳᛶᲈᲇ r115 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛷᲀᛸᛱ r116 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
            String str13 = str6;
            Context context8 = context2;
            ᛲᛷᲈᲀ r117 = new ᛲᛷᲈᲀ(str13, str8, str5, context8, r1, null);
            context3 = context8;
            obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r116, r117, r4);
            if (obj2 != r12) {
                r2 = (ᲈᛵᛴᛴ) obj2;
                ᛳᛶᲈᲇ r118 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                r5 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                r6 = new ᛷᲁᛷᛷ(r2, context3, null, (byte) 14);
                r4.ᛸᛳᛱᛷ = null;
                r4.ᲀᛵᛵᲁ = null;
                r4.ᛷᲈᛸᲀ = null;
                r4.ᲁᲈᛳᛸ = null;
                r4.ᛶᛲᲁᲀ = null;
                r4.ᲁᛱᲇᛳ = r2;
                r4.ᛵᛷᛶ = 5;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r6, r4) != r12) {
                    r0 = r2;
                }
            }
            return r12;
        }
        if (i2 == 4) {
            context3 = r4.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            r2 = (ᲈᛵᛴᛴ) obj2;
            ᛳᛶᲈᲇ r119 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            r5 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            r6 = new ᛷᲁᛷᛷ(r2, context3, null, (byte) 14);
            r4.ᛸᛳᛱᛷ = null;
            r4.ᲀᛵᛵᲁ = null;
            r4.ᛷᲈᛸᲀ = null;
            r4.ᲁᲈᛳᛸ = null;
            r4.ᛶᛲᲁᲀ = null;
            r4.ᲁᛱᲇᛳ = r2;
            r4.ᛵᛷᛶ = 5;
            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r5, r6, r4) != r12) {
                r0 = r2;
            }
            return r12;
        }
        if (i2 != 5) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667597376327680L));
            return null;
        }
        r0 = r4.ᲁᛱᲇᛳ;
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
        return Boolean.valueOf(r0.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛶᛶᲈᛱ
    public final ᛷᛴᛱᲈ ᛴᛱᛲᛵ(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new ᛴᛳᲇᛱ(superclass);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:39:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x0180  */
    /* JADX WARN: Code duplicated, block: B:51:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.app.Dialog, android.content.Context, java.lang.String, yyds.ᛲᛲᛷ, yyds.ᛴᛲᲀᲈ, yyds.ᛶᛴᲁᲇ, yyds.ᛷᛷᲇᲈ] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String, yyds.ᛲᛲᛷ, yyds.ᛴᛲᲀᲈ] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [android.app.Dialog, java.lang.String, yyds.ᛲᛲᛷ, yyds.ᛴᛲᲀᲈ, yyds.ᛶᛴᲁᲇ, yyds.ᛷᛷᲇᲈ] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [android.app.Dialog, android.content.Context, java.lang.Object, java.lang.String, yyds.ᛲᛲᛷ, yyds.ᛴᛲᲀᲈ, yyds.ᛶᛴᲁᲇ, yyds.ᛷᛷᲇᲈ] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean] */
    public final Object ᛵᲇᛴᲇ(Context context, Dialog dialog, String str, String str2, boolean z, ᛴᛲᲀᲈ r24, ᲀᛶᛲᲀ r25) throws Throwable {
        ᛱᲀᛷᛸ r2;
        ?? r13;
        Dialog dialog2;
        ᛷᛷᲇᲈ r8;
        ᲁᲇᛷᛱ r1;
        ᛷᲁᛷᛷ r5;
        Context context2;
        boolean z2;
        Dialog dialog3;
        String str3;
        ᛴᛲᲀᲈ r3;
        String str4;
        ᛴᛲᲀᲈ r17;
        Context context3;
        String str5;
        ᛶᛴᲁᲇ r4;
        ?? r14;
        Object obj;
        String str6;
        Dialog dialog4;
        ᛴᛲᲀᲈ r9;
        Context context4;
        ᛸᛳᛳ r6;
        boolean z3;
        ᛷᛷᲇᲈ r7;
        ᛶᛴᲁᲇ r10;
        ᛶᛴᲁᲇ r22;
        Object obj2;
        boolean z4;
        ?? r15;
        ᛵᛴᛲᛵ r0;
        ᲁᲇᛷᛱ r11;
        ᛷᲁᛷᛷ r12;
        ᛵᛴᛲᛵ r16;
        boolean z5;
        Context context5;
        ?? r18;
        ᛶᛴᛴᲇ r19;
        ᛲᛱᛱᲇ r20;
        if (r25 instanceof ᛱᲀᛷᛸ) {
            r2 = (ᛱᲀᛷᛸ) r25;
            int i = r2.ᲈᛶᛱᛳ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r2.ᲈᛶᛱᛳ = i - Integer.MIN_VALUE;
            } else {
                r2 = new ᛱᲀᛷᛸ(this, r25);
            }
        } else {
            r2 = new ᛱᲀᛷᛸ(this, r25);
        }
        Object obj3 = r2.ᛸᛳᛶᲁ;
        boolean z6 = r2.ᲈᛶᛱᛳ;
        ᛲᛱᛴᲀ r21 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛲᛲᛷ r23 = null;
        ᛱᲇᛶ r26 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            switch (z6) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                    r2.ᛸᛳᛱᛷ = context;
                    r2.ᲀᛵᛵᲁ = dialog;
                    r2.ᛷᲈᛸᲀ = str2;
                    r2.ᲁᲈᛳᛸ = r24;
                    r2.ᛵᛷᛶ = z;
                    r2.ᲈᛶᛱᛳ = 1;
                    Object obj4 = ᛵᛷᛶ(context, str, true, r2);
                    if (obj4 != r26) {
                        context2 = context;
                        z2 = z;
                        dialog3 = dialog;
                        obj3 = obj4;
                        str3 = str2;
                        r3 = r24;
                        str4 = (String) obj3;
                        if (str4 != null) {
                            if (z2) {
                                r6 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                                r2.ᛸᛳᛱᛷ = null;
                                r2.ᲀᛵᛵᲁ = null;
                                r2.ᛷᲈᛸᲀ = null;
                                r2.ᲁᲈᛳᛸ = null;
                                r2.ᛶᛲᲁᲀ = null;
                                r2.ᛵᛷᛶ = z2;
                                r2.ᲈᛶᛱᛳ = 2;
                                if (r6.ᲁᲈᲁᛶ(context2, str4, str3, r3, r2) == r26) {
                                }
                            } else {
                                r17 = r3;
                                context3 = context2;
                                str5 = str3;
                                ᛶᛴᲁᲇ r110 = new ᛶᛴᲁᲇ();
                                ᛳᛶᲈᲇ r111 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                ᛶᛴᛴᲇ r112 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                ᛶᛵᛱᛶ r113 = new ᛶᛵᛱᛶ(context3, str4, r110, r23, (byte) 3);
                                r4 = r110;
                                r14 = 0;
                                r2.ᛸᛳᛱᛷ = context3;
                                r2.ᲀᛵᛵᲁ = dialog3;
                                r2.ᛷᲈᛸᲀ = str5;
                                r2.ᲁᲈᛳᛸ = r17;
                                r2.ᛶᛲᲁᲀ = str4;
                                r2.ᲁᛱᲇᛳ = r4;
                                r2.ᛵᛷᛶ = z2;
                                r2.ᲈᛶᛱᛳ = 3;
                                obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r112, r113, r2);
                                if (obj != r26) {
                                    str6 = str4;
                                    obj3 = obj;
                                    dialog4 = dialog3;
                                    r9 = r17;
                                    context4 = context3;
                                    z3 = z2;
                                    r7 = (ᛷᛷᲇᲈ) obj3;
                                    try {
                                        try {
                                            ᛸᛳᛳ r27 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                                            ᛵᛱᛲᛴ r114 = new ᛵᛱᛲᛴ(r7, r14, (byte) 8);
                                            r2.ᛸᛳᛱᛷ = context4;
                                            r2.ᲀᛵᛵᲁ = dialog4;
                                            r2.ᛷᲈᛸᲀ = r14;
                                            r2.ᲁᲈᛳᛸ = r14;
                                            r2.ᛶᛲᲁᲀ = r14;
                                            r2.ᲁᛱᲇᛳ = r4;
                                            r2.ᛲᛴᲁᛷ = r7;
                                            r2.ᛵᛷᛶ = z3;
                                            r2.ᲈᛶᛱᛳ = 4;
                                            r27.getClass();
                                            ᛳᛶᲈᲇ r28 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                            ᛷᲀᛸᛱ r29 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                                            r22 = r4;
                                            try {
                                                ᛴᲀᛷᲀ r115 = new ᛴᲀᛷᲀ(str6, context4, str5, r22, r114, r9, null);
                                                r10 = r22;
                                                try {
                                                    obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r29, r115, r2);
                                                    if (obj2 != r26) {
                                                        r8 = r7;
                                                        z4 = z3;
                                                        dialog2 = dialog4;
                                                        obj3 = obj2;
                                                        r15 = r14;
                                                        try {
                                                            r0 = (ᛵᛴᛲᛵ) obj3;
                                                            ᲀᛵᛱᛵ r30 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                                                            ᛳᛶᲈᲇ r31 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                            r11 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r30, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                                                            r12 = new ᛷᲁᛷᛷ(r8, dialog2, r15, (byte) 13);
                                                            r2.ᛸᛳᛱᛷ = context4;
                                                            r2.ᲀᛵᛵᲁ = r15;
                                                            r2.ᛷᲈᛸᲀ = r15;
                                                            r2.ᲁᲈᛳᛸ = r15;
                                                            r2.ᛶᛲᲁᲀ = r15;
                                                            r2.ᲁᛱᲇᛳ = r15;
                                                            r2.ᛲᛴᲁᛷ = r15;
                                                            r2.ᲇᲈᛱᛵ = r0;
                                                            r2.ᛵᛷᛶ = z4;
                                                            r2.ᲈᛶᛱᛳ = 5;
                                                            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r12, r2) != r26) {
                                                                boolean z7 = z4;
                                                                r16 = r0;
                                                                z5 = z7 ? 1 : 0;
                                                                context5 = context4;
                                                                r18 = r15;
                                                                ᛳᛶᲈᲇ r32 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                                                r19 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                                                r20 = new ᛲᛱᛱᲇ(r16, context5, r18, (byte) 0);
                                                                r2.ᛸᛳᛱᛷ = r18;
                                                                r2.ᲀᛵᛵᲁ = r18;
                                                                r2.ᛷᲈᛸᲀ = r18;
                                                                r2.ᲁᲈᛳᛸ = r18;
                                                                r2.ᛶᛲᲁᲀ = r18;
                                                                r2.ᲁᛱᲇᛳ = r18;
                                                                r2.ᛲᛴᲁᛷ = r18;
                                                                r2.ᲇᲈᛱᛵ = r18;
                                                                r2.ᛵᛷᛶ = z5;
                                                                r2.ᲈᛶᛱᛳ = 7;
                                                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r19, r20, r2) != r26) {
                                                                }
                                                            }
                                                        } catch (CancellationException e) {
                                                            e = e;
                                                            r10.ᲈᛵᲇᛶ();
                                                            throw e;
                                                        }
                                                    }
                                                } catch (CancellationException e2) {
                                                    e = e2;
                                                    r10.ᲈᛵᲇᛶ();
                                                    throw e;
                                                }
                                            } catch (CancellationException e3) {
                                                e = e3;
                                                r10 = r22;
                                            }
                                        } catch (CancellationException e4) {
                                            e = e4;
                                            r10 = r4;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        r8 = r7;
                                        z6 = z3;
                                        dialog2 = dialog4;
                                        r13 = r14;
                                        ᲀᛵᛱᛵ r33 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                                        ᛳᛶᲈᲇ r34 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                        r1 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r33, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                                        r5 = new ᛷᲁᛷᛷ(r8, dialog2, r13, (byte) 13);
                                        r2.ᛸᛳᛱᛷ = r13;
                                        r2.ᲀᛵᛵᲁ = r13;
                                        r2.ᛷᲈᛸᲀ = r13;
                                        r2.ᲁᲈᛳᛸ = r13;
                                        r2.ᛶᛲᲁᲀ = r13;
                                        r2.ᲁᛱᲇᛳ = r13;
                                        r2.ᛲᛴᲁᛷ = r13;
                                        r2.ᲇᲈᛱᛵ = th;
                                        r2.ᛵᛷᛶ = z6;
                                        r2.ᲈᛶᛱᛳ = 6;
                                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r1, r5, r2) == r26) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                        }
                        return r21;
                    }
                    return r26;
                case 1:
                    z2 = r2.ᛵᛷᛶ;
                    r3 = r2.ᲁᲈᛳᛸ;
                    str3 = r2.ᛷᲈᛸᲀ;
                    dialog3 = r2.ᲀᛵᛵᲁ;
                    context2 = r2.ᛸᛳᛱᛷ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                    str4 = (String) obj3;
                    if (str4 != null) {
                        if (z2) {
                            r6 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                            r2.ᛸᛳᛱᛷ = null;
                            r2.ᲀᛵᛵᲁ = null;
                            r2.ᛷᲈᛸᲀ = null;
                            r2.ᲁᲈᛳᛸ = null;
                            r2.ᛶᛲᲁᲀ = null;
                            r2.ᛵᛷᛶ = z2;
                            r2.ᲈᛶᛱᛳ = 2;
                            if (r6.ᲁᲈᲁᛶ(context2, str4, str3, r3, r2) == r26) {
                            }
                        } else {
                            r17 = r3;
                            context3 = context2;
                            str5 = str3;
                            ᛶᛴᲁᲇ r116 = new ᛶᛴᲁᲇ();
                            ᛳᛶᲈᲇ r117 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            ᛶᛴᛴᲇ r118 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                            ᛶᛵᛱᛶ r119 = new ᛶᛵᛱᛶ(context3, str4, r116, r23, (byte) 3);
                            r4 = r116;
                            r14 = 0;
                            r2.ᛸᛳᛱᛷ = context3;
                            r2.ᲀᛵᛵᲁ = dialog3;
                            r2.ᛷᲈᛸᲀ = str5;
                            r2.ᲁᲈᛳᛸ = r17;
                            r2.ᛶᛲᲁᲀ = str4;
                            r2.ᲁᛱᲇᛳ = r4;
                            r2.ᛵᛷᛶ = z2;
                            r2.ᲈᛶᛱᛳ = 3;
                            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r118, r119, r2);
                            if (obj != r26) {
                                str6 = str4;
                                obj3 = obj;
                                dialog4 = dialog3;
                                r9 = r17;
                                context4 = context3;
                                z3 = z2;
                                r7 = (ᛷᛷᲇᲈ) obj3;
                                ᛸᛳᛳ r210 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                                ᛵᛱᛲᛴ r1110 = new ᛵᛱᛲᛴ(r7, r14, (byte) 8);
                                r2.ᛸᛳᛱᛷ = context4;
                                r2.ᲀᛵᛵᲁ = dialog4;
                                r2.ᛷᲈᛸᲀ = r14;
                                r2.ᲁᲈᛳᛸ = r14;
                                r2.ᛶᛲᲁᲀ = r14;
                                r2.ᲁᛱᲇᛳ = r4;
                                r2.ᛲᛴᲁᛷ = r7;
                                r2.ᛵᛷᛶ = z3;
                                r2.ᲈᛶᛱᛳ = 4;
                                r210.getClass();
                                ᛳᛶᲈᲇ r211 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                ᛷᲀᛸᛱ r212 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                                r22 = r4;
                                ᛴᲀᛷᲀ r1111 = new ᛴᲀᛷᲀ(str6, context4, str5, r22, r1110, r9, null);
                                r10 = r22;
                                obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r212, r1111, r2);
                                if (obj2 != r26) {
                                    r8 = r7;
                                    z4 = z3;
                                    dialog2 = dialog4;
                                    obj3 = obj2;
                                    r15 = r14;
                                    r0 = (ᛵᛴᛲᛵ) obj3;
                                    ᲀᛵᛱᛵ r35 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                                    ᛳᛶᲈᲇ r36 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                    r11 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r35, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                                    r12 = new ᛷᲁᛷᛷ(r8, dialog2, r15, (byte) 13);
                                    r2.ᛸᛳᛱᛷ = context4;
                                    r2.ᲀᛵᛵᲁ = r15;
                                    r2.ᛷᲈᛸᲀ = r15;
                                    r2.ᲁᲈᛳᛸ = r15;
                                    r2.ᛶᛲᲁᲀ = r15;
                                    r2.ᲁᛱᲇᛳ = r15;
                                    r2.ᛲᛴᲁᛷ = r15;
                                    r2.ᲇᲈᛱᛵ = r0;
                                    r2.ᛵᛷᛶ = z4;
                                    r2.ᲈᛶᛱᛳ = 5;
                                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r12, r2) != r26) {
                                        boolean z8 = z4;
                                        r16 = r0;
                                        z5 = z8 ? 1 : 0;
                                        context5 = context4;
                                        r18 = r15;
                                        ᛳᛶᲈᲇ r37 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                        r19 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                        r20 = new ᛲᛱᛱᲇ(r16, context5, r18, (byte) 0);
                                        r2.ᛸᛳᛱᛷ = r18;
                                        r2.ᲀᛵᛵᲁ = r18;
                                        r2.ᛷᲈᛸᲀ = r18;
                                        r2.ᲁᲈᛳᛸ = r18;
                                        r2.ᛶᛲᲁᲀ = r18;
                                        r2.ᲁᛱᲇᛳ = r18;
                                        r2.ᛲᛴᲁᛷ = r18;
                                        r2.ᲇᲈᛱᛵ = r18;
                                        r2.ᛵᛷᛶ = z5;
                                        r2.ᲈᛶᛱᛳ = 7;
                                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r19, r20, r2) != r26) {
                                        }
                                    }
                                }
                            }
                        }
                        return r26;
                    }
                    return r21;
                case 2:
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                    return r21;
                case 3:
                    z2 = r2.ᛵᛷᛶ;
                    r4 = r2.ᲁᛱᲇᛳ;
                    str6 = r2.ᛶᛲᲁᲀ;
                    r9 = r2.ᲁᲈᛳᛸ;
                    str5 = r2.ᛷᲈᛸᲀ;
                    dialog4 = r2.ᲀᛵᛵᲁ;
                    context4 = r2.ᛸᛳᛱᛷ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                    r14 = 0;
                    z3 = z2;
                    r7 = (ᛷᛷᲇᲈ) obj3;
                    ᛸᛳᛳ r213 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                    ᛵᛱᛲᛴ r1112 = new ᛵᛱᛲᛴ(r7, r14, (byte) 8);
                    r2.ᛸᛳᛱᛷ = context4;
                    r2.ᲀᛵᛵᲁ = dialog4;
                    r2.ᛷᲈᛸᲀ = r14;
                    r2.ᲁᲈᛳᛸ = r14;
                    r2.ᛶᛲᲁᲀ = r14;
                    r2.ᲁᛱᲇᛳ = r4;
                    r2.ᛲᛴᲁᛷ = r7;
                    r2.ᛵᛷᛶ = z3;
                    r2.ᲈᛶᛱᛳ = 4;
                    r213.getClass();
                    ᛳᛶᲈᲇ r214 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛷᲀᛸᛱ r215 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                    r22 = r4;
                    ᛴᲀᛷᲀ r1113 = new ᛴᲀᛷᲀ(str6, context4, str5, r22, r1112, r9, null);
                    r10 = r22;
                    obj2 = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r215, r1113, r2);
                    if (obj2 != r26) {
                        r8 = r7;
                        z4 = z3;
                        dialog2 = dialog4;
                        obj3 = obj2;
                        r15 = r14;
                        r0 = (ᛵᛴᛲᛵ) obj3;
                        ᲀᛵᛱᛵ r38 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                        ᛳᛶᲈᲇ r39 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        r11 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r38, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                        r12 = new ᛷᲁᛷᛷ(r8, dialog2, r15, (byte) 13);
                        r2.ᛸᛳᛱᛷ = context4;
                        r2.ᲀᛵᛵᲁ = r15;
                        r2.ᛷᲈᛸᲀ = r15;
                        r2.ᲁᲈᛳᛸ = r15;
                        r2.ᛶᛲᲁᲀ = r15;
                        r2.ᲁᛱᲇᛳ = r15;
                        r2.ᛲᛴᲁᛷ = r15;
                        r2.ᲇᲈᛱᛵ = r0;
                        r2.ᛵᛷᛶ = z4;
                        r2.ᲈᛶᛱᛳ = 5;
                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r12, r2) != r26) {
                            boolean z9 = z4;
                            r16 = r0;
                            z5 = z9 ? 1 : 0;
                            context5 = context4;
                            r18 = r15;
                            ᛳᛶᲈᲇ r310 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            r19 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                            r20 = new ᛲᛱᛱᲇ(r16, context5, r18, (byte) 0);
                            r2.ᛸᛳᛱᛷ = r18;
                            r2.ᲀᛵᛵᲁ = r18;
                            r2.ᛷᲈᛸᲀ = r18;
                            r2.ᲁᲈᛳᛸ = r18;
                            r2.ᛶᛲᲁᲀ = r18;
                            r2.ᲁᛱᲇᛳ = r18;
                            r2.ᛲᛴᲁᛷ = r18;
                            r2.ᲇᲈᛱᛵ = r18;
                            r2.ᛵᛷᛶ = z5;
                            r2.ᲈᛶᛱᛳ = 7;
                            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r19, r20, r2) != r26) {
                                return r21;
                            }
                        }
                    }
                    return r26;
                case 4:
                    z6 = r2.ᛵᛷᛶ;
                    r8 = r2.ᛲᛴᲁᛷ;
                    r10 = r2.ᲁᛱᲇᛳ;
                    dialog2 = r2.ᲀᛵᛵᲁ;
                    Context context6 = r2.ᛸᛳᛱᛷ;
                    try {
                        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                        context4 = context6;
                        r15 = 0;
                        z4 = z6;
                        r0 = (ᛵᛴᛲᛵ) obj3;
                        ᲀᛵᛱᛵ r311 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                        ᛳᛶᲈᲇ r312 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        r11 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r311, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                        r12 = new ᛷᲁᛷᛷ(r8, dialog2, r15, (byte) 13);
                        r2.ᛸᛳᛱᛷ = context4;
                        r2.ᲀᛵᛵᲁ = r15;
                        r2.ᛷᲈᛸᲀ = r15;
                        r2.ᲁᲈᛳᛸ = r15;
                        r2.ᛶᛲᲁᲀ = r15;
                        r2.ᲁᛱᲇᛳ = r15;
                        r2.ᛲᛴᲁᛷ = r15;
                        r2.ᲇᲈᛱᛵ = r0;
                        r2.ᛵᛷᛶ = z4;
                        r2.ᲈᛶᛱᛳ = 5;
                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r11, r12, r2) != r26) {
                            boolean z10 = z4;
                            r16 = r0;
                            z5 = z10 ? 1 : 0;
                            context5 = context4;
                            r18 = r15;
                            ᛳᛶᲈᲇ r313 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            r19 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                            r20 = new ᛲᛱᛱᲇ(r16, context5, r18, (byte) 0);
                            r2.ᛸᛳᛱᛷ = r18;
                            r2.ᲀᛵᛵᲁ = r18;
                            r2.ᛷᲈᛸᲀ = r18;
                            r2.ᲁᲈᛳᛸ = r18;
                            r2.ᛶᛲᲁᲀ = r18;
                            r2.ᲁᛱᲇᛳ = r18;
                            r2.ᛲᛴᲁᛷ = r18;
                            r2.ᲇᲈᛱᛵ = r18;
                            r2.ᛵᛷᛶ = z5;
                            r2.ᲈᛶᛱᛳ = 7;
                            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r19, r20, r2) != r26) {
                                return r21;
                            }
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                        r10.ᲈᛵᲇᛶ();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        r13 = 0;
                        ᲀᛵᛱᛵ r314 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                        ᛳᛶᲈᲇ r315 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        r1 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r314, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                        r5 = new ᛷᲁᛷᛷ(r8, dialog2, r13, (byte) 13);
                        r2.ᛸᛳᛱᛷ = r13;
                        r2.ᲀᛵᛵᲁ = r13;
                        r2.ᛷᲈᛸᲀ = r13;
                        r2.ᲁᲈᛳᛸ = r13;
                        r2.ᛶᛲᲁᲀ = r13;
                        r2.ᲁᛱᲇᛳ = r13;
                        r2.ᛲᛴᲁᛷ = r13;
                        r2.ᲇᲈᛱᛵ = th;
                        r2.ᛵᛷᛶ = z6;
                        r2.ᲈᛶᛱᛳ = 6;
                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r1, r5, r2) == r26) {
                            throw th;
                        }
                    }
                    return r26;
                case 5:
                    z5 = r2.ᛵᛷᛶ;
                    r16 = (ᛵᛴᛲᛵ) r2.ᲇᲈᛱᛵ;
                    context5 = r2.ᛸᛳᛱᛷ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                    r18 = 0;
                    ᛳᛶᲈᲇ r316 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r19 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    r20 = new ᛲᛱᛱᲇ(r16, context5, r18, (byte) 0);
                    r2.ᛸᛳᛱᛷ = r18;
                    r2.ᲀᛵᛵᲁ = r18;
                    r2.ᛷᲈᛸᲀ = r18;
                    r2.ᲁᲈᛳᛸ = r18;
                    r2.ᛶᛲᲁᲀ = r18;
                    r2.ᲁᛱᲇᛳ = r18;
                    r2.ᛲᛴᲁᛷ = r18;
                    r2.ᲇᲈᛱᛵ = r18;
                    r2.ᛵᛷᛶ = z5;
                    r2.ᲈᛶᛱᛳ = 7;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r19, r20, r2) != r26) {
                        return r21;
                    }
                    return r26;
                case 6:
                    Throwable th3 = (Throwable) r2.ᲇᲈᛱᛵ;
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                    throw th3;
                case 7:
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj3);
                    return r21;
                default:
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667343973257216L));
                    return null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object ᛶᛱᛸᛲ(Context context, Comment comment, Dialog dialog, ᲀᛶᛲᲀ r20) {
        ᲇᲁᛷᛵ r1;
        Context context2;
        Comment comment2;
        LinkedHashMap linkedHashMap;
        if (r20 instanceof ᲇᲁᛷᛵ) {
            r1 = (ᲇᲁᛷᛵ) r20;
            int i = r1.ᛶᛲᲁᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᲇᲁᛷᛵ(this, r20);
            }
        } else {
            r1 = new ᲇᲁᛷᛵ(this, r20);
        }
        Object obj = r1.ᛷᲈᛸᲀ;
        int i2 = r1.ᛶᛲᲁᲀ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        byte b = 3;
        int i3 = 2;
        ᛲᛲᛷ r11 = null;
        ᛱᲇᛶ r13 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        try {
            if (i2 == 0) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
                ᛳᛶᲈᲇ r0 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r2 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛴᲁᛳᛷ r4 = new ᛴᲁᛳᛷ(dialog, null, (byte) 3);
                context2 = context;
                r1.ᛸᛳᛱᛷ = context2;
                r1.ᲀᛵᛵᲁ = comment;
                r1.ᛶᛲᲁᲀ = 1;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r2, r4, r1) != r13) {
                    comment2 = comment;
                }
                return r13;
            }
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return r3;
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-131306284912640L));
                return null;
            }
            Comment comment3 = r1.ᲀᛵᛵᲁ;
            context2 = r1.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            comment2 = comment3;
            Field declaredField = comment2.getClass().getDeclaredField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-131091536547840L));
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(comment2);
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                for (Object obj3 : list) {
                    if (obj3 != null) {
                        try {
                            Field declaredField2 = obj3.getClass().getDeclaredField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-131173140926464L));
                            Field declaredField3 = obj3.getClass().getDeclaredField(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-131207500664832L));
                            declaredField2.setAccessible(true);
                            declaredField3.setAccessible(true);
                            Object obj4 = declaredField2.get(obj3);
                            String str = obj4 instanceof String ? (String) obj4 : null;
                            Object obj5 = declaredField3.get(obj3);
                            String str2 = obj5 instanceof String ? (String) obj5 : null;
                            if (str != null && str2 != null) {
                                linkedHashMap.put(str, str2);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        Context context3 = context2;
        linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new ᲁᛸᲀᲈ((String) entry.getKey(), (String) entry.getValue()));
        }
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-131246155370496L) + arrayList;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str3.length() != 0) {
            int length = str3.length();
            int i4 = 0;
            while (i4 < length) {
                int i5 = i4 + 2000;
                if (i5 > length) {
                    i5 = length;
                }
                String strSubstring = str3.substring(i4, i5);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                i4 = i5;
            }
        }
        if (arrayList.isEmpty()) {
            ᛳᛶᲈᲇ r5 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            ᛶᛴᛴᲇ r6 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
            ᛵᲁᛵᲈ r7 = new ᛵᲁᛵᲈ(i3, r11, b);
            r1.ᛸᛳᛱᛷ = null;
            r1.ᲀᛵᛵᲁ = null;
            r1.ᛶᛲᲁᲀ = 2;
            if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r6, r7, r1) == r13) {
                return r13;
            }
            return r3;
        }
        ᛳᛶᲈᲇ r8 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛶᛴᛴᲇ r9 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
        ᛶᛵᛱᛶ r10 = new ᛶᛵᛱᛶ(context3, arrayList, comment2, r11, (byte) 1);
        r1.ᛸᛳᛱᛷ = null;
        r1.ᲀᛵᛵᲁ = null;
        r1.ᛶᛲᲁᲀ = 3;
        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r10, r1) == r13) {
            return r13;
        }
        return r3;
    }

    @Override // yyds.ᛳᛱᛲᲇ
    public final Class ᛶᛴᛵᲁ() {
        return InputStream.class;
    }

    public final Object ᛶᛵ(Context context, String str, String str2, String str3, Aweme aweme, Comment comment, Integer num, ᛸᛶᛶᛳ r15) {
        String absolutePath;
        if (aweme == null && comment == null) {
            ᛴᲁᲀᛱ r14 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            ᛸᛳᛳ r0 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667550131687424L);
            r0.getClass();
            String str5 = ᛸᛳᛳ.ᛷᲈᛸᲀ(str3, str4);
            r14.getClass();
            absolutePath = ᛴᲁᲀᛱ.ᲁᲈᛳᛸ(str5);
        } else {
            absolutePath = ᲇᲀᛴᛸ(aweme, comment, num).getAbsolutePath();
        }
        return ᛳᲁᲇ(context, str, str2, absolutePath, ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, comment), r15);
    }

    @Override // yyds.ᛳᛵᛷᛵ
    public final ᛱᛵᛱᛸ ᛷᲈᛸᲀ(ContextWrapper contextWrapper) {
        WindowManager windowManager = (WindowManager) contextWrapper.getSystemService(WindowManager.class);
        return new ᛱᛵᛱᛸ(windowManager.getCurrentWindowMetrics().getBounds(), contextWrapper.getResources().getDisplayMetrics().density);
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final long ᛸᛲᛵᲁ() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final ᛵᛶᲈᛱ ᛸᛳᛱᛷ() {
        return null;
    }

    public final Object ᛸᛳᛶᲁ(Context context, Dialog dialog, Aweme aweme, String str, String str2, String str3, boolean z, ᛸᛶᛶᛳ r19) throws Throwable {
        ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        ᛲᛲᛷ r1 = null;
        if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
            ᛳᛶᲈᲇ r11 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            Object obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛲᲀᛷᛲ.ᛶᛴᛵᲁ, new ᲀᛸᲈᲁ(str3, r1, (byte) 2), r19);
            if (obj == r0) {
                return obj;
            }
        } else {
            Object obj2 = ᛵᲇᛴᲇ(context, dialog, ᲁᛵᛵᛶ(str2, aweme, null, null, 12), str, z, ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null), r19);
            if (obj2 == r0) {
                return obj2;
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final float ᲀᛵᛵᲁ() {
        return Float.NaN;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a A[PHI: r9 r13 r14
  0x005a: PHI (r9v10 android.content.Context) = (r9v4 android.content.Context), (r9v14 android.content.Context) binds: [B:43:0x0105, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x005a: PHI (r13v11 yyds.ᲇᛱᛳᲀ) = (r13v7 yyds.ᲇᛱᛳᲀ), (r13v13 yyds.ᲇᛱᛳᲀ) binds: [B:43:0x0105, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x005a: PHI (r14v9 java.lang.Object) = (r14v8 java.lang.Object), (r14v1 java.lang.Object) binds: [B:43:0x0105, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x0107  */
    /* JADX WARN: Code duplicated, block: B:48:0x012d  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0148, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r11, r13) != r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018e, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r8, r9, r8) == r5) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᲁᛳᛵᲀ(Context context, String str, String str2, Aweme aweme, Integer num, ᲀᛶᛲᲀ r14) throws Throwable {
        ᲇᛱᛳᲀ r0;
        String str3;
        String str4;
        ᛶᛴᛴᲇ r13;
        ᛵᲁᛵᲈ r15;
        String str5;
        String str6;
        ᲇᛱᛳᲀ r16;
        Throwable th;
        ᲁᲇᛷᛱ r9;
        ᛵᲁᛵᲈ r10;
        Context context2;
        ᛵᛴᛲᛵ r17;
        ᲁᲇᛷᛱ r8;
        ᛵᲁᛵᲈ r11;
        ᛵᛴᛲᛵ r12;
        if (r14 instanceof ᲇᛱᛳᲀ) {
            r0 = (ᲇᛱᛳᲀ) r14;
            int i = r0.ᲇᲈᛱᛵ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᲇᲈᛱᛵ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲇᛱᛳᲀ(this, r14);
            }
        } else {
            r0 = new ᲇᛱᛳᲀ(this, r14);
        }
        ᲇᛱᛳᲀ r18 = r0;
        Object obj = r18.ᲁᛱᲇᛳ;
        int i2 = r18.ᲇᲈᛱᛵ;
        byte b = 10;
        ᛲᛲᛷ r2 = null;
        byte b2 = 1;
        int i3 = 2;
        ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        switch (i2) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (str == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                    ᛳᛶᲈᲇ r19 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    ᛶᛴᛴᲇ r20 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                    ᛵᲁᛵᲈ r21 = new ᛵᲁᛵᲈ(i3, r2, (byte) 8);
                    r18.ᛸᛳᛱᛷ = null;
                    r18.ᲀᛵᛵᲁ = null;
                    r18.ᛷᲈᛸᲀ = null;
                    r18.ᲇᲈᛱᛵ = 1;
                    break;
                } else {
                    if (aweme == null) {
                        ᛴᲁᲀᛱ r110 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                        ᛸᛳᛳ r111 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667820714627072L);
                        r111.getClass();
                        String str8 = ᛸᛳᛳ.ᛷᲈᛸᲀ(str2, str7);
                        r110.getClass();
                        str3 = ᛴᲁᲀᛱ.ᲁᲈᛳᛸ(str8);
                    } else {
                        str3 = ᛲᲀᛳᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667803534757888L), aweme, null, num);
                    }
                    r18.ᛸᛳᛱᛷ = context;
                    r18.ᲀᛵᛵᲁ = str;
                    r18.ᛷᲈᛸᲀ = aweme;
                    r18.ᲇᲈᛱᛵ = 2;
                    obj = ᛵᛷᛶ(context, str3, true, r18);
                    if (obj != r5) {
                        str4 = (String) obj;
                        if (str4 == null) {
                            return Boolean.FALSE;
                        }
                        ᛳᛶᲈᲇ r112 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                        r15 = new ᛵᲁᛵᲈ(i3, r2, (byte) 9);
                        r18.ᛸᛳᛱᛷ = context;
                        r18.ᲀᛵᛵᲁ = str;
                        r18.ᛷᲈᛸᲀ = aweme;
                        r18.ᲁᲈᛳᛸ = str4;
                        r18.ᲇᲈᛱᛵ = 3;
                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r13, r15, r18) != r5) {
                            str5 = str;
                            str6 = str4;
                            r16 = r18;
                            try {
                                ᛸᛳᛳ r22 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                                ᛴᛲᲀᲈ r113 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null);
                                r16.ᛸᛳᛱᛷ = context;
                                r16.ᲀᛵᛵᲁ = null;
                                r16.ᛷᲈᛸᲀ = null;
                                r16.ᲁᲈᛳᛸ = null;
                                r16.ᲇᲈᛱᛵ = 4;
                                obj = ᛸᛳᛳ.ᛸᛳᛱᛷ(r22, context, str6, str5, r113, r16);
                                if (obj != r5) {
                                    context2 = context;
                                    r17 = (ᛵᛴᛲᛵ) obj;
                                    ᲀᛵᛱᛵ r23 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                                    ᛳᛶᲈᲇ r24 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                    r8 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r23, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                                    r11 = new ᛵᲁᛵᲈ(i3, r2, b);
                                    r16.ᛸᛳᛱᛷ = context2;
                                    r16.ᲀᛵᛵᲁ = null;
                                    r16.ᛷᲈᛸᲀ = null;
                                    r16.ᲁᲈᛳᛸ = null;
                                    r16.ᛶᛲᲁᲀ = r17;
                                    r16.ᲇᲈᛱᛵ = 5;
                                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r8, r11, r16) != r5) {
                                        r12 = r17;
                                        ᛳᛶᲈᲇ r25 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                        ᛶᛴᛴᲇ r26 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                                        ᛲᛱᛱᲇ r114 = new ᛲᛱᛱᲇ(r12, context2, r2, b2);
                                        r16.ᛸᛳᛱᛷ = null;
                                        r16.ᲀᛵᛵᲁ = null;
                                        r16.ᛷᲈᛸᲀ = null;
                                        r16.ᲁᲈᛳᛸ = null;
                                        r16.ᛶᛲᲁᲀ = r12;
                                        r16.ᲇᲈᛱᛵ = 7;
                                    }
                                    break;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                ᲀᛵᛱᛵ r27 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                                ᛳᛶᲈᲇ r115 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                                r9 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r27, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                                r10 = new ᛵᲁᛵᲈ(i3, r2, b);
                                r16.ᛸᛳᛱᛷ = null;
                                r16.ᲀᛵᛵᲁ = null;
                                r16.ᛷᲈᛸᲀ = null;
                                r16.ᲁᲈᛳᛸ = null;
                                r16.ᛶᛲᲁᲀ = th;
                                r16.ᲇᲈᛱᛵ = 6;
                                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r10, r16) != r5) {
                                    throw th;
                                }
                            }
                        }
                    }
                }
                return r5;
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return Boolean.FALSE;
            case 2:
                aweme = r18.ᛷᲈᛸᲀ;
                str = r18.ᲀᛵᛵᲁ;
                context = r18.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                str4 = (String) obj;
                if (str4 == null) {
                    return Boolean.FALSE;
                }
                ᛳᛶᲈᲇ r116 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                r13 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                r15 = new ᛵᲁᛵᲈ(i3, r2, (byte) 9);
                r18.ᛸᛳᛱᛷ = context;
                r18.ᲀᛵᛵᲁ = str;
                r18.ᛷᲈᛸᲀ = aweme;
                r18.ᲁᲈᛳᛸ = str4;
                r18.ᲇᲈᛱᛵ = 3;
                if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r13, r15, r18) != r5) {
                    str5 = str;
                    str6 = str4;
                    r16 = r18;
                    ᛸᛳᛳ r28 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                    ᛴᛲᲀᲈ r117 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null);
                    r16.ᛸᛳᛱᛷ = context;
                    r16.ᲀᛵᛵᲁ = null;
                    r16.ᛷᲈᛸᲀ = null;
                    r16.ᲁᲈᛳᛸ = null;
                    r16.ᲇᲈᛱᛵ = 4;
                    obj = ᛸᛳᛳ.ᛸᛳᛱᛷ(r28, context, str6, str5, r117, r16);
                    if (obj != r5) {
                        context2 = context;
                        r17 = (ᛵᛴᛲᛵ) obj;
                        ᲀᛵᛱᛵ r29 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                        ᛳᛶᲈᲇ r210 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        r8 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r29, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                        r11 = new ᛵᲁᛵᲈ(i3, r2, b);
                        r16.ᛸᛳᛱᛷ = context2;
                        r16.ᲀᛵᛵᲁ = null;
                        r16.ᛷᲈᛸᲀ = null;
                        r16.ᲁᲈᛳᛸ = null;
                        r16.ᛶᛲᲁᲀ = r17;
                        r16.ᲇᲈᛱᛵ = 5;
                        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r8, r11, r16) != r5) {
                            r12 = r17;
                            ᛳᛶᲈᲇ r211 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                            ᛶᛴᛴᲇ r212 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                            ᛲᛱᛱᲇ r118 = new ᛲᛱᛱᲇ(r12, context2, r2, b2);
                            r16.ᛸᛳᛱᛷ = null;
                            r16.ᲀᛵᛵᲁ = null;
                            r16.ᛷᲈᛸᲀ = null;
                            r16.ᲁᲈᛳᛸ = null;
                            r16.ᛶᛲᲁᲀ = r12;
                            r16.ᲇᲈᛱᛵ = 7;
                        }
                        break;
                    }
                }
                return r5;
            case 3:
                String str9 = r18.ᲁᲈᛳᛸ;
                Aweme aweme2 = r18.ᛷᲈᛸᲀ;
                str5 = r18.ᲀᛵᛵᲁ;
                Context context3 = r18.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                str6 = str9;
                context = context3;
                aweme = aweme2;
                r16 = r18;
                ᛸᛳᛳ r213 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                ᛴᛲᲀᲈ r119 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null);
                r16.ᛸᛳᛱᛷ = context;
                r16.ᲀᛵᛵᲁ = null;
                r16.ᛷᲈᛸᲀ = null;
                r16.ᲁᲈᛳᛸ = null;
                r16.ᲇᲈᛱᛵ = 4;
                obj = ᛸᛳᛳ.ᛸᛳᛱᛷ(r213, context, str6, str5, r119, r16);
                if (obj != r5) {
                    context2 = context;
                    r17 = (ᛵᛴᛲᛵ) obj;
                    ᲀᛵᛱᛵ r214 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                    ᛳᛶᲈᲇ r215 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r8 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r214, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                    r11 = new ᛵᲁᛵᲈ(i3, r2, b);
                    r16.ᛸᛳᛱᛷ = context2;
                    r16.ᲀᛵᛵᲁ = null;
                    r16.ᛷᲈᛸᲀ = null;
                    r16.ᲁᲈᛳᛸ = null;
                    r16.ᛶᛲᲁᲀ = r17;
                    r16.ᲇᲈᛱᛵ = 5;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r8, r11, r16) != r5) {
                        r12 = r17;
                        ᛳᛶᲈᲇ r216 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛶᛴᛴᲇ r217 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                        ᛲᛱᛱᲇ r1110 = new ᛲᛱᛱᲇ(r12, context2, r2, b2);
                        r16.ᛸᛳᛱᛷ = null;
                        r16.ᲀᛵᛵᲁ = null;
                        r16.ᛷᲈᛸᲀ = null;
                        r16.ᲁᲈᛳᛸ = null;
                        r16.ᛶᛲᲁᲀ = r12;
                        r16.ᲇᲈᛱᛵ = 7;
                    }
                    break;
                }
                return r5;
            case 4:
                context = r18.ᛸᛳᛱᛷ;
                try {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    r16 = r18;
                    context2 = context;
                    r17 = (ᛵᛴᛲᛵ) obj;
                    ᲀᛵᛱᛵ r218 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                    ᛳᛶᲈᲇ r219 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r8 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r218, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                    r11 = new ᛵᲁᛵᲈ(i3, r2, b);
                    r16.ᛸᛳᛱᛷ = context2;
                    r16.ᲀᛵᛵᲁ = null;
                    r16.ᛷᲈᛸᲀ = null;
                    r16.ᲁᲈᛳᛸ = null;
                    r16.ᛶᛲᲁᲀ = r17;
                    r16.ᲇᲈᛱᛵ = 5;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r8, r11, r16) != r5) {
                        r12 = r17;
                        ᛳᛶᲈᲇ r2110 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                        ᛶᛴᛴᲇ r2111 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                        ᛲᛱᛱᲇ r1111 = new ᛲᛱᛱᲇ(r12, context2, r2, b2);
                        r16.ᛸᛳᛱᛷ = null;
                        r16.ᲀᛵᛵᲁ = null;
                        r16.ᛷᲈᛸᲀ = null;
                        r16.ᲁᲈᛳᛸ = null;
                        r16.ᛶᛲᲁᲀ = r12;
                        r16.ᲇᲈᛱᛵ = 7;
                    }
                    break;
                } catch (Throwable th3) {
                    r16 = r18;
                    th = th3;
                    ᲀᛵᛱᛵ r220 = ᲀᛵᛱᛵ.ᛲᛲᛸᲈ;
                    ᛳᛶᲈᲇ r1112 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    r9 = ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r220, ᛲᲀᛷᛲ.ᛶᛴᛵᲁ);
                    r10 = new ᛵᲁᛵᲈ(i3, r2, b);
                    r16.ᛸᛳᛱᛷ = null;
                    r16.ᲀᛵᛵᲁ = null;
                    r16.ᛷᲈᛸᲀ = null;
                    r16.ᲁᲈᛳᛸ = null;
                    r16.ᛶᛲᲁᲀ = th;
                    r16.ᲇᲈᛱᛵ = 6;
                    if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r9, r10, r16) != r5) {
                        throw th;
                    }
                }
                return r5;
            case 5:
                ᛵᛴᛲᛵ r30 = (ᛵᛴᛲᛵ) r18.ᛶᛲᲁᲀ;
                context2 = r18.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r16 = r18;
                r12 = r30;
                ᛳᛶᲈᲇ r2112 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛶᛴᛴᲇ r2113 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
                ᛲᛱᛱᲇ r1113 = new ᛲᛱᛱᲇ(r12, context2, r2, b2);
                r16.ᛸᛳᛱᛷ = null;
                r16.ᲀᛵᛵᲁ = null;
                r16.ᛷᲈᛸᲀ = null;
                r16.ᲁᲈᛳᛸ = null;
                r16.ᛶᛲᲁᲀ = r12;
                r16.ᲇᲈᛱᛵ = 7;
                break;
            case 6:
                Throwable th4 = (Throwable) r18.ᛶᛲᲁᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                throw th4;
            case 7:
                r12 = (ᛵᛴᛲᛵ) r18.ᛶᛲᲁᲀ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return Boolean.valueOf(r12.ᛶᛴᛵᲁ);
            default:
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667837894496256L));
                return null;
        }
    }

    public final Object ᲁᛵᲀᛵ(Context context, Aweme aweme, Dialog dialog, ᛸᛶᛶᛳ r14) throws Throwable {
        Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
        Object obj = ᛸᛳᛶᲁ(context, dialog, aweme, ᛷᛱᛱ.ᛸᛲᛵᲁ(aweme), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667292433649664L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667309613518848L), false, r14);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛳᛶᛲ
    public final Object ᲁᲈᲁᛶ() {
        return new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r11 != r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b6, code lost:
    
        if (r11 != r8) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cb, code lost:
    
        if (r11 != r8) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010a, code lost:
    
        if (r11 == r8) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᲇᛱᲈᛵ(Context context, ᲇᲈᛸᛱ r13, Aweme aweme, Integer num, ᲀᛶᛲᲀ r16) throws Throwable {
        ᛸᛶᲀ r1;
        if (r16 instanceof ᛸᛶᲀ) {
            r1 = (ᛸᛶᲀ) r16;
            int i = r1.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛸᛶᲀ(this, r16);
            }
        } else {
            r1 = new ᛸᛶᲀ(this, r16);
        }
        ᛸᛶᲀ r7 = r1;
        Object obj = r7.ᲀᛵᛵᲁ;
        int i2 = r7.ᲁᲈᛳᛸ;
        if (i2 != 0) {
            if (i2 == 1) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return ((ᛵᲈᛲᛷ) obj).ᛴᛱᛲᛵ;
            }
            if (i2 == 2) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return Boolean.valueOf(((ᲈᛵᛴᛴ) obj).ᛶᛴᛵᲁ);
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                    return Boolean.valueOf(((ᛵᛴᛲᛵ) obj).ᛶᛴᛵᲁ);
                }
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98454080065536L));
                return null;
            }
            context = r7.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᛵᲈᛲᛷ r11 = (ᛵᲈᛲᛷ) obj;
            if (((Boolean) r11.ᛴᛱᛲᛵ).booleanValue()) {
                ᲇᲈᲀᛸ r14 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                ᲇᲈᲀᛸ.ᛷᲈᛸᲀ(context, (String) r11.ᲁᲈᲁᛶ);
            }
            return r11.ᛴᛱᛲᛵ;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ImageUrlStruct imageUrlStruct = r13.ᲇᛲᛲᛳ;
        ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (imageUrlStruct != null) {
            ᲇᲈᲀᛸ r12 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
            r7.ᛸᛳᛱᛷ = null;
            r7.ᲁᲈᛳᛸ = 1;
            ᛳᛶᲈᲇ r15 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛶᛲᲁᲈ(imageUrlStruct, aweme, num, context, null), r7);
        } else {
            String str = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᛶᛴᛵᲁ);
            String str2 = (String) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r13.ᲈᛵᲇᛶ);
            if (str != null) {
                if (str2 != null) {
                    String absolutePath = ᲇᲀᛴᛸ(aweme, null, num).getAbsolutePath();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98346705883136L);
                    ᛴᛲᲀᲈ r17 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null);
                    r7.ᛸᛳᛱᛷ = null;
                    r7.ᲁᲈᛳᛸ = 2;
                    ᛳᛶᲈᲇ r18 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛲᛷᲈᲀ(str, str2, absolutePath, context, r17, null), r7);
                } else {
                    ᲇᲈᲀᛸ r19 = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ;
                    r7.ᛸᛳᛱᛷ = context;
                    r7.ᲁᲈᛳᛸ = 3;
                    obj = ᲇᲈᲀᛸ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(str, aweme, null, num, context, false, false, r7);
                }
            } else {
                if (str2 == null) {
                    return Boolean.FALSE;
                }
                String str3 = ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-98436900196352L), aweme, null, num, 4);
                ᛸᛳᛳ r2 = ᛸᛳᛳ.ᛶᛴᛵᲁ;
                ᛴᛲᲀᲈ r6 = ᲀᛷᲇᛵ.ᲈᛴᛱᲇ(aweme, null);
                r7.ᛸᛳᛱᛷ = null;
                r7.ᲁᲈᛳᛸ = 4;
                obj = ᛸᛳᛳ.ᛸᛳᛱᛷ(r2, context, str3, str2, r6, r7);
            }
        }
        return r8;
    }

    @Override // yyds.ᛶᛶᲈᛱ
    public final boolean ᲇᛲᛲᛳ(SSLSocket sSLSocket) {
        return ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final boolean ᲇᛸᛵᛶ(ᛳᛱᛶᲈ r1) {
        return false;
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r1, boolean z) {
    }

    public final Object ᲈᛶᛱᛳ(Context context, Aweme aweme, Dialog dialog, ᛸᛶᛶᛳ r14) throws Throwable {
        Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
        String str = ᛷᛱᛱ.ᲁᲈᲁᛶ(aweme);
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667240894042112L);
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-667258073911296L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        Object obj = ᛸᛳᛶᲁ(context, dialog, aweme, str, str2, str3, ᛷᛸᛵᛴ.ᛵᛵᛴ(), r14);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}

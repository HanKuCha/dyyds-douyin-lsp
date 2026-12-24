package yyds;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛶᛲᲀ implements ᛷᛸᲁᛲ, ᛱᛶᛸᲀ, ᛱᲇᛷᛷ, ᛶᲁᲀ, ᛳᛱᛲᲇ, ᛵᲁᲀᲁ, ᛲᛸᛸᛸ, ᛲᛲᛱᛶ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public static final ᛴᛶᛲᲀ ᛲᛲᛸᲈ = new ᛴᛶᛲᲀ((byte) 0);
    public static final ᛴᛶᛲᲀ ᲁᲈᲁᛶ = new ᛴᛶᛲᲀ((byte) 2);
    public static final ᛴᛶᛲᲀ ᛸᛳᛱᛷ = new ᛴᛶᛲᲀ((byte) 3);
    public static final ᛴᛶᛲᲀ ᲀᛵᛵᲁ = new ᛴᛶᛲᲀ((byte) 4);
    public static final ᛴᛶᛲᲀ ᛷᲈᛸᲀ = new ᛴᛶᛲᲀ((byte) 5);
    public static final ᛴᛶᛲᲀ ᲁᲈᛳᛸ = new ᛴᛶᛲᲀ((byte) 6);
    public static final ᛷᛲᛴᲇ ᛶᛲᲁᲀ = new ᛷᛲᛴᲇ(1.0f, 1.0f);
    public static final ᲀᛸᛱᲇ ᲁᛱᲇᛳ = new ᲀᛸᛱᲇ(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final /* synthetic */ ᛴᛶᛲᲀ ᛲᛴᲁᛷ = new ᛴᛶᛲᲀ((byte) 8);
    public static final ᛴᛶᛲᲀ ᲇᲈᛱᛵ = new ᛴᛶᛲᲀ((byte) 10);
    public static final ᛴᛶᛲᲀ ᛵᛷᛶ = new ᛴᛶᛲᲀ((byte) 11);
    public static final ᛴᛶᛲᲀ ᛸᛳᛶᲁ = new ᛴᛶᛲᲀ((byte) 12);
    public static final ᛴᛶᛲᲀ ᲁᛵᲀᛵ = new ᛴᛶᛲᲀ((byte) 13);
    public static final ᛴᛶᛲᲀ ᲈᛶᛱᛳ = new ᛴᛶᛲᲀ((byte) 14);

    public ᛴᛶᛲᲀ() {
        this.ᛴᛱᛲᛵ = (byte) 18;
        new ᛵᛳᛲᛵ(16);
        long[] jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        new ᛴᲀᛶᛷ();
    }

    public static int ᛲᛴᲁᛷ(Context context, int i) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }

    public static void ᛲᲀᛳᛶ(Context context, String str, String str2, String str3, String str4, ᲀᛸᲁᛱ r29) {
        String str5;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109247332880384L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109281692618752L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109311757389824L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109350412095488L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109367591964672L);
        byte b = 0;
        View viewInflate = LayoutInflater.from(context).inflate(1712062524, (ViewGroup) new RelativeLayout(context), false);
        int i = 1711866093;
        Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866093);
        if (button != null) {
            i = 1711866098;
            Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866098);
            if (button2 != null) {
                i = 1711866460;
                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866460);
                if (linearLayout != null) {
                    i = 1711866566;
                    ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866566);
                    if (imageView != null) {
                        i = 1711867234;
                        TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867234);
                        if (textView != null) {
                            i = 1711867289;
                            TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867289);
                            if (textView2 != null) {
                                i = 1711867303;
                                TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867303);
                                if (textView3 != null) {
                                    i = 1711867326;
                                    TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867326);
                                    if (textView4 != null) {
                                        i = 1711867334;
                                        TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867334);
                                        if (textView5 != null) {
                                            i = 1711867335;
                                            TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867335);
                                            if (textView6 != null) {
                                                LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                                                ᲈᲇᛱᲁ r4 = new ᲈᲇᛱᲁ(linearLayout2, button, button2, linearLayout, imageView, textView, textView2, textView3, textView4, textView5, textView6);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109389066801152L);
                                                AlertDialog alertDialogCreate = new AlertDialog.Builder(context, 1712259276).setView(linearLayout2).create();
                                                alertDialogCreate.setCancelable(true);
                                                Window window = alertDialogCreate.getWindow();
                                                if (window != null) {
                                                    window.setBackgroundDrawableResource(R.color.transparent);
                                                }
                                                textView3.setText(str2);
                                                textView6.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109444901376000L).concat(str3));
                                                textView5.setText(str4);
                                                textView.setText("0天");
                                                textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109470671179776L));
                                                try {
                                                    str5 = str;
                                                    try {
                                                        ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(context).ᲈᛵᲇᛶ(context).ᲇᛲᛲᛳ(str5).ᲈᛵᲇᛶ()).ᛷᲈᛸᲀ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛴᛱᛲᛵ()).ᛳᲈᲁᛲ(imageView);
                                                    } catch (Exception unused) {
                                                        ((ImageView) r4.ᛷᲈᛸᲀ).setImageResource(1711800662);
                                                    }
                                                } catch (Exception unused2) {
                                                    str5 = str;
                                                }
                                                List list = ᛵᛷᛳᛵ.ᲇᛲᛲᛳ();
                                                ᛶᲀᛳᛲ r3 = new ᛶᲀᛳᛲ();
                                                ᲀᛷᛶᛳ r0 = (ᲀᛷᛶᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(list);
                                                if (r0 == null) {
                                                    r0 = ᲀᛷᛶᛳ.ᛸᛴᲈᛳ;
                                                }
                                                r3.ᛴᛱᛲᛵ = r0;
                                                ((TextView) r4.ᲁᲈᛳᛸ).setText(r0.ᲁᲈᛳᛸ());
                                                ((LinearLayout) r4.ᲀᛵᛵᲁ).setOnClickListener(new ᛲᲈᲁᛷ((Object) list, (Object) context, (Object) r3, (Object) r4, (byte) 0));
                                                ((Button) r4.ᲁᲈᲁᛶ).setOnClickListener(new ᲈᲁᲀᛶ(alertDialogCreate, b));
                                                ((Button) r4.ᛸᛳᛱᛷ).setOnClickListener(new ᲁᲈᛵᲇ(str5, str2, str3, str4, r3, alertDialogCreate, r29));
                                                alertDialogCreate.setOnShowListener(new ᛴᛸᛳᛵ(alertDialogCreate, b));
                                                alertDialogCreate.setOnDismissListener(new ᛴᛶᛱᲁ(alertDialogCreate, b));
                                                alertDialogCreate.show();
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
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1434017110429696L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static final void ᛵᛷᛶ(LinkedHashMap linkedHashMap, View view) {
        ᲇᲀᛶᛲ r0;
        String str;
        TextView textView;
        if (view instanceof ViewGroup) {
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof TextView) && childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
            }
            if (arrayList.size() == 2) {
                TextView textView2 = (TextView) arrayList.get(0);
                TextView textView3 = (TextView) arrayList.get(1);
                String string = textView2.getText().toString();
                String string2 = textView3.getText().toString();
                int i2 = 0;
                while (true) {
                    if (i2 >= string.length()) {
                        if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2)) {
                            r0 = new ᲇᲀᛶᛲ(string2, textView2);
                        }
                        str = (String) r0.ᛴᛱᛲᛵ;
                        textView = (TextView) r0.ᛲᛲᛸᲈ;
                        if (str != null && textView != null) {
                            linkedHashMap.put(str, textView);
                        }
                    } else if (Character.isDigit(string.charAt(i2))) {
                        i2++;
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= string2.length()) {
                            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string)) {
                                r0 = new ᲇᲀᛶᛲ(string, textView3);
                                break;
                            }
                        } else if (Character.isDigit(string2.charAt(i3))) {
                            i3++;
                        }
                        r0 = new ᲇᲀᛶᛲ(null, null);
                        break;
                    }
                    str = (String) r0.ᛴᛱᛲᛵ;
                    textView = (TextView) r0.ᛲᛲᛸᲈ;
                    if (str != null) {
                        linkedHashMap.put(str, textView);
                    }
                }
            }
            int childCount2 = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = viewGroup.getChildAt(i4);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908446257385472L);
                ᛵᛷᛶ(linkedHashMap, childAt2);
            }
        }
    }

    public static int ᛵᲇᛴᲇ() {
        Boolean bool;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908072595230720L);
        ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
        Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-834409611137024L), null, 3);
        boolean zBooleanValue = false;
        if (cls != null) {
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛱᛱᛷᛲ r0 = ᛱᛵᲀᛸ.ᲇᲀᛴᛸ(cls).ᛳᲈᲁᛲ();
            r0.ᛲᛲᛸᲈ(ᲀᛴᛷᛲ.ᛲᛲᛸᲈ, ᲀᛴᛷᛲ.ᛸᛳᛱᛷ);
            r0.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-834624359501824L);
            r0.ᛴᛱᛲᛵ();
            r0.ᲇᲀᛴᛸ = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(Boolean.TYPE);
            ᛴᛳᲁᛳ r1 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r0.ᛶᛴᛵᲁ());
            if (r1 != null && (bool = (Boolean) r1.ᲁᛱᲀᲈ(new Object[0])) != null) {
                zBooleanValue = bool.booleanValue();
            }
        }
        return zBooleanValue ? 2 : 1;
    }

    public static final Integer ᛶᛱᛳᛸ(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908514976862208L);
        try {
            Integer num = null;
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                Integer numValueOf = Integer.valueOf(color);
                if (Color.alpha(color) > 0) {
                    num = numValueOf;
                }
            }
            return num;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static View ᛸᛳᛶᲁ(ViewGroup viewGroup, ᲀᛸᲁᛱ r6) {
        ᲁᛴᛲᲇ r0;
        int i;
        int i2;
        View view;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906376083148800L);
        if (viewGroup == null || (i = (r0 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, viewGroup.getChildCount())).ᛴᛱᛲᛵ) > (i2 = r0.ᛲᛲᛸᲈ)) {
            return null;
        }
        while (true) {
            View childAt = viewGroup.getChildAt(i);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906419032821760L);
            if (((Boolean) r6.ᲁᲈᲁᛶ(childAt)).booleanValue()) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (view = ᛸᛳᛶᲁ((ViewGroup) childAt, r6)) != null) {
                return view;
            }
            if (i == i2) {
                return null;
            }
            i++;
        }
    }

    public static final void ᲁᛵᛵᛶ(EnumMap enumMap, ᲇᲈᲁᲈ r8) {
        String str;
        ᛶᛱᛳᲇ r7 = (ᛶᛱᛳᲇ) enumMap.get(r8);
        if (r7 == null) {
            return;
        }
        TextView textView = r7.ᛸᛲᛵᲁ;
        TextView textView2 = r7.ᲇᛲᛲᛳ;
        ImageView imageView = r7.ᲈᛵᲇᛶ;
        ᛷᛷᛵᛶ r3 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
        Resources resources = imageView.getResources();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296636756004864L);
        Drawable drawable = ᛷᛷᛵᛶ.ᛲᛴᲁᛷ(resources, r8);
        imageView.setImageDrawable(drawable);
        boolean z = ᛷᛷᛵᛶ.ᲁᲈᛳᛸ(r8);
        boolean z2 = drawable != null;
        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -296714065416192L : -296731245285376L));
        textView2.setVisibility(z2 ? 8 : 0);
        if (z2) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296744130187264L);
        } else {
            str = z ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296761310056448L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296782784892928L);
        }
        textView.setText(str);
        textView.setTextColor(textView.getContext().getColor(z2 ? 1711669384 : 1711669509));
        r7.ᲇᛸᛵᛶ.setAlpha(z ? 1.0f : 0.45f);
        LinearLayout linearLayout = r7.ᛶᛴᛵᲁ;
        StringBuilder sb = new StringBuilder(r8.ᛴᛱᛲᛵ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-296795669794816L));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(z ? -296812849664000L : -296864389271552L));
        linearLayout.setContentDescription(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x006b  */
    public static View ᲇᲈᛷᲈ(ᛱᛴᲀᲁ r8) {
        View view;
        Object obj;
        Method method;
        Object obj2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908124134838272L);
        int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
        ᛷᛲᛴᛵ r0 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(r8);
        ᛷᛵᲁᛶ r1 = (ᛷᛵᲁᛶ) r0.ᛲᛲᛸᲈ;
        r1.ᛸᛲᛵᲁ = 2;
        ᲈᛳᛳᛲ r2 = r0.ᛵᲇᛴᲇ();
        r1.ᛸᛲᛵᲁ = 2;
        r2.ᛸᛲᛵᲁ();
        r2.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908154199609344L);
        ᲀᛱᲀᲈ r3 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r2.ᛶᛴᛵᲁ());
        if (r3 == null || (obj2 = r3.ᛶᲈᛸ()) == null) {
            view = null;
        } else {
            ᛷᛲᛴᛵ r4 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj2);
            ((ᛷᛵᲁᛶ) r4.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᲈᛳᛳᛲ r5 = r4.ᛵᲇᛴᲇ();
            r5.ᛸᛲᛵᲁ();
            r5.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908201444249600L);
            ᲀᛱᲀᲈ r6 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r5.ᛶᛴᛵᲁ());
            if (r6 != null) {
                view = (View) r6.ᛵᛸᛵᛴ();
            } else {
                view = null;
            }
        }
        if (view != null) {
            return view;
        }
        try {
            Method[] methods = r8.getClass().getMethods();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908218624118784L);
            int length = methods.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    method = null;
                    break;
                }
                method = methods[i2];
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908287343595520L))) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908347473137664L);
                    if (parameterTypes.length == 0) {
                        break;
                    }
                }
                i2++;
            }
            Object objInvoke = method != null ? method.invoke(r8, null) : null;
            obj = objInvoke instanceof View ? (View) objInvoke : null;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        return (View) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
    }

    public static final float ᲈᛴᛱᲇ(int i) {
        float fRed = Color.red(i) / 255.0f;
        return ((Color.blue(i) / 255.0f) * 0.114f) + ((Color.green(i) / 255.0f) * 0.587f) + (fRed * 0.299f);
    }

    public static ᛱᛸᛷᛸ ᲈᛶᛱᛳ(Class cls) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-728285264220160L);
        if (cls.equals(Boolean.TYPE) || cls.equals(Boolean.class)) {
            return ᛱᛸᛷᛸ.ᲁᲈᲁᛶ;
        }
        if (cls.equals(Integer.TYPE) || cls.equals(Integer.class)) {
            return ᛱᛸᛷᛸ.ᛸᛳᛱᛷ;
        }
        if (cls.equals(Long.TYPE) || cls.equals(Long.class)) {
            return ᛱᛸᛷᛸ.ᲀᛵᛵᲁ;
        }
        if (cls.equals(Float.TYPE) || cls.equals(Float.class)) {
            return ᛱᛸᛷᛸ.ᛷᲈᛸᲀ;
        }
        if (cls.equals(Double.TYPE) || cls.equals(Double.class)) {
            return ᛱᛸᛷᛸ.ᲁᲈᛳᛸ;
        }
        if (cls.equals(String.class)) {
            return ᛱᛸᛷᛸ.ᛶᛲᲁᲀ;
        }
        if (cls.equals(Void.TYPE)) {
            return null;
        }
        return ᛱᛸᛷᛸ.ᲁᛱᲇᛳ;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 10:
                return "NeverEqualPolicy";
            case 11:
                return "ReferentialEqualityPolicy";
            case 12:
                return "StructuralEqualityPolicy";
            case 24:
                return "Empty";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛳᛱᛲᲇ
    public final Object ᛲᛲᛸᲈ(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
    
        if (yyds.ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r13, r6, r1) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᛳᲈᲁᛲ(Context context, Comment comment, Dialog dialog, ᲀᛶᛲᲀ r17) {
        ᛱᲇᛸᛸ r1;
        Context context2;
        Comment comment2;
        if (r17 instanceof ᛱᲇᛸᛸ) {
            r1 = (ᛱᲇᛸᛸ) r17;
            int i = r1.ᛶᛲᲁᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛱᲇᛸᛸ(this, r17);
            }
        } else {
            r1 = new ᛱᲇᛸᛸ(this, r17);
        }
        Object obj = r1.ᛷᲈᛸᲀ;
        int i2 = r1.ᛶᛲᲁᲀ;
        byte b = 2;
        ᛲᛲᛷ r4 = null;
        ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i2 != 0) {
            if (i2 == 1) {
                Comment comment3 = r1.ᲀᛵᛵᲁ;
                Context context3 = r1.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                comment2 = comment3;
                context2 = context3;
            } else {
                if (i2 != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-347536413429760L));
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛳᛶᲈᲇ r13 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛶᛴᛴᲇ r14 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
        ᛴᲁᛳᛷ r0 = new ᛴᲁᛳᛷ(dialog, r4, b);
        r1.ᛸᛳᛱᛷ = context;
        r1.ᲀᛵᛵᲁ = comment;
        r1.ᛶᛲᲁᲀ = 1;
        if (ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r14, r0, r1) != r5) {
            context2 = context;
            comment2 = comment;
        }
        return r5;
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(1);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 16.0f, context2.getResources().getDisplayMetrics());
        linearLayout.setPadding(iApplyDimension, 0, iApplyDimension, iApplyDimension);
        ScrollView scrollView = new ScrollView(context2);
        scrollView.addView(linearLayout);
        ᛴᛲᛴᛸ r8 = new ᛴᛲᛴᛸ(scrollView);
        ᛳᛶᲈᲇ r15 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        ᛶᛴᛴᲇ r16 = ᛲᲀᛷᛲ.ᛶᛴᛵᲁ;
        ᛱᛲᛵᲀ r6 = new ᛱᛲᛵᲀ(context2, r8, comment2, linearLayout, null, (byte) 2);
        r1.ᛸᛳᛱᛷ = null;
        r1.ᲀᛵᛵᲁ = null;
        r1.ᛶᛲᲁᲀ = 2;
    }

    public final void ᛴᛱᛲᛵ(ᛱᛷᛴᛷ r25, final boolean z, ᛶᲁᲀᲁ r27, final int i) {
        ᛶᲁᲀᲁ r6;
        final ᛱᛷᛴᛷ r10;
        Object obj;
        ᛱᲀᛳᛱ r0;
        r27.ᲇᛳᛸᛱ(-390794067);
        int i2 = (r27.ᛴᛱᛲᛵ(r25) ? 4 : 2) | i | (r27.ᛲᛲᛸᲈ(z) ? 32 : 16);
        byte b = 0;
        if (r27.ᛶᛵ(i2 & 1, (i2 & 19) != 18)) {
            Object obj2 = r27.ᛶᛲᲈᲈ();
            ᛴᛶᛲᲀ r3 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj2 == r3) {
                obj2 = new ᛱᲀᛳᛱ(Boolean.FALSE);
                r27.ᲇᛴᲈᲈ(obj2);
            }
            ᛱᲀᛳᛱ r2 = (ᛱᲀᛳᛱ) obj2;
            Object obj3 = r27.ᛶᛲᲈᲈ();
            if (obj3 == r3) {
                obj3 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
                r27.ᲇᛴᲈᲈ(obj3);
            }
            ᛶᛴᛶᛵ r7 = (ᛶᛴᛶᛵ) obj3;
            Object obj4 = r27.ᛶᛲᲈᲈ();
            if (obj4 == r3) {
                obj4 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
                r27.ᲇᛴᲈᲈ(obj4);
            }
            ᛶᛴᛶᛵ r8 = (ᛶᛴᛶᛵ) obj4;
            ᲇᛴᛵᛲ r5 = (ᲇᛴᛵᛲ) r27.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᛵᛷᛶ);
            ᛵᲇᛳᲀ r4 = (ᛵᲇᛳᲀ) r27.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᲁᲈᲁᛶ);
            WeakHashMap weakHashMap = ᛷᛷᛴᛵ.ᛸᛴᲈᛳ;
            ᛱᲇᛸᛶ r9 = ᛶᛸᛵᛶ.ᛷᲈᛸᲀ(r27).ᲇᛲᛲᛳ;
            ᛶᛴᛶᛵ r14 = r25.ᛶᛴᛵᲁ;
            float f = r25.ᲈᛵᲇᛶ;
            Object value = r14.getValue();
            boolean z2 = ((i2 & 14) == 4) | r27.ᲁᲈᲁᛶ(r2) | r27.ᛴᛱᛲᛵ(r9) | r27.ᛴᛱᛲᛵ(r4) | r27.ᛴᛱᛲᛵ(r5);
            Object obj5 = r27.ᛶᛲᲈᲈ();
            if (z2 || obj5 == r3) {
                obj = new ᲇᲇᲁ(r25, r2, r9, r4, r5, r8, r7, null);
                r27.ᲇᛴᲈᲈ(obj);
            } else {
                obj = obj5;
            }
            ᛱᛵᲀᛸ.ᛸᛲᛵᲁ(value, (ᛶᲀᲇᲁ) obj, r27);
            Boolean boolValueOf = Boolean.valueOf(r2.ᛶᛴᛵᲁ());
            Boolean bool = (Boolean) r7.getValue();
            bool.getClass();
            boolean z3 = r27.ᲁᲈᲁᛶ(r2);
            Object obj6 = r27.ᛶᛲᲈᲈ();
            if (z3 || obj6 == r3) {
                obj6 = new ᛷᲁᛷᛷ(r2, r7, null, (byte) 15);
                r27.ᲇᛴᲈᲈ(obj6);
            }
            ᛱᛵᲀᛸ.ᲇᛲᛲᛳ(boolValueOf, bool, (ᛶᲀᲇᲁ) obj6, r27);
            ᛱᲀᲀᲈ r1 = (ᛱᲀᲀᲈ) r27.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᲈᛵᲇᛶ);
            boolean z4 = z && ((Boolean) r25.ᛴᛱᛲᛵ.getValue()).booleanValue();
            ᛵᛲᲁᲈ r11 = ᛷᛴᛱᲀ.ᲇᛸᛵᛶ;
            ᲁᛱᲈᛷ r12 = ᛵᲀᲇᲇ.ᲇᛲᛲᛳ(ᛶᲀᲇᛶ.ᛸᛳᛱᛷ, false);
            int iHashCode = Long.hashCode(r27.ᛶᛷᛷᛶ);
            ᲁᲁᛶ r13 = r27.ᲁᲈᛳᛸ();
            ᛶᲁᛵᛸ r15 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r27, r11);
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛸᛴᲁᛱ r16 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            r27.ᛷᲇᛲᛷ();
            if (r27.ᛸᛲᲁᲀ) {
                r27.ᛷᲈᛸᲀ(r16);
            } else {
                r27.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r12, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r27);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r13, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r27);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r27);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r27, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r15, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r27);
            if (((Boolean) r25.ᲇᛸᛵᛶ.getValue()).booleanValue()) {
                r27.ᛷᲀᛸᛶ(-439297492);
                ᲈᛷᛵᛸ r17 = new ᲈᛷᛵᛸ(f - 0.001f);
                ᲁᛲᲁᲁ r18 = (ᲁᛲᲁᲁ) r25.ᛲᛲᛸᲈ.getValue();
                if (r18 == null) {
                    r18 = ᛲᛵᛷᛲ.ᲇᛲᛲᛳ;
                }
                ᛶᛱᛳᛵ r19 = (ᛶᛱᛳᛵ) r25.ᲁᲈᲁᛶ.getValue();
                if (r19 == null) {
                    r19 = ᛲᛵᛷᛲ.ᛸᛲᛵᲁ;
                }
                r0 = r2;
                ᛶᛱᛳᛵ r20 = r19;
                r6 = r27;
                r10 = r25;
                ᛷᛴᛱᲀ.ᲈᛵᲇᛶ(r0, r17, r18, r20, null, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-1518717996, new ᲁᛵᛲᛸ(r25, b), r27), r6, 196608, 16);
                r6.ᲇᲈᛱᛵ(false);
            } else {
                r0 = r2;
                r6 = r27;
                r10 = r25;
                r6.ᛷᲀᛸᛶ(-437643673);
                ᛷᛴᛱᲀ.ᲈᛵᲇᛶ(r0, new ᲈᛷᛵᛸ(f - 0.002f), null, null, null, ᲁᛲᲇᛳ.ᲈᛵᲇᛶ, r6, 196608, 28);
                r6.ᲇᲈᛱᛵ(false);
            }
            ᲈᛷᛵᛸ r21 = new ᲈᛷᛵᛸ(f);
            ᲁᛲᲁᲁ r22 = (ᲁᛲᲁᲁ) r10.ᲇᛲᛲᛳ.getValue();
            long j = ᛲᛵᛳᛸ.ᲈᛵᲇᛶ;
            if (r22 == null) {
                r6.ᛷᲀᛸᛶ(955755041);
                ᛴᛶᛲᲀ r23 = ᛲᛵᛷᛲ.ᛶᛴᛵᲁ;
                Float fValueOf = Float.valueOf(1.0E-4f);
                boolean z5 = r6.ᛲᛲᛸᲈ(z4);
                Object obj7 = r6.ᛶᛲᲈᲈ();
                if (z5 || obj7 == r3) {
                    if (z4) {
                        obj7 = ᛳᛷᛲᲇ.ᛶᛴᛵᲁ(new ᛷᲁᲇᛷ(0.9f, 438.6f, fValueOf), 2).ᛶᛴᛵᲁ(new ᲁᛲᲁᲁ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, (ᛴᛳᛲᲈ) null, (ᛱᛲᛱᛷ) null, new ᛶᛵᲇᛲ(j, new ᛷᲁᲇᛷ(0.9f, 438.6f, fValueOf)), (LinkedHashMap) null, 119)));
                    } else {
                        ᛷᲁᲇᛷ r24 = ᛳᲁᛲᲁ.ᛲᲀᛳᛶ(0.88f, 450.0f, null, 4);
                        ᲀᲁᛳᛷ r26 = new ᲀᲁᛳᛷ((byte) 1);
                        ᲀᛶᛵᲈ r28 = ᛳᛷᛲᲇ.ᛶᛴᛵᲁ;
                        obj7 = new ᲁᛲᲁᲁ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, new ᛴᛳᛲᲈ(new ᛵᛵᲁᲁ((Object) r26, (byte) 8), r24), (ᛱᛲᛱᛷ) null, (ᛶᛵᲇᛲ) null, (LinkedHashMap) null, 125));
                    }
                    r6.ᲇᛴᲈᲈ(obj7);
                }
                r22 = (ᲁᛲᲁᲁ) obj7;
            } else {
                r6.ᛷᲀᛸᛶ(955754080);
            }
            r6.ᲇᲈᛱᛵ(false);
            ᛶᛱᛳᛵ r29 = (ᛶᛱᛳᛵ) r10.ᛸᛲᛵᲁ.getValue();
            if (r29 == null) {
                r6.ᛷᲀᛸᛶ(955758784);
                ᛴᛶᛲᲀ r30 = ᛲᛵᛷᛲ.ᛶᛴᛵᲁ;
                boolean z6 = r6.ᛲᛲᛸᲈ(z4);
                Object obj8 = r6.ᛶᛲᲈᲈ();
                if (z6 || obj8 == r3) {
                    byte b2 = 25;
                    if (z4 != 0) {
                        obj8 = ᛳᛷᛲᲇ.ᲈᛵᲇᛶ(ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(200, new ᛴᛶᛲᲀ(b2), 2), 2).ᛶᛴᛵᲁ(new ᛶᛱᛳᛵ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, (ᛴᛳᛲᲈ) null, (ᛱᛲᛱᛷ) null, new ᛶᛵᲇᛲ(j, ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(200, new ᛴᛶᛲᲀ(b2), 2)), (LinkedHashMap) null, 119)));
                    } else {
                        ᲈᛸᛸᛵ r31 = ᛳᲁᛲᲁ.ᛱᛸᛷᛸ(200, new ᛴᛶᛲᲀ(b2), 2);
                        ᲀᲁᛳᛷ r32 = new ᲀᲁᛳᛷ((byte) 1);
                        ᲀᛶᛵᲈ r33 = ᛳᛷᛲᲇ.ᛶᛴᛵᲁ;
                        obj8 = new ᛶᛱᛳᛵ(new ᲇᛱᛶᛸ((ᲀᛶᛴᛴ) null, new ᛴᛳᛲᲈ(new ᛵᛵᲁᲁ((Object) r32, (byte) 9), r31), (ᛱᛲᛱᛷ) null, (ᛶᛵᲇᛲ) null, (LinkedHashMap) null, 125));
                    }
                    r6.ᲇᛴᲈᲈ(obj8);
                }
                r29 = (ᛶᛱᛳᛵ) obj8;
            } else {
                r6.ᛷᲀᛸᛶ(955757854);
            }
            r6.ᲇᲈᛱᛵ(false);
            ᛷᛴᛱᲀ.ᲈᛵᲇᛶ(r0, r21, r22, r29, null, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(1223001487, new ᛲᛱᲀᛶ(r10, r1, b), r6), r6, 196608, 16);
            r6.ᲇᲈᛱᛵ(true);
        } else {
            r6 = r27;
            r10 = r25;
            r6.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r34 = r6.ᛸᛳᛶᲁ();
        if (r34 != null) {
            r34.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(r10, z, i) { // from class: yyds.ᛵᲁᛸᲇ
                public final /* synthetic */ ᛱᛷᛴᛷ ᛲᛲᛸᲈ;
                public final /* synthetic */ boolean ᲁᲈᲁᛶ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int i3 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(385);
                    this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, (ᛶᲁᲀᲁ) obj9, i3);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    @Override // yyds.ᛵᲁᲀᲁ
    public final boolean ᛶᛲᲁᲀ(Object obj, File file, ᛲᛷᛴᛶ r3) {
        try {
            ᛲᛱᛱᲀ.ᲇᛸᛵᛶ((ByteBuffer) obj, file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e);
            return false;
        }
    }

    @Override // yyds.ᛳᛱᛲᲇ
    public final Class ᛶᛴᛵᲁ() {
        return ByteBuffer.class;
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᛷᲈᛸᲀ(ᛷᛷᲈᛸ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312811602841600L);
        View view = r3.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(view);
        }
    }

    @Override // yyds.ᛷᛸᲁᛲ
    public final long ᛸᛲᛵᲁ() {
        return 9205357640488583168L;
    }

    public final void ᛸᛳᛱᛷ(ᛶᲁᲀᲁ r10, int i) {
        r10.ᲇᛳᛸᛱ(-74985928);
        int i2 = i & 1;
        if (r10.ᛶᛵ(i2, i2 != 0)) {
            ᛱᲀᲀᲈ r0 = (ᛱᲀᲀᲈ) r10.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᲈᛵᲇᛶ);
            ᛱᲀᲀᲈ r3 = (ᛱᲀᲀᲈ) r10.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᛶᛴᛵᲁ);
            ᲁᛵᛷᛲ r4 = (ᲁᛵᛷᛲ) ((ᛱᲀᛴᛵ) r10.ᲀᛵᛵᲁ(ᛶᛲᲈᲇ.ᛵᲇᛴᲇ));
            boolean z = ᛴᛶᛵᛲ.ᛶᛴᛵᲁ(ᛶᛸᛵᛶ.ᛸᛳᛶᲁ(r4.ᛶᛴᛵᲁ()), 480.0f) >= 0 && ᛴᛶᛵᛲ.ᛶᛴᛵᲁ(ᛶᛸᛵᛶ.ᲈᛶᛱᛳ(r4.ᛶᛴᛵᲁ()), 840.0f) >= 0;
            r10.ᛷᲀᛸᛶ(952973683);
            ListIterator listIterator = r0.listIterator();
            while (true) {
                ᲇᛵᲈᛸ r5 = (ᲇᛵᲈᛸ) listIterator;
                if (!r5.hasNext()) {
                    break;
                }
                ᛱᛷᛴᛷ r6 = (ᛱᛷᛴᛷ) r5.next();
                r10.ᛸᛲᲁᲀ(952975095, 0, r6.ᛶᛴᛵᲁ, null);
                ᛲᛵᛷᛲ.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(r6, z, r10, 384);
                r10.ᲇᲈᛱᛵ(false);
            }
            r10.ᲇᲈᛱᛵ(false);
            r10.ᛷᲀᛸᛶ(952982109);
            ᲇᛵᲈᛸ r2 = (ᲇᛵᲈᛸ) r3.listIterator();
            if (r2.hasNext()) {
                r2.next().getClass();
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
            r10.ᲇᲈᛱᛵ(false);
            Integer numValueOf = Integer.valueOf(r0.size());
            Integer numValueOf2 = Integer.valueOf(r3.size());
            boolean z2 = r10.ᛴᛱᛲᛵ(r0) | r10.ᛴᛱᛲᛵ(r3);
            Object obj = r10.ᛶᛲᲈᲈ();
            Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (z2 || obj == obj2) {
                obj = new ᛷᲁᛷᛷ(r0, r3, null, (byte) 16);
                r10.ᲇᛴᲈᲈ(obj);
            }
            ᛱᛵᲀᛸ.ᲇᛲᛲᛳ(numValueOf, numValueOf2, (ᛶᲀᲇᲁ) obj, r10);
            boolean z3 = r10.ᛴᛱᛲᛵ(r0) | r10.ᛴᛱᛲᛵ(r3);
            Object obj3 = r10.ᛶᛲᲈᲈ();
            if (z3 || obj3 == obj2) {
                obj3 = new ᲁᛱᲀᲈ((Object) r0, (Object) r3, (byte) 25);
                r10.ᲇᛴᲈᲈ(obj3);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, (ᲀᛸᲁᛱ) obj3, r10);
        } else {
            r10.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r11 = r10.ᛸᛳᛶᲁ();
        if (r11 != null) {
            r11.ᛸᛲᛵᲁ = new ᲁᲈᛳᛸ(this, i, (byte) 5);
        }
    }

    @Override // yyds.ᛶᲁᲀ
    public final ᛳᛶᛴᲁ ᲀᛵᛵᲁ(ᛳᛶᛴᲁ r3, ᛲᛷᛴᛶ r4) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) r3.get()).compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        r3.ᲇᛸᛵᛶ();
        return new ᲀᲁᲈᲇ(byteArrayOutputStream.toByteArray());
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r1) {
        return ᛱᛶᛷᛷ.ᲈᛵᲇᛶ;
    }

    public final View ᲁᛵᲀᛵ(View view, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906745450336256L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906775515107328L);
        Context context = view.getContext();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906796989943808L);
        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906732565434368L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906672435892224L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906693910728704L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-906715385565184L);
        int identifier = context.getResources().getIdentifier(str, str2, context.getPackageName());
        if (identifier == 0) {
            return null;
        }
        return view.findViewById(identifier);
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᲁᲈᛳᛸ(ᛷᛷᲈᛸ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-312841667612672L);
        View view = r3.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
            ᛲᛲᛸᛴ.ᛵᛷᛶ(view);
        }
    }

    public final void ᲁᲈᲁᛶ(final ᛶᛴᛶᛵ r24, final ᲁᛲᲁᲁ r25, final ᛶᛱᛳᛵ r26, final boolean z, final boolean z2, final boolean z3, final ᛶᲀᲇᲁ r30, ᛶᲁᲀᲁ r31, final int i) {
        Object obj;
        ᛶᛴᛶᛵ r10;
        final ᛱᛷᛴᛷ r13;
        r31.ᲇᛳᛸᛱ(200290691);
        int i2 = i | (r31.ᛴᛱᛲᛵ(r25) ? 32 : 16) | (r31.ᛴᛱᛲᛵ(r26) ? 256 : 128) | 115015680 | (r31.ᛲᛲᛸᲈ(z3) ? 536870912 : 268435456);
        if (r31.ᛶᛵ(i2 & 1, (306783379 & i2) != 306783378)) {
            if (z3) {
                r31.ᛷᲀᛸᛶ(1151198821);
                obj = (List) r31.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᲇᛲᛲᛳ);
                if (obj == null) {
                    r31.ᛷᲀᛸᛶ(-794146966);
                    obj = (ᛱᲀᲀᲈ) r31.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᲈᛵᲇᛶ);
                } else {
                    r31.ᛷᲀᛸᛶ(-794148547);
                }
                r31.ᲇᲈᛱᛵ(false);
                r31.ᲇᲈᛱᛵ(false);
            } else {
                r31.ᛷᲀᛸᛶ(1151276166);
                obj = (ᛱᲀᲀᲈ) r31.ᲀᛵᛵᲁ(ᲈᛳᛸᛷ.ᲈᛵᲇᛶ);
                r31.ᲇᲈᛱᛵ(false);
            }
            Object obj2 = obj;
            Object obj3 = r31.ᛶᛲᲈᲈ();
            Object obj4 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj3 == obj4) {
                float f = ᛲᛵᛷᛲ.ᲈᛵᲇᛶ;
                ᛲᛵᛷᛲ.ᲈᛵᲇᛶ = 1.0f + f;
                r10 = r24;
                obj3 = new ᛱᛷᛴᛷ(r10, f);
                r31.ᲇᛴᲈᲈ(obj3);
            } else {
                r10 = r24;
            }
            ᛱᛷᛴᛷ r12 = (ᛱᛷᛴᛷ) obj3;
            final ᛶᛴᛶᛵ r14 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r25, r31);
            final ᛶᛴᛶᛵ r15 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r26, r31);
            final ᛶᛴᛶᛵ r1 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(Boolean.valueOf(z), r31);
            final ᛶᛴᛶᛵ r5 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(Boolean.valueOf(z2), r31);
            final ᛶᛴᛶᛵ r8 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(null, r31);
            final ᛶᛴᛶᛵ r9 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(null, r31);
            final ᛶᛴᛶᛵ r16 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(null, r31);
            final ᛶᛴᛶᛵ r3 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(null, r31);
            final ᛶᛴᛶᛵ r6 = ᛳᛲᛵᲁ.ᲁᛵᛵᛶ(r30, r31);
            boolean z4 = r31.ᛴᛱᛲᛵ(r12) | r31.ᛴᛱᛲᛵ(r14) | r31.ᛴᛱᛲᛵ(r15) | r31.ᛴᛱᛲᛵ(r1) | r31.ᛴᛱᛲᛵ(r5) | r31.ᛴᛱᛲᛵ(r8) | r31.ᛴᛱᛲᛵ(r9) | r31.ᛴᛱᛲᛵ(r16) | r31.ᛴᛱᛲᛵ(r3) | r31.ᛴᛱᛲᛵ(r6);
            Object obj5 = r31.ᛶᛲᲈᲈ();
            if (z4 || obj5 == obj4) {
                r13 = r12;
                Object obj6 = new ᛷᛲᲁᛶ() { // from class: yyds.ᛱᛳᛲᛳ
                    @Override // yyds.ᛷᛲᲁᛶ
                    public final Object ᲈᛵᲇᛶ() {
                        ᲁᛲᲁᲁ r0 = (ᲁᛲᲁᲁ) r14.getValue();
                        ᛱᛷᛴᛷ r2 = r13;
                        r2.ᲇᛲᛲᛳ.setValue(r0);
                        r2.ᛸᛲᛵᲁ.setValue((ᛶᛱᛳᛵ) r15.getValue());
                        Boolean bool = (Boolean) r1.getValue();
                        bool.getClass();
                        r2.ᲇᛸᛵᛶ.setValue(bool);
                        Boolean bool2 = (Boolean) r5.getValue();
                        bool2.getClass();
                        r2.ᛴᛱᛲᛵ.setValue(bool2);
                        r2.ᛲᛲᛸᲈ.setValue((ᲁᛲᲁᲁ) r8.getValue());
                        r2.ᲁᲈᲁᛶ.setValue((ᛶᛱᛳᛵ) r9.getValue());
                        r2.ᛸᛳᛱᛷ.setValue((ᛶᛴᛶᛵ) r16.getValue());
                        r2.ᲀᛵᛵᲁ.setValue((ᛷᛲᲁᛶ) r3.getValue());
                        r2.ᛷᲈᛸᲀ.setValue((ᛶᲀᲇᲁ) r6.getValue());
                        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                };
                r31.ᲇᛴᲈᲈ(obj6);
                obj5 = obj6;
            } else {
                r13 = r12;
            }
            ᛱᛵᲀᛸ.ᲇᛸᛵᛶ((ᛷᛲᲁᛶ) obj5, r31);
            Object value = r10.getValue();
            boolean z5 = r31.ᲁᲈᲁᛶ(obj2) | r31.ᛴᛱᛲᛵ(r13);
            Object obj7 = r31.ᛶᛲᲈᲈ();
            if (z5 || obj7 == obj4) {
                ᛱᛷᛴᛷ r17 = r13;
                Object obj8 = new ᛶᛵᛱᛶ(r10, obj2, r17, null, (byte) 4);
                r13 = r17;
                r31.ᲇᛴᲈᲈ(obj8);
                obj7 = obj8;
            }
            ᛱᛵᲀᛸ.ᛸᛲᛵᲁ(value, (ᛶᲀᲇᲁ) obj7, r31);
            ᛶᛴᛶᛵ r2 = r13.ᛶᛴᛵᲁ;
            boolean z6 = r31.ᲁᲈᲁᛶ(obj2) | r31.ᛴᛱᛲᛵ(r13);
            Object obj9 = r31.ᛶᛲᲈᲈ();
            if (z6 || obj9 == obj4) {
                obj9 = new ᲁᛱᲀᲈ(obj2, (Object) r13, (byte) 24);
                r31.ᲇᛴᲈᲈ(obj9);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(r2, (ᲀᛸᲁᛱ) obj9, r31);
        } else {
            r31.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r11 = r31.ᛸᛳᛶᲁ();
        if (r11 != null) {
            r11.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ(r24, r25, r26, z, z2, z3, r30, i) { // from class: yyds.ᛷᛵᛳᲇ
                public final /* synthetic */ ᛶᛴᛶᛵ ᛲᛲᛸᲈ;
                public final /* synthetic */ ᛶᲀᲇᲁ ᛶᛲᲁᲀ;
                public final /* synthetic */ boolean ᛷᲈᛸᲀ;
                public final /* synthetic */ ᛶᛱᛳᛵ ᛸᛳᛱᛷ;
                public final /* synthetic */ boolean ᲀᛵᛵᲁ;
                public final /* synthetic */ boolean ᲁᲈᛳᛸ;
                public final /* synthetic */ ᲁᛲᲁᲁ ᲁᲈᲁᛶ;

                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    int i3 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(27655);
                    this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, (ᛶᲁᲀᲁ) obj10, i3);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    @Override // yyds.ᛲᛸᛸᛸ
    public final float ᲇᛲᛲᛳ(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 3.0d));
    }

    public final boolean ᲇᲈᛱᛵ(Object obj, Object obj2) {
        switch (this.ᛴᛱᛲᛵ) {
            case 10:
                return false;
            case 11:
                return obj == obj2;
            default:
                return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, obj2);
        }
    }

    @Override // yyds.ᛷᛸᲁᛲ
    public final ᛵᲇᛳᲀ ᲈᛵᲇᛶ() {
        return ᛶᛲᲁᲀ;
    }

    public /* synthetic */ ᛴᛶᛲᲀ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    public ᛴᛶᛲᲀ(ᛶᲀᲀᲀ r1) {
        this.ᛴᛱᛲᛵ = (byte) 26;
    }
}

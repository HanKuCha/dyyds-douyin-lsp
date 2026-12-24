package yyds;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemes.MainActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛵᲇᛴᲇ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛵᲇᛴᲇ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    /* JADX WARN: Code duplicated, block: B:199:0x0933  */
    /* JADX WARN: Code duplicated, block: B:202:0x093c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v38 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        Context context;
        Method method;
        boolean zBooleanValue;
        Field field;
        long j;
        Object obj;
        Object obj2;
        Class<?> type;
        Object[] enumConstants;
        Object obj3;
        Constructor<?> constructor;
        Object objNewInstance;
        Class<?> cls;
        Field field2;
        final ?? r12;
        Object obj4;
        byte b = this.ᛴᛱᛲᛵ;
        int i = -1;
        byte b2 = 8;
        Object obj5 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Editable text = ((EditText) ((ᲈᲇᛱᲁ) obj5).ᛷᲈᛸᲀ).getText();
                if (text != null) {
                    text.clear();
                }
                break;
            case 1:
                ᛷᛸᛵᛴ r0 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-317909729021952L);
                r0.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15041520209920L);
                ᛷᛸᛵᛴ.ᲇᛸᛶᲈ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[82], str);
                ᛴᛷᲇᲈ.ᛸᛲᛵᲁ((ImageView) obj5);
                ᛵᛲᛴᛵ.ᲈᛵᲇᛶ(ᛵᛲᛴᛵ.ᛶᛴᛵᲁ);
                break;
            case 2:
                ((ᲀᛸᲁᛱ) obj5).ᲁᲈᲁᛶ(view);
                break;
            case 3:
                final View view2 = (View) obj5;
                ᛱᛷᲇᛸ r1 = ᛱᛷᲇᛸ.ᲁᛳᛵᲀ(view2.getContext());
                r1.ᲁᛱᲀᲈ = false;
                r1.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1008931312242688L);
                r1.ᛶᛷᛷᛶ();
                ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
                Activity activity = r1.ᛵᛷᛶ();
                r2.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(activity);
                Context context2 = view2.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1008952787079168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308258937507840L);
                boolean z2 = ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context2);
                Context topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    topActivity = context2;
                }
                boolean z3 = topActivity == context2 || ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(topActivity);
                if (z2 && z3) {
                    context = topActivity;
                    z = false;
                } else {
                    z = false;
                    Toast.makeText(topActivity, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-308293297246208L), 0).show();
                    context = null;
                }
                View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062500, (ViewGroup) null, z);
                int i2 = 1711865959;
                Switch r22 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711865959);
                if (r22 != null) {
                    i2 = 1711866159;
                    Switch r23 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866159);
                    if (r23 != null) {
                        i2 = 1711866160;
                        if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866160)) != null) {
                            i2 = 1711866161;
                            if (ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866161) != null) {
                                i2 = 1711866225;
                                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866225);
                                if (linearLayout != null) {
                                    i2 = 1711866226;
                                    TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866226);
                                    if (textView != null) {
                                        i2 = 1711866227;
                                        View view3 = ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866227);
                                        if (view3 != null) {
                                            i2 = 1711866228;
                                            TextView textView2 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866228);
                                            if (textView2 != null) {
                                                i2 = 1711866229;
                                                LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866229);
                                                if (linearLayout2 != null) {
                                                    i2 = 1711866232;
                                                    TextView textView3 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866232);
                                                    if (textView3 != null) {
                                                        i2 = 1711866233;
                                                        LinearLayout linearLayout3 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866233);
                                                        if (linearLayout3 != null) {
                                                            i2 = 1711866234;
                                                            TextView textView4 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866234);
                                                            if (textView4 != null) {
                                                                i2 = 1711866235;
                                                                LinearLayout linearLayout4 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866235);
                                                                if (linearLayout4 != null) {
                                                                    i2 = 1711866236;
                                                                    if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866236)) != null) {
                                                                        i2 = 1711866237;
                                                                        SeekBar seekBar = (SeekBar) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866237);
                                                                        if (seekBar != null) {
                                                                            i2 = 1711866238;
                                                                            TextView textView5 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866238);
                                                                            if (textView5 != null) {
                                                                                i2 = 1711866239;
                                                                                Switch r35 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866239);
                                                                                if (r35 != null) {
                                                                                    i2 = 1711866240;
                                                                                    EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866240);
                                                                                    if (editText != null) {
                                                                                        i2 = 1711866301;
                                                                                        Switch r37 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866301);
                                                                                        if (r37 != null) {
                                                                                            i2 = 1711866302;
                                                                                            if (((LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866302)) != null) {
                                                                                                i2 = 1711866303;
                                                                                                if (ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866303) != null) {
                                                                                                    i2 = 1711866312;
                                                                                                    Switch r38 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866312);
                                                                                                    if (r38 != null) {
                                                                                                        i2 = 1711866313;
                                                                                                        Switch r39 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866313);
                                                                                                        if (r39 != null) {
                                                                                                            i2 = 1711866314;
                                                                                                            Switch r40 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866314);
                                                                                                            if (r40 != null) {
                                                                                                                i2 = 1711866317;
                                                                                                                Switch r41 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866317);
                                                                                                                if (r41 != null) {
                                                                                                                    i2 = 1711866347;
                                                                                                                    Switch r42 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866347);
                                                                                                                    if (r42 != null) {
                                                                                                                        i2 = 1711866362;
                                                                                                                        Switch r43 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866362);
                                                                                                                        if (r43 != null) {
                                                                                                                            i2 = 1711866465;
                                                                                                                            Switch r44 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866465);
                                                                                                                            if (r44 != null) {
                                                                                                                                i2 = 1711866468;
                                                                                                                                Switch r45 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866468);
                                                                                                                                if (r45 != null) {
                                                                                                                                    i2 = 1711866470;
                                                                                                                                    Switch r46 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866470);
                                                                                                                                    if (r46 != null) {
                                                                                                                                        i2 = 1711866471;
                                                                                                                                        Switch r47 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866471);
                                                                                                                                        if (r47 != null) {
                                                                                                                                            i2 = 1711866472;
                                                                                                                                            Switch r48 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866472);
                                                                                                                                            if (r48 != null) {
                                                                                                                                                i2 = 1711866481;
                                                                                                                                                Switch r49 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866481);
                                                                                                                                                if (r49 != null) {
                                                                                                                                                    i2 = 1711866798;
                                                                                                                                                    TextView textView6 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866798);
                                                                                                                                                    if (textView6 != null) {
                                                                                                                                                        i2 = 1711866800;
                                                                                                                                                        TextView textView7 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866800);
                                                                                                                                                        if (textView7 != null) {
                                                                                                                                                            i2 = 1711866858;
                                                                                                                                                            Switch r52 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866858);
                                                                                                                                                            if (r52 != null) {
                                                                                                                                                                i2 = 1711866981;
                                                                                                                                                                Switch r53 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866981);
                                                                                                                                                                if (r53 != null) {
                                                                                                                                                                    i2 = 1711866999;
                                                                                                                                                                    Switch r54 = (Switch) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866999);
                                                                                                                                                                    if (r54 != null) {
                                                                                                                                                                        i2 = 1711867000;
                                                                                                                                                                        EditText editText2 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867000);
                                                                                                                                                                        if (editText2 != null) {
                                                                                                                                                                            i2 = 1711867001;
                                                                                                                                                                            LinearLayout linearLayout5 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867001);
                                                                                                                                                                            if (linearLayout5 != null) {
                                                                                                                                                                                i2 = 1711867002;
                                                                                                                                                                                EditText editText3 = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867002);
                                                                                                                                                                                if (editText3 != null) {
                                                                                                                                                                                    ᛷᲇᛷᛴ r20 = new ᛷᲇᛷᛴ((LinearLayout) viewInflate, r22, r23, linearLayout, textView, view3, textView2, linearLayout2, textView3, linearLayout3, textView4, linearLayout4, seekBar, textView5, r35, editText, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, textView6, textView7, r52, r53, r54, editText2, linearLayout5, editText3);
                                                                                                                                                                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1009021506555904L);
                                                                                                                                                                                    final long j2 = ᲈᲀᲈᲀ.ᛸᛲᛵᲁ;
                                                                                                                                                                                    r1.ᲇᲀᛴᛸ = new ᛴᛵᛵᛶ(r20, r1, view2, (byte) 2);
                                                                                                                                                                                    r1.ᛶᛷᛷᛶ();
                                                                                                                                                                                    r1.ᲀᛵᛵᲁ = new ᲀᛲᛷᛴ() { // from class: yyds.ᲁᲇᛶ
                                                                                                                                                                                        static {
                                                                                                                                                                                            NativeUtil.classesInit0(83);
                                                                                                                                                                                        }

                                                                                                                                                                                        @Override // yyds.ᲀᛲᛷᛴ
                                                                                                                                                                                        public final native void ᛶᛴᛵᲁ(ᛱᛴᲀᲁ r3);
                                                                                                                                                                                    };
                                                                                                                                                                                    r1.ᛷᲀᛸᛶ(view2.getContext());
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
                ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1428442242879488L).concat(viewInflate.getResources().getResourceName(i2)));
                break;
            case 4:
                ᛵᲇᛳᛷ r3 = ᛵᲇᛳᛷ.ᛲᛲᛸᲈ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (ᛷᛸᛵᛴ.ᛶᛴᛵᛷ()) {
                    r3.getClass();
                    Class<?> superclass = obj5.getClass();
                    while (true) {
                        if (superclass == null || superclass.equals(Object.class)) {
                            method = null;
                        } else {
                            Method[] declaredMethods = superclass.getDeclaredMethods();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197274218106880L);
                            int length = declaredMethods.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    method = declaredMethods[i3];
                                    if (!Modifier.isStatic(method.getModifiers()) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method.getReturnType(), Void.TYPE) && method.getParameterTypes().length == 1) {
                                        Class<?> cls2 = method.getParameterTypes()[0];
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197377297321984L);
                                        Field[] declaredFields = cls2.getDeclaredFields();
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197415952027648L);
                                        int length2 = declaredFields.length;
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 < length2) {
                                                field2 = declaredFields[i4];
                                                if (!Modifier.isStatic(field2.getModifiers()) && field2.getType().isEnum()) {
                                                    Object[] enumConstants2 = field2.getType().getEnumConstants();
                                                    if (enumConstants2 == null) {
                                                        enumConstants2 = new Object[0];
                                                    }
                                                    int length3 = enumConstants2.length;
                                                    int i5 = 0;
                                                    while (true) {
                                                        if (i5 < length3) {
                                                            cls = superclass;
                                                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(enumConstants2[i5].toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197514736275456L))) {
                                                                i5++;
                                                                superclass = cls;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                                i4++;
                                                superclass = superclass;
                                            } else {
                                                cls = superclass;
                                                field2 = null;
                                            }
                                        }
                                        if (field2 != null) {
                                            Constructor<?>[] declaredConstructors = cls2.getDeclaredConstructors();
                                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197531916144640L);
                                            int length4 = declaredConstructors.length;
                                            int i6 = 0;
                                            while (true) {
                                                if (i6 < length4) {
                                                    Class<?>[] parameterTypes = declaredConstructors[i6].getParameterTypes();
                                                    if (parameterTypes.length != 3 || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes[0], field2.getType()) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes[1], String.class) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes[2], String.class)) {
                                                        i6++;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        cls = superclass;
                                    }
                                    i3++;
                                    superclass = cls;
                                } else {
                                    cls = superclass;
                                    method = null;
                                }
                            }
                            if (method == null) {
                                superclass = cls.getSuperclass();
                            }
                        }
                    }
                    if (method != null) {
                        Class<?> cls3 = method.getParameterTypes()[0];
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197175433859072L);
                        Field[] declaredFields2 = cls3.getDeclaredFields();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197656470196224L);
                        int length5 = declaredFields2.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 < length5) {
                                field = declaredFields2[i7];
                                if (!Modifier.isStatic(field.getModifiers()) && field.getType().isEnum()) {
                                    Object[] enumConstants3 = field.getType().getEnumConstants();
                                    if (enumConstants3 == null) {
                                        enumConstants3 = new Object[0];
                                    }
                                    int length6 = enumConstants3.length;
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= length6) {
                                            continue;
                                        } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(enumConstants3[i8].toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197755254444032L))) {
                                            i8++;
                                        }
                                    }
                                }
                                i7++;
                            } else {
                                field = null;
                            }
                        }
                        if (field == null || (type = field.getType()) == null || (enumConstants = type.getEnumConstants()) == null) {
                            j = -940804540993536L;
                        } else {
                            int length7 = enumConstants.length;
                            int i9 = 0;
                            while (true) {
                                if (i9 < length7) {
                                    obj3 = enumConstants[i9];
                                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj3.toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197772434313216L))) {
                                        i9++;
                                    }
                                } else {
                                    obj3 = null;
                                }
                            }
                            if (obj3 != null) {
                                Constructor<?>[] declaredConstructors2 = cls3.getDeclaredConstructors();
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197789614182400L);
                                int length8 = declaredConstructors2.length;
                                int i10 = 0;
                                while (true) {
                                    if (i10 < length8) {
                                        Constructor<?> constructor2 = declaredConstructors2[i10];
                                        Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
                                        j = -940804540993536L;
                                        if (parameterTypes2.length == 3 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes2[0], type) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes2[1], String.class) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes2[2], String.class)) {
                                            constructor = constructor2;
                                        } else {
                                            i10++;
                                        }
                                    } else {
                                        j = -940804540993536L;
                                        constructor = null;
                                    }
                                }
                                if (constructor != null) {
                                    try {
                                        constructor.setAccessible(true);
                                        objNewInstance = constructor.newInstance(obj3, null, null);
                                    } catch (Throwable th) {
                                        objNewInstance = new ᛴᲇᛴᛶ(th);
                                    }
                                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objNewInstance);
                                    if (th2 != null) {
                                        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197914168233984L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th2);
                                    }
                                    obj = objNewInstance instanceof ᛴᲇᛴᛶ ? null : objNewInstance;
                                }
                            } else {
                                j = -940804540993536L;
                            }
                        }
                        if (obj == null) {
                            zBooleanValue = false;
                        } else {
                            try {
                                method.setAccessible(true);
                                method.invoke(obj5, obj);
                                obj2 = Boolean.TRUE;
                            } catch (Throwable th3) {
                                obj2 = new ᛴᲇᛴᛶ(th3);
                            }
                            Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                            if (th4 != null) {
                                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1197214088564736L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th4);
                            }
                            Boolean bool = Boolean.FALSE;
                            if (obj2 instanceof ᛴᲇᛴᛶ) {
                                obj2 = bool;
                            }
                            zBooleanValue = ((Boolean) obj2).booleanValue();
                        }
                    } else {
                        zBooleanValue = false;
                    }
                    if (!zBooleanValue) {
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1198055902154752L);
                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str4, -940568317792256L) != 0) {
                            int length9 = str4.length();
                            int i11 = 0;
                            while (i11 < length9) {
                                int i12 = i11 + 2000;
                                if (i12 > length9) {
                                    i12 = length9;
                                }
                                String strSubstring = str4.substring(i11, i12);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                i11 = i12;
                            }
                        }
                    }
                }
                break;
            case 5:
                ᲇᛷᛲᲇ r10 = (ᲇᛷᛲᲇ) obj5;
                boolean z4 = r10.ᲁᛵᛵᛶ;
                r10.ᲁᛵᛵᛶ = !z4;
                r10.ᲈᛴᛱᲇ.setVisibility(!z4 ? 0 : 8);
                r10.ᛶᛱᛳᛸ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(r10.ᲁᛵᛵᛶ ? -1333991617073152L : -1334004501975040L));
                break;
            case 6:
                Collection collectionValues = ((LinkedHashMap) obj5).values();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76158904832000L);
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((EditText) it.next()).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-76236214243328L));
                }
                break;
            case 7:
                ((ᛸᲇᛴᲁ) obj5).ᛸᛴᲈᛳ.toggle();
                break;
            case 8:
                ((ᲇᲀᲇᛶ) obj5).dismiss();
                break;
            case 9:
                MainActivity mainActivity = (MainActivity) obj5;
                View view4 = mainActivity.ᛲᲀᛳᛶ;
                if (view4 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-415568695398400L);
                    view4 = null;
                }
                byte b3 = 4;
                view4.animate().scaleX(0.82f).scaleY(0.82f).setDuration(100L).withEndAction(new ᛸᲈ(mainActivity, b3)).start();
                AlertDialog alertDialogCreate = new AlertDialog.Builder(mainActivity).create();
                ᛷᲀᛶᲇ r4 = mainActivity.ᲁᛵᛵᛶ;
                ᲇᲇᛱᛱ r8 = new ᲇᲇᛱᛱ();
                LinearLayout linearLayout6 = new LinearLayout(mainActivity);
                linearLayout6.setOrientation(1);
                linearLayout6.setPadding(mainActivity.ᛲᛴᲁᛷ(20), mainActivity.ᛲᛴᲁᛷ(18), mainActivity.ᛲᛴᲁᛷ(20), mainActivity.ᛲᛴᲁᛷ(16));
                TextView textView8 = new TextView(mainActivity);
                textView8.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414348924686336L));
                textView8.setTextSize(18.0f);
                Typeface typeface = Typeface.DEFAULT_BOLD;
                textView8.setTypeface(typeface);
                textView8.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669495));
                linearLayout6.addView(textView8);
                TextView textView9 = new TextView(mainActivity);
                textView9.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414370399522816L));
                textView9.setTextSize(12.0f);
                textView9.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669509));
                textView9.setPadding(0, mainActivity.ᛲᛴᲁᛷ(4), 0, 0);
                linearLayout6.addView(textView9);
                ArrayList arrayList = new ArrayList();
                TextView textView10 = new TextView(mainActivity);
                textView10.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-414452003901440L));
                textView10.setTextSize(14.0f);
                textView10.setTypeface(typeface);
                textView10.setGravity(17);
                textView10.setTextColor(MainActivity.ᛲᲀᛳᛶ(mainActivity));
                textView10.setPadding(0, mainActivity.ᛲᛴᲁᛷ(12), 0, mainActivity.ᛲᛴᲁᛷ(12));
                textView10.setMinimumHeight(mainActivity.ᛲᛴᲁᛷ(48));
                textView10.setBackground(mainActivity.ᛷᲈᛸᲀ());
                LinearLayout linearLayout7 = new LinearLayout(mainActivity);
                linearLayout7.setOrientation(1);
                int i13 = 12;
                for (ᛷᲀᛶᲇ r14 : MainActivity.ᛴᛸᲁᛷ) {
                    ᛶᛱᲇᲇ r5 = new ᛶᛱᲇᲇ(mainActivity, arrayList, textView10, b3);
                    LinearLayout linearLayout8 = new LinearLayout(mainActivity);
                    linearLayout8.setOrientation(0);
                    linearLayout8.setGravity(16);
                    linearLayout8.setPadding(mainActivity.ᛲᛴᲁᛷ(10), mainActivity.ᛲᛴᲁᛷ(10), mainActivity.ᛲᛴᲁᛷ(i13), mainActivity.ᛲᛴᲁᛷ(10));
                    linearLayout8.setClickable(true);
                    linearLayout8.setFocusable(true);
                    int i14 = mainActivity.ᛸᛳᛱᛷ(1711669323);
                    FrameLayout frameLayout = new FrameLayout(mainActivity);
                    frameLayout.setLayoutParams(new ViewGroup.LayoutParams(mainActivity.ᛲᛴᲁᛷ(52), mainActivity.ᛲᛴᲁᛷ(52)));
                    frameLayout.setClipChildren(false);
                    View view5 = new View(frameLayout.getContext());
                    AlertDialog alertDialog = alertDialogCreate;
                    ᛷᲀᛶᲇ r34 = r4;
                    view5.setBackground(MainActivity.ᛶᲈᛸ(r14.ᲇᛸᛵᛶ, mainActivity.ᛵᛷᛶ(12), null, 0));
                    view5.setAlpha(0.85f);
                    view5.setRotation(-6.0f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(38), mainActivity.ᛲᛴᲁᛷ(38));
                    layoutParams.leftMargin = mainActivity.ᛲᛴᲁᛷ(8);
                    layoutParams.topMargin = mainActivity.ᛲᛴᲁᛷ(9);
                    view5.setLayoutParams(layoutParams);
                    frameLayout.addView(view5);
                    View view6 = new View(frameLayout.getContext());
                    GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
                    int i15 = r14.ᛸᛲᛵᲁ;
                    GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{i15, MainActivity.ᛸᛲᛵᲁ(0.45f, i15, -1)});
                    gradientDrawable.setCornerRadius(mainActivity.ᛵᛷᛶ(12));
                    view6.setBackground(gradientDrawable);
                    view6.setLayoutParams(new FrameLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(38), mainActivity.ᛲᛴᲁᛷ(38)));
                    frameLayout.addView(view6);
                    View view7 = new View(frameLayout.getContext());
                    GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{MainActivity.ᛸᛲᛵᲁ(0.25f, i15, i14), i14});
                    gradientDrawable2.setCornerRadius(mainActivity.ᛵᛷᛶ(11));
                    view7.setBackground(gradientDrawable2);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(36), mainActivity.ᛲᛴᲁᛷ(36));
                    layoutParams2.leftMargin = mainActivity.ᛲᛴᲁᛷ(1);
                    layoutParams2.topMargin = mainActivity.ᛲᛴᲁᛷ(1);
                    view7.setLayoutParams(layoutParams2);
                    frameLayout.addView(view7);
                    View view8 = new View(frameLayout.getContext());
                    GradientDrawable gradientDrawable3 = new GradientDrawable(orientation, new int[]{i15, MainActivity.ᛸᛲᛵᲁ(0.4f, i15, -1)});
                    gradientDrawable3.setShape(1);
                    view8.setBackground(gradientDrawable3);
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(14), mainActivity.ᛲᛴᲁᛷ(14));
                    i13 = 12;
                    layoutParams3.leftMargin = mainActivity.ᛲᛴᲁᛷ(12);
                    layoutParams3.topMargin = mainActivity.ᛲᛴᲁᛷ(12);
                    view8.setLayoutParams(layoutParams3);
                    frameLayout.addView(view8);
                    linearLayout8.addView(frameLayout);
                    LinearLayout linearLayout9 = new LinearLayout(mainActivity);
                    linearLayout9.setOrientation(1);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams4.leftMargin = mainActivity.ᛲᛴᲁᛷ(12);
                    linearLayout9.setLayoutParams(layoutParams4);
                    TextView textView11 = new TextView(mainActivity);
                    textView11.setText(r14.ᲈᛵᲇᛶ);
                    textView11.setTextSize(15.0f);
                    Typeface typeface2 = Typeface.DEFAULT_BOLD;
                    textView11.setTypeface(typeface2);
                    textView11.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669495));
                    linearLayout9.addView(textView11);
                    TextView textView12 = new TextView(mainActivity);
                    textView12.setText(r14.ᲇᛲᛲᛳ);
                    textView12.setTextSize(11.0f);
                    textView12.setTextColor(mainActivity.ᛸᛳᛱᛷ(1711669509));
                    textView12.setPadding(0, mainActivity.ᛲᛴᲁᛷ(2), 0, 0);
                    linearLayout9.addView(textView12);
                    linearLayout8.addView(linearLayout9);
                    TextView textView13 = new TextView(mainActivity);
                    textView13.setTextSize(13.0f);
                    textView13.setTypeface(typeface2);
                    textView13.setGravity(17);
                    textView13.setLayoutParams(new LinearLayout.LayoutParams(mainActivity.ᛲᛴᲁᛷ(24), mainActivity.ᛲᛴᲁᛷ(24)));
                    linearLayout8.addView(textView13);
                    ᛸᛴᛴᲈ r6 = new ᛸᛴᛴᲈ(linearLayout8, textView13, r14);
                    mainActivity.ᲁᛱᲀᲈ(r6);
                    linearLayout8.setOnClickListener(new ᲈᛶᛱᛳ((Object) r5, (Object) r14, (Object) linearLayout8, (byte) 11));
                    arrayList.add(r6);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams5.bottomMargin = mainActivity.ᛲᛴᲁᛷ(10);
                    linearLayout7.addView(r6.ᛶᛴᛵᲁ, layoutParams5);
                    i = -1;
                    r4 = r34;
                    alertDialogCreate = alertDialog;
                    r8 = r8;
                    b3 = 4;
                }
                AlertDialog alertDialog2 = alertDialogCreate;
                ᲇᲇᛱᛱ r36 = r8;
                int i16 = i;
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(i16, -2);
                layoutParams6.topMargin = mainActivity.ᛲᛴᲁᛷ(16);
                linearLayout6.addView(linearLayout7, layoutParams6);
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(i16, -2);
                layoutParams7.topMargin = mainActivity.ᛲᛴᲁᛷ(4);
                linearLayout6.addView(textView10, layoutParams7);
                textView10.setOnClickListener(new ᲈᛶᛱᛳ((Object) r36, (Object) mainActivity, (Object) alertDialog2, (byte) 10));
                alertDialog2.setOnShowListener(new ᛴᛸᛳᛵ(alertDialog2, (byte) 3));
                alertDialog2.setOnDismissListener(new ᛴᛳᛸᛴ(alertDialog2, r36, mainActivity, r4));
                alertDialog2.setView(linearLayout6);
                alertDialog2.show();
                Window window = alertDialog2.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(MainActivity.ᛶᲈᛸ(mainActivity.ᛸᛳᛱᛷ(1711669323), mainActivity.ᛵᛷᛶ(24), null, 0));
                }
                linearLayout6.setAlpha(0.0f);
                linearLayout6.setTranslationY(mainActivity.ᛵᛷᛶ(36));
                linearLayout6.animate().alpha(1.0f).translationY(0.0f).setDuration(280L).setInterpolator(new OvershootInterpolator(0.7f)).start();
                int childCount = linearLayout7.getChildCount();
                for (int i17 = 0; i17 < childCount; i17++) {
                    View childAt = linearLayout7.getChildAt(i17);
                    childAt.setAlpha(0.0f);
                    childAt.setTranslationX(mainActivity.ᛵᛷᛶ(42));
                    childAt.animate().alpha(1.0f).translationX(0.0f).setStartDelay((((long) i17) * 60) + 140).setDuration(320L).setInterpolator(new OvershootInterpolator(0.8f)).start();
                }
                break;
            case 10:
                ((ᛴᛲᛱ) obj5).ᛸᛲᛵᲁ.ᲈᛵᲇᛶ();
                break;
            case 11:
                ᛳᛱᛳᛲ r11 = (ᛳᛱᛳᛲ) obj5;
                if (r11.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ) {
                    r11.dismiss();
                }
                break;
            case 12:
                ᛱᲇᛵ r7 = ᛱᲇᛵ.ᛲᛲᛸᲈ;
                Context context3 = view.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064392224935936L);
                r7.ᛲᛲᛸᲈ(context3, (String) obj5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1064460944412672L));
                break;
            case 13:
                Context context4 = ((ViewGroup) obj5).getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1065143844212736L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356830722658304L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context4);
                ᛶᲀᛸᲁ.ᛲᛲᛸᲈ.getClass();
                ᲁᲇᲁᛷ r9 = ᛶᲀᛸᲁ.ᛶᛲᲈᲈ(null);
                ᛶᛷᛳᲀ r13 = (r9 == null || (obj4 = r9.ᛶᛴᛵᲁ.get()) == null) ? null : ᛶᲀᛸᲁ.ᛶᛱᛸᛲ(obj4, false);
                if (r13 == null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356865082396672L));
                } else {
                    View viewInflate2 = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context4).inflate(1712062553, (ViewGroup) null, false);
                    int i18 = 1711866102;
                    Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866102);
                    if (button != null) {
                        i18 = 1711866124;
                        Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866124);
                        if (button2 != null) {
                            i18 = 1711866125;
                            Button button3 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866125);
                            if (button3 != null) {
                                i18 = 1711866150;
                                Button button4 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866150);
                                if (button4 != null) {
                                    i18 = 1711866568;
                                    ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866568);
                                    if (imageView != null) {
                                        i18 = 1711866856;
                                        CustomRecyclerView customRecyclerView = (CustomRecyclerView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711866856);
                                        if (customRecyclerView != null) {
                                            i18 = 1711867329;
                                            TextView textView14 = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate2, 1711867329);
                                            if (textView14 != null) {
                                                LinearLayout linearLayout10 = (LinearLayout) viewInflate2;
                                                ᛲᛷᛷᲈ r24 = new ᛲᛷᛷᲈ(linearLayout10, button, button2, button3, button4, imageView, customRecyclerView, textView14);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-356925211938816L);
                                                final ᲀᛱᛷ r15 = new ᲀᛱᛷ(new ᲁᲈᛳᛸ(r24, b2));
                                                customRecyclerView.setLayoutManager(new GridLayoutManager(3));
                                                customRecyclerView.setAdapter(r15);
                                                customRecyclerView.setHasFixedSize(true);
                                                ᛶᲀᛳᛲ r16 = new ᛶᲀᛳᛲ();
                                                r16.ᛴᛱᛲᛵ = r13;
                                                ᲇᲇᛱᛱ r17 = new ᲇᲇᛱᛱ();
                                                ᛴᛸᛳᛶ.ᛸᛴᲈᛳ(r16, r15, r24, r17, r13);
                                                Dialog dialog = new Dialog(context4, R.style.Theme.Translucent.NoTitleBar);
                                                dialog.setContentView(linearLayout10);
                                                Window window2 = dialog.getWindow();
                                                if (window2 != null) {
                                                    window2.setBackgroundDrawableResource(R.color.transparent);
                                                    window2.setGravity(80);
                                                    window2.setLayout(-1, (int) (((double) context4.getResources().getDisplayMetrics().heightPixels) * 0.88d));
                                                    window2.setWindowAnimations(R.style.Animation.InputMethod);
                                                    r12 = 1;
                                                } else {
                                                    r12 = 1;
                                                }
                                                dialog.setCancelable(r12);
                                                dialog.setCanceledOnTouchOutside(r12);
                                                dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: yyds.ᲀᛳᛵᲀ
                                                    static {
                                                        NativeUtil.classesInit0(291);
                                                    }

                                                    @Override // android.content.DialogInterface.OnDismissListener
                                                    public final native void onDismiss(DialogInterface dialogInterface);
                                                });
                                                imageView.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 16));
                                                final byte b4 = 0;
                                                button4.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲀᲈᲈᛸ
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view9) {
                                                        switch (b4) {
                                                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                                ᲀᛱᛷ r18 = r15;
                                                                LinkedHashSet linkedHashSet = r18.ᛸᛲᛵᲁ;
                                                                ArrayList arrayList2 = r18.ᲇᛲᛲᛳ;
                                                                ArrayList arrayList3 = new ArrayList();
                                                                for (Object obj6 : arrayList2) {
                                                                    if (r18.ᲁᲈᲁᛶ((Aweme) obj6)) {
                                                                        arrayList3.add(obj6);
                                                                    }
                                                                }
                                                                HashSet hashSet = new HashSet();
                                                                Iterator it2 = arrayList3.iterator();
                                                                while (it2.hasNext()) {
                                                                    hashSet.add(ᲀᛱᛷ.ᲀᛵᛵᲁ((Aweme) it2.next()));
                                                                }
                                                                if (hashSet.isEmpty() || !linkedHashSet.containsAll(hashSet)) {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    for (Object obj7 : arrayList2) {
                                                                        if (r18.ᲁᲈᲁᛶ((Aweme) obj7)) {
                                                                            arrayList4.add(obj7);
                                                                        }
                                                                    }
                                                                    Iterator it3 = arrayList4.iterator();
                                                                    while (it3.hasNext()) {
                                                                        linkedHashSet.add(ᲀᛱᛷ.ᲀᛵᛵᲁ((Aweme) it3.next()));
                                                                    }
                                                                } else {
                                                                    linkedHashSet.clear();
                                                                }
                                                                r18.ᲇᛲᛲᛳ();
                                                                r18.ᛸᛳᛱᛷ();
                                                                break;
                                                            default:
                                                                ᲀᛱᛷ r19 = r15;
                                                                Set set = ᲇᛸᛴᲇ.ᲀᛷᛲᲈ(new ᛶᲁᛵᛷ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ(r19.ᲇᛲᛲᛳ, (byte) 1), new ᛶᛴᛱᛳ(1, r19, ᲀᛱᛷ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96482690076672L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96534229684224L), 0, (byte) 5)), new ᛶᛴᛱᛳ(1, r19, ᲀᛱᛷ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-309521657892864L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-309551722663936L), 0, (byte) 6)));
                                                                LinkedHashSet linkedHashSet2 = r19.ᛸᛲᛵᲁ;
                                                                Set set2 = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(linkedHashSet2);
                                                                linkedHashSet2.clear();
                                                                ArrayList arrayList5 = new ArrayList();
                                                                for (Object obj8 : set) {
                                                                    if (!set2.contains((String) obj8)) {
                                                                        arrayList5.add(obj8);
                                                                    }
                                                                }
                                                                linkedHashSet2.addAll(arrayList5);
                                                                r19.ᲇᛲᛲᛳ();
                                                                r19.ᛸᛳᛱᛷ();
                                                                break;
                                                        }
                                                    }
                                                });
                                                button2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲀᲈᲈᛸ
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view9) {
                                                        switch (r12) {
                                                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                                ᲀᛱᛷ r18 = r15;
                                                                LinkedHashSet linkedHashSet = r18.ᛸᛲᛵᲁ;
                                                                ArrayList arrayList2 = r18.ᲇᛲᛲᛳ;
                                                                ArrayList arrayList3 = new ArrayList();
                                                                for (Object obj6 : arrayList2) {
                                                                    if (r18.ᲁᲈᲁᛶ((Aweme) obj6)) {
                                                                        arrayList3.add(obj6);
                                                                    }
                                                                }
                                                                HashSet hashSet = new HashSet();
                                                                Iterator it2 = arrayList3.iterator();
                                                                while (it2.hasNext()) {
                                                                    hashSet.add(ᲀᛱᛷ.ᲀᛵᛵᲁ((Aweme) it2.next()));
                                                                }
                                                                if (hashSet.isEmpty() || !linkedHashSet.containsAll(hashSet)) {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    for (Object obj7 : arrayList2) {
                                                                        if (r18.ᲁᲈᲁᛶ((Aweme) obj7)) {
                                                                            arrayList4.add(obj7);
                                                                        }
                                                                    }
                                                                    Iterator it3 = arrayList4.iterator();
                                                                    while (it3.hasNext()) {
                                                                        linkedHashSet.add(ᲀᛱᛷ.ᲀᛵᛵᲁ((Aweme) it3.next()));
                                                                    }
                                                                } else {
                                                                    linkedHashSet.clear();
                                                                }
                                                                r18.ᲇᛲᛲᛳ();
                                                                r18.ᛸᛳᛱᛷ();
                                                                break;
                                                            default:
                                                                ᲀᛱᛷ r19 = r15;
                                                                Set set = ᲇᛸᛴᲇ.ᲀᛷᛲᲈ(new ᛶᲁᛵᛷ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ(r19.ᲇᛲᛲᛳ, (byte) 1), new ᛶᛴᛱᛳ(1, r19, ᲀᛱᛷ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96482690076672L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96534229684224L), 0, (byte) 5)), new ᛶᛴᛱᛳ(1, r19, ᲀᛱᛷ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-309521657892864L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-309551722663936L), 0, (byte) 6)));
                                                                LinkedHashSet linkedHashSet2 = r19.ᛸᛲᛵᲁ;
                                                                Set set2 = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(linkedHashSet2);
                                                                linkedHashSet2.clear();
                                                                ArrayList arrayList5 = new ArrayList();
                                                                for (Object obj8 : set) {
                                                                    if (!set2.contains((String) obj8)) {
                                                                        arrayList5.add(obj8);
                                                                    }
                                                                }
                                                                linkedHashSet2.addAll(arrayList5);
                                                                r19.ᲇᛲᛲᛳ();
                                                                r19.ᛸᛳᛱᛷ();
                                                                break;
                                                        }
                                                    }
                                                });
                                                button3.setOnClickListener(new ᛲᲈᲁᛷ(r17, r16, r15, r24, (byte) 16, false));
                                                button.setOnClickListener(new ᲈᛶᛱᛳ((Object) r15, (Object) dialog, context4, (byte) 13));
                                                dialog.show();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1440219043205120L).concat(viewInflate2.getResources().getResourceName(i18)));
                }
                break;
            case 14:
                ((ᛷᛳᛳᲀ) obj5).ᛶᛴᛵᲁ();
                break;
            case 15:
                ᛱᛱᛵᛵ r18 = (ᛱᛱᛵᛵ) obj5;
                boolean z5 = ᛶᲀᛸᲁ.ᲁᛵᲀᛵ;
                ᛶᲀᛸᲁ r19 = ᛶᲀᛸᲁ.ᛲᛲᛸᲈ;
                if (z5) {
                    ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r19, null, 2);
                } else {
                    r19.getClass();
                    r19.ᛸᲁᲈᲀ(r18, ᛶᲀᛸᲁ.ᛶᛲᲈᲈ(null));
                }
                break;
            case 16:
                Context context5 = view.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-117369116037120L);
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-117437835513856L);
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-117472195252224L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                ᛸᲁᲇᛱ.ᛳᲈᲁᛲ(context5, str5, str6, (Set) ᛷᛸᛵᛴ.ᲇᛳᛸᛱ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[47]), new ᛴᲈᛶᲈ((TextView) obj5, (byte) 1));
                break;
            case 17:
                ((ᛵᛶᲈᛷ) obj5).ᲈᛵᲇᛶ();
                break;
            default:
                ᛱᛱᛴᲇ r110 = (ᛱᛱᛴᲇ) obj5;
                String str7 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r110.ᲀᛵᛵᲁ);
                String str8 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r110.ᲁᲈᛳᛸ);
                String str9 = ᲁᛲᲀᛸ.ᲇᛸᛵᛶ(r110.ᛲᛲᛸᲈ);
                if (str7.length() == 0 || str8.length() == 0 || str9.length() == 0) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-345195656253440L));
                } else {
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᛸᛶᛸ(str7, str8, str9, null, (byte) 0));
                }
                break;
        }
    }
}

package yyds;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.kongzue.dialogx.util.DialogXFloatingWindowActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛴᲀᲁ implements ᛴᛶᛲᛲ {
    public static HashMap ᛲᲀᛳᛶ;
    public static CopyOnWriteArrayList ᛳᲈᲁᛲ;
    public static Thread ᛶᛱᛳᛸ;
    public static WeakReference ᲁᛵᛵᛶ;
    public static WeakReference ᲇᲈᛷᲈ;
    public WeakReference ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public WeakReference ᛴᛱᛲᛵ;
    public boolean ᛵᲇᛴᲇ;
    public Context ᛶᛲᲁᲀ;
    public final boolean ᛷᲈᛸᲀ;
    public long ᛸᛳᛶᲁ;
    public ᲀᛲᛷᛴ ᲀᛵᛵᲁ;
    public final long ᲁᛵᲀᛵ;
    public WeakReference ᲁᲈᲁᛶ;
    public final int ᛸᛴᲈᛳ = ᛱᲇᲇᲈ.ᲁᲈᛳᛸ;
    public final ᲀᲇᛷᛶ ᛸᛳᛱᛷ = new ᲀᲇᛷᛶ(this);
    public final int[] ᲁᲈᛳᛸ = new int[2];
    public final int[] ᲈᛶᛱᛳ = new int[4];
    public boolean ᲁᛱᲇᛳ = true;
    public final ᲁᛳᲀᛸ ᲇᲈᛱᛵ = ᛱᲇᲇᲈ.ᲈᛵᲇᛶ;
    public int ᲈᛴᛱᲇ = ᛱᲇᲇᲈ.ᛷᲈᛸᲀ;
    public final boolean ᛵᛷᛶ = true;

    public ᛱᛴᲀᲁ() {
        this.ᛷᲈᛸᲀ = true;
        this.ᛸᛳᛶᲁ = -1L;
        this.ᲁᛵᲀᛵ = -1L;
        this.ᛸᛳᛶᲁ = -1L;
        this.ᲁᛵᲀᛵ = -1L;
        this.ᛷᲈᛸᲀ = ᛱᲇᲇᲈ.ᲀᛵᛵᲁ;
    }

    public static void ᛵᛱᛲᛴ(View view) {
        ᛱᛴᲀᲁ r0;
        if (view == null || (r0 = (ᛱᛴᲀᲁ) view.getTag()) == null) {
            return;
        }
        byte b = 0;
        if (r0.ᛲᛴᲁᛷ) {
            if (r0.ᛲᛴᲁᛷ() != null) {
                r0.ᛲᛴᲁᛷ().setVisibility(0);
                return;
            } else {
                ᲀᛵᛵᲁ(((ᛱᛴᲀᲁ) view.getTag()).ᛲᛲᛸᲈ().concat("已处于显示状态，请勿重复执行 show() 指令。"));
                return;
            }
        }
        r0.ᛲᛲᛸᲈ = new WeakReference(view);
        StringBuilder sb = new StringBuilder(r0.ᛲᛲᛸᲈ());
        sb.append(".show on ");
        sb.append(r0.ᛳᲈᲁᛲ() ? r0.ᛵᛷᛶ() : "window");
        ᲇᲀᛴᛸ(sb.toString());
        CopyOnWriteArrayList copyOnWriteArrayList = ᛳᲈᲁᛲ;
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            ᛳᲈᲁᛲ = copyOnWriteArrayList;
        }
        copyOnWriteArrayList.add(r0);
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r0.ᛸᛴᲈᛳ);
        if (i == 1) {
            ᲁᛱᛶᛷ.ᲇᛵᲀᛷ(r0.ᛵᛷᛶ(), view);
            return;
        }
        if (i == 2) {
            ᲇᛴᛲᛷ r1 = new ᲇᛴᛲᛷ(r0, view);
            if (r0.ᛵᛷᛶ() instanceof AppCompatActivity) {
                throw null;
            }
            WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
            Log.e(">>>", "DialogX.DialogFragment 模式无法支持非 AppCompatActivity 启动。");
            r0.ᲁᲈᲁᛶ = new WeakReference(r1);
            return;
        }
        if (i != 3) {
            if (r0.ᲈᛶᛱᛳ() != null) {
                ᛶᲈᛸ(new ᛷᛴᲈᛷ(view, r0, b));
                return;
            }
            return;
        }
        HashMap map = ᛲᲀᛳᛶ;
        if (map == null) {
            map = new HashMap();
            ᛲᲀᛳᛶ = map;
        }
        map.put(r0.ᛲᛲᛸᲈ(), new ᛶᲀᲇᛶ((byte) 19));
        WeakReference weakReference2 = DialogXFloatingWindowActivity.ᲁᲈᲁᛶ;
        if ((weakReference2 == null ? null : (DialogXFloatingWindowActivity) weakReference2.get()) != null) {
            r0.ᛵᛷᛶ().hashCode();
            throw null;
        }
        Intent intent = new Intent(ᛸᛳᛶᲁ(), (Class<?>) DialogXFloatingWindowActivity.class);
        if (r0.ᛵᛷᛶ() == null) {
            intent.addFlags(268435456);
        }
        intent.putExtra("dialogXKey", r0.ᛲᛲᛸᲈ());
        intent.putExtra("fromActivityUiStatus", (r0.ᛵᛷᛶ() == null || ᲁᛱᲇᛳ(r0.ᛵᛷᛶ()) == null) ? 0 : ᲁᛱᲇᛳ(r0.ᛵᛷᛶ()).getSystemUiVisibility());
        intent.putExtra("from", ᛸᛳᛶᲁ().hashCode());
        ᛸᛳᛶᲁ().startActivity(intent);
        if (r0.ᛵᛷᛶ() != null) {
            r0.ᛵᛷᛶ().overridePendingTransition(0, 0);
        }
    }

    public static void ᛵᛸᛵᛴ(long j, Runnable runnable) {
        if (j < 0) {
            return;
        }
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        ᲇᲈᛱᛵ().postDelayed(runnable, j);
    }

    public static Activity ᛵᲇᛴᲇ() {
        WeakReference weakReference = ᲇᲈᛷᲈ;
        if (weakReference != null && weakReference.get() != null) {
            return (Activity) ᲇᲈᛷᲈ.get();
        }
        ᛶᛱᛳᛸ(null);
        WeakReference weakReference2 = ᲇᲈᛷᲈ;
        if (weakReference2 != null && weakReference2.get() != null) {
            return (Activity) ᲇᲈᛷᲈ.get();
        }
        Activity activity = ᛶᲁᛸᛵ.ᲈᛵᲇᛶ();
        ᛶᛱᛳᛸ(activity);
        return activity;
    }

    public static void ᛶᛱᛳᛸ(Context context) {
        if (context == null) {
            context = ᛶᲁᛸᛵ.ᲈᛵᲇᛶ();
        }
        if (context instanceof Activity) {
            ᲇᲈᛷᲈ((Activity) context);
        }
        ᛶᲁᛸᛵ.ᲇᛲᛲᛳ(context, new ᛴᛶᛲᲀ((byte) 19));
    }

    public static void ᛶᛲᲈᲈ(TextView textView, CharSequence charSequence) {
        if (textView == null) {
            return;
        }
        if (ᲁᛵᛵᛶ(charSequence)) {
            textView.setVisibility(8);
            textView.setText("");
        } else {
            textView.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    public static void ᛶᲈᛸ(Runnable runnable) {
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        Thread thread = ᛶᛱᛳᛸ;
        if (thread == null) {
            thread = Looper.getMainLooper().getThread();
            ᛶᛱᛳᛸ = thread;
        }
        if (thread != null) {
            Thread threadCurrentThread = Thread.currentThread();
            Thread thread2 = ᛶᛱᛳᛸ;
            if (thread2 == null) {
                thread2 = Looper.getMainLooper().getThread();
                ᛶᛱᛳᛸ = thread2;
            }
            if (threadCurrentThread == thread2) {
                runnable.run();
                return;
            }
        }
        ᲇᲈᛱᛵ().post(runnable);
    }

    public static void ᛷᲀᛴᛱ(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        WeakReference weakReference = ᲇᲈᛷᲈ;
        if (weakReference == null || weakReference.get() == null || ᛶᲁᛸᛵ.ᛶᛴᛵᲁ() == null) {
            ᛶᛱᛳᛸ(activity.getApplicationContext());
        }
        ᛱᛴᲀᲁ r0 = (ᛱᛴᲀᲁ) view.getTag();
        if (r0 != null) {
            r0.ᛴᛱᛲᛵ = new WeakReference(activity);
            byte b = 0;
            if (r0.ᛲᛴᲁᛷ() != null) {
                r0.ᛲᛴᲁᛷ().setVisibility(0);
            }
            if (r0.ᛲᛴᲁᛷ) {
                ᲀᛵᛵᲁ(((ᛱᛴᲀᲁ) view.getTag()).ᛲᛲᛸᲈ().concat("已处于显示状态，请勿重复执行 show() 指令。"));
                return;
            }
            if (activity.isDestroyed()) {
                ᲀᛵᛵᲁ(((ᛱᛴᲀᲁ) view.getTag()).ᛲᛲᛸᲈ().concat(".show ERROR: activity is Destroyed."));
                return;
            }
            r0.ᛲᛲᛸᲈ = new WeakReference(view);
            ᲇᲀᛴᛸ(r0 + ".show on " + activity);
            CopyOnWriteArrayList copyOnWriteArrayList = ᛳᲈᲁᛲ;
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                ᛳᲈᲁᛲ = copyOnWriteArrayList;
            }
            copyOnWriteArrayList.add(r0);
            int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r0.ᛸᛴᲈᛳ);
            if (i == 1) {
                ᲁᛱᛶᛷ.ᲇᛵᲀᛷ(activity, view);
                return;
            }
            if (i == 2) {
                ᲇᛴᛲᛷ r1 = new ᲇᛴᛲᛷ(r0, view);
                if (activity instanceof AppCompatActivity) {
                    throw null;
                }
                WeakReference weakReference2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
                Log.e(">>>", "DialogX.DialogFragment 模式无法支持非 AppCompatActivity 启动。");
                r0.ᲁᲈᲁᛶ = new WeakReference(r1);
                return;
            }
            if (i != 3) {
                FrameLayout frameLayout = ᲁᛱᲇᛳ(activity);
                if (frameLayout != null) {
                    ᛶᲈᛸ(new ᲇᛸᛳᛵ(view, r0, frameLayout, b));
                    return;
                }
                return;
            }
            HashMap map = ᛲᲀᛳᛶ;
            if (map == null) {
                map = new HashMap();
                ᛲᲀᛳᛶ = map;
            }
            map.put(r0.ᛲᛲᛸᲈ(), new ᛴᛳᛳᛵ((byte) 19));
            WeakReference weakReference3 = DialogXFloatingWindowActivity.ᲁᲈᲁᛶ;
            if ((weakReference3 == null ? null : (DialogXFloatingWindowActivity) weakReference3.get()) != null) {
                activity.hashCode();
                throw null;
            }
            Intent intent = new Intent(activity, (Class<?>) DialogXFloatingWindowActivity.class);
            intent.putExtra("dialogXKey", r0.ᛲᛲᛸᲈ());
            intent.putExtra("from", activity.hashCode());
            intent.putExtra("fromActivityUiStatus", ᲁᛱᲇᛳ(activity) == null ? 0 : ᲁᛱᲇᛳ(activity).getSystemUiVisibility());
            activity.startActivity(intent);
            activity.overridePendingTransition(0, 0);
        }
    }

    public static ArrayList ᛷᲈᛸᲀ(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                ArrayList arrayList2 = ᛷᲈᛸᲀ(viewGroup.getChildAt(i));
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static void ᛸᛳᛱᛷ(View view) {
        if (view != null) {
            ᛱᛴᲀᲁ r0 = (ᛱᛴᲀᲁ) view.getTag();
            ᲇᲀᛴᛸ(r0.ᛲᛲᛸᲈ().concat(".dismiss"));
            CopyOnWriteArrayList copyOnWriteArrayList = ᛳᲈᲁᛲ;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(r0);
            }
            WeakReference weakReference = r0.ᛲᛲᛸᲈ;
            if (weakReference != null) {
                weakReference.clear();
            }
            ᲀᛲᛷᛴ r1 = r0.ᲀᛵᛵᲁ;
            if (r1 != null) {
                r1.ᛶᛴᛵᲁ(r0);
            }
            int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r0.ᛸᛴᲈᛳ);
            byte b = 1;
            if (i == 1) {
                ᲁᛱᛶᛷ.ᛷᲈᛸᲀ(view);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    ᲇᲈᛱᛵ().post(new ᛷᛴᲈᛷ(view, r0, b));
                    return;
                }
                return;
            }
            WeakReference weakReference2 = r0.ᲁᲈᲁᛶ;
            if (weakReference2 == null || weakReference2.get() == null) {
                return;
            }
            ((ᲇᛴᛲᛷ) r0.ᲁᲈᲁᛶ.get()).ᛲᛲᛸᲈ();
        }
    }

    public static ContextWrapper ᛸᛳᛶᲁ() {
        Activity activity = ᛵᲇᛴᲇ();
        if (activity != null) {
            return activity;
        }
        Application application = ᛶᲁᛸᛵ.ᛶᛴᛵᲁ();
        if (application != null) {
            return application;
        }
        ᲀᛵᛵᲁ("DialogX 未初始化(E2)。\n请检查是否在启动对话框前进行初始化操作，使用以下代码进行初始化：\nDialogX.init(context);\n\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
        return null;
    }

    public static void ᛸᛴᲈᛳ(View view) {
        if (view == null || !ᛱᲇᲇᲈ.ᛸᛲᛵᲁ) {
            return;
        }
        view.performHapticFeedback(3);
    }

    public static void ᲀᛵᛵᲁ(String str) {
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        Log.e(">>>", str.toString());
    }

    public static FrameLayout ᲁᛱᲇᛳ(Activity activity) {
        if (activity == null || activity.getWindow() == null || !(activity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        return (FrameLayout) activity.getWindow().getDecorView();
    }

    public static boolean ᲁᛵᛵᛶ(CharSequence charSequence) {
        String strValueOf = String.valueOf(charSequence);
        return charSequence == null || strValueOf.trim().isEmpty() || "null".equals(strValueOf) || "(null)".equals(strValueOf);
    }

    public static void ᲇᛱᲈᛵ(TextView textView, ᛷᲁᲁᛶ r3) {
        if (r3 == null || textView == null) {
            return;
        }
        int i = r3.ᛶᛴᛵᲁ;
        if (i > 0) {
            textView.setTextSize(1, i);
        }
        int i2 = r3.ᲇᛲᛲᛳ;
        if (i2 != 1) {
            textView.setTextColor(i2);
        }
        int i3 = r3.ᲈᛵᲇᛶ;
        if (i3 != -1) {
            textView.setGravity(i3);
        }
        if (r3.ᛴᛱᛲᛵ) {
            textView.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            textView.setEllipsize(null);
        }
        int i4 = r3.ᲇᛸᛵᛶ;
        if (i4 != -1) {
            textView.setMaxLines(i4);
        } else {
            textView.setMaxLines(Integer.MAX_VALUE);
        }
        textView.getPaint().setFakeBoldText(r3.ᛸᛲᛵᲁ);
    }

    public static void ᲇᛵᲀᛷ(Activity activity) {
        WeakReference weakReference;
        WeakReference weakReference2;
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(ᛱᲇᲇᲈ.ᲁᲈᛳᛸ);
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && ᛳᲈᲁᛲ != null) {
                    for (ᛱᛴᲀᲁ r1 : new CopyOnWriteArrayList(ᛳᲈᲁᛲ)) {
                        if (r1.ᛵᛷᛶ() == activity) {
                            WeakReference weakReference3 = r1.ᛴᛱᛲᛵ;
                            if (weakReference3 != null) {
                                weakReference3.clear();
                            }
                            r1.ᛲᛲᛸᲈ = null;
                            r1.ᛴᛱᛲᛵ = null;
                            ᛳᲈᲁᛲ.remove(r1);
                            if (r1 instanceof ᛵᲀᛲᲀ) {
                                ((ᛵᲀᛲᲀ) r1).ᲁᛳᛵᲀ();
                            }
                        }
                    }
                }
            } else if (ᛳᲈᲁᛲ != null) {
                for (ᛱᛴᲀᲁ r2 : new CopyOnWriteArrayList(ᛳᲈᲁᛲ)) {
                    if (r2.ᛵᛷᛶ() == activity && (weakReference2 = r2.ᲁᲈᲁᛶ) != null && weakReference2.get() != null) {
                        ((ᲇᛴᛲᛷ) r2.ᲁᲈᲁᛶ.get()).ᛲᛲᛸᲈ();
                        if (r2 instanceof ᛵᲀᛲᲀ) {
                            ((ᛵᲀᛲᲀ) r2).ᲁᛳᛵᲀ();
                        }
                        ᛳᲈᲁᛲ.remove(r2);
                    }
                }
            }
        } else if (ᛳᲈᲁᛲ != null) {
            for (ᛱᛴᲀᲁ r3 : new CopyOnWriteArrayList(ᛳᲈᲁᛲ)) {
                if (r3.ᛵᛷᛶ() == activity && (weakReference = r3.ᛲᛲᛸᲈ) != null) {
                    ᲁᛱᛶᛷ.ᛷᲈᛸᲀ((View) weakReference.get());
                    if (r3 instanceof ᛵᲀᛲᲀ) {
                        ((ᛵᲀᛲᲀ) r3).ᲁᛳᛵᲀ();
                    }
                    ᛳᲈᲁᛲ.remove(r3);
                }
            }
        }
        if (activity == ᛵᲇᛴᲇ()) {
            WeakReference weakReference4 = ᲇᲈᛷᲈ;
            if (weakReference4 != null) {
                weakReference4.clear();
            }
            ᲇᲈᛷᲈ = null;
            WeakReference weakReference5 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        }
    }

    public static void ᲇᲀᛴᛸ(String str) {
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        Log.i(">>>", str.toString());
    }

    public static Handler ᲇᲈᛱᛵ() {
        WeakReference weakReference = ᲁᛵᛵᛶ;
        if (weakReference != null && weakReference.get() != null) {
            return (Handler) ᲁᛵᛵᛶ.get();
        }
        WeakReference weakReference2 = new WeakReference(new Handler(Looper.getMainLooper()));
        ᲁᛵᛵᛶ = weakReference2;
        return (Handler) weakReference2.get();
    }

    public static void ᲇᲈᛷᲈ(Activity activity) {
        if (activity != null) {
            for (String str : ᛱᲇᲇᲈ.ᛴᛱᛲᛵ) {
                if (activity.getClass().getName().contains(str)) {
                    return;
                }
            }
            try {
                ᛶᛱᛳᛸ = Looper.getMainLooper().getThread();
                ᲇᲈᛷᲈ = new WeakReference(activity);
            } catch (Exception e) {
                e.printStackTrace();
                ᲀᛵᛵᲁ("DialogX.init: 初始化异常，找不到Activity的根布局");
            }
        }
    }

    public void ᛱᛸᛷᛸ() {
    }

    public String ᛲᛲᛸᲈ() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public final View ᛲᛴᲁᛷ() {
        WeakReference weakReference = this.ᛲᛲᛸᲈ;
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    public boolean ᛲᲀᛳᛶ() {
        int i = this.ᲈᛴᛱᲇ;
        if (i == 3) {
            if (ᛶᲁᛸᛵ.ᛶᛴᛵᲁ() == null) {
                if (this.ᲈᛴᛱᲇ != 1) {
                    return false;
                }
            } else if ((ᲁᛵᲀᛵ().getConfiguration().uiMode & 48) != 16) {
                return false;
            }
        } else if (i != 1) {
            return false;
        }
        return true;
    }

    public final boolean ᛳᲈᲁᛲ() {
        int i = this.ᛸᛴᲈᛳ;
        return i == 1 || i == 4 || i == 3;
    }

    public final View ᛴᛱᛲᛵ(Context context, int i) {
        if (!ᛳᲈᲁᛲ()) {
            Context context2 = this.ᛶᛲᲁᲀ;
            if (context2 != null) {
                context = context2;
            }
            return ᲈᛳᛷᛷ.ᲇᲈᛱᛵ(context).inflate(i, (ViewGroup) null);
        }
        if (ᛵᛷᛶ() == null) {
            ᲀᛵᛵᲁ("DialogX 未初始化(E3)。\n请检查是否在启动对话框前进行初始化操作，使用以下代码进行初始化：\nDialogX.init(context);\n\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
            return null;
        }
        Context context3 = this.ᛶᛲᲁᲀ;
        if (context3 != null) {
            context = context3;
        }
        return ᲈᛳᛷᛷ.ᲇᲈᛱᛵ(context).inflate(i, (ViewGroup) null);
    }

    public final Activity ᛵᛷᛶ() {
        WeakReference weakReference = this.ᛴᛱᛲᛵ;
        if (weakReference == null || weakReference.get() == null) {
            this.ᛴᛱᛲᛵ = new WeakReference(ᛵᲇᛴᲇ());
        }
        return (Activity) this.ᛴᛱᛲᛵ.get();
    }

    public final int ᛶᛲᲁᲀ(boolean z) {
        return this.ᲁᲈᛳᛸ[!z ? 1 : 0];
    }

    public final View ᛸᛲᛵᲁ(int i) {
        if (!ᛳᲈᲁᛲ()) {
            Context context = this.ᛶᛲᲁᲀ;
            if (context == null) {
                context = ᛶᲁᛸᛵ.ᛶᛴᛵᲁ();
            }
            return ᲈᛳᛷᛷ.ᲇᲈᛱᛵ(context).inflate(i, (ViewGroup) null);
        }
        if (ᛵᛷᛶ() == null) {
            ᲀᛵᛵᲁ("DialogX 未初始化(E3)。\n请检查是否在启动对话框前进行初始化操作，使用以下代码进行初始化：\nDialogX.init(context);\n\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
            return null;
        }
        Context context2 = this.ᛶᛲᲁᲀ;
        if (context2 == null) {
            context2 = ᛵᛷᛶ();
        }
        return ᲈᛳᛷᛷ.ᲇᲈᛱᛵ(context2).inflate(i, (ViewGroup) null);
    }

    public abstract void ᲀᲈᛳᲁ();

    public final void ᲁᛱᲀᲈ(ᲀᲈᛳᛸ r1) {
        ᲀᲇᛷᛶ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            try {
                r0.ᛲᛲᛸᲈ(r1);
            } catch (Exception unused) {
            }
        }
    }

    public final Resources ᲁᛵᲀᛵ() {
        Context context = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ();
        if (context != null) {
            return context.getResources();
        }
        Context context2 = this.ᛶᛲᲁᲀ;
        if (context2 != null) {
            return context2.getResources();
        }
        View view = ᛲᛴᲁᛷ();
        if (view != null) {
            return view.getContext().getResources();
        }
        if (ᛵᛷᛶ() != null) {
            return ᛵᛷᛶ().getResources();
        }
        return ᛶᲁᛸᛵ.ᛶᛴᛵᲁ() == null ? Resources.getSystem() : ᛶᲁᛸᛵ.ᛶᛴᛵᲁ().getResources();
    }

    public final int ᲁᲈᛳᛸ(int i) {
        if (ᛶᲁᛸᛵ.ᛶᛴᛵᲁ() != null) {
            return ᲁᛵᲀᛵ().getColor(i);
        }
        ᲀᛵᛵᲁ("DialogX 未初始化(E7)。\n请检查是否在启动对话框前进行初始化操作，使用以下代码进行初始化：\nDialogX.init(context);\n\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
        return -16777216;
    }

    public final int ᲁᲈᲁᛶ(float f) {
        return (int) ((f * ᲁᛵᲀᛵ().getDisplayMetrics().density) + 0.5f);
    }

    public final void ᲇᛲᛲᛳ() {
        this.ᛵᲇᛴᲇ = false;
        this.ᛴᛱᛲᛵ = new WeakReference(ᛵᲇᛴᲇ());
        if (ᛵᛷᛶ() == null && ᛳᲈᲁᛲ()) {
            ᛶᛱᛳᛸ(null);
            if (ᛵᛷᛶ() == null) {
                ᲀᛵᛵᲁ("DialogX 未初始化(E5)。\n请检查是否在启动对话框前进行初始化操作，使用以下代码进行初始化：\nDialogX.init(context);\n\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
                return;
            }
        }
        byte b = 1;
        if (this.ᛸᛴᲈᛳ != 1 && (ᛵᛷᛶ() instanceof ᛴᛶᛲᛲ)) {
            ((ᛴᛶᛲᛲ) ᛵᛷᛶ()).ᲇᛸᛵᛶ().ᛶᛴᛵᲁ(new ᛳᲈᛵᛴ(this, b));
        }
        View currentFocus = ᛵᛷᛶ().getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) ᛵᛷᛶ().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    @Override // yyds.ᛴᛶᛲᛲ
    public final ᲀᲇᛷᛶ ᲇᛸᛵᛶ() {
        return this.ᛸᛳᛱᛷ;
    }

    public final void ᲈᛴᛱᲇ(EditText editText, boolean z) {
        if (ᛵᛷᛶ() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) ᛵᛷᛶ().getSystemService("input_method");
        if (z) {
            inputMethodManager.showSoftInput(editText, 0);
        } else {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public final FrameLayout ᲈᛶᛱᛳ() {
        FrameLayout frameLayout;
        Activity activity = ᛵᛷᛶ();
        if (ᛳᲈᲁᛲ()) {
            if (activity == null) {
                activity = ᛵᲇᛴᲇ();
                if (activity == null) {
                    ᲀᛵᛵᲁ("DialogX 错误：在 getRootFrameLayout() 时无法获取绑定的 activity，请确认是否正确初始化：\nDialogX.init(context);\n\n或者使用 .show(activity) 启动对话框\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
                    return null;
                }
                this.ᛴᛱᛲᛵ = new WeakReference(activity);
            }
            frameLayout = ᲁᛱᲇᛳ(activity);
        } else {
            frameLayout = (FrameLayout) ᛲᛴᲁᛷ().getParent();
        }
        if (frameLayout != null) {
            return (FrameLayout) new WeakReference(frameLayout).get();
        }
        ᲀᛵᛵᲁ("DialogX 错误：在 getRootFrameLayout() 时无法获 activity(" + activity + ") 的 decorView，请检查该 activity 是否正常显示且可以使 DialogX 基于其显示。\n若该 activity 不可用，可通过以下代码配置豁免 DialogX 对话框绑定至该 activity，例如：\nDialogX.unsupportedActivitiesPackageNames = new String[]{\n        \"com.bytedance.sdk.openadsdk.stub.activity\",\n        \"com.mobile.auth.gatewayauth\",\n        \"com.google.android.gms.ads\"\n};\n\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
        return null;
    }
}

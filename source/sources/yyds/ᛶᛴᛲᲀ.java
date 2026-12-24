package yyds;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛴᛲᲀ implements ᛲᛱᲇᛵ, ᛱᛸᲇᛳ, ᲈᛵᛶᲈ, ᛷᛵᲇᛴ, ᛱᲁᲇᲇ, ᛲᛲᛱᛶ {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲀᛵᛵᲁ;
    public Object ᲁᲈᲁᛶ;

    public ᛶᛴᛲᲀ(Typeface typeface, ᛸᛳᛸᲀ r9) {
        int i;
        int i2;
        int i3;
        int i4;
        this.ᛴᛱᛲᛵ = (byte) 11;
        this.ᲀᛵᛵᲁ = typeface;
        this.ᛲᛲᛸᲈ = r9;
        this.ᛸᛳᛱᛷ = new ᲁᲇᲀᛵ(1024);
        int i5 = r9.ᛶᛴᛵᲁ(6);
        if (i5 != 0) {
            int i6 = i5 + r9.ᛴᛱᛲᛵ;
            i = ((ByteBuffer) r9.ᛸᛳᛱᛷ).getInt(((ByteBuffer) r9.ᛸᛳᛱᛷ).getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.ᲁᲈᲁᛶ = new char[i << 1];
        int i7 = r9.ᛶᛴᛵᲁ(6);
        if (i7 != 0) {
            int i8 = i7 + r9.ᛴᛱᛲᛵ;
            i2 = ((ByteBuffer) r9.ᛸᛳᛱᛷ).getInt(((ByteBuffer) r9.ᛸᛳᛱᛷ).getInt(i8) + i8);
        } else {
            i2 = 0;
        }
        for (int i9 = 0; i9 < i2; i9++) {
            ᛵᛸᲇᲇ r0 = new ᛵᛸᲇᲇ(this, i9);
            ᛵᲁᲀᲇ r3 = r0.ᲈᛵᲇᛶ();
            int i10 = r3.ᛶᛴᛵᲁ(4);
            Character.toChars(i10 != 0 ? ((ByteBuffer) r3.ᛸᛳᛱᛷ).getInt(i10 + r3.ᛴᛱᛲᛵ) : 0, (char[]) this.ᲁᲈᲁᛶ, i9 << 1);
            ᛵᲁᲀᲇ r4 = r0.ᲈᛵᲇᛶ();
            int i11 = r4.ᛶᛴᛵᲁ(16);
            if (i11 != 0) {
                int i12 = i11 + r4.ᛴᛱᛲᛵ;
                i3 = ((ByteBuffer) r4.ᛸᛳᛱᛷ).getInt(((ByteBuffer) r4.ᛸᛳᛱᛷ).getInt(i12) + i12);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("invalid metadata codepoint length");
                throw null;
            }
            ᲁᲇᲀᛵ r5 = (ᲁᲇᲀᛵ) this.ᛸᛳᛱᛷ;
            ᛵᲁᲀᲇ r6 = r0.ᲈᛵᲇᛶ();
            int i13 = r6.ᛶᛴᛵᲁ(16);
            if (i13 != 0) {
                int i14 = i13 + r6.ᛴᛱᛲᛵ;
                i4 = ((ByteBuffer) r6.ᛸᛳᛱᛷ).getInt(((ByteBuffer) r6.ᛸᛳᛱᛷ).getInt(i14) + i14);
            } else {
                i4 = 0;
            }
            r5.ᛶᛴᛵᲁ(r0, 0, i4 - 1);
        }
    }

    public native ᛶᛴᛲᲀ(ᛵᛲᛸᲈ r1, byte[] bArr, byte[] bArr2);

    public static final int ᲁᛵᲀᛵ(float f) {
        return ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (((Math.log(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f, 0.1f, 3.0f)) - (-2.3025850780928847d)) / 3.4011973667609943d) * 1000.0d), 0, 1000);
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case 10:
                break;
        }
        return (LinearLayout) this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛳᛵᛳᲁ getSource() {
        return (ᛷᛸᛳᛵ) this.ᛸᛳᛱᛷ;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 6:
                return ((Socket) this.ᛲᛲᛸᲈ).toString();
            default:
                return super.toString();
        }
    }

    public final void ᛲᛲᛸᲈ(ᛸᛸᲇᛴ r6) {
        ᛶᲀᛸᛱ r3;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        boolean zIsShutdown = ᛸᛲᛵᲁ().isShutdown();
        synchronized (this) {
            if (!((ArrayDeque) this.ᲀᛵᛵᲁ).remove(r6)) {
                throw new IllegalStateException("Call wasn't in-flight!");
            }
            if (zIsShutdown || ((ArrayDeque) this.ᛸᛳᛱᛷ).isEmpty()) {
                ((ArrayDeque) this.ᲀᛵᛵᲁ).isEmpty();
            }
            byte b = 15;
            if (zIsShutdown) {
                List list = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ((ArrayDeque) this.ᲁᲈᲁᛶ);
                ((ArrayDeque) this.ᲁᲈᲁᛶ).clear();
                r3 = new ᛶᲀᛸᛱ(list, b);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayDeque) this.ᲁᲈᲁᛶ).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    if (((ArrayDeque) this.ᛸᛳᛱᛷ).size() < 64) {
                        throw null;
                    }
                }
                r3 = new ᛶᲀᛸᛱ(arrayList, b);
            }
        }
        if (((List) r3.ᛲᛲᛸᲈ).size() > 0) {
            if (((List) r3.ᛲᛲᛸᲈ).get(0) != null) {
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            } else {
                if (zIsShutdown) {
                    throw null;
                }
                ᛸᛲᛵᲁ();
                throw null;
            }
        }
    }

    public final synchronized ᲇᛸᲀᛶ ᛲᛴᲁᛷ() {
        ᲇᛸᲀᛶ r0;
        r0 = (ᲇᛸᲀᛶ) this.ᲀᛵᛵᲁ;
        if (r0 == null) {
            r0 = ᲇᛸᲀᛶ.ᛴᛱᛲᛵ((File) this.ᲁᲈᲁᛶ);
            this.ᲀᛵᛵᲁ = r0;
        }
        return r0;
    }

    public final synchronized void ᛴᛱᛲᛵ(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-902076820885504L);
        ᲈᛷᛳᲇ r3 = (ᲈᛷᛳᲇ) ((WeakHashMap) this.ᛸᛳᛱᛷ).get(view);
        if (r3 != null) {
            r3.ᛴᛱᛲᛵ = false;
        }
    }

    public final boolean ᛵᛷᛶ(ᲇᛲᛳᲀ r3, MenuItem menuItem) {
        return ((ActionMode.Callback) this.ᛲᛲᛸᲈ).onActionItemClicked(ᲁᛱᲇᛳ(r3), new ᲀᛷᛱᛳ((Context) this.ᲁᲈᲁᛶ, (ᛵᲁᛷᛵ) menuItem));
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᛵᲇᛴᲇ(ᛴᛸᲁᛴ r8, ᛴᛸᲁᛴ r9, ᛴᛸᲁᛴ r10) {
        ᛴᛸᲁᛴ r2;
        ᛴᛸᲁᛴ r0 = (ᛴᛸᲁᛴ) this.ᲀᛵᛵᲁ;
        if (r0 == null) {
            r0 = r10.ᲇᛲᛲᛳ();
            this.ᲀᛵᛵᲁ = r0;
        }
        int i = r0.ᲈᛵᲇᛶ();
        int i2 = 0;
        while (true) {
            r2 = (ᛴᛸᲁᛴ) this.ᲀᛵᛵᲁ;
            if (i2 >= i) {
                break;
            }
            if (r2 == null) {
                r2 = null;
            }
            r2.ᲇᛸᛵᛶ(i2, ((ᲇᛴᛱᲇ) this.ᛲᛲᛸᲈ).get(i2).ᲇᛸᛵᛶ(r8.ᛶᛴᛵᲁ(i2), r9.ᛶᛴᛵᲁ(i2), r10.ᛶᛴᛵᲁ(i2)));
            i2++;
        }
        if (r2 == null) {
            return null;
        }
        return r2;
    }

    @Override // yyds.ᲈᛵᛶᲈ
    public final void ᛶᛲᲁᲀ(ᲀᛱᲀᲀ r8, ᛸᲀᲈᛷ r9) {
        ᲇᛵᲈᛴ r4;
        String str = ((ᲇᛱᛳᛶ) this.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(r8);
        ᛸᛴᲇ r3 = (ᛸᛴᲇ) this.ᛸᛳᛱᛷ;
        synchronized (r3) {
            r4 = (ᲇᛵᲈᛴ) ((HashMap) r3.ᛲᛲᛸᲈ).get(str);
            if (r4 == null) {
                ᛷᛲᛴᛵ r5 = (ᛷᛲᛴᛵ) r3.ᲁᲈᲁᛶ;
                synchronized (((ArrayDeque) r5.ᛲᛲᛸᲈ)) {
                    try {
                        r4 = (ᲇᛵᲈᛴ) ((ArrayDeque) r5.ᛲᛲᛸᲈ).poll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (r4 == null) {
                    r4 = new ᲇᛵᲈᛴ();
                }
                ((HashMap) r3.ᛲᛲᛸᲈ).put(str, r4);
            }
            r4.ᲈᛵᲇᛶ++;
        }
        r4.ᛶᛴᛵᲁ.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + str + " for for Key: " + r8);
            }
            try {
                ᲇᛸᲀᛶ r10 = ᛲᛴᲁᛷ();
                if (r10.ᲁᛱᲇᛳ(str) == null) {
                    ᲀᲇᲈ r11 = r10.ᲇᛸᛵᛶ(str);
                    if (r11 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(str));
                    }
                    try {
                        if (((ᛵᲁᲀᲁ) r9.ᲁᲈᲁᛶ).ᛶᛲᲁᲀ(r9.ᛲᛲᛸᲈ, r11.ᛴᛱᛲᛵ(), (ᛲᛷᛴᛶ) r9.ᛸᛳᛱᛷ)) {
                            ((ᲇᛸᲀᛶ) r11.ᛸᛲᛵᲁ).ᲇᛲᛲᛳ(r11, true);
                            r11.ᛶᛴᛵᲁ = true;
                        }
                        if (!r11.ᛶᛴᛵᲁ) {
                            try {
                                r11.ᲇᛲᛲᛳ();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        if (!r11.ᛶᛴᛵᲁ) {
                            try {
                                r11.ᲇᛲᛲᛳ();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            ((ᛸᛴᲇ) this.ᛸᛳᛱᛷ).ᲇᛱᲈᛵ(str);
        } catch (Throwable th3) {
            ((ᛸᛴᲇ) this.ᛸᛳᛱᛷ).ᲇᛱᲈᛵ(str);
            throw th3;
        }
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᛷᲈᛸᲀ(ᛷᛷᲈᛸ r25) {
        ᛱᛵᛳᛷ r7 = (ᛱᛵᛳᛷ) this.ᲁᲈᲁᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293535789617152L);
        View view = r25.ᲇᛲᛲᛳ();
        if (view != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(view);
        }
        Switch r1 = r7.ᛸᛴᲈᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293565854388224L);
        final EditText editText = r7.ᛵᛷᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293643163799552L);
        final EditText editText2 = r7.ᛸᛳᛶᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293707588308992L);
        Button button = r7.ᲁᲈᛳᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293772012818432L);
        Button button2 = r7.ᛶᛲᲁᲀ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293814962491392L);
        Button button3 = r7.ᲁᛱᲇᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293853617197056L);
        Button button4 = r7.ᛲᛴᲁᛷ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293896566870016L);
        final SeekBar seekBar = r7.ᲈᛶᛱᛳ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-293935221575680L);
        final SeekBar seekBar2 = r7.ᛵᲇᛴᲇ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294021120921600L);
        final EditText editText3 = r7.ᲇᲈᛱᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294107020267520L);
        Button button5 = r7.ᲀᛵᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294141380005888L);
        Button button6 = r7.ᛷᲈᛸᲀ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294201509548032L);
        final SeekBar seekBar3 = r7.ᲁᛵᲀᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294257344122880L);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = ((Context) this.ᛸᛳᛱᛷ).getSystemService(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294313178697728L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294343243468800L);
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        final int i = displayMetrics.widthPixels;
        final int i2 = displayMetrics.heightPixels;
        int i3 = i << 1;
        seekBar.setMax(i3);
        int i4 = i2 << 1;
        seekBar2.setMax(i4);
        seekBar3.setMax(1000);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        ᲈᲀᲈᲀ r8 = ᛷᛸᛵᛴ.ᲀᛱᲈᛶ;
        ᛳᛲᲇᲇ[] r20 = ᛷᛸᛵᛴ.ᲈᛵᲇᛶ;
        r1.setChecked(((Boolean) r8.ᛶᛴᛵᲁ(r20[210])).booleanValue());
        editText.setText(String.valueOf(ᛷᛸᛵᛴ.ᲇᛷᛸᛴ()));
        editText2.setText(String.valueOf(ᛷᛸᛵᛴ.ᲈᛳᛴᲁ()));
        seekBar.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (ᛷᛸᛵᛴ.ᲇᛷᛸᛴ() + i), 0, i3));
        seekBar2.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (ᛷᛸᛵᛴ.ᲈᛳᛴᲁ() + i2), 0, i4));
        float f = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(((Number) ᛷᛸᛵᛴ.ᛶᛵᲁᛶ.ᛶᛴᛵᲁ(r20[213])).floatValue(), 0.1f, 3.0f);
        editText3.setText(String.valueOf(f));
        seekBar3.setProgress(ᲁᛵᲀᛵ(f));
        final ᛵᛶᲈᛷ r0 = new ᛵᛶᲈᛷ((Context) this.ᛸᛳᛱᛷ, this, editText, editText2, r1, editText3);
        seekBar.setOnSeekBarChangeListener(new ᛶᛸᛸᲈ(editText, r0, i, (byte) 0));
        seekBar2.setOnSeekBarChangeListener(new ᛶᛸᛸᲈ(editText2, r0, i2, (byte) 1));
        seekBar3.setOnSeekBarChangeListener(new ᛳᛲᲁᛵ(editText3, r0, (byte) 3));
        final byte b = 0;
        final byte b2 = 0;
        button.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛴᛶᛶᛵ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                int i5 = i;
                ᛵᛶᲈᛷ r4 = r0;
                SeekBar seekBar4 = seekBar;
                EditText editText4 = editText;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 1:
                        Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue2 = (f3 != null ? f3.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue2));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue2 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 2:
                        Float f4 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue3 = (f4 != null ? f4.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue3));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue3 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    default:
                        Float f5 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue4 = (f5 != null ? f5.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue4));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue4 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                }
            }
        });
        final byte b3 = 1;
        button2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛴᛶᛶᛵ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                int i5 = i;
                ᛵᛶᲈᛷ r4 = r0;
                SeekBar seekBar4 = seekBar;
                EditText editText4 = editText;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 1:
                        Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue2 = (f3 != null ? f3.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue2));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue2 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 2:
                        Float f4 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue3 = (f4 != null ? f4.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue3));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue3 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    default:
                        Float f5 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue4 = (f5 != null ? f5.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue4));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue4 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                }
            }
        });
        final byte b4 = 2;
        button3.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛴᛶᛶᛵ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b4;
                int i5 = i2;
                ᛵᛶᲈᛷ r4 = r0;
                SeekBar seekBar4 = seekBar2;
                EditText editText4 = editText2;
                switch (b5) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 1:
                        Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue2 = (f3 != null ? f3.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue2));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue2 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 2:
                        Float f4 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue3 = (f4 != null ? f4.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue3));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue3 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    default:
                        Float f5 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue4 = (f5 != null ? f5.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue4));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue4 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                }
            }
        });
        final byte b5 = 3;
        button4.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛴᛶᛶᛵ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6 = b5;
                int i5 = i2;
                ᛵᛶᲈᛷ r4 = r0;
                SeekBar seekBar4 = seekBar2;
                EditText editText4 = editText2;
                switch (b6) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue = (f2 != null ? f2.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 1:
                        Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue2 = (f3 != null ? f3.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue2));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue2 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    case 2:
                        Float f4 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue3 = (f4 != null ? f4.floatValue() : 0.0f) - 1.0f;
                        editText4.setText(String.valueOf(fFloatValue3));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue3 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                    default:
                        Float f5 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue4 = (f5 != null ? f5.floatValue() : 0.0f) + 1.0f;
                        editText4.setText(String.valueOf(fFloatValue4));
                        seekBar4.setProgress(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (fFloatValue4 + i5), 0, i5 << 1));
                        r4.ᲈᛵᲇᛶ();
                        break;
                }
            }
        });
        button5.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛷᛵᛱᲇ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6 = b2;
                ᛵᛶᲈᛷ r3 = r0;
                SeekBar seekBar4 = seekBar3;
                EditText editText4 = editText3;
                switch (b6) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue = (f2 != null ? f2.floatValue() : 1.0f) - 0.05f;
                        if (fFloatValue < 0.1f) {
                            fFloatValue = 0.1f;
                        }
                        editText4.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(fFloatValue)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294742675427328L), -294764150263808L));
                        seekBar4.setProgress(ᛶᛴᛲᲀ.ᲁᛵᲀᛵ(fFloatValue));
                        r3.ᲈᛵᲇᛶ();
                        break;
                    default:
                        Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue2 = (f3 != null ? f3.floatValue() : 1.0f) + 0.05f;
                        if (fFloatValue2 > 3.0f) {
                            fFloatValue2 = 3.0f;
                        }
                        editText4.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(fFloatValue2)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294815689871360L), -294837164707840L));
                        seekBar4.setProgress(ᛶᛴᛲᲀ.ᲁᛵᲀᛵ(fFloatValue2));
                        r3.ᲈᛵᲇᛶ();
                        break;
                }
            }
        });
        final byte b6 = 1;
        button6.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᛷᛵᛱᲇ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7 = b6;
                ᛵᛶᲈᛷ r3 = r0;
                SeekBar seekBar4 = seekBar3;
                EditText editText4 = editText3;
                switch (b7) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        Float f2 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue = (f2 != null ? f2.floatValue() : 1.0f) - 0.05f;
                        if (fFloatValue < 0.1f) {
                            fFloatValue = 0.1f;
                        }
                        editText4.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(fFloatValue)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294742675427328L), -294764150263808L));
                        seekBar4.setProgress(ᛶᛴᛲᲀ.ᲁᛵᲀᛵ(fFloatValue));
                        r3.ᲈᛵᲇᛶ();
                        break;
                    default:
                        Float f3 = ᲈᛱᛵᛲ.ᛵᛸᛵᛴ(editText4.getText().toString());
                        float fFloatValue2 = (f3 != null ? f3.floatValue() : 1.0f) + 0.05f;
                        if (fFloatValue2 > 3.0f) {
                            fFloatValue2 = 3.0f;
                        }
                        editText4.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Float.valueOf(fFloatValue2)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294815689871360L), -294837164707840L));
                        seekBar4.setProgress(ᛶᛴᛲᲀ.ᲁᛵᲀᛵ(fFloatValue2));
                        r3.ᲈᛵᲇᛶ();
                        break;
                }
            }
        });
        r7.ᲁᲈᲁᛶ.setOnClickListener(new ᛵᲇᛴᲇ(r0, (byte) 17));
        r7.ᛲᛲᛸᲈ.setOnClickListener(new ᛸᲈᲀᛳ(r25, b6));
        r7.ᛸᛳᛱᛷ.setOnClickListener(new ᲁᛴᛷᛴ(r1, editText, editText2, editText3, this, (Context) this.ᛸᛳᛱᛷ, r25, (ᛷᛲᲁᛶ) this.ᲀᛵᛵᲁ, (byte) 1));
    }

    public final synchronized ExecutorService ᛸᛲᛵᲁ() {
        ThreadPoolExecutor threadPoolExecutor;
        threadPoolExecutor = (ThreadPoolExecutor) this.ᛲᛲᛸᲈ;
        if (threadPoolExecutor == null) {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ᛳᲀᲁᲁ(ᲀᛶᛱᛵ.ᲈᛵᲇᛶ + " Dispatcher", false));
            this.ᛲᛲᛸᲈ = threadPoolExecutor2;
            threadPoolExecutor = threadPoolExecutor2;
        }
        return threadPoolExecutor;
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛶᲇᲇᛲ ᛸᛳᛱᛷ() {
        return (ᲇᛲᲇᛲ) this.ᲀᛵᛵᲁ;
    }

    public final boolean ᛸᛳᛶᲁ(ᲇᛲᛳᲀ r4, ᛳᛱᛶᲈ r5) {
        ActionMode.Callback callback = (ActionMode.Callback) this.ᛲᛲᛸᲈ;
        ᛷᲁᲇᛴ r6 = ᲁᛱᲇᛳ(r4);
        ᛶᲀᲈᛳ r1 = (ᛶᲀᲈᛳ) this.ᛸᛳᛱᛷ;
        Menu menu = (Menu) r1.get(r5);
        if (menu == null) {
            menu = new ᛷᲁᛶ((Context) this.ᲁᲈᲁᛶ, r5);
            r1.put(r5, menu);
        }
        return callback.onCreateActionMode(r6, menu);
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲀᛵᛵᲁ(long j, ᛴᛸᲁᛴ r13, ᛴᛸᲁᛴ r14, ᛴᛸᲁᛴ r15) {
        ᛴᛸᲁᛴ r2;
        ᛴᛸᲁᛴ r0 = (ᛴᛸᲁᛴ) this.ᲁᲈᲁᛶ;
        if (r0 == null) {
            r0 = r13.ᲇᛲᛲᛳ();
            this.ᲁᲈᲁᛶ = r0;
        }
        int i = r0.ᲈᛵᲇᛶ();
        int i2 = 0;
        while (true) {
            r2 = (ᛴᛸᲁᛴ) this.ᲁᲈᲁᛶ;
            if (i2 >= i) {
                break;
            }
            if (r2 == null) {
                r2 = null;
            }
            long j2 = j;
            r2.ᲇᛸᛵᛶ(i2, ((ᲇᛴᛱᲇ) this.ᛲᛲᛸᲈ).get(i2).ᲈᛵᲇᛶ(j2, r13.ᛶᛴᛵᲁ(i2), r14.ᛶᛴᛵᲁ(i2), r15.ᛶᛴᛵᲁ(i2)));
            i2++;
            j = j2;
        }
        if (r2 == null) {
            return null;
        }
        return r2;
    }

    public final ᛷᲁᲇᛴ ᲁᛱᲇᛳ(ᲇᛲᛳᲀ r6) {
        ArrayList arrayList = (ArrayList) this.ᲀᛵᛵᲁ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ᛷᲁᲇᛴ r3 = (ᛷᲁᲇᛴ) arrayList.get(i);
            if (r3 != null && r3.ᲈᛵᲇᛶ == r6) {
                return r3;
            }
        }
        ᛷᲁᲇᛴ r1 = new ᛷᲁᲇᛴ((Context) this.ᲁᲈᲁᛶ, r6);
        arrayList.add(r1);
        return r1;
    }

    @Override // yyds.ᛲᛲᛱᛶ
    public final void ᲁᲈᛳᛸ(ᛷᛷᲈᛸ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-294618121375744L);
        WeakHashMap weakHashMap = (WeakHashMap) this.ᛲᛲᛸᲈ;
        for (Map.Entry entry : weakHashMap.entrySet()) {
            View view = (View) entry.getKey();
            ViewGroup viewGroup = (ViewGroup) ((WeakReference) entry.getValue()).get();
            if (viewGroup != null) {
                ᲀᛸᛷ.ᲁᛱᲇᛳ(view, viewGroup);
            }
        }
        weakHashMap.clear();
        View view2 = r4.ᲇᛲᛲᛳ();
        if (view2 != null) {
            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
            ᛲᛲᛸᛴ.ᛵᛷᛶ(view2);
        }
    }

    @Override // yyds.ᲁᲈᛱ
    public final long ᲁᲈᲁᛶ(ᛴᛸᲁᛴ r9, ᛴᛸᲁᛴ r10, ᛴᛸᲁᛴ r11) {
        int i = r9.ᲈᛵᲇᛶ();
        long jMax = 0;
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, ((ᲇᛴᛱᲇ) this.ᛲᛲᛸᲈ).get(i2).ᛸᛲᛵᲁ(r9.ᛶᛴᛵᲁ(i2), r10.ᛶᛴᛵᲁ(i2), r11.ᛶᛴᛵᲁ(i2)));
        }
        return jMax;
    }

    @Override // yyds.ᲈᛵᛶᲈ
    public final File ᲇᛲᛲᛳ(ᲀᛱᲀᲀ r6) {
        String str = ((ᲇᛱᛳᛶ) this.ᛲᛲᛸᲈ).ᲇᲀᛴᛸ(r6);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + str + " for for Key: " + r6);
        }
        try {
            ᛸᲀᲈᛷ r5 = ᛲᛴᲁᛷ().ᲁᛱᲇᛳ(str);
            if (r5 == null) {
                return null;
            }
            File[] fileArr = (File[]) r5.ᛲᛲᛸᲈ;
            return fileArr != null ? fileArr[0] : new File(((ᲇᛸᲀᛶ) r5.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ, ((String) r5.ᲁᲈᲁᛶ).concat(".0"));
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    public final ᛱᲁᛴᲁ ᲇᲈᛱᛵ(ᛱᛲᛸᲁ r5, String str) {
        ᛱᲁᛴᲁ r1;
        ᛱᲁᛴᲁ r6;
        synchronized (((ᲀᛷᲇᛵ) this.ᲀᛵᛵᲁ)) {
            r1 = (ᛱᲁᛴᲁ) ((ᛳᲀᲈᛵ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ.get(str);
            if (!r5.ᛸᛲᛵᲁ(r1)) {
                ᲁᛷᛸᛲ r2 = new ᲁᛷᛸᛲ((ᛶᛱᛱᛶ) this.ᛸᛳᛱᛷ);
                r2.ᛶᛴᛵᲁ.put(ᛴᛵᲈᛷ.ᲇᛸᛵᛶ, str);
                ᲀᲀᲁᲀ r3 = (ᲀᲀᲁᲀ) this.ᲁᲈᲁᛶ;
                try {
                    try {
                        r6 = r3.ᛶᛴᛵᲁ(r5, r2);
                    } catch (AbstractMethodError unused) {
                        r6 = r3.ᲈᛵᲇᛶ(r5.ᛶᛴᛵᲁ());
                    }
                } catch (AbstractMethodError unused2) {
                    r6 = r3.ᛸᛲᛵᲁ(r5.ᛶᛴᛵᲁ(), r2);
                }
                r1 = r6;
                ᛱᲁᛴᲁ r4 = (ᛱᲁᛴᲁ) ((ᛳᲀᲈᛵ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ.put(str, r1);
                if (r4 != null) {
                    r4.ᛶᛴᛵᲁ();
                }
            }
        }
        return r1;
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲇᲈᛷᲈ(long j, ᛴᛸᲁᛴ r13, ᛴᛸᲁᛴ r14, ᛴᛸᲁᛴ r15) {
        ᛴᛸᲁᛴ r2;
        ᛴᛸᲁᛴ r0 = (ᛴᛸᲁᛴ) this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = r15.ᲇᛲᛲᛳ();
            this.ᛸᛳᛱᛷ = r0;
        }
        int i = r0.ᲈᛵᲇᛶ();
        int i2 = 0;
        while (true) {
            r2 = (ᛴᛸᲁᛴ) this.ᛸᛳᛱᛷ;
            if (i2 >= i) {
                break;
            }
            if (r2 == null) {
                r2 = null;
            }
            long j2 = j;
            r2.ᲇᛸᛵᛶ(i2, ((ᲇᛴᛱᲇ) this.ᛲᛲᛸᲈ).get(i2).ᲇᛲᛲᛳ(j2, r13.ᛶᛴᛵᲁ(i2), r14.ᛶᛴᛵᲁ(i2), r15.ᛶᛴᛵᲁ(i2)));
            i2++;
            j = j2;
        }
        if (r2 == null) {
            return null;
        }
        return r2;
    }

    public final ᛷᛷᛴᲈ ᲈᛵᲇᛶ() {
        ᛶᛵᛶ r1;
        ᛶᲀᛸᛱ r0 = (ᛶᲀᛸᛱ) this.ᛲᛲᛸᲈ;
        if (r0 == null || (r1 = (ᛶᛵᛶ) this.ᲁᲈᲁᛶ) == null) {
            ᛲᲀᲁᲁ r2 = ᛲᲀᲁᲁ.ᲈᛵᲇᛶ;
            if (r0 == null) {
                r2.getClass();
                r0 = new ᛶᲀᛸᛱ((byte) 0);
                this.ᛲᛲᛸᲈ = r0;
            }
            ᛶᛵᛶ r3 = (ᛶᛵᛶ) this.ᲁᲈᲁᛶ;
            if (r3 == null) {
                r1 = r2.ᛶᛴᛵᲁ;
                this.ᲁᲈᲁᛶ = r1;
            } else {
                r1 = r3;
            }
        }
        return new ᛷᛷᛴᲈ(r0, r1, (EnumSet) this.ᛸᛳᛱᛷ, (ArrayList) this.ᲀᛵᛵᲁ);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Serializable ᲈᛶᛱᛳ(Object obj, String str, boolean z, String str2, ᛷᛷᛶᛶ r19, long j, ᲀᛶᛲᲀ r22) throws IllegalAccessException, InvocationTargetException {
        ᲈᲈᛵᲈ r3;
        String str3;
        String str4;
        Method method = (Method) this.ᲀᛵᛵᲁ;
        Method method2 = (Method) this.ᛲᛲᛸᲈ;
        if (r22 instanceof ᲈᲈᛵᲈ) {
            r3 = (ᲈᲈᛵᲈ) r22;
            int i = r3.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r3.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r3 = new ᲈᲈᛵᲈ(this, r22);
            }
        } else {
            r3 = new ᲈᲈᛵᲈ(this, r22);
        }
        Object obj2 = r3.ᛸᛳᛱᛷ;
        int i2 = r3.ᛷᲈᛸᲀ;
        byte b = 1;
        ᛲᛲᛷ r6 = null;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632116651495424L));
            }
            Class<?>[] parameterTypes = method2.getParameterTypes();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632159601168384L);
            Object obj3 = r19.ᛶᛴᛵᲁ((Class) ᲁᲇᲁᲈ.ᲈᛴᛸᲀ(parameterTypes), str2);
            if (obj3 == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632258385416192L));
            }
            Object objInvoke = method2.invoke(null, obj3);
            if (objInvoke == null) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632301335089152L));
            }
            Object objInvoke2 = ((Method) this.ᛸᛳᛱᛷ).invoke(null, ((Method) this.ᲁᲈᲁᛶ).invoke(null, null), objInvoke);
            String str5 = objInvoke2 instanceof String ? (String) objInvoke2 : null;
            if (str5 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str5) || str5.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632352874696704L)) || str5.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632374349533184L))) {
                return new ᲇᲀᛶᛲ(Boolean.FALSE, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632387234435072L));
            }
            ᛶᲈᲈᛴ r14 = new ᛶᲈᲈᛴ(true);
            r14.ᛴᛸᲁᛷ(null);
            Class<?>[] parameterTypes2 = method.getParameterTypes();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632438774042624L);
            if (parameterTypes2.length == 0) {
                ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Array is empty.");
                return null;
            }
            Class<?> cls = parameterTypes2[parameterTypes2.length - 1];
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new ᲁᲇᲀᛲ(r14, b));
            Integer num = new Integer(z ? 1 : 2);
            if (z) {
                str4 = str;
                str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632541853257728L);
            } else {
                str3 = str;
                str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632537558290432L);
            }
            method.invoke(obj, num, str4, str3, new Integer(5), str5, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, objNewProxyInstance);
            ᛶᛷᛲᲇ r0 = new ᛶᛷᛲᲇ(r14, r6, (byte) 0);
            r3.ᛷᲈᛸᲀ = 1;
            obj2 = ᛲᲈᛴᛵ.ᛲᲀᛳᛶ(j, r0, r3);
            ᛱᲇᛶ r15 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r15) {
                return r15;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632670702276608L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj2);
        }
        Boolean bool = (Boolean) obj2;
        Boolean bool2 = Boolean.TRUE;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, bool2)) {
            return new ᲇᲀᛶᛲ(bool2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632546148225024L));
        }
        Boolean bool3 = Boolean.FALSE;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, bool3)) {
            return new ᲇᲀᛶᛲ(bool3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632567623061504L));
        }
        if (bool == null) {
            return new ᲇᲀᛶᛲ(bool3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632606277767168L));
        }
        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
        return null;
    }

    public ᛶᛴᛲᲀ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 4:
                break;
            case 5:
                this.ᛲᛲᛸᲈ = new WeakHashMap();
                this.ᲁᲈᲁᛶ = new WeakHashMap();
                this.ᛸᛳᛱᛷ = new WeakHashMap();
                this.ᲀᛵᛵᲁ = new WeakReference(null);
                break;
            case 6:
            case 7:
            default:
                this.ᛲᛲᛸᲈ = new ReentrantReadWriteLock();
                this.ᛸᛳᛱᛷ = new HashMap();
                break;
            case 8:
                this.ᲁᲈᲁᛶ = new ArrayDeque();
                this.ᛸᛳᛱᛷ = new ArrayDeque();
                this.ᲀᛵᛵᲁ = new ArrayDeque();
                break;
        }
    }

    public ᛶᛴᛲᲀ(ᛳᲀᲈᛵ r2, ᲀᲀᲁᲀ r3, ᛶᛱᛱᛶ r4) {
        this.ᛴᛱᛲᛵ = (byte) 17;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = new ᲀᛷᲇᛵ((byte) 16);
    }

    public ᛶᛴᛲᲀ(Socket socket) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        this.ᛲᛲᛸᲈ = socket;
        this.ᲁᲈᲁᛶ = new AtomicInteger();
        this.ᛸᛳᛱᛷ = new ᛷᛸᛳᛵ(this);
        this.ᲀᛵᛵᲁ = new ᲇᛲᲇᛲ(this);
    }

    public ᛶᛴᛲᲀ(ᲈᛲᛵᛷ r2, ᛴᲇᛵᛵ r3) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        AutofillManager autofillManager = (AutofillManager) r2.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            this.ᛸᛳᛱᛷ = autofillManager;
            r2.setImportantForAutofill(1);
            AutofillId autofillId = r2.getAutofillId();
            if (autofillId != null) {
                this.ᲀᛵᛵᲁ = autofillId;
                return;
            }
            throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("Required value was null.");
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Autofill service could not be located.");
        throw null;
    }

    public ᛶᛴᛲᲀ(ArrayList arrayList, ᲇᛴᛳᛶ r3, ᛶᛸᲀᲀ r4, ContentResolver contentResolver) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᛸᛳᛱᛷ = contentResolver;
        this.ᲀᛵᛵᲁ = arrayList;
    }

    public ᛶᛴᛲᲀ(LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView2, RelativeLayout relativeLayout4, TextView textView3) {
        this.ᛴᛱᛲᛵ = (byte) 13;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = relativeLayout;
        this.ᛸᛳᛱᛷ = textView;
        this.ᲀᛵᛵᲁ = textView3;
    }

    public ᛶᛴᛲᲀ(LinearLayout linearLayout, Button button, Button button2, Button button3, ImageView imageView, CustomRecyclerView customRecyclerView, TextView textView, TextView textView2) {
        this.ᛴᛱᛲᛵ = (byte) 10;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = button;
        this.ᛸᛳᛱᛷ = button3;
        this.ᲀᛵᛵᲁ = textView2;
    }

    public ᛶᛴᛲᲀ(ᛱᛵᛳᛷ r2, Context context, ᛷᛲᲁᛶ r4) {
        this.ᛴᛱᛲᛵ = (byte) 16;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = context;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛲᛲᛸᲈ = new WeakHashMap();
    }

    public ᛶᛴᛲᲀ(Method method, Method method2, Method method3, Method method4) {
        this.ᛴᛱᛲᛵ = (byte) 9;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-631974917574656L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632009277313024L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632043637051392L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-632086586724352L);
        this.ᛲᛲᛸᲈ = method;
        this.ᲁᲈᲁᛶ = method2;
        this.ᛸᛳᛱᛷ = method3;
        this.ᲀᛵᛵᲁ = method4;
    }

    public ᛶᛴᛲᲀ(File file) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        this.ᛸᛳᛱᛷ = new ᛸᛴᲇ((byte) 21);
        this.ᲁᲈᲁᛶ = file;
        this.ᛲᛲᛸᲈ = new ᲇᛱᛳᛶ((byte) 13);
    }

    public ᛶᛴᛲᲀ(WeakReference weakReference, WeakReference weakReference2, WeakReference weakReference3, WeakReference weakReference4) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1035594469216256L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1035620239020032L);
        this.ᛲᛲᛸᲈ = weakReference;
        this.ᲁᲈᲁᛶ = weakReference2;
        this.ᛸᛳᛱᛷ = weakReference3;
        this.ᲀᛵᛵᲁ = weakReference4;
    }

    public ᛶᛴᛲᲀ(Context context, ActionMode.Callback callback) {
        this.ᛴᛱᛲᛵ = (byte) 14;
        this.ᲁᲈᲁᛶ = context;
        this.ᛲᛲᛸᲈ = callback;
        this.ᲀᛵᛵᲁ = new ArrayList();
        this.ᛸᛳᛱᛷ = new ᛶᲀᲈᛳ(0);
    }

    public ᛶᛴᛲᲀ(ᲇᛴᛱᲇ r2) {
        this.ᛴᛱᛲᛵ = (byte) 15;
        this.ᛲᛲᛸᲈ = r2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᛶᛴᛲᲀ(ᲁᛸᲇᲁ r3) {
        this(new ᛸᛴᲀᲈ((Object) r3, (byte) 16));
        this.ᛴᛱᛲᛵ = (byte) 15;
    }
}

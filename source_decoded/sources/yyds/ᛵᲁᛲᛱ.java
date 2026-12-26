package yyds;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᛲᛱ {
    public static volatile ᛵᲁᛲᛱ ᛷᲈᛸᲀ;
    public static final Object ᲀᛵᛵᲁ = new Object();
    public final ᛱᲇᛵ ᛲᛲᛸᲈ;
    public final ᲇᛵᛵ ᛴᛱᛲᛵ;
    public final ReentrantReadWriteLock ᛶᛴᛵᲁ;
    public final Handler ᛸᛲᛵᲁ;
    public final ᲇᛷᛱᛶ ᛸᛳᛱᛷ;
    public final boolean ᲁᲈᲁᛶ;
    public volatile byte ᲇᛲᛲᛳ;
    public final ᛷᛳᲀᛲ ᲇᛸᛵᛶ;
    public final ᲇᛵᲇᛳ ᲈᛵᲇᛶ;

    public ᛵᲁᛲᛱ(ᛲᲁᲁᲁ r6) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.ᛶᛴᛵᲁ = reentrantReadWriteLock;
        this.ᲇᛲᛲᛳ = (byte) 3;
        ᲇᛵᛵ r1 = r6.ᛶᛴᛵᲁ;
        this.ᛴᛱᛲᛵ = r1;
        boolean z = r6.ᲈᛵᲇᛶ;
        this.ᲁᲈᲁᛶ = z;
        this.ᛸᛳᛱᛷ = r6.ᲇᛲᛲᛳ;
        this.ᛸᛲᛵᲁ = new Handler(Looper.getMainLooper());
        this.ᲈᛵᲇᛶ = new ᲇᛵᲇᛳ(0);
        this.ᛲᛲᛸᲈ = new ᛱᲇᛵ((byte) 27);
        ᛷᛳᲀᛲ r7 = new ᛷᛳᲀᛲ(this);
        this.ᲇᛸᛵᛶ = r7;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.ᲇᛲᛲᛳ = (byte) 0;
            } catch (Throwable th) {
                this.ᛶᛴᛵᲁ.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (ᲈᛵᲇᛶ() == 0) {
            try {
                r1.ᲈᛵᲇᛶ(new ᲈᲁᛳᲇ(r7));
            } catch (Throwable th2) {
                ᲇᛸᛵᛶ(th2);
            }
        }
    }

    public static ᛵᲁᛲᛱ ᛶᛴᛵᲁ() {
        ᛵᲁᛲᛱ r1;
        synchronized (ᲀᛵᛵᲁ) {
            r1 = ᛷᲈᛸᲀ;
            if (!(r1 != null)) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return r1;
    }

    public static boolean ᲇᛲᛲᛳ() {
        return ᛷᲈᛸᲀ != null;
    }

    public final void ᛲᛲᛸᲈ(ᛱᛴᛵᛷ r5) {
        ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(r5, "initCallback cannot be null");
        this.ᛶᛴᛵᲁ.writeLock().lock();
        try {
            if (this.ᲇᛲᛲᛳ == 1 || this.ᲇᛲᛲᛳ == 2) {
                this.ᛸᛲᛵᲁ.post(new ᛸᛱᛷᲇ(Arrays.asList(r5), this.ᲇᛲᛲᛳ, null));
            } else {
                this.ᲈᛵᲇᛶ.add(r5);
            }
        } finally {
            this.ᛶᛴᛵᲁ.writeLock().unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0094 A[Catch: all -> 0x00b2, TryCatch #1 {all -> 0x00b2, blocks: (B:37:0x005a, B:45:0x0084, B:47:0x008e, B:49:0x0091, B:51:0x0094, B:53:0x00a4, B:54:0x00a7, B:41:0x0067, B:43:0x0074), top: B:99:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4 A[Catch: all -> 0x00b2, TryCatch #1 {all -> 0x00b2, blocks: (B:37:0x005a, B:45:0x0084, B:47:0x008e, B:49:0x0091, B:51:0x0094, B:53:0x00a4, B:54:0x00a7, B:41:0x0067, B:43:0x0074), top: B:99:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    public final CharSequence ᛴᛱᛲᛵ(int i, int i2, int i3, CharSequence charSequence) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i4;
        int i5;
        ᲀᛶᛵᲀ[] r14;
        int spanStart;
        ᲈᛶᛵᲇ r3 = null;
        if (!(ᲈᛵᲇᛶ() == 1)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Not initialized yet");
            return null;
        }
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("end cannot be negative");
            return null;
        }
        if (!(i <= i2)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i <= charSequence.length())) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("start should be < than charSequence length");
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        ᛸᲀᲈᛷ r4 = (ᛸᲀᲈᛷ) this.ᲇᛸᛵᛶ.ᲈᛵᲇᛶ;
        r4.getClass();
        boolean z2 = charSequence instanceof ᲇᛲᛳᛲ;
        try {
            if (!z2) {
                try {
                    if (!(charSequence instanceof Spannable)) {
                        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, ᲀᛶᛵᲀ.class) <= i2) {
                            r3 = new ᲈᛶᛵᲇ();
                            r3.ᛴᛱᛲᛵ = false;
                            r3.ᛲᛲᛸᲈ = new SpannableString(charSequence);
                        }
                    }
                    if (r3 != null && (r14 = (ᲀᛶᛵᲀ[]) r3.ᛲᛲᛸᲈ.getSpans(i, i2, ᲀᛶᛵᲀ.class)) != null && r14.length > 0) {
                        for (ᲀᛶᛵᲀ r2 : r14) {
                            spanStart = r3.ᛲᛲᛸᲈ.getSpanStart(r2);
                            int spanEnd = r3.ᛲᛲᛸᲈ.getSpanEnd(r2);
                            if (spanStart != i2) {
                                r3.removeSpan(r2);
                            }
                            i = Math.min(spanStart, i);
                            i2 = Math.max(spanEnd, i2);
                        }
                    }
                    i4 = i;
                    i5 = i2;
                    if (i4 != i5 || i4 >= charSequence.length()) {
                        charSequence2 = charSequence;
                        if (!z2) {
                            return charSequence2;
                        }
                    } else {
                        charSequence2 = charSequence;
                        try {
                            ᲈᛶᛵᲇ r12 = (ᲈᛶᛵᲇ) r4.ᲁᛵᛵᛶ(charSequence2, i4, i5, Integer.MAX_VALUE, z, new ᛸᛴᲇ(r3, (ᛱᲇᛵ) r4.ᲁᲈᲁᛶ, (byte) 23));
                            if (r12 != null) {
                                Spannable spannable = r12.ᛲᛲᛸᲈ;
                                if (z2) {
                                    ((ᲇᛲᛳᛲ) charSequence2).ᲈᛵᲇᛶ();
                                }
                                return spannable;
                            }
                            if (!z2) {
                                return charSequence2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            if (z2) {
                                throw th;
                            }
                            ((ᲇᛲᛳᛲ) charSequence2).ᲈᛵᲇᛶ();
                            throw th;
                        }
                    }
                    ((ᲇᛲᛳᛲ) charSequence2).ᲈᛵᲇᛶ();
                    return charSequence2;
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th = th;
                    if (z2) {
                        throw th;
                    }
                    ((ᲇᛲᛳᛲ) charSequence2).ᲈᛵᲇᛶ();
                    throw th;
                }
            }
            ((ᲇᛲᛳᛲ) charSequence).ᛶᛴᛵᲁ();
            r3 = new ᲈᛶᛵᲇ((Spannable) charSequence);
            if (r3 != null) {
                while (i < r0) {
                    spanStart = r3.ᛲᛲᛸᲈ.getSpanStart(r2);
                    int spanEnd2 = r3.ᛲᛲᛸᲈ.getSpanEnd(r2);
                    if (spanStart != i2) {
                        r3.removeSpan(r2);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((ᲇᛲᛳᛲ) charSequence2).ᲈᛵᲇᛶ();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
    }

    public final void ᛸᛲᛵᲁ() {
        if (!(this.ᲁᲈᲁᛶ)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (ᲈᛵᲇᛶ() == 1) {
            return;
        }
        this.ᛶᛴᛵᲁ.writeLock().lock();
        try {
            if (this.ᲇᛲᛲᛳ == 0) {
                this.ᛶᛴᛵᲁ.writeLock().unlock();
                return;
            }
            this.ᲇᛲᛲᛳ = (byte) 0;
            this.ᛶᛴᛵᲁ.writeLock().unlock();
            ᛷᛳᲀᛲ r3 = this.ᲇᛸᛵᛶ;
            ᛵᲁᛲᛱ r0 = (ᛵᲁᛲᛱ) r3.ᛶᛴᛵᲁ;
            try {
                r0.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ(new ᲈᲁᛳᲇ(r3));
            } catch (Throwable th) {
                r0.ᲇᛸᛵᛶ(th);
            }
        } catch (Throwable th2) {
            this.ᛶᛴᛵᲁ.writeLock().unlock();
            throw th2;
        }
    }

    public final void ᲇᛸᛵᛶ(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.ᛶᛴᛵᲁ.writeLock().lock();
        try {
            this.ᲇᛲᛲᛳ = (byte) 2;
            arrayList.addAll(this.ᲈᛵᲇᛶ);
            this.ᲈᛵᲇᛶ.clear();
            this.ᛶᛴᛵᲁ.writeLock().unlock();
            this.ᛸᛲᛵᲁ.post(new ᛸᛱᛷᲇ(arrayList, this.ᲇᛲᛲᛳ, th));
        } catch (Throwable th2) {
            this.ᛶᛴᛵᲁ.writeLock().unlock();
            throw th2;
        }
    }

    public final int ᲈᛵᲇᛶ() {
        this.ᛶᛴᛵᲁ.readLock().lock();
        try {
            return this.ᲇᛲᛲᛳ;
        } finally {
            this.ᛶᛴᛵᲁ.readLock().unlock();
        }
    }
}

package yyds;

import android.graphics.Region;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᛵᲀ implements ᛳᛶᛲᛱ, ᛵᲈᛵ, ᲇᲁᛵᛸ, ᛴᛲᛲᛱ, ᛵᲁᲀᲁ, ᲈᛵᲈᲈ, ᛳᲁᛳᲇ, ᲇᛴᛱᲇ, ᛱᲁᲇᲇ, ᛲᛳᲁᛱ {
    public Object ᛴᛱᛲᛵ;

    public ᲁᲀᛵᲀ(byte b) {
        switch (b) {
            case 7:
                this.ᛴᛱᛲᛵ = new Region();
                break;
            case 11:
                this.ᛴᛱᛲᛵ = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 16:
                this.ᛴᛱᛲᛵ = ByteBuffer.allocate(8);
                break;
            default:
                this.ᛴᛱᛲᛵ = new LinkedHashSet();
                break;
        }
    }

    @Override // yyds.ᲇᛴᛱᲇ
    public final ᲁᛸᲇᲁ get(int i) {
        return (ᲈᲈᛴᛴ) this.ᛴᛱᛲᛵ;
    }

    public final void ᛲᲀᛳᛶ(ᛷᲈᛱᲇ r2) {
        ᛴᲇᛸᲁ r1 = (ᛴᲇᛸᲁ) this.ᛴᛱᛲᛵ;
        ᛷᲈᛱᲇ r0 = r1.ᛴᛱᛲᛵ;
        r0.ᲈᛵᲇᛶ = r2;
        r2.ᛶᛴᛵᲁ = r0;
        r1.ᛴᛱᛲᛵ = r2;
    }

    @Override // yyds.ᛵᲈᛵ
    public final void ᛳᲈᲁᛲ(float f) {
        ᛸᛸᛶᲀ r1 = (ᛸᛸᛶᲀ) this.ᛴᛱᛲᛵ;
        if (r1.isAttachedToWindow()) {
            r1.ᛷᲈᛸᲀ = f;
            r1.invalidate();
        }
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᛵᛷᛶ() {
        return ((ᛵᛷᲇᛶ) this.ᛴᛱᛲᛵ).ᲀᲈᛳᲁ();
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᛵᲇᛴᲇ(ᛴᛸᲁᛴ r1, ᛴᛸᲁᛴ r2, ᛴᛸᲁᛴ r3) {
        return ((ᛶᛴᛲᲀ) this.ᛴᛱᛲᛵ).ᛵᲇᛴᲇ(r1, r2, r3);
    }

    @Override // yyds.ᲈᛵᲈᲈ
    public final void ᛶᛱᛳᛸ() {
        Iterator it = ᲀᛵᛴᛶ.ᲁᛵᲀᛵ((Set) this.ᛴᛱᛲᛵ).iterator();
        while (it.hasNext()) {
            ((ᛶᲈᲁᛱ) it.next()).ᛶᛱᛳᛸ();
        }
    }

    @Override // yyds.ᛵᲁᲀᲁ
    public final boolean ᛶᛲᲁᲀ(Object obj, File file, ᛲᛷᛴᛶ r7) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        ᛶᛸᲀᲀ r4 = (ᛶᛸᲀᲀ) this.ᛴᛱᛲᛵ;
        byte[] bArr = (byte[]) r4.ᲇᛲᛲᛳ(byte[].class, 65536);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        r4.ᛲᛲᛸᲈ(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        r4.ᛲᛲᛸᲈ(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                r4.ᛲᛲᛸᲈ(bArr);
                return true;
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // yyds.ᛱᲁᲇᲇ, yyds.ᲁᲈᛱ
    public final boolean ᛶᛴᛵᲁ() {
        return false;
    }

    @Override // yyds.ᛳᛶᛲᛱ
    public final void ᛸᛲᛵᲁ(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.ᛴᛱᛲᛵ).setResultCode(i);
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᛸᛳᛱᛷ(View view) {
        return ᛵᛷᲇᛶ.ᛳᲈᲁᛲ(view) - ((ViewGroup.MarginLayoutParams) ((ᲈᲁᲀᲀ) view.getLayoutParams())).leftMargin;
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲀᛵᛵᲁ(long j, ᛴᛸᲁᛴ r9, ᛴᛸᲁᛴ r10, ᛴᛸᲁᛴ r11) {
        return ((ᛶᛴᛲᲀ) this.ᛴᛱᛲᛵ).ᲀᛵᛵᲁ(j, r9, r10, r11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // yyds.ᛴᛲᛲᛱ
    public final Object ᲁᛱᲇᛳ(ᛷᲁᲈᲈ r5, ᛲᛲᛷ r6) throws Throwable {
        ᲀᛷᛲᲈ r0;
        ᛶᛷᛱᛷ r4;
        if (r6 instanceof ᲀᛷᛲᲈ) {
            r0 = (ᲀᛷᛲᲈ) r6;
            int i = r0.ᲁᲈᛳᛸ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᲁᲈᛳᛸ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲀᛷᛲᲈ(this, r6);
            }
        } else {
            r0 = new ᲀᛷᛲᲈ(this, r6);
        }
        Object obj = r0.ᲀᛵᛵᲁ;
        int i2 = r0.ᲁᲈᛳᛸ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (i2 != 0) {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r4 = r0.ᛸᛳᛱᛷ;
            try {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r4.ᲇᲈᛱᛵ();
                return r2;
            } catch (Throwable th) {
                th = th;
                r4.ᲇᲈᛱᛵ();
                throw th;
            }
        }
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        ᛶᛷᛱᛷ r7 = new ᛶᛷᛱᛷ(r5, r0.ᛲᛲᛸᲈ);
        try {
            r0.ᛸᛳᛱᛷ = r7;
            r0.ᲁᲈᛳᛸ = 1;
            try {
                Object obj2 = ((ᛶᲀᲇᲁ) this.ᛴᛱᛲᛵ).ᛴᛱᛲᛵ(r7, r0);
                ᛱᲇᛶ r8 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj2 != r8) {
                    obj2 = r2;
                }
                if (obj2 == r8) {
                    return r8;
                }
                r4 = r7;
                r4.ᲇᲈᛱᛵ();
                return r2;
            } catch (Throwable th2) {
                th = th2;
                r4 = r7;
                r4.ᲇᲈᛱᛵ();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void ᲁᛵᛵᛶ(View view, int i, boolean z) {
        ((AutofillManager) this.ᛴᛱᛲᛵ).notifyViewVisibilityChanged(view, i, z);
    }

    @Override // yyds.ᛳᛶᛲᛱ
    public final void ᲁᲈᛳᛸ() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // yyds.ᲁᲈᛱ
    public final long ᲁᲈᲁᛶ(ᛴᛸᲁᛴ r1, ᛴᛸᲁᛴ r2, ᛴᛸᲁᛴ r3) {
        return ((ᛶᛴᛲᲀ) this.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ(r1, r2, r3);
    }

    @Override // yyds.ᛲᛳᲁᛱ
    public final void ᲇᛲᛲᛳ(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.ᛴᛱᛲᛵ)) {
            ((ByteBuffer) this.ᛴᛱᛲᛵ).position(0);
            messageDigest.update(((ByteBuffer) this.ᛴᛱᛲᛵ).putLong(l.longValue()).array());
        }
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᲇᛸᛵᛶ() {
        ᛵᛷᲇᛶ r1 = (ᛵᛷᲇᛶ) this.ᛴᛱᛲᛵ;
        return r1.ᲁᛱᲇᛳ - r1.ᛶᲈᛸ();
    }

    public final void ᲇᲀᛴᛸ(ᛱᲈᲇᲁ r4) {
        ((Region) this.ᛴᛱᛲᛵ).set(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ, r4.ᲇᛲᛲᛳ, r4.ᛸᛲᛵᲁ);
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final View ᲇᲈᛱᛵ(int i) {
        return ((ᛵᛷᲇᛶ) this.ᛴᛱᛲᛵ).ᛵᲇᛴᲇ(i);
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲇᲈᛷᲈ(long j, ᛴᛸᲁᛴ r9, ᛴᛸᲁᛴ r10, ᛴᛸᲁᛴ r11) {
        return ((ᛶᛴᛲᲀ) this.ᛴᛱᛲᛵ).ᲇᲈᛷᲈ(j, r9, r10, r11);
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᲈᛶᛱᛳ(View view) {
        return ᛵᛷᲇᛶ.ᲁᛵᛵᛶ(view) + ((ViewGroup.MarginLayoutParams) ((ᲈᲁᲀᲀ) view.getLayoutParams())).rightMargin;
    }

    public /* synthetic */ ᲁᲀᛵᲀ(Object obj, boolean z) {
        this.ᛴᛱᛲᛵ = obj;
    }
}

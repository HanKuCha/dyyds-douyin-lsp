package yyds;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᛵᛶ implements ᛱᲇᛷᛷ, ᛴᛵᛴᛲ, ᲇᛵᛵ, ᲇᛸᲀᛸ {
    public final Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᛳᛷᛵᛶ(Context context) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = context.getApplicationContext();
    }

    @Override // yyds.ᲇᛸᲀᛸ
    public final Object get() {
        return (ConnectivityManager) this.ᛲᛲᛸᲈ.getSystemService("connectivity");
    }

    @Override // yyds.ᛴᛵᛴᛲ
    public final Class ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // yyds.ᛴᛵᛴᛲ
    public final Object ᛸᛲᛵᲁ(Resources.Theme theme, Resources resources, int i) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return resources.openRawResourceFd(i);
            default:
                return resources.openRawResource(i);
        }
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r4) {
        byte b = this.ᛴᛱᛲᛵ;
        Context context = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲇᛲᛲᛷ(context, this);
            case 1:
                return new ᲇᛲᛲᛷ(context, this);
            case 2:
            case 3:
            default:
                return new ᲇᛲᛲᛷ(context, r4.ᛲᛲᛸᲈ(Integer.class, InputStream.class));
            case 4:
                return new ᛱᛸᲁᛸ(context, (byte) 1);
        }
    }

    @Override // yyds.ᛴᛵᛴᛲ
    public final void ᲇᛲᛲᛳ(Object obj) throws IOException {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((AssetFileDescriptor) obj).close();
                break;
            default:
                ((InputStream) obj).close();
                break;
        }
    }

    @Override // yyds.ᲇᛵᛵ
    public final void ᲈᛵᲇᛶ(ᛲᛸᛸᛲ r9) {
        ᛲᲇᛲᛱ r7 = new ᛲᲇᛲᛱ("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), r7);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ᛷᛸᛷᲀ(this, r9, threadPoolExecutor, (byte) 2));
    }

    public /* synthetic */ ᛳᛷᛵᛶ(Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
    }
}

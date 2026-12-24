package yyds;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public class ᛷᛲᛴᛵ implements ᲇᛴᛳᛶ, ᲇᛷᛱᛸ, ᛱᲇᛷᛷ, ᛸᛶᛷᲈ, ᲁᲁᛴᛸ, ᛷᛵᛳᲀ, ᛵᲀᛷᛸ, ᛳᛶᛲ, ᲁᲁᲀ {
    public static final String[] ᲁᲈᲁᛶ = {"_data"};
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᛷᛲᛴᛵ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 6:
                ᛵᛸᛷᲈ r2 = new ᛵᛸᛷᲈ();
                r2.ᛶᛴᛵᲁ = ᛷᲈᲈᛳ.ᛶᛴᛵᲁ;
                this.ᛲᛲᛸᲈ = r2;
                break;
            case 11:
                this.ᛲᛲᛸᲈ = new ArrayDeque();
                break;
            case 13:
                this.ᛲᛲᛸᲈ = new ThreadLocal();
                break;
            case 21:
                this.ᛲᛲᛸᲈ = new ArrayList();
                break;
            default:
                this.ᛲᛲᛸᲈ = new ᛱᛴᛸ(this);
                break;
        }
    }

    public static void ᛲᲀᛳᛶ(ᛷᛲᛴᛵ r1) {
        ((ᛷᛵᲁᛶ) r1.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
    }

    private final void ᛸᛳᛶᲁ() {
    }

    @Override // yyds.ᲁᲁᛴᛸ
    public final void ᛲᛲᛸᲈ() {
        switch (this.ᛴᛱᛲᛵ) {
            case 5:
                ᛱᛷᲇᛸ r2 = ((ᛳᛳᛸᛳ) this.ᛲᛲᛸᲈ).ᲈᛶᛱᛳ;
                if (!r2.ᛸᛲᲁᲀ()) {
                    r2.getClass();
                    if (r2.ᛶᛱᛸᛲ()) {
                        r2.ᛶᛵ();
                    }
                }
                break;
            default:
                ᛳᲇᲇᛶ r3 = ((ᲇᲇᛶᲀ) this.ᛲᛲᛸᲈ).ᛲᛴᲁᛷ;
                if (!r3.ᛳᲁᲇ() && r3.ᛴᛸᲁᛷ()) {
                    ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛵᛲᛷᛳ(r3, (byte) 1));
                    break;
                }
                break;
        }
    }

    public void ᛲᛴᲁᛷ(int i, ᛴᛲᲈᲇ r2, String str, Bundle bundle) {
    }

    public final ᛱᛱᛷᛲ ᛳᲈᲁᛲ() {
        ᛱᛱᛷᛲ r0 = new ᛱᛱᛷᛲ();
        r0.ᛶᛴᛵᲁ = (ᛷᛵᲁᛶ) this.ᛲᛲᛸᲈ;
        return r0;
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final boolean ᛴᛱᛲᛵ(ᛳᛱᛶᲈ r1, MenuItem menuItem) {
        ᛳᲁᛳᲇ r0 = ((ActionMenuView) this.ᛲᛲᛸᲈ).ᲇᛵᲀᛷ;
        if (r0 == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((ᲁᲀᛵᲀ) r0).ᛴᛱᛲᛵ).ᛶᛲᲈᲈ.ᛲᛲᛸᲈ).iterator();
        if (!it.hasNext()) {
            return false;
        }
        ((ᛷᲁᲇᛵ) it.next()).getClass();
        throw null;
    }

    public final boolean ᛵᛷᛶ(int i, int i2) {
        ᲁᲈᛷᛶ r1 = (ᲁᲈᛷᛶ) this.ᛲᛲᛸᲈ;
        Object obj = r1.ᛴᛱᛲᛵ.get(i);
        Object obj2 = r1.ᛲᛲᛸᲈ.get(i2);
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 != null) {
            return ((ᛳᛴᛱᛸ) r1.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ).ᲇᛲᛲᛳ(obj, obj2);
        }
        return false;
    }

    public final ᲈᛳᛳᛲ ᛵᲇᛴᲇ() {
        ᲈᛳᛳᛲ r0 = new ᲈᛳᛳᛲ();
        r0.ᛶᛴᛵᲁ = (ᛷᛵᲁᛶ) this.ᛲᛲᛸᲈ;
        return r0;
    }

    public final ᛷᲇᛸᛸ ᛶᛱᛳᛸ() {
        ᛵᲁᛲᛱ r0 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
        if (r0.ᲈᛵᲇᛶ() == 1) {
            return new ᛷᛷᛶᲇ(true);
        }
        ᛳᛷᲀᛴ r1 = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
        r0.ᛲᛲᛸᲈ(new ᲈᛶᲇᛲ(r1, this));
        return r1;
    }

    @Override // yyds.ᲁᲁᲀ
    public final void ᛶᛲᲁᲀ() {
        ((NestedScrollView) this.ᛲᛲᛸᲈ).ᛸᛳᛱᛷ.abortAnimation();
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final void ᛶᛴᛵᲁ(ᛳᛱᛶᲈ r1) {
        ᛸᛴᲀᲈ r0 = ((ActionMenuView) this.ᛲᛲᛸᲈ).ᛳᲈᲁᛲ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ(r1);
        }
    }

    @Override // yyds.ᲇᛴᛳᛶ
    public final Cursor ᛷᲈᛸᲀ(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.ᛲᛲᛸᲈ).query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, ᲁᲈᲁᛶ, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᛸᛲᛵᲁ(ᲀᛲᲁᛸ r5) {
        Aweme aweme = null;
        switch (this.ᛴᛱᛲᛵ) {
            case 12:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1136182603288576L);
                ᲈᛲᲀᛸ r4 = ᲈᛲᲀᛸ.ᛲᛲᛸᲈ;
                Object obj = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r5.ᲈᛵᲇᛶ);
                aweme = obj instanceof Aweme ? (Aweme) obj : null;
                r4.getClass();
                ᲈᛲᲀᛸ.ᛲᲁᛷᛶ(aweme, false);
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1320672923488256L);
                try {
                    ᲀᛸᲁᛱ r6 = ((ᲇᲀᛲᛲ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ;
                    if (r6 != null) {
                        r6.ᲁᲈᲁᛶ(r5);
                        aweme = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                } catch (Throwable th) {
                    aweme = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(aweme);
                if (th2 != null) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1320711578193920L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                }
                break;
        }
    }

    @Override // yyds.ᛸᛶᛷᲈ
    public final ᛴᛴᲁᛲ ᛸᛳᛱᛷ(AssetManager assetManager, String str) {
        return new ᲈᛸᲈᛳ(assetManager, str, (byte) 0);
    }

    public ᛴᛲᲈᲇ ᛸᛴᲈᛳ(int i) {
        return null;
    }

    @Override // yyds.ᲁᲁᲀ
    public final float ᲀᛵᛵᲁ() {
        return -((NestedScrollView) this.ᛲᛲᛸᲈ).getVerticalScrollFactorCompat();
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r3) {
        return new ᲇᛲᛲᛷ((AssetManager) this.ᛲᛲᛸᲈ, this, (byte) 0);
    }

    public boolean ᲁᛵᛵᛶ(int i, int i2, Bundle bundle) {
        return false;
    }

    public ᛴᛲᲈᲇ ᲁᛵᲀᛵ(int i) {
        return null;
    }

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᲁᲈᛳᛸ(ᲀᛶᲀᛶ r5) {
        Object obj = null;
        switch (this.ᛴᛱᛲᛵ) {
            case 12:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1136221257994240L);
                ᛷᛶᲀᛲ r0 = ᛷᛶᲀᛲ.ᛲᛲᛸᲈ;
                Object obj2 = r5.ᛶᛴᛵᲁ;
                r0.getClass();
                ViewGroup viewGroup = ᛷᛶᲀᛲ.ᲀᲈᛳᲁ(obj2);
                if (viewGroup != null) {
                    ᲀᛵᲁᛸ r4 = (ᲀᛵᲁᛸ) this.ᛲᛲᛸᲈ;
                    Object obj3 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r5.ᲈᛵᲇᛶ);
                    Aweme aweme = obj3 instanceof Aweme ? (Aweme) obj3 : null;
                    String str = aweme != null ? aweme.aid : null;
                    r4.getClass();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-951060922896384L);
                    if (r4.ᲈᛵᲇᛶ.get() == viewGroup && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᲇᛲᛲᛳ, str)) {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-951082397732864L);
                        if (r4.ᲈᛵᲇᛶ.get() == viewGroup) {
                            r4.ᲈᛵᲇᛶ.clear();
                            r4.ᲇᛲᛲᛳ = null;
                            r4.ᛶᛴᛵᲁ(true);
                        }
                    }
                    ᛴᛵᛲᲈ.ᲈᛵᲇᛶ(viewGroup);
                }
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1320797477539840L);
                try {
                    ᲀᛸᲁᛱ r6 = ((ᲇᲀᛲᛲ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ;
                    if (r6 != null) {
                        r6.ᲁᲈᲁᛶ(r5);
                        obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                    }
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1320836132245504L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th2);
                }
                break;
        }
    }

    @Override // yyds.ᛳᛶᛲ
    public final Object ᲁᲈᲁᛶ() {
        ᛲᛸᛱᲇ r2 = (ᛲᛸᛱᲇ) this.ᛲᛲᛸᲈ;
        return new ᛱᛴᛶᛲ((ᛳᲈᲁᛴ) r2.ᲇᛲᛲᛳ, (ᛸᲀᲈᛷ) r2.ᛸᛲᛵᲁ);
    }

    @Override // yyds.ᲁᲁᲀ
    public final boolean ᲇᛲᛲᛳ(float f) {
        if (f == 0.0f) {
            return false;
        }
        ᛶᛲᲁᲀ();
        ((NestedScrollView) this.ᛲᛲᛸᲈ).ᲀᛵᛵᲁ((int) f);
        return true;
    }

    @Override // yyds.ᛷᛵᛳᲀ
    public final Object ᲇᛸᛵᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case 8:
                return this.ᛲᛲᛸᲈ;
            default:
                ᛸᛵᲀᛷ r1 = (ᛸᛵᲀᛷ) this.ᛲᛲᛸᲈ;
                r1.reset();
                return r1;
        }
    }

    public final boolean ᲇᲈᛱᛵ(int i, int i2) {
        ᲁᲈᛷᛶ r1 = (ᲁᲈᛷᛶ) this.ᛲᛲᛸᲈ;
        Object obj = r1.ᛴᛱᛲᛵ.get(i);
        Object obj2 = r1.ᛲᛲᛸᲈ.get(i2);
        if (obj != null) {
            if (obj2 != null) {
                return ((ᛳᛴᛱᛸ) r1.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ(obj, obj2);
            }
        } else if (obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    public final int ᲇᲈᛷᲈ(int i) {
        int[] iArr = ((DialogXBaseRelativeLayout) this.ᛲᛲᛸᲈ).ᛶᛱᛳᛸ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i);
        if (i2 == 0) {
            return iArr[0];
        }
        if (i2 == 1) {
            return iArr[1];
        }
        if (i2 == 2) {
            return iArr[2];
        }
        if (i2 != 3) {
            return 0;
        }
        return iArr[3];
    }

    public final void ᲈᛴᛱᲇ(int i, int i2) {
        ᲁᲈᛷᛶ r1 = (ᲁᲈᛷᛶ) this.ᛲᛲᛸᲈ;
        Object obj = r1.ᛴᛱᛲᛵ.get(i);
        Object obj2 = r1.ᛲᛲᛸᲈ.get(i2);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
    }

    @Override // yyds.ᛷᛵᛳᲀ
    public final void ᲈᛵᲇᛶ() {
        switch (this.ᛴᛱᛲᛵ) {
            case 8:
                break;
            default:
                ((ᛸᛵᲀᛷ) this.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ();
                break;
        }
    }

    public final void ᲈᛶᛱᛳ() {
        ((ᛸᲈᛸᲀ) this.ᛲᛲᛸᲈ).getClass();
    }

    public /* synthetic */ ᛷᛲᛴᛵ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    public ᛷᛲᛴᛵ(InputStream inputStream, ᛶᛸᲀᲀ r3) {
        this.ᛴᛱᛲᛵ = (byte) 23;
        ᛸᛵᲀᛷ r0 = new ᛸᛵᲀᛷ(inputStream, r3);
        this.ᛲᛲᛸᲈ = r0;
        r0.mark(5242880);
    }

    public ᛷᛲᛴᛵ(ᲀᛳᛱᛵ r2) {
        this.ᛴᛱᛲᛵ = (byte) 19;
        this.ᛲᛲᛸᲈ = Collections.unmodifiableMap(new HashMap(r2.ᛶᛴᛵᲁ));
    }

    public ᛷᛲᛴᛵ(Context context) {
        this.ᛴᛱᛲᛵ = (byte) 24;
        this.ᛲᛲᛸᲈ = new ᛳᛷᛵᛶ(context, (byte) 3);
    }

    public ᛷᛲᛴᛵ(ᛸᛴᛱᛷ r1) {
        this.ᛴᛱᛲᛵ = (byte) 26;
        this.ᛲᛲᛸᲈ = new CopyOnWriteArrayList();
    }

    public ᛷᛲᛴᛵ(TextView textView) {
        this.ᛴᛱᛲᛵ = (byte) 15;
        this.ᛲᛲᛸᲈ = new ᲀᛴᛸᛷ(textView);
    }

    public ᛷᛲᛴᛵ(EditText editText) {
        this.ᛴᛱᛲᛵ = (byte) 14;
        this.ᛲᛲᛸᲈ = new ᛸᛴᲇ(editText, (byte) 22);
    }

    public /* synthetic */ ᛷᛲᛴᛵ(byte b, boolean z) {
        this.ᛴᛱᛲᛵ = b;
    }

    public ᛷᛲᛴᛵ(int i) {
        this.ᛴᛱᛲᛵ = (byte) 29;
        this.ᛲᛲᛸᲈ = ᲀᛷᛷᛱ.ᲇᛸᛵᛶ(new int[i]);
    }
}

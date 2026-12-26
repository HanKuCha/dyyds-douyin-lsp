package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᛷᛱ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public static final ᲈᲇᛷᛱ ᛱᛸᛷᛸ;
    public static final ᲈᲇᛷᛱ ᛲᛴᲁᛷ;
    public static final ᲈᲇᛷᛱ ᛲᲀᛳᛶ;
    public static final ᲈᲇᛷᛱ ᛳᲈᲁᛲ;
    public static final ᲈᲇᛷᛱ ᛵᛱᛲᛴ;
    public static final ᲈᲇᛷᛱ ᛵᛷᛶ;
    public static final ᲈᲇᛷᛱ ᛵᛸᛵᛴ;
    public static final ᲈᲇᛷᛱ ᛵᲇᛴᲇ;
    public static final ᲈᲇᛷᛱ ᛶᛱᛳᛸ;
    public static final ᲈᲇᛷᛱ ᛶᛲᲁᲀ;
    public static final ᲈᲇᛷᛱ ᛶᲈᛸ;
    public static final ᲈᲇᛷᛱ ᛷᲀᛴᛱ;
    public static final ᲈᲇᛷᛱ ᛷᲈᛸᲀ;
    public static final ᲈᲇᛷᛱ ᛸᛳᛱᛷ;
    public static final ᲈᲇᛷᛱ ᛸᛳᛶᲁ;
    public static final ᲈᲇᛷᛱ ᛸᛴᲈᛳ;
    public static final ᲈᲇᛷᛱ ᲀᛵᛵᲁ;
    public static final ᲈᲇᛷᛱ ᲀᲈᛳᲁ;
    public static final ᲈᲇᛷᛱ ᲁᛱᲀᲈ;
    public static final ᲈᲇᛷᛱ ᲁᛱᲇᛳ;
    public static final ᲈᲇᛷᛱ ᲁᛵᛵᛶ;
    public static final ᲈᲇᛷᛱ ᲁᛵᲀᛵ;
    public static final ᲈᲇᛷᛱ ᲁᲈᛳᛸ;
    public static final ᲈᲇᛷᛱ ᲁᲈᲁᛶ;
    public static final ᲈᲇᛷᛱ ᲇᛵᲀᛷ;
    public static final ᲈᲇᛷᛱ ᲇᲀᛴᛸ;
    public static final ᲈᲇᛷᛱ ᲇᲈᛱᛵ;
    public static final ᲈᲇᛷᛱ ᲇᲈᛷᲈ;
    public static final ᲈᲇᛷᛱ ᲈᛴᛱᲇ;
    public static final ᲈᲇᛷᛱ ᲈᛶᛱᛳ;
    public final /* synthetic */ byte ᛲᛲᛸᲈ;

    static {
        int i = 0;
        ᲁᲈᲁᛶ = new ᲈᲇᛷᛱ(i, (byte) 0);
        ᛸᛳᛱᛷ = new ᲈᲇᛷᛱ(i, (byte) 1);
        ᲀᛵᛵᲁ = new ᲈᲇᛷᛱ(i, (byte) 2);
        ᛷᲈᛸᲀ = new ᲈᲇᛷᛱ(i, (byte) 3);
        ᲁᲈᛳᛸ = new ᲈᲇᛷᛱ(i, (byte) 4);
        ᛶᛲᲁᲀ = new ᲈᲇᛷᛱ(i, (byte) 5);
        ᲁᛱᲇᛳ = new ᲈᲇᛷᛱ(i, (byte) 6);
        ᛲᛴᲁᛷ = new ᲈᲇᛷᛱ(i, (byte) 7);
        ᲇᲈᛱᛵ = new ᲈᲇᛷᛱ(i, (byte) 8);
        ᛵᛷᛶ = new ᲈᲇᛷᛱ(i, (byte) 9);
        ᛸᛳᛶᲁ = new ᲈᲇᛷᛱ(i, (byte) 10);
        ᲁᛵᲀᛵ = new ᲈᲇᛷᛱ(i, (byte) 11);
        ᲈᛶᛱᛳ = new ᲈᲇᛷᛱ(i, (byte) 12);
        ᛵᲇᛴᲇ = new ᲈᲇᛷᛱ(i, (byte) 13);
        ᛸᛴᲈᛳ = new ᲈᲇᛷᛱ(i, (byte) 14);
        ᲈᛴᛱᲇ = new ᲈᲇᛷᛱ(i, (byte) 15);
        ᛶᛱᛳᛸ = new ᲈᲇᛷᛱ(i, (byte) 16);
        ᲇᲈᛷᲈ = new ᲈᲇᛷᛱ(i, (byte) 17);
        ᛳᲈᲁᛲ = new ᲈᲇᛷᛱ(i, (byte) 18);
        ᛲᲀᛳᛶ = new ᲈᲇᛷᛱ(i, (byte) 19);
        ᲁᛵᛵᛶ = new ᲈᲇᛷᛱ(i, (byte) 20);
        ᲇᲀᛴᛸ = new ᲈᲇᛷᛱ(i, (byte) 21);
        ᛱᛸᛷᛸ = new ᲈᲇᛷᛱ(i, (byte) 22);
        ᲇᛵᲀᛷ = new ᲈᲇᛷᛱ(i, (byte) 23);
        ᲀᲈᛳᲁ = new ᲈᲇᛷᛱ(i, (byte) 24);
        ᛶᲈᛸ = new ᲈᲇᛷᛱ(i, (byte) 25);
        ᛵᛸᛵᛴ = new ᲈᲇᛷᛱ(i, (byte) 26);
        ᲁᛱᲀᲈ = new ᲈᲇᛷᛱ(i, (byte) 27);
        ᛷᲀᛴᛱ = new ᲈᲇᛷᛱ(i, (byte) 28);
        ᛵᛱᛲᛴ = new ᲈᲇᛷᛱ(i, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲈᲇᛷᛱ(int i, byte b) {
        super(i);
        this.ᛲᛲᛸᲈ = b;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        Choreographer choreographer;
        ᛲᛲᛷ r0 = null;
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛳᛶᲀ.ᛶᛴᛵᲁ("LocalConfiguration");
                throw null;
            case 1:
                ᲁᛳᛶᲀ.ᛶᛴᛵᲁ("LocalContext");
                throw null;
            case 2:
                ᲁᛳᛶᲀ.ᛶᛴᛵᲁ("LocalImageVectorCache");
                throw null;
            case 3:
                ᲁᛳᛶᲀ.ᛶᛴᛵᲁ("LocalResourceIdCache");
                throw null;
            case 4:
                ᲁᛳᛶᲀ.ᛶᛴᛵᲁ("LocalView");
                throw null;
            case 5:
                return UUID.randomUUID();
            case 6:
                return Boolean.FALSE;
            case 7:
                return "DEFAULT_TEST_TAG";
            case 8:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    ᛳᛶᲈᲇ r1 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                    choreographer = (Choreographer) ᲀᛷᛷᛱ.ᛶᲈᛸ(ᛲᲀᛷᛲ.ᛶᛴᛵᲁ, new ᛵᲁᛵᲈ(2, r0, (byte) 0));
                }
                ᲁᛶᛸ r5 = new ᲁᛶᛸ(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(r5, r5.ᲇᲈᛱᛵ);
            case 9:
            case 10:
                return null;
            case 11:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalAutofillManager");
                throw null;
            case 12:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalAutofillTree");
                throw null;
            case 13:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalClipboard");
                throw null;
            case 14:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalClipboardManager");
                throw null;
            case 15:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalDensity");
                throw null;
            case 16:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalFocusManager");
                throw null;
            case 17:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalFontFamilyResolver");
                throw null;
            case 18:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalFontLoader");
                throw null;
            case 19:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalGraphicsContext");
                throw null;
            case 20:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalHapticFeedback");
                throw null;
            case 21:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalInputManager");
                throw null;
            case 22:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalLayoutDirection");
                throw null;
            case 23:
                return null;
            case 24:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalProvidableLocaleList");
                throw null;
            case 25:
                return Boolean.FALSE;
            case 26:
            case 27:
                return null;
            case 28:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalTextToolbar");
                throw null;
            default:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalUriHandler");
                throw null;
        }
    }
}

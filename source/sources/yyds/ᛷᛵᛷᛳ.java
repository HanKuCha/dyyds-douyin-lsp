package yyds;

import android.app.AppOpsManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛷᛵᛷᛳ {
    public static final ᲁᛷᛷᛴ ᛶᛴᛵᲁ = new ᲁᛷᛷᛴ(2010574593, false, new ᛷᛵᛱᛸ(3));
    public static final Type[] ᲈᛵᲇᛶ = new Type[0];
    public static final byte[] ᲇᛲᛲᛳ = {48, 49, 53, 0};
    public static final byte[] ᛸᛲᛵᲁ = {48, 49, 48, 0};
    public static final byte[] ᲇᛸᛵᛶ = {48, 48, 57, 0};
    public static final byte[] ᛴᛱᛲᛵ = {48, 48, 53, 0};
    public static final byte[] ᛲᛲᛸᲈ = {48, 48, 49, 0};
    public static final byte[] ᲁᲈᲁᛶ = {48, 48, 49, 0};
    public static final byte[] ᛸᛳᛱᛷ = {48, 48, 50, 0};

    public static Type ᛲᛲᛸᲈ(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new ᲀᛵᛳᛸ(ᛲᛲᛸᲈ(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new ᛶᛵᲁ(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new ᲀᛵᛳᛸ(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new ᛲᛴᛷ(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static Class ᛲᛴᲁᛷ(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) ᛲᛴᲁᛷ(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return ᛲᛴᲁᛷ(((WildcardType) type).getUpperBounds()[0]);
        }
        ᛶᲀᲁᛲ.ᛷᲈᛸᲀ("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
        return null;
    }

    public static ᲁᛷᛱᛷ ᛴᛱᛲᛵ(ᲁᛷᛱᛷ r1) {
        ᛴᲈᛱᛷ r0 = r1.ᛴᛱᛲᛵ;
        r0.ᲈᛵᲇᛶ();
        return r0.ᲁᛱᲇᛳ > 0 ? r1 : ᲁᛷᛱᛷ.ᛲᛲᛸᲈ;
    }

    public static final boolean ᛵᛷᛶ(ᲀᛷᲈᲁ r1) {
        if (r1.ᛶᛲᲁᲀ == null) {
            return false;
        }
        ᲀᛷᲈᲁ r0 = r1.ᛸᛳᛶᲁ();
        return (r0 != null ? r0.ᛶᛲᲁᲀ : null) == null || r1.ᛵᛸᛵᛴ.ᲈᛵᲇᛶ;
    }

    public static final void ᛵᲇᛴᲇ(ᛶᛴᛲᛵ r3, ᛲᛲᛷ r4, boolean z) {
        Object obj = r3.ᛸᛴᲈᛳ();
        Throwable th = r3.ᲇᛸᛵᛶ(obj);
        Object obj2 = th != null ? new ᛴᲇᛴᛶ(th) : r3.ᛴᛱᛲᛵ(obj);
        if (!z) {
            r4.ᛷᲈᛸᲀ(obj2);
            return;
        }
        ᛴᛷᛴᛸ r5 = (ᛴᛷᛴᛸ) r4;
        ᲀᛶᛲᲀ r6 = r5.ᲀᛵᛵᲁ;
        Object obj3 = r5.ᲁᲈᛳᛸ;
        ᲁᲇᛷᛱ r1 = r6.ᛶᛴᛵᲁ();
        Object obj4 = ᛲᛸᛸᛲ.ᲈᛴᛱᲇ(r1, obj3);
        ᲀᛷᛱᛱ r7 = obj4 != ᛲᛸᛸᛲ.ᛸᛲᛵᲁ ? ᛴᛸᛳᛶ.ᛲᲀᛳᛶ(r6, r1, obj4) : null;
        try {
            r5.ᲀᛵᛵᲁ.ᛷᲈᛸᲀ(obj2);
            if (r7 == null || r7.ᛳᛵᲀᛶ()) {
            }
        } finally {
            if (r7 == null || r7.ᛳᛵᲀᛶ()) {
                ᛲᛸᛸᛲ.ᲁᛵᲀᛵ(r1, obj4);
            }
        }
    }

    public static final Object ᛶᛱᛳᛸ(ᲁᛸᛸᲀ r1, ᲁᛸᛸᲀ r2, ᛶᲀᲇᲁ r3) throws Throwable {
        Object obj;
        Object obj2;
        try {
            ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r3);
            obj = r3.ᛴᛱᛲᛵ(r2, r1);
        } catch (Throwable th) {
            obj = new ᲈᛸᛷᛶ(th, false);
        }
        ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (obj == r4 || (obj2 = r1.ᛶᛷᛷᛶ(obj)) == ᛵᛳᲁᲈ.ᛲᛲᛸᲈ) {
            return r4;
        }
        if (obj2 instanceof ᲈᛸᛷᛶ) {
            throw ((ᲈᛸᛷᛶ) obj2).ᛶᛴᛵᲁ;
        }
        return ᛵᛳᲁᲈ.ᲇᲀᛴᛸ(obj2);
    }

    public static ᛲᲁᛶᛱ ᛶᛲᲁᲀ(JSONObject jSONObject) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400387516502016L);
        String strOptString = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400408991338496L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400426171207680L));
        String strOptString2 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400430466174976L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400451941011456L));
        if (strOptString2.length() == 0) {
            String strOptString3 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400456235978752L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400490595717120L));
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400494890684416L);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401272279764992L)) && strOptString3.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401285164666880L))) {
                strOptString2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401298049568768L);
            } else {
                strOptString2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(strOptString, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401319524405248L)) ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401332409307136L) : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401358179110912L);
            }
        }
        String str = strOptString2;
        String strOptString4 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400559315193856L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400572200095744L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400576495063040L);
        String strOptString5 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400640919572480L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400679574278144L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400683869245440L);
        String strOptString6 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400748293754880L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400778358525952L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400782653493248L);
        String strOptString7 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400847078002688L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400881437741056L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400885732708352L);
        String strOptString8 = jSONObject.optString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400950157217792L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400971632054272L));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1400975927021568L);
        return new ᛲᲁᛶᛱ(strOptString4, strOptString5, strOptString6, strOptString7, strOptString, strOptString8, jSONObject.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401040351531008L), 0L), jSONObject.optLong(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401087596171264L), 0L), ᛸᛳᛶᲁ(jSONObject, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401126250876928L)), ᛸᛳᛶᲁ(jSONObject, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401173495517184L)), ᛸᛳᛶᲁ(jSONObject, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401229330092032L)), str);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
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
    public static final void ᛶᛴᛵᲁ(ᛱᛶᛷᛳ r11, ᲁᛷᛷᛴ r12, ᛶᲁᲀᲁ r13, int i) {
        boolean z;
        ᛸᛳᲇᲇ r14;
        r13.ᲇᛳᛸᛱ(-149765515);
        ᛸᛶᲇᲁ r0 = r13.ᛶᛱᛳᛸ;
        ᲁᲁᛶ r1 = r13.ᲁᲈᛳᛸ();
        r13.ᲀᛱᛶ(201, ᛱᛶᛲᛵ.ᲈᛵᲇᛶ);
        Object obj = r13.ᛶᛲᲈᲈ();
        ᲁᛳᲇᛶ r2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) ? null : (ᲁᛳᲇᛶ) obj;
        ᛵᛵᛶᲀ r3 = (ᛵᛵᛶᲀ) r11.ᛴᛱᛲᛵ;
        ᲁᛳᲇᛶ r5 = r3.ᲇᛲᛲᛳ(r11, r2);
        boolean zEquals = r5.equals(r2);
        if (!zEquals) {
            r13.ᲇᛴᲈᲈ(r5);
        }
        if (!r13.ᛸᛲᲁᲀ) {
            ᲁᛳᲁᛵ r6 = r13.ᛶᲈᛸ;
            ᲁᲁᛶ r7 = (ᲁᲁᛶ) r6.ᲈᛵᲇᛶ(r6.ᲈᛵᲇᛶ, r6.ᛲᛲᛸᲈ);
            if (!(r13.ᛲᲀᛳᛶ() && zEquals) && (r11.ᲇᛸᛵᛶ || !r1.containsKey(r3))) {
                r1 = r1.ᲈᛵᲇᛶ(r3, r5);
            } else if ((zEquals && !r13.ᲈᛴᛱᲇ) || !r13.ᲈᛴᛱᲇ) {
                r1 = r7;
            }
            if (r13.ᲇᲈᛷᲈ || r7 != r1) {
                z = true;
            }
            if (z && !r13.ᛸᛲᲁᲀ) {
                r13.ᛷᲀᛴᛱ(r1);
            }
            r0.ᲇᛲᛲᛳ(r13.ᲈᛴᛱᲇ ? 1 : 0);
            r13.ᲈᛴᛱᲇ = z;
            r13.ᛵᛱᛲᛴ = r1;
            r13.ᛸᛲᲁᲀ(202, 0, ᛱᛶᛲᛵ.ᲇᛲᛲᛳ, r1);
            r12.ᛴᛱᛲᛵ(r13, 6);
            r13.ᲇᲈᛱᛵ(false);
            r13.ᲇᲈᛱᛵ(false);
            r13.ᲈᛴᛱᲇ = r0.ᲈᛵᲇᛶ() != 0;
            r13.ᛵᛱᛲᛴ = null;
            r14 = r13.ᛸᛳᛶᲁ();
            if (r14 != null) {
                r14.ᛸᛲᛵᲁ = new ᛲᲀᛳᛶ((byte) 7, i, r11, r12);
            }
        }
        if (r11.ᲇᛸᛵᛶ || !r1.containsKey(r3)) {
            r1 = r1.ᲈᛵᲇᛶ(r3, r5);
        }
        r13.ᛷᲀᛴᛱ = true;
        z = false;
        if (z) {
            r13.ᛷᲀᛴᛱ(r1);
        }
        r0.ᲇᛲᛲᛳ(r13.ᲈᛴᛱᲇ ? 1 : 0);
        r13.ᲈᛴᛱᲇ = z;
        r13.ᛵᛱᛲᛴ = r1;
        r13.ᛸᛲᲁᲀ(202, 0, ᛱᛶᛲᛵ.ᲇᛲᛲᛳ, r1);
        r12.ᛴᛱᛲᛵ(r13, 6);
        r13.ᲇᲈᛱᛵ(false);
        r13.ᲇᲈᛱᛵ(false);
        r13.ᲈᛴᛱᲇ = r0.ᲈᛵᲇᛶ() != 0;
        r13.ᛵᛱᛲᛴ = null;
        r14 = r13.ᛸᛳᛶᲁ();
        if (r14 != null) {
            r14.ᛸᛲᛵᲁ = new ᛲᲀᛳᛶ((byte) 7, i, r11, r12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0120  */
    /* JADX WARN: Code duplicated, block: B:21:0x012e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0159  */
    /* JADX WARN: Code duplicated, block: B:40:0x016b  */
    /* JADX WARN: Code duplicated, block: B:43:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0279  */
    /* JADX WARN: Code duplicated, block: B:49:0x041b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x041c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [yyds.ᛷᲀᲁ] */
    /* JADX WARN: Type inference failed for: r4v0, types: [yyds.ᛶᛵᛳᛶ] */
    public static ᛶᛵᛳᛶ ᛷᲈᛸᲀ(com.bumptech.glide.ᛶᛴᛵᲁ r31, ArrayList arrayList) {
        ᛶᛵᛳᛶ r32;
        ᛷᲀᲁ r10;
        ᛷᲀᲁ r11;
        ?? r12;
        String str;
        Iterator it;
        ᛴᛶᛲᲀ r3;
        ᲇᛱᛳᛶ r14;
        ᛸᲀᲈᛷ r2;
        ᲇᛷᛴᛴ r1 = r31.ᛴᛱᛲᛵ;
        ᛶᛸᲀᲀ r4 = r31.ᛸᛳᛱᛷ;
        Context applicationContext = r31.ᲁᲈᲁᛶ.getApplicationContext();
        ᛷᛲᛴᛵ r0 = r31.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ;
        ?? r5 = new ᛶᛵᛳᛶ();
        ᛲᛸᛵᛵ r6 = new ᛲᛸᛵᛵ();
        ᛷᛲᛴᛵ r7 = r5.ᛲᛲᛸᲈ;
        synchronized (r7) {
            ((ArrayList) r7.ᛲᛲᛸᲈ).add(r6);
        }
        ᛲᛴᛲᛶ r8 = new ᛲᛴᛲᛶ();
        ᛷᛲᛴᛵ r9 = r5.ᛲᛲᛸᲈ;
        synchronized (r9) {
            ((ArrayList) r9.ᛲᛲᛸᲈ).add(r8);
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayList2 = r5.ᲇᛸᛵᛶ();
        ᛳᲇᛸᲈ r13 = new ᛳᲇᛸᲈ(applicationContext, arrayList2, r1, r4);
        ᛱᲈᛲᲇ r15 = new ᛱᲈᛲᲇ(r1, new ᲀᛷᲇᛵ((byte) 19));
        ᛳᛴᲈᲇ r16 = new ᛳᛴᲈᲇ(r5.ᲇᛸᛵᛶ(), resources.getDisplayMetrics(), r1, r4);
        byte b = 0;
        if (((Map) r0.ᛲᛲᛸᲈ).containsKey(ᲀᛷᛷᛱ.class)) {
            r32 = null;
            r11 = new ᛴᛴᛵᲇ(arrayList2, ((Map) r0.ᛲᛲᛸᲈ).containsKey(ᛴᛵᲈᛷ.class), r4, ((Map) r0.ᛲᛲᛸᲈ).containsKey(ᛱᲈᛳᛲ.class));
            r10 = new ᛳᛷᲇᲁ((byte) 1);
            if (((Map) r0.ᛲᛲᛸᲈ).containsKey(ᛸᲁᲇᛱ.class)) {
                r12 = new ᛳᛵᛱᛲ(applicationContext);
            }
            r5.ᛸᛲᛵᲁ("Animation", InputStream.class, Drawable.class, new ᛴᲁᛲᛸ(new ᛸᛴᲇ(arrayList2, r4, (byte) 3), (byte) 1));
            r5.ᛸᛲᛵᲁ("Animation", ByteBuffer.class, Drawable.class, new ᛴᲁᛲᛸ(new ᛸᛴᲇ(arrayList2, r4, (byte) 3), (byte) 0));
            ᛸᛵᛶᛱ r17 = new ᛸᛵᛶᛱ(applicationContext);
            ᛵᛱᛴᛲ r18 = new ᛵᛱᛴᛲ(r4);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            ᛴᛶᛲᲀ r19 = new ᛴᛶᛲᲀ((byte) 20);
            ᲁᛳᲀᛸ r110 = new ᲁᛳᲀᛸ((byte) 3);
            ContentResolver contentResolver = applicationContext.getContentResolver();
            r5.ᲈᛵᲇᛶ(ByteBuffer.class, new ᛴᛶᛲᲀ((byte) 22));
            r5.ᲈᛵᲇᛶ(InputStream.class, new ᲁᲀᛵᲀ(r4, false));
            r5.ᛸᛲᛵᲁ("Bitmap", ByteBuffer.class, Bitmap.class, r10);
            r5.ᛸᛲᛵᲁ("Bitmap", InputStream.class, Bitmap.class, r11);
            if (r12 != 0) {
                r5.ᲁᲈᲁᛶ(Bitmap.class, r12);
                r3 = ᛴᛶᛲᲀ.ᲁᛵᲀᛵ;
                r14 = r5.ᛶᛴᛵᲁ;
                synchronized (r14) {
                    r2 = (ᛸᲀᲈᛷ) r14.ᛲᛲᛸᲈ;
                    synchronized (r2) {
                        try {
                            ((ArrayList) r2.ᲁᲈᲁᛶ).add(0, new ᛵᛴᲈᛳ(Uri.class, Uri.class, r3));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ((ᛴᛱᛴᛳ) r14.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ.clear();
                }
            }
            str = Build.FINGERPRINT;
            if (!"robolectric".equals(str)) {
                r5.ᛸᛲᛵᲁ("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ᲁᛲᲁᲇ(r16, (byte) 1));
            }
            r5.ᛸᛲᛵᲁ("Bitmap", AssetFileDescriptor.class, Bitmap.class, new ᛱᲈᛲᲇ(r1, new ᛲᛸᛲᲈ((byte) 18)));
            r5.ᛸᛲᛵᲁ("Bitmap", ParcelFileDescriptor.class, Bitmap.class, r15);
            ᛴᛶᛲᲀ r20 = ᛴᛶᛲᲀ.ᲁᛵᲀᛵ;
            r5.ᛶᛴᛵᲁ(Bitmap.class, Bitmap.class, r20);
            r5.ᛸᛲᛵᲁ("Bitmap", Bitmap.class, Bitmap.class, new ᛶᛲᛲᲁ((byte) 1));
            r5.ᲇᛲᛲᛳ(Bitmap.class, r18);
            r5.ᛸᛲᛵᲁ("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r10));
            r5.ᛸᛲᛵᲁ("BitmapDrawable", InputStream.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r11));
            r5.ᛸᛲᛵᲁ("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r15));
            if (r12 != 0) {
                r5.ᲁᲈᲁᛶ(BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r12));
            }
            r5.ᲇᛲᛲᛳ(BitmapDrawable.class, new ᛸᛴᲇ(r1, r18, (byte) 10));
            r5.ᛸᛲᛵᲁ("Animation", InputStream.class, ᛵᲁᲈᛴ.class, new ᛱᛵᛶ(arrayList2, r13, r4));
            r5.ᛸᛲᛵᲁ("Animation", ByteBuffer.class, ᛵᲁᲈᛴ.class, r13);
            r5.ᲇᛲᛲᛳ(ᛵᲁᲈᛴ.class, new ᲀᛷᲇᛵ((byte) 3));
            r5.ᛶᛴᛵᲁ(ᲁᛸᛸᛶ.class, ᲁᛸᛸᛶ.class, r20);
            r5.ᛸᛲᛵᲁ("Bitmap", ᲁᛸᛸᛶ.class, Bitmap.class, new ᛳᛷᲇᲁ(r1));
            r5.ᛸᛲᛵᲁ("legacy_append", Uri.class, Drawable.class, r17);
            r5.ᛸᛲᛵᲁ("legacy_append", Uri.class, Bitmap.class, new ᛳᛵᛱᛲ(r17, r1, (byte) 1));
            r5.ᲀᛵᛵᲁ(new ᲁᲈᲀᛷ((byte) 0));
            r5.ᛶᛴᛵᲁ(File.class, ByteBuffer.class, new ᛶᲀᲇᛶ((byte) 22));
            byte b2 = 0;
            r5.ᛶᛴᛵᲁ(File.class, InputStream.class, new ᲈᲁᛴᛸ(new ᛲᛸᛲᲈ(b2)));
            r5.ᛸᛲᛵᲁ("legacy_append", File.class, File.class, new ᛶᛲᛲᲁ(b2));
            r5.ᛶᛴᛵᲁ(File.class, ParcelFileDescriptor.class, new ᲈᲁᛴᛸ(new ᲀᛷᲇᛵ(b2)));
            r5.ᛶᛴᛵᲁ(File.class, File.class, r20);
            r5.ᲀᛵᛵᲁ(new ᛴᛵᛸᛵ(r4));
            if (!"robolectric".equals(str)) {
                r5.ᲀᛵᛵᲁ(new ᲁᲈᲀᛷ((byte) 2));
            }
            ᛳᛷᛵᛶ r21 = new ᛳᛷᛵᛶ(applicationContext, (byte) 1);
            byte b3 = 0;
            ᛳᛷᛵᛶ r111 = new ᛳᛷᛵᛶ(applicationContext, b3);
            ᛲᛴᛶ r22 = new ᛲᛴᛶ(applicationContext, b3);
            Class cls = Integer.TYPE;
            r5.ᛶᛴᛵᲁ(cls, InputStream.class, r21);
            r5.ᛶᛴᛵᲁ(Integer.class, InputStream.class, r21);
            r5.ᛶᛴᛵᲁ(cls, AssetFileDescriptor.class, r111);
            r5.ᛶᛴᛵᲁ(Integer.class, AssetFileDescriptor.class, r111);
            r5.ᛶᛴᛵᲁ(cls, Drawable.class, r22);
            r5.ᛶᛴᛵᲁ(Integer.class, Drawable.class, r22);
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛳᛷᛵᛶ(applicationContext, (byte) 5));
            r5.ᛶᛴᛵᲁ(Uri.class, AssetFileDescriptor.class, new ᛲᛴᛶ(applicationContext, (byte) 3));
            ᛶᲁᛲᛸ r23 = new ᛶᲁᛲᛸ(resources, (byte) 2);
            ᛶᲁᛲᛸ r112 = new ᛶᲁᛲᛸ(resources, (byte) 1);
            byte b4 = 4;
            ᛸᛴᲀᲈ r113 = new ᛸᛴᲀᲈ(resources, b4);
            r5.ᛶᛴᛵᲁ(Integer.class, Uri.class, r23);
            r5.ᛶᛴᛵᲁ(cls, Uri.class, r23);
            r5.ᛶᛴᛵᲁ(Integer.class, AssetFileDescriptor.class, r112);
            r5.ᛶᛴᛵᲁ(cls, AssetFileDescriptor.class, r112);
            r5.ᛶᛴᛵᲁ(Integer.class, InputStream.class, r113);
            r5.ᛶᛴᛵᲁ(cls, InputStream.class, r113);
            r5.ᛶᛴᛵᲁ(String.class, InputStream.class, new ᛶᲀᛸᛱ((byte) 12));
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛶᲀᛸᛱ((byte) 12));
            r5.ᛶᛴᛵᲁ(String.class, InputStream.class, new ᲁᛷᛱᲀ((byte) 16));
            byte b5 = 15;
            r5.ᛶᛴᛵᲁ(String.class, ParcelFileDescriptor.class, new ᛲᛸᛲᲈ(b5));
            r5.ᛶᛴᛵᲁ(String.class, AssetFileDescriptor.class, new ᲀᛷᲇᛵ(b5));
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛶᲀᛸᛱ((Object) applicationContext.getAssets(), (byte) 6));
            r5.ᛶᛴᛵᲁ(Uri.class, AssetFileDescriptor.class, new ᛷᛲᛴᛵ((Object) applicationContext.getAssets(), (byte) 3));
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛳᛷᛵᛶ(applicationContext, b4));
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛲᛴᛶ(applicationContext, (byte) 2));
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛷᛶᲈ(applicationContext, InputStream.class));
            r5.ᛶᛴᛵᲁ(Uri.class, ParcelFileDescriptor.class, new ᛷᛶᲈ(applicationContext, ParcelFileDescriptor.class));
            boolean zContainsKey = ((Map) r0.ᛲᛲᛸᲈ).containsKey(ᛳᲁᛲᲁ.class);
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛵᛵᲈ(contentResolver, zContainsKey, (byte) 2));
            r5.ᛶᛴᛵᲁ(Uri.class, ParcelFileDescriptor.class, new ᛵᛵᲈ(contentResolver, zContainsKey, (byte) 1));
            r5.ᛶᛴᛵᲁ(Uri.class, AssetFileDescriptor.class, new ᛵᛵᲈ(contentResolver, zContainsKey, (byte) 0));
            byte b6 = 18;
            r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᲁᛳᲀᛸ(b6));
            r5.ᛶᛴᛵᲁ(URL.class, InputStream.class, new ᲁᛷᛱᲀ(b6));
            r5.ᛶᛴᛵᲁ(Uri.class, File.class, new ᛲᛴᛶ(applicationContext, (byte) 1));
            r5.ᛶᛴᛵᲁ(ᲀᲈᛷᲇ.class, InputStream.class, new ᛶᲀᛸᛱ((byte) 20));
            byte b7 = 21;
            r5.ᛶᛴᛵᲁ(byte[].class, ByteBuffer.class, new ᛶᲀᲇᛶ(b7));
            r5.ᛶᛴᛵᲁ(byte[].class, InputStream.class, new ᛱᲇᛵ(b7));
            r5.ᛶᛴᛵᲁ(Uri.class, Uri.class, r20);
            r5.ᛶᛴᛵᲁ(Drawable.class, Drawable.class, r20);
            r5.ᛸᛲᛵᲁ("legacy_append", Drawable.class, Drawable.class, new ᛶᛲᛲᲁ((byte) 2));
            r5.ᛸᛳᛱᛷ(Bitmap.class, BitmapDrawable.class, new ᛶᲁᛲᛸ(resources, (byte) 0));
            r5.ᛸᛳᛱᛷ(Bitmap.class, byte[].class, r19);
            r5.ᛸᛳᛱᛷ(Drawable.class, byte[].class, new ᛸᲀᲈᛷ(r1, r19, r110, b5));
            r5.ᛸᛳᛱᛷ(ᛵᲁᲈᛴ.class, byte[].class, r110);
            ᛱᲈᛲᲇ r24 = new ᛱᲈᛲᲇ(r1, new ᲁᛷᛱᲀ((byte) 19));
            r5.ᛸᛲᛵᲁ("legacy_append", ByteBuffer.class, Bitmap.class, r24);
            r5.ᛸᛲᛵᲁ("legacy_append", ByteBuffer.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r24));
            it = arrayList.iterator();
            if (!it.hasNext()) {
                return r5;
            }
            it.next().getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            return r32;
        }
        r32 = null;
        r10 = new ᲁᛲᲁᲇ(r16, b);
        r11 = new ᛳᛵᛱᛲ(r16, r4, (byte) 2);
        r12 = r32;
        r5.ᛸᛲᛵᲁ("Animation", InputStream.class, Drawable.class, new ᛴᲁᛲᛸ(new ᛸᛴᲇ(arrayList2, r4, (byte) 3), (byte) 1));
        r5.ᛸᛲᛵᲁ("Animation", ByteBuffer.class, Drawable.class, new ᛴᲁᛲᛸ(new ᛸᛴᲇ(arrayList2, r4, (byte) 3), (byte) 0));
        ᛸᛵᛶᛱ r114 = new ᛸᛵᛶᛱ(applicationContext);
        ᛵᛱᛴᛲ r115 = new ᛵᛱᛴᛲ(r4);
        Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
        ᛴᛶᛲᲀ r116 = new ᛴᛶᛲᲀ((byte) 20);
        ᲁᛳᲀᛸ r117 = new ᲁᛳᲀᛸ((byte) 3);
        ContentResolver contentResolver2 = applicationContext.getContentResolver();
        r5.ᲈᛵᲇᛶ(ByteBuffer.class, new ᛴᛶᛲᲀ((byte) 22));
        r5.ᲈᛵᲇᛶ(InputStream.class, new ᲁᲀᛵᲀ(r4, false));
        r5.ᛸᛲᛵᲁ("Bitmap", ByteBuffer.class, Bitmap.class, r10);
        r5.ᛸᛲᛵᲁ("Bitmap", InputStream.class, Bitmap.class, r11);
        if (r12 != 0) {
            r5.ᲁᲈᲁᛶ(Bitmap.class, r12);
            r3 = ᛴᛶᛲᲀ.ᲁᛵᲀᛵ;
            r14 = r5.ᛶᛴᛵᲁ;
            synchronized (r14) {
                r2 = (ᛸᲀᲈᛷ) r14.ᛲᛲᛸᲈ;
                synchronized (r2) {
                    ((ArrayList) r2.ᲁᲈᲁᛶ).add(0, new ᛵᛴᲈᛳ(Uri.class, Uri.class, r3));
                    ((ᛴᛱᛴᛳ) r14.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ.clear();
                }
            }
        }
        str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            r5.ᛸᛲᛵᲁ("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ᲁᛲᲁᲇ(r16, (byte) 1));
        }
        r5.ᛸᛲᛵᲁ("Bitmap", AssetFileDescriptor.class, Bitmap.class, new ᛱᲈᛲᲇ(r1, new ᛲᛸᛲᲈ((byte) 18)));
        r5.ᛸᛲᛵᲁ("Bitmap", ParcelFileDescriptor.class, Bitmap.class, r15);
        ᛴᛶᛲᲀ r25 = ᛴᛶᛲᲀ.ᲁᛵᲀᛵ;
        r5.ᛶᛴᛵᲁ(Bitmap.class, Bitmap.class, r25);
        r5.ᛸᛲᛵᲁ("Bitmap", Bitmap.class, Bitmap.class, new ᛶᛲᛲᲁ((byte) 1));
        r5.ᲇᛲᛲᛳ(Bitmap.class, r115);
        r5.ᛸᛲᛵᲁ("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r10));
        r5.ᛸᛲᛵᲁ("BitmapDrawable", InputStream.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r11));
        r5.ᛸᛲᛵᲁ("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r15));
        if (r12 != 0) {
            r5.ᲁᲈᲁᛶ(BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r12));
        }
        r5.ᲇᛲᛲᛳ(BitmapDrawable.class, new ᛸᛴᲇ(r1, r115, (byte) 10));
        r5.ᛸᛲᛵᲁ("Animation", InputStream.class, ᛵᲁᲈᛴ.class, new ᛱᛵᛶ(arrayList2, r13, r4));
        r5.ᛸᛲᛵᲁ("Animation", ByteBuffer.class, ᛵᲁᲈᛴ.class, r13);
        r5.ᲇᛲᛲᛳ(ᛵᲁᲈᛴ.class, new ᲀᛷᲇᛵ((byte) 3));
        r5.ᛶᛴᛵᲁ(ᲁᛸᛸᛶ.class, ᲁᛸᛸᛶ.class, r25);
        r5.ᛸᛲᛵᲁ("Bitmap", ᲁᛸᛸᛶ.class, Bitmap.class, new ᛳᛷᲇᲁ(r1));
        r5.ᛸᛲᛵᲁ("legacy_append", Uri.class, Drawable.class, r114);
        r5.ᛸᛲᛵᲁ("legacy_append", Uri.class, Bitmap.class, new ᛳᛵᛱᛲ(r114, r1, (byte) 1));
        r5.ᲀᛵᛵᲁ(new ᲁᲈᲀᛷ((byte) 0));
        r5.ᛶᛴᛵᲁ(File.class, ByteBuffer.class, new ᛶᲀᲇᛶ((byte) 22));
        byte b8 = 0;
        r5.ᛶᛴᛵᲁ(File.class, InputStream.class, new ᲈᲁᛴᛸ(new ᛲᛸᛲᲈ(b8)));
        r5.ᛸᛲᛵᲁ("legacy_append", File.class, File.class, new ᛶᛲᛲᲁ(b8));
        r5.ᛶᛴᛵᲁ(File.class, ParcelFileDescriptor.class, new ᲈᲁᛴᛸ(new ᲀᛷᲇᛵ(b8)));
        r5.ᛶᛴᛵᲁ(File.class, File.class, r25);
        r5.ᲀᛵᛵᲁ(new ᛴᛵᛸᛵ(r4));
        if (!"robolectric".equals(str)) {
            r5.ᲀᛵᛵᲁ(new ᲁᲈᲀᛷ((byte) 2));
        }
        ᛳᛷᛵᛶ r26 = new ᛳᛷᛵᛶ(applicationContext, (byte) 1);
        byte b9 = 0;
        ᛳᛷᛵᛶ r118 = new ᛳᛷᛵᛶ(applicationContext, b9);
        ᛲᛴᛶ r27 = new ᛲᛴᛶ(applicationContext, b9);
        Class cls2 = Integer.TYPE;
        r5.ᛶᛴᛵᲁ(cls2, InputStream.class, r26);
        r5.ᛶᛴᛵᲁ(Integer.class, InputStream.class, r26);
        r5.ᛶᛴᛵᲁ(cls2, AssetFileDescriptor.class, r118);
        r5.ᛶᛴᛵᲁ(Integer.class, AssetFileDescriptor.class, r118);
        r5.ᛶᛴᛵᲁ(cls2, Drawable.class, r27);
        r5.ᛶᛴᛵᲁ(Integer.class, Drawable.class, r27);
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛳᛷᛵᛶ(applicationContext, (byte) 5));
        r5.ᛶᛴᛵᲁ(Uri.class, AssetFileDescriptor.class, new ᛲᛴᛶ(applicationContext, (byte) 3));
        ᛶᲁᛲᛸ r28 = new ᛶᲁᛲᛸ(resources, (byte) 2);
        ᛶᲁᛲᛸ r119 = new ᛶᲁᛲᛸ(resources, (byte) 1);
        byte b10 = 4;
        ᛸᛴᲀᲈ r1110 = new ᛸᛴᲀᲈ(resources, b10);
        r5.ᛶᛴᛵᲁ(Integer.class, Uri.class, r28);
        r5.ᛶᛴᛵᲁ(cls2, Uri.class, r28);
        r5.ᛶᛴᛵᲁ(Integer.class, AssetFileDescriptor.class, r119);
        r5.ᛶᛴᛵᲁ(cls2, AssetFileDescriptor.class, r119);
        r5.ᛶᛴᛵᲁ(Integer.class, InputStream.class, r1110);
        r5.ᛶᛴᛵᲁ(cls2, InputStream.class, r1110);
        r5.ᛶᛴᛵᲁ(String.class, InputStream.class, new ᛶᲀᛸᛱ((byte) 12));
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛶᲀᛸᛱ((byte) 12));
        r5.ᛶᛴᛵᲁ(String.class, InputStream.class, new ᲁᛷᛱᲀ((byte) 16));
        byte b11 = 15;
        r5.ᛶᛴᛵᲁ(String.class, ParcelFileDescriptor.class, new ᛲᛸᛲᲈ(b11));
        r5.ᛶᛴᛵᲁ(String.class, AssetFileDescriptor.class, new ᲀᛷᲇᛵ(b11));
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛶᲀᛸᛱ((Object) applicationContext.getAssets(), (byte) 6));
        r5.ᛶᛴᛵᲁ(Uri.class, AssetFileDescriptor.class, new ᛷᛲᛴᛵ((Object) applicationContext.getAssets(), (byte) 3));
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛳᛷᛵᛶ(applicationContext, b10));
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛲᛴᛶ(applicationContext, (byte) 2));
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛷᛶᲈ(applicationContext, InputStream.class));
        r5.ᛶᛴᛵᲁ(Uri.class, ParcelFileDescriptor.class, new ᛷᛶᲈ(applicationContext, ParcelFileDescriptor.class));
        boolean zContainsKey2 = ((Map) r0.ᛲᛲᛸᲈ).containsKey(ᛳᲁᛲᲁ.class);
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᛵᛵᲈ(contentResolver2, zContainsKey2, (byte) 2));
        r5.ᛶᛴᛵᲁ(Uri.class, ParcelFileDescriptor.class, new ᛵᛵᲈ(contentResolver2, zContainsKey2, (byte) 1));
        r5.ᛶᛴᛵᲁ(Uri.class, AssetFileDescriptor.class, new ᛵᛵᲈ(contentResolver2, zContainsKey2, (byte) 0));
        byte b12 = 18;
        r5.ᛶᛴᛵᲁ(Uri.class, InputStream.class, new ᲁᛳᲀᛸ(b12));
        r5.ᛶᛴᛵᲁ(URL.class, InputStream.class, new ᲁᛷᛱᲀ(b12));
        r5.ᛶᛴᛵᲁ(Uri.class, File.class, new ᛲᛴᛶ(applicationContext, (byte) 1));
        r5.ᛶᛴᛵᲁ(ᲀᲈᛷᲇ.class, InputStream.class, new ᛶᲀᛸᛱ((byte) 20));
        byte b13 = 21;
        r5.ᛶᛴᛵᲁ(byte[].class, ByteBuffer.class, new ᛶᲀᲇᛶ(b13));
        r5.ᛶᛴᛵᲁ(byte[].class, InputStream.class, new ᛱᲇᛵ(b13));
        r5.ᛶᛴᛵᲁ(Uri.class, Uri.class, r25);
        r5.ᛶᛴᛵᲁ(Drawable.class, Drawable.class, r25);
        r5.ᛸᛲᛵᲁ("legacy_append", Drawable.class, Drawable.class, new ᛶᛲᛲᲁ((byte) 2));
        r5.ᛸᛳᛱᛷ(Bitmap.class, BitmapDrawable.class, new ᛶᲁᛲᛸ(resources, (byte) 0));
        r5.ᛸᛳᛱᛷ(Bitmap.class, byte[].class, r116);
        r5.ᛸᛳᛱᛷ(Drawable.class, byte[].class, new ᛸᲀᲈᛷ(r1, r116, r117, b11));
        r5.ᛸᛳᛱᛷ(ᛵᲁᲈᛴ.class, byte[].class, r117);
        ᛱᲈᛲᲇ r29 = new ᛱᲈᛲᲇ(r1, new ᲁᛷᛱᲀ((byte) 19));
        r5.ᛸᛲᛵᲁ("legacy_append", ByteBuffer.class, Bitmap.class, r29);
        r5.ᛸᛲᛵᲁ("legacy_append", ByteBuffer.class, BitmapDrawable.class, new ᛳᛵᛱᛲ(resources, r29));
        it = arrayList.iterator();
        if (!it.hasNext()) {
            return r5;
        }
        it.next().getClass();
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        return r32;
    }

    public static final void ᛸᛲᛵᲁ(ᛷᛲᲁᛶ r3, ᲁᛷᛷᛴ r4, ᛶᲁᲀᲁ r5, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-290404758458368L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-290477772902400L);
        r5.ᲇᛳᛸᛱ(1162460794);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-290512132640768L);
        byte b = 0;
        if (r5.ᛶᛵ(i & 1, (i & 19) != 18)) {
            ᲀᛷᛷᛱ.ᲈᛵᲇᛶ(r3, new ᛷᛸᛷᛶ(228, false, false), ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(1325516753, new ᛴᛷᛲᛶ(r4, b), r5), r5, 438);
        } else {
            r5.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r6 = r5.ᛸᛳᛶᲁ();
        if (r6 != null) {
            r6.ᛸᛲᛵᲁ = new ᛵᲇᛶᛴ(r3, r4, i);
        }
    }

    public static int ᛸᛳᛱᛷ(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName)) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, context.getOpPackageName()) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static String ᛸᛳᛶᲁ(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        String strOptString = jSONObject.optString(str);
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static final int ᛸᛴᲈᛳ(ᛵᛱᛶᲇ r4, int i) {
        int i2;
        int[] iArr = r4.ᛷᲈᛸᲀ;
        int i3 = i + 1;
        int length = r4.ᲀᛵᛵᲁ.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            i2 = (i4 + length) >>> 1;
            int i5 = iArr[i2];
            if (i5 < i3) {
                i4 = i2 + 1;
            } else {
                if (i5 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                length = i2 - 1;
            }
        }
        i2 = (-i4) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    public static ᲈᲈᲀ ᲀᛵᛵᲁ(ᛷᛲᲁᛶ r2) {
        return new ᲈᲈᲀ(r2, (byte) 0);
    }

    public static Type ᲁᛱᲇᛳ(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return ᲁᛱᲇᛳ(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return ᲁᛱᲇᛳ(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static final int ᲁᛵᲀᛵ(int i, String str) {
        return (str.charAt(i) << 7) + str.charAt(i + 1);
    }

    public static boolean ᲁᲈᛳᛸ(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return ᲁᲈᛳᛸ(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static void ᲁᲈᲁᛶ(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Primitive type is not allowed");
        }
    }

    public static final void ᲇᛲᛲᛳ(ᛲᛷᛴᛵ r120, ᲈᛴᛸᛱ r121, ᲁᛷᛷᛴ r122, ᛶᲁᲀᲁ r123, int i) {
        ᲁᛷᛷᛴ r3;
        ᲈᛴᛸᛱ r2;
        ᲈᛴᛸᛱ r6;
        boolean zBooleanValue;
        ᛶᛱᛱᲈ r4;
        ᛳᛷᲀᛴ r5 = r120.ᲈᛵᲇᛶ;
        ᛳᛷᲀᛴ r7 = r120.ᲇᛲᛲᛳ;
        ᛳᛷᲀᛴ r8 = r120.ᛲᛲᛸᲈ;
        ᛳᛷᲀᛴ r9 = r120.ᛶᛴᛵᲁ;
        r123.ᲇᛳᛸᛱ(1743683553);
        int i2 = i | 16;
        if (r123.ᛶᛵ(i2 & 1, (i2 & 147) != 146)) {
            r123.ᛶᛷᛷᛶ();
            if ((i & 1) == 0 || r123.ᲇᲈᛷᲈ()) {
                r6 = (ᲈᛴᛸᛱ) r123.ᲀᛵᛵᲁ(ᲀᛲᛱᛶ.ᛶᛴᛵᲁ);
            } else {
                r123.ᛶᛱᛸᛲ();
                r6 = r121;
            }
            r123.ᛵᛷᛶ();
            int iOrdinal = ((ᛶᛸᛵᛷ) r9.getValue()).ordinal();
            ᛴᛶᛲᲀ r12 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (iOrdinal == 0) {
                r123.ᛷᲀᛸᛶ(-472105063);
                Boolean bool = (Boolean) r8.getValue();
                if (bool == null) {
                    r123.ᛷᲀᛸᛶ(677508490);
                    zBooleanValue = (((Configuration) r123.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᛶᛴᛵᲁ)).uiMode & 48) == 32;
                    r123.ᲇᲈᛱᛵ(false);
                } else {
                    r123.ᛷᲀᛸᛶ(677508180);
                    r123.ᲇᲈᛱᛵ(false);
                    zBooleanValue = bool.booleanValue();
                }
                r4 = zBooleanValue ? (ᛶᛱᛱᲈ) r7.getValue() : (ᛶᛱᛱᲈ) r5.getValue();
                r123.ᲇᲈᛱᛵ(false);
            } else if (iOrdinal == 1) {
                r123.ᛷᲀᛸᛶ(677512192);
                r123.ᲇᲈᛱᛵ(false);
                r4 = (ᛶᛱᛱᲈ) r5.getValue();
            } else if (iOrdinal != 2) {
                r4 = null;
                if (iOrdinal == 3) {
                    r123.ᛷᲀᛸᛶ(-471854118);
                    Boolean bool2 = (Boolean) r8.getValue();
                    if (bool2 == null) {
                        r123.ᛷᲀᛸᛶ(677516394);
                        zBooleanValue = (((Configuration) r123.ᲀᛵᛵᲁ(ᲁᛳᛶᲀ.ᛶᛴᛵᲁ)).uiMode & 48) == 32;
                        r123.ᲇᲈᛱᛵ(false);
                    } else {
                        r123.ᛷᲀᛸᛶ(677516084);
                        r123.ᲇᲈᛱᛵ(false);
                        zBooleanValue = bool2.booleanValue();
                    }
                    ᲀᛷᛳᲇ r10 = r120.ᲈᛵᲇᛶ();
                    if (r10 == null) {
                        r123.ᛷᲀᛸᛶ(-471779688);
                        r123.ᲇᲈᛱᛵ(false);
                    } else {
                        r123.ᛷᲀᛸᛶ(-471779687);
                        long j = r10.ᛶᛴᛵᲁ;
                        boolean z = r123.ᛴᛱᛲᛵ(r120.ᲈᛵᲇᛶ()) | r123.ᛲᛲᛸᲈ(zBooleanValue) | r123.ᛸᛲᛵᲁ(r120.ᛶᛴᛵᲁ().ordinal()) | r123.ᛸᛲᛵᲁ(r120.ᲇᛲᛲᛳ().ordinal());
                        Object obj = r123.ᛶᛲᲈᲈ();
                        if (z || obj == r12) {
                            obj = ᛴᛸᛶᛵ.ᛶᛴᛵᲁ(j, r120.ᛶᛴᛵᲁ(), r120.ᲇᛲᛲᛳ(), zBooleanValue);
                            r123.ᲇᛴᲈᲈ(obj);
                        }
                        r4 = (ᛶᛱᛱᲈ) obj;
                        r123.ᲇᲈᛱᛵ(false);
                    }
                    if (r4 == null) {
                        r123.ᛷᲀᛸᛶ(677523703);
                        ᛶᛱᛱᲈ r11 = ᛲᲈᛴᛵ.ᛵᛷᛶ(zBooleanValue, r123);
                        r123.ᲇᲈᛱᛵ(false);
                        r4 = r11;
                    } else {
                        r123.ᛷᲀᛸᛶ(677517689);
                        r123.ᲇᲈᛱᛵ(false);
                    }
                    r123.ᲇᲈᛱᛵ(false);
                } else if (iOrdinal == 4) {
                    r123.ᛷᲀᛸᛶ(-471498579);
                    ᲀᛷᛳᲇ r13 = r120.ᲈᛵᲇᛶ();
                    if (r13 == null) {
                        r123.ᛷᲀᛸᛶ(-471490179);
                        r123.ᲇᲈᛱᛵ(false);
                    } else {
                        r123.ᛷᲀᛸᛶ(-471490178);
                        long j2 = r13.ᛶᛴᛵᲁ;
                        boolean z2 = r123.ᛴᛱᛲᛵ(r120.ᲈᛵᲇᛶ()) | r123.ᛸᛲᛵᲁ(r120.ᛶᛴᛵᲁ().ordinal()) | r123.ᛸᛲᛵᲁ(r120.ᲇᛲᛲᛳ().ordinal());
                        Object obj2 = r123.ᛶᛲᲈᲈ();
                        if (z2 || obj2 == r12) {
                            obj2 = ᛴᛸᛶᛵ.ᛶᛴᛵᲁ(j2, r120.ᛶᛴᛵᲁ(), r120.ᲇᛲᛲᛳ(), false);
                            r123.ᲇᛴᲈᲈ(obj2);
                        }
                        r4 = (ᛶᛱᛱᲈ) obj2;
                        r123.ᲇᲈᛱᛵ(false);
                    }
                    if (r4 == null) {
                        r123.ᛷᲀᛸᛶ(677532888);
                        ᛶᛱᛱᲈ r14 = ᛲᲈᛴᛵ.ᛵᛷᛶ(false, r123);
                        r123.ᲇᲈᛱᛵ(false);
                        r4 = r14;
                    } else {
                        r123.ᛷᲀᛸᛶ(677527029);
                        r123.ᲇᲈᛱᛵ(false);
                    }
                    r123.ᲇᲈᛱᛵ(false);
                } else {
                    if (iOrdinal != 5) {
                        r123.ᛷᲀᛸᛶ(677506653);
                        r123.ᲇᲈᛱᛵ(false);
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return;
                    }
                    r123.ᛷᲀᛸᛶ(-471213937);
                    ᲀᛷᛳᲇ r15 = r120.ᲈᛵᲇᛶ();
                    if (r15 == null) {
                        r123.ᛷᲀᛸᛶ(-471205506);
                        r123.ᲇᲈᛱᛵ(false);
                    } else {
                        r123.ᛷᲀᛸᛶ(-471205505);
                        long j3 = r15.ᛶᛴᛵᲁ;
                        boolean z3 = r123.ᛴᛱᛲᛵ(r120.ᲈᛵᲇᛶ()) | r123.ᛸᛲᛵᲁ(r120.ᛶᛴᛵᲁ().ordinal()) | r123.ᛸᛲᛵᲁ(r120.ᲇᛲᛲᛳ().ordinal());
                        Object obj3 = r123.ᛶᛲᲈᲈ();
                        if (z3 || obj3 == r12) {
                            obj3 = ᛴᛸᛶᛵ.ᛶᛴᛵᲁ(j3, r120.ᛶᛴᛵᲁ(), r120.ᲇᛲᛲᛳ(), true);
                            r123.ᲇᛴᲈᲈ(obj3);
                        }
                        r4 = (ᛶᛱᛱᲈ) obj3;
                        r123.ᲇᲈᛱᛵ(false);
                    }
                    if (r4 == null) {
                        r123.ᛷᲀᛸᛶ(677542039);
                        r4 = ᛲᲈᛴᛵ.ᛵᛷᛶ(true, r123);
                    } else {
                        r123.ᛷᲀᛸᛶ(677536211);
                    }
                    r123.ᲇᲈᛱᛵ(false);
                    r123.ᲇᲈᛱᛵ(false);
                }
            } else {
                r123.ᛷᲀᛸᛶ(677513631);
                r123.ᲇᲈᛱᛵ(false);
                r4 = (ᛶᛱᛱᲈ) r7.getValue();
            }
            Object obj4 = r123.ᛶᛲᲈᲈ();
            if (obj4 == r12) {
                ᛶᛱᛱᲈ r16 = new ᛶᛱᛱᲈ(((ᲀᛷᛳᲇ) r4.ᛶᛴᛵᲁ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲈᛵᲇᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᛲᛲᛳ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛸᛲᛵᲁ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᛸᛵᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛴᛱᛲᛵ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛲᛲᛸᲈ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛸᛳᛱᛷ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲀᛵᛵᲁ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛷᲈᛸᲀ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᲈᛳᛸ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛶᛲᲁᲀ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᛱᲇᛳ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛲᛴᲁᛷ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᲈᛱᛵ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛵᛷᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛸᛳᛶᲁ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᛵᲀᛵ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲈᛶᛱᛳ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛵᲇᛴᲇ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛸᛴᲈᛳ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲈᛴᛱᲇ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛶᛱᛳᛸ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᲈᛷᲈ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛳᲈᲁᛲ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛲᲀᛳᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᛵᛵᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᲀᛴᛸ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛱᛸᛷᛸ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᛵᲀᛷ.getValue()).ᛶᛴᛵᲁ, r4.ᛶᛴᛵᲁ(), ((ᲀᛷᛳᲇ) r4.ᛶᲈᛸ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛵᛸᛵᛴ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᛱᲀᲈ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛷᲀᛴᛱ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛵᛱᛲᛴ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛶᛲᲈᲈ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᛱᲈᛵ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲁᛳᛵᲀ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛶᛵ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛴᛸᲁᛷ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛳᲁᲇ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛶᛱᛸᛲ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛸᛲᲁᲀ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛶᛷᛷᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲀᛱᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛳᛱᲈᛳ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛷᲀᛸᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲇᛳᛸᛱ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛷᲇᛲᛷ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᛲᲁᛷᛶ.getValue()).ᛶᛴᛵᲁ, ((ᲀᛷᛳᲇ) r4.ᲀᛷᛲᲈ.getValue()).ᛶᛴᛵᲁ);
                r123.ᲇᛴᲈᲈ(r16);
                obj4 = r16;
            }
            ᛶᛱᛱᲈ r17 = (ᛶᛱᛱᲈ) obj4;
            ᲈᲈᲀ r1 = ᛶᛶᛷᛶ.ᛶᛴᛵᲁ;
            ᲀᛷᛳᲇ r18 = (ᲀᛷᛳᲇ) r4.ᛶᛴᛵᲁ.getValue();
            long j4 = r18.ᛶᛴᛵᲁ;
            r17.ᛶᛴᛵᲁ.setValue(r18);
            ᲀᛷᛳᲇ r19 = (ᲀᛷᛳᲇ) r4.ᲈᛵᲇᛶ.getValue();
            long j5 = r19.ᛶᛴᛵᲁ;
            r17.ᲈᛵᲇᛶ.setValue(r19);
            ᲀᛷᛳᲇ r20 = (ᲀᛷᛳᲇ) r4.ᲇᛲᛲᛳ.getValue();
            long j6 = r20.ᛶᛴᛵᲁ;
            r17.ᲇᛲᛲᛳ.setValue(r20);
            ᲀᛷᛳᲇ r21 = (ᲀᛷᛳᲇ) r4.ᛸᛲᛵᲁ.getValue();
            long j7 = r21.ᛶᛴᛵᲁ;
            r17.ᛸᛲᛵᲁ.setValue(r21);
            ᲀᛷᛳᲇ r22 = (ᲀᛷᛳᲇ) r4.ᲇᛸᛵᛶ.getValue();
            long j8 = r22.ᛶᛴᛵᲁ;
            r17.ᲇᛸᛵᛶ.setValue(r22);
            ᲀᛷᛳᲇ r23 = (ᲀᛷᛳᲇ) r4.ᛴᛱᛲᛵ.getValue();
            long j9 = r23.ᛶᛴᛵᲁ;
            r17.ᛴᛱᛲᛵ.setValue(r23);
            ᲀᛷᛳᲇ r24 = (ᲀᛷᛳᲇ) r4.ᛲᛲᛸᲈ.getValue();
            long j10 = r24.ᛶᛴᛵᲁ;
            r17.ᛲᛲᛸᲈ.setValue(r24);
            ᲀᛷᛳᲇ r25 = (ᲀᛷᛳᲇ) r4.ᲁᲈᲁᛶ.getValue();
            long j11 = r25.ᛶᛴᛵᲁ;
            r17.ᲁᲈᲁᛶ.setValue(r25);
            ᲀᛷᛳᲇ r26 = (ᲀᛷᛳᲇ) r4.ᛸᛳᛱᛷ.getValue();
            long j12 = r26.ᛶᛴᛵᲁ;
            r17.ᛸᛳᛱᛷ.setValue(r26);
            ᲀᛷᛳᲇ r27 = (ᲀᛷᛳᲇ) r4.ᲀᛵᛵᲁ.getValue();
            long j13 = r27.ᛶᛴᛵᲁ;
            r17.ᲀᛵᛵᲁ.setValue(r27);
            ᲀᛷᛳᲇ r28 = (ᲀᛷᛳᲇ) r4.ᛷᲈᛸᲀ.getValue();
            long j14 = r28.ᛶᛴᛵᲁ;
            r17.ᛷᲈᛸᲀ.setValue(r28);
            ᲀᛷᛳᲇ r29 = (ᲀᛷᛳᲇ) r4.ᲁᲈᛳᛸ.getValue();
            long j15 = r29.ᛶᛴᛵᲁ;
            r17.ᲁᲈᛳᛸ.setValue(r29);
            ᲀᛷᛳᲇ r30 = (ᲀᛷᛳᲇ) r4.ᛶᛲᲁᲀ.getValue();
            long j16 = r30.ᛶᛴᛵᲁ;
            r17.ᛶᛲᲁᲀ.setValue(r30);
            ᲀᛷᛳᲇ r31 = (ᲀᛷᛳᲇ) r4.ᲁᛱᲇᛳ.getValue();
            long j17 = r31.ᛶᛴᛵᲁ;
            r17.ᲁᛱᲇᛳ.setValue(r31);
            ᲀᛷᛳᲇ r32 = (ᲀᛷᛳᲇ) r4.ᛲᛴᲁᛷ.getValue();
            long j18 = r32.ᛶᛴᛵᲁ;
            r17.ᛲᛴᲁᛷ.setValue(r32);
            ᲀᛷᛳᲇ r33 = (ᲀᛷᛳᲇ) r4.ᲇᲈᛱᛵ.getValue();
            long j19 = r33.ᛶᛴᛵᲁ;
            r17.ᲇᲈᛱᛵ.setValue(r33);
            ᲀᛷᛳᲇ r34 = (ᲀᛷᛳᲇ) r4.ᛵᛷᛶ.getValue();
            long j20 = r34.ᛶᛴᛵᲁ;
            r17.ᛵᛷᛶ.setValue(r34);
            ᲀᛷᛳᲇ r35 = (ᲀᛷᛳᲇ) r4.ᛸᛳᛶᲁ.getValue();
            long j21 = r35.ᛶᛴᛵᲁ;
            r17.ᛸᛳᛶᲁ.setValue(r35);
            ᲀᛷᛳᲇ r36 = (ᲀᛷᛳᲇ) r4.ᲁᛵᲀᛵ.getValue();
            long j22 = r36.ᛶᛴᛵᲁ;
            r17.ᲁᛵᲀᛵ.setValue(r36);
            ᲀᛷᛳᲇ r37 = (ᲀᛷᛳᲇ) r4.ᲈᛶᛱᛳ.getValue();
            long j23 = r37.ᛶᛴᛵᲁ;
            r17.ᲈᛶᛱᛳ.setValue(r37);
            ᲀᛷᛳᲇ r38 = (ᲀᛷᛳᲇ) r4.ᛵᲇᛴᲇ.getValue();
            long j24 = r38.ᛶᛴᛵᲁ;
            r17.ᛵᲇᛴᲇ.setValue(r38);
            ᲀᛷᛳᲇ r39 = (ᲀᛷᛳᲇ) r4.ᛸᛴᲈᛳ.getValue();
            long j25 = r39.ᛶᛴᛵᲁ;
            r17.ᛸᛴᲈᛳ.setValue(r39);
            ᲀᛷᛳᲇ r40 = (ᲀᛷᛳᲇ) r4.ᲈᛴᛱᲇ.getValue();
            long j26 = r40.ᛶᛴᛵᲁ;
            r17.ᲈᛴᛱᲇ.setValue(r40);
            ᲀᛷᛳᲇ r41 = (ᲀᛷᛳᲇ) r4.ᛶᛱᛳᛸ.getValue();
            long j27 = r41.ᛶᛴᛵᲁ;
            r17.ᛶᛱᛳᛸ.setValue(r41);
            ᲀᛷᛳᲇ r42 = (ᲀᛷᛳᲇ) r4.ᲇᲈᛷᲈ.getValue();
            long j28 = r42.ᛶᛴᛵᲁ;
            r17.ᲇᲈᛷᲈ.setValue(r42);
            ᲀᛷᛳᲇ r43 = (ᲀᛷᛳᲇ) r4.ᛳᲈᲁᛲ.getValue();
            long j29 = r43.ᛶᛴᛵᲁ;
            r17.ᛳᲈᲁᛲ.setValue(r43);
            ᲀᛷᛳᲇ r44 = (ᲀᛷᛳᲇ) r4.ᛲᲀᛳᛶ.getValue();
            long j30 = r44.ᛶᛴᛵᲁ;
            r17.ᛲᲀᛳᛶ.setValue(r44);
            ᲀᛷᛳᲇ r45 = (ᲀᛷᛳᲇ) r4.ᲁᛵᛵᛶ.getValue();
            long j31 = r45.ᛶᛴᛵᲁ;
            r17.ᲁᛵᛵᛶ.setValue(r45);
            ᲀᛷᛳᲇ r46 = (ᲀᛷᛳᲇ) r4.ᲇᲀᛴᛸ.getValue();
            long j32 = r46.ᛶᛴᛵᲁ;
            r17.ᲇᲀᛴᛸ.setValue(r46);
            ᲀᛷᛳᲇ r47 = (ᲀᛷᛳᲇ) r4.ᛱᛸᛷᛸ.getValue();
            long j33 = r47.ᛶᛴᛵᲁ;
            r17.ᛱᛸᛷᛸ.setValue(r47);
            ᲀᛷᛳᲇ r48 = (ᲀᛷᛳᲇ) r4.ᲇᛵᲀᛷ.getValue();
            long j34 = r48.ᛶᛴᛵᲁ;
            r17.ᲇᛵᲀᛷ.setValue(r48);
            r17.ᲀᲈᛳᲁ.setValue(new ᲀᛷᛳᲇ(r4.ᛶᛴᛵᲁ()));
            ᲀᛷᛳᲇ r49 = (ᲀᛷᛳᲇ) r4.ᛶᲈᛸ.getValue();
            long j35 = r49.ᛶᛴᛵᲁ;
            r17.ᛶᲈᛸ.setValue(r49);
            ᲀᛷᛳᲇ r50 = (ᲀᛷᛳᲇ) r4.ᛵᛸᛵᛴ.getValue();
            long j36 = r50.ᛶᛴᛵᲁ;
            r17.ᛵᛸᛵᛴ.setValue(r50);
            ᲀᛷᛳᲇ r51 = (ᲀᛷᛳᲇ) r4.ᲁᛱᲀᲈ.getValue();
            long j37 = r51.ᛶᛴᛵᲁ;
            r17.ᲁᛱᲀᲈ.setValue(r51);
            ᲀᛷᛳᲇ r52 = (ᲀᛷᛳᲇ) r4.ᛷᲀᛴᛱ.getValue();
            long j38 = r52.ᛶᛴᛵᲁ;
            r17.ᛷᲀᛴᛱ.setValue(r52);
            ᲀᛷᛳᲇ r53 = (ᲀᛷᛳᲇ) r4.ᛵᛱᛲᛴ.getValue();
            long j39 = r53.ᛶᛴᛵᲁ;
            r17.ᛵᛱᛲᛴ.setValue(r53);
            ᲀᛷᛳᲇ r54 = (ᲀᛷᛳᲇ) r4.ᛶᛲᲈᲈ.getValue();
            long j40 = r54.ᛶᛴᛵᲁ;
            r17.ᛶᛲᲈᲈ.setValue(r54);
            ᲀᛷᛳᲇ r55 = (ᲀᛷᛳᲇ) r4.ᲇᛱᲈᛵ.getValue();
            long j41 = r55.ᛶᛴᛵᲁ;
            r17.ᲇᛱᲈᛵ.setValue(r55);
            ᲀᛷᛳᲇ r56 = (ᲀᛷᛳᲇ) r4.ᲁᛳᛵᲀ.getValue();
            long j42 = r56.ᛶᛴᛵᲁ;
            r17.ᲁᛳᛵᲀ.setValue(r56);
            ᲀᛷᛳᲇ r57 = (ᲀᛷᛳᲇ) r4.ᛶᛵ.getValue();
            long j43 = r57.ᛶᛴᛵᲁ;
            r17.ᛶᛵ.setValue(r57);
            ᲀᛷᛳᲇ r58 = (ᲀᛷᛳᲇ) r4.ᛴᛸᲁᛷ.getValue();
            long j44 = r58.ᛶᛴᛵᲁ;
            r17.ᛴᛸᲁᛷ.setValue(r58);
            ᲀᛷᛳᲇ r59 = (ᲀᛷᛳᲇ) r4.ᛳᲁᲇ.getValue();
            long j45 = r59.ᛶᛴᛵᲁ;
            r17.ᛳᲁᲇ.setValue(r59);
            ᲀᛷᛳᲇ r60 = (ᲀᛷᛳᲇ) r4.ᛶᛱᛸᛲ.getValue();
            long j46 = r60.ᛶᛴᛵᲁ;
            r17.ᛶᛱᛸᛲ.setValue(r60);
            ᲀᛷᛳᲇ r61 = (ᲀᛷᛳᲇ) r4.ᛸᛲᲁᲀ.getValue();
            long j47 = r61.ᛶᛴᛵᲁ;
            r17.ᛸᛲᲁᲀ.setValue(r61);
            ᲀᛷᛳᲇ r62 = (ᲀᛷᛳᲇ) r4.ᛶᛷᛷᛶ.getValue();
            long j48 = r62.ᛶᛴᛵᲁ;
            r17.ᛶᛷᛷᛶ.setValue(r62);
            ᲀᛷᛳᲇ r63 = (ᲀᛷᛳᲇ) r4.ᲀᛱᛶ.getValue();
            long j49 = r63.ᛶᛴᛵᲁ;
            r17.ᲀᛱᛶ.setValue(r63);
            ᲀᛷᛳᲇ r64 = (ᲀᛷᛳᲇ) r4.ᛳᛱᲈᛳ.getValue();
            long j50 = r64.ᛶᛴᛵᲁ;
            r17.ᛳᛱᲈᛳ.setValue(r64);
            ᲀᛷᛳᲇ r65 = (ᲀᛷᛳᲇ) r4.ᛷᲀᛸᛶ.getValue();
            long j51 = r65.ᛶᛴᛵᲁ;
            r17.ᛷᲀᛸᛶ.setValue(r65);
            ᲀᛷᛳᲇ r66 = (ᲀᛷᛳᲇ) r4.ᲇᛳᛸᛱ.getValue();
            long j52 = r66.ᛶᛴᛵᲁ;
            r17.ᲇᛳᛸᛱ.setValue(r66);
            ᲀᛷᛳᲇ r67 = (ᲀᛷᛳᲇ) r4.ᛷᲇᛲᛷ.getValue();
            long j53 = r67.ᛶᛴᛵᲁ;
            r17.ᛷᲇᛲᛷ.setValue(r67);
            ᲀᛷᛳᲇ r68 = (ᲀᛷᛳᲇ) r4.ᛲᲁᛷᛶ.getValue();
            long j54 = r68.ᛶᛴᛵᲁ;
            r17.ᛲᲁᛷᛶ.setValue(r68);
            ᲀᛷᛳᲇ r69 = (ᲀᛷᛳᲇ) r4.ᲀᛷᛲᲈ.getValue();
            long j55 = r69.ᛶᛴᛵᲁ;
            r17.ᲀᛷᛲᲈ.setValue(r69);
            Object obj5 = r123.ᛶᛲᲈᲈ();
            if (obj5 == r12) {
                ᲈᛴᛸᛱ r70 = new ᲈᛴᛸᛱ((ᛵᛶᲀᛶ) r6.ᛶᛴᛵᲁ.getValue(), (ᛵᛶᲀᛶ) r6.ᲈᛵᲇᛶ.getValue(), (ᛵᛶᲀᛶ) r6.ᲇᛲᛲᛳ.getValue(), (ᛵᛶᲀᛶ) r6.ᛸᛲᛵᲁ.getValue(), (ᛵᛶᲀᛶ) r6.ᲇᛸᛵᛶ.getValue(), (ᛵᛶᲀᛶ) r6.ᛴᛱᛲᛵ.getValue(), (ᛵᛶᲀᛶ) r6.ᛲᛲᛸᲈ.getValue(), (ᛵᛶᲀᛶ) r6.ᲁᲈᲁᛶ.getValue(), (ᛵᛶᲀᛶ) r6.ᛸᛳᛱᛷ.getValue(), (ᛵᛶᲀᛶ) r6.ᲀᛵᛵᲁ.getValue(), (ᛵᛶᲀᛶ) r6.ᛷᲈᛸᲀ.getValue(), (ᛵᛶᲀᛶ) r6.ᲁᲈᛳᛸ.getValue(), (ᛵᛶᲀᛶ) r6.ᛶᛲᲁᲀ.getValue(), (ᛵᛶᲀᛶ) r6.ᲁᛱᲇᛳ.getValue());
                r123.ᲇᛴᲈᲈ(r70);
                obj5 = r70;
            }
            ᲈᛴᛸᛱ r71 = (ᲈᛴᛸᛱ) obj5;
            ᲈᲈᲀ r72 = ᲀᛲᛱᛶ.ᛶᛴᛵᲁ;
            r71.ᛶᛴᛵᲁ.setValue((ᛵᛶᲀᛶ) r6.ᛶᛴᛵᲁ.getValue());
            r71.ᲈᛵᲇᛶ.setValue((ᛵᛶᲀᛶ) r6.ᲈᛵᲇᛶ.getValue());
            r71.ᲇᛲᛲᛳ.setValue((ᛵᛶᲀᛶ) r6.ᲇᛲᛲᛳ.getValue());
            r71.ᛸᛲᛵᲁ.setValue((ᛵᛶᲀᛶ) r6.ᛸᛲᛵᲁ.getValue());
            r71.ᲇᛸᛵᛶ.setValue((ᛵᛶᲀᛶ) r6.ᲇᛸᛵᛶ.getValue());
            r71.ᛴᛱᛲᛵ.setValue((ᛵᛶᲀᛶ) r6.ᛴᛱᛲᛵ.getValue());
            r71.ᛲᛲᛸᲈ.setValue((ᛵᛶᲀᛶ) r6.ᛲᛲᛸᲈ.getValue());
            r71.ᲁᲈᲁᛶ.setValue((ᛵᛶᲀᛶ) r6.ᲁᲈᲁᛶ.getValue());
            r71.ᛸᛳᛱᛷ.setValue((ᛵᛶᲀᛶ) r6.ᛸᛳᛱᛷ.getValue());
            r71.ᲀᛵᛵᲁ.setValue((ᛵᛶᲀᛶ) r6.ᲀᛵᛵᲁ.getValue());
            r71.ᛷᲈᛸᲀ.setValue((ᛵᛶᲀᛶ) r6.ᛷᲈᛸᲀ.getValue());
            r71.ᲁᲈᛳᛸ.setValue((ᛵᛶᲀᛶ) r6.ᲁᲈᛳᛸ.getValue());
            r71.ᛶᛲᲁᲀ.setValue((ᛵᛶᲀᛶ) r6.ᛶᛲᲁᲀ.getValue());
            r71.ᲁᛱᲇᛳ.setValue((ᛵᛶᲀᛶ) r6.ᲁᛱᲇᛳ.getValue());
            boolean z4 = r123.ᲇᛸᛵᛶ(r17.ᛶᛴᛵᲁ());
            Object obj6 = r123.ᛶᛲᲈᲈ();
            if (z4 || obj6 == r12) {
                obj6 = new ᲈᲀᛸᛶ(r17.ᛶᛴᛵᲁ());
                r123.ᲇᛴᲈᲈ(obj6);
            }
            r3 = r122;
            ᲈᛵᲇᛶ(new ᛱᛶᛷᛳ[]{ᛶᛶᛷᛶ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r17), ᲀᛲᛱᛶ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r71), ᛲᛶᲁᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ((ᲈᲀᛸᛶ) obj6), ᲇᛴᛴᛳ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(new ᲀᛷᛳᲇ(r17.ᛶᛴᛵᲁ())), ᛴᛸᛶᛵ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ((ᛶᛸᛵᛷ) r9.getValue()), ᛲᲇᲁᲇ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(ᛱᲇᛵ.ᛶᛲᲁᲀ)}, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(-1218980703, new ᛴᛷᛲᛶ(r3, (byte) 2), r123), r123, 56);
            r2 = r6;
        } else {
            r3 = r122;
            r123.ᛶᛱᛸᛲ();
            r2 = r121;
        }
        ᛸᛳᲇᲇ r73 = r123.ᛸᛳᛶᲁ();
        if (r73 != null) {
            r73.ᛸᛲᛵᲁ = new ᛶᛱᲇᲇ(r120, r2, r3, i, (byte) 5);
        }
    }

    public static void ᲇᛸᛵᛶ(Throwable th, Throwable th2) {
        if (th != th2) {
            Integer num = ᛲᛱᲀᛴ.ᛶᛴᛵᲁ;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = ᲁᛱᛷᛲ.ᛶᛴᛵᲁ;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static Type ᲇᲈᛱᛵ(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (cls2.isAssignableFrom(cls)) {
            return ᲈᛶᛱᛳ(type, cls, ᲁᛱᲇᛳ(type, cls, cls2), new HashMap());
        }
        throw new IllegalArgumentException(cls + " is not the same as or a subtype of " + cls2);
    }

    public static String ᲇᲈᛷᲈ(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static ᲈᲇᛱᲈ ᲈᛴᛱᲇ(X509Certificate x509Certificate) throws NoSuchAlgorithmException {
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        int length = encoded.length;
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(encoded.length, 0L, length);
        byte[] bArr = ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(encoded, 0, length);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr, 0, bArr.length);
        return new ᲈᲇᛱᲈ(messageDigest.digest());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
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
    public static final void ᲈᛵᲇᛶ(final ᛱᛶᛷᛳ[] r8, final ᲁᛷᛷᛴ r9, ᛶᲁᲀᲁ r10, final int i) {
        ᲁᲁᛶ r1;
        boolean z;
        ᛸᛳᲇᲇ r11;
        r10.ᲇᛳᛸᛱ(415205898);
        ᛸᛶᲇᲁ r0 = r10.ᛶᛱᛳᛸ;
        ᲁᲁᛶ r2 = r10.ᲁᲈᛳᛸ();
        r10.ᲀᛱᛶ(201, ᛱᛶᛲᛵ.ᲈᛵᲇᛶ);
        if (r10.ᛸᛲᲁᲀ) {
            r1 = r10.ᛸᲀᲇᛲ(r2, ᲁᛲᲇᛳ.ᛶᲈᛸ(r8, r2, ᲁᲁᛶ.ᛸᛳᛱᛷ));
            r10.ᛷᲀᛴᛱ = true;
        } else {
            ᲁᛳᲁᛵ r3 = r10.ᛶᲈᛸ;
            ᲁᲁᛶ r4 = (ᲁᲁᛶ) r3.ᲁᲈᲁᛶ(r3.ᛲᛲᛸᲈ, 0);
            ᲁᛳᲁᛵ r5 = r10.ᛶᲈᛸ;
            ᲁᲁᛶ r6 = (ᲁᲁᛶ) r5.ᲁᲈᲁᛶ(r5.ᛲᛲᛸᲈ, 1);
            ᲁᲁᛶ r7 = ᲁᛲᲇᛳ.ᛶᲈᛸ(r8, r2, r6);
            if (!r10.ᛲᲀᛳᛶ() || r10.ᲇᲈᛷᲈ || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r6, r7)) {
                r1 = r10.ᛸᲀᲇᛲ(r2, r7);
                if (r10.ᲇᲈᛷᲈ || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1, r4)) {
                    z = true;
                }
                if (z && !r10.ᛸᛲᲁᲀ) {
                    r10.ᛷᲀᛴᛱ(r1);
                }
                r0.ᲇᛲᛲᛳ(r10.ᲈᛴᛱᲇ ? 1 : 0);
                r10.ᲈᛴᛱᲇ = z;
                r10.ᛵᛱᛲᛴ = r1;
                r10.ᛸᛲᲁᲀ(202, 0, ᛱᛶᛲᛵ.ᲇᛲᛲᛳ, r1);
                r9.ᛴᛱᛲᛵ(r10, Integer.valueOf((i >> 3) & 14));
                r10.ᲇᲈᛱᛵ(false);
                r10.ᲇᲈᛱᛵ(false);
                r10.ᲈᛴᛱᲇ = r0.ᲈᛵᲇᛶ() != 0;
                r10.ᛵᛱᛲᛴ = null;
                r11 = r10.ᛸᛳᛶᲁ();
                if (r11 != null) {
                    r11.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲈᛶᛷᛲ
                        @Override // yyds.ᛶᲀᲇᲁ
                        public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int i2 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1);
                            ᛷᛵᛷᛳ.ᲈᛵᲇᛶ(r8, r9, (ᛶᲁᲀᲁ) obj, i2);
                            return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        }
                    };
                }
            }
            r10.ᲁᲈᛳᛸ = r10.ᛶᲈᛸ.ᲁᛵᲀᛵ() + r10.ᲁᲈᛳᛸ;
            r1 = r4;
        }
        z = false;
        if (z) {
            r10.ᛷᲀᛴᛱ(r1);
        }
        r0.ᲇᛲᛲᛳ(r10.ᲈᛴᛱᲇ ? 1 : 0);
        r10.ᲈᛴᛱᲇ = z;
        r10.ᛵᛱᛲᛴ = r1;
        r10.ᛸᛲᲁᲀ(202, 0, ᛱᛶᛲᛵ.ᲇᛲᛲᛳ, r1);
        r9.ᛴᛱᛲᛵ(r10, Integer.valueOf((i >> 3) & 14));
        r10.ᲇᲈᛱᛵ(false);
        r10.ᲇᲈᛱᛵ(false);
        r10.ᲈᛴᛱᲇ = r0.ᲈᛵᲇᛶ() != 0;
        r10.ᛵᛱᛲᛴ = null;
        r11 = r10.ᛸᛳᛶᲁ();
        if (r11 != null) {
            r11.ᛸᛲᛵᲁ = new ᛶᲀᲇᲁ() { // from class: yyds.ᲈᛶᛷᛲ
                @Override // yyds.ᛶᲀᲇᲁ
                public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i2 = ᛴᛵᲈᛷ.ᛳᲈᲁᛲ(i | 1);
                    ᛷᛵᛷᛳ.ᲈᛵᲇᛶ(r8, r9, (ᛶᲁᲀᲁ) obj, i2);
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Code duplicated, block: B:67:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x0118  */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v3, types: [yyds.ᛲᛴᛷ] */
    /* JADX WARN: Type inference failed for: r12v4, types: [yyds.ᛲᛴᛷ] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Type ᲈᛶᛱᛳ(Type type, Class cls, Type type2, HashMap map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type type3;
        Type[] upperBounds2;
        Type type4;
        Type[] lowerBounds2;
        boolean zEquals;
        int length;
        Type[] typeArr;
        boolean z;
        Type type5;
        Type type6;
        Type genericComponentType;
        Type type7;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            int i = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                if (type3 instanceof WildcardType) {
                                    upperBounds2 = ((WildcardType) type3).getUpperBounds();
                                } else {
                                    upperBounds2 = new Type[]{type3};
                                }
                                type2 = new ᛲᛴᛷ(upperBounds2, ᲈᛵᲇᛶ);
                                break;
                            }
                            type4 = ᲈᛶᛱᛳ(type, cls, lowerBounds[0], map);
                            if (type4 != lowerBounds[0]) {
                                break;
                            }
                            if (type4 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) type4).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{type4};
                            }
                            type2 = new ᛲᛴᛷ(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type type8 = ᲈᛶᛱᛳ(type, cls, ownerType, map);
                        zEquals = Objects.equals(type8, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        typeArr = actualTypeArguments;
                        z = false;
                        while (i < length) {
                            type6 = ᲈᛶᛱᛳ(type, cls, typeArr[i], map);
                            if (Objects.equals(type6, typeArr[i])) {
                                if (!z) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z = true;
                                }
                                typeArr[i] = type6;
                            }
                            i++;
                        }
                        if (!zEquals) {
                        }
                        type5 = new ᛶᛵᲁ(type8, (Class) type2.getRawType(), typeArr);
                        type2 = type5;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    type7 = ᲈᛶᛱᛳ(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, type7)) {
                        type5 = new ᲀᛵᛳᛸ(type7);
                        type2 = type5;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (type3 = ᲈᛶᛱᛳ(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    if (type3 instanceof WildcardType) {
                                        upperBounds2 = ((WildcardType) type3).getUpperBounds();
                                    } else {
                                        upperBounds2 = new Type[]{type3};
                                    }
                                    type2 = new ᛲᛴᛷ(upperBounds2, ᲈᛵᲇᛶ);
                                    break;
                                }
                                break;
                                break;
                            }
                            type4 = ᲈᛶᛱᛳ(type, cls, lowerBounds[0], map);
                            if (type4 != lowerBounds[0]) {
                                break;
                            }
                            if (type4 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) type4).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{type4};
                            }
                            type2 = new ᛲᛴᛷ(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        Type type9 = ᲈᛶᛱᛳ(type, cls, ownerType2, map);
                        zEquals = Objects.equals(type9, ownerType2);
                        Type[] actualTypeArguments2 = type2.getActualTypeArguments();
                        length = actualTypeArguments2.length;
                        typeArr = actualTypeArguments2;
                        z = false;
                        while (i < length) {
                            type6 = ᲈᛶᛱᛳ(type, cls, typeArr[i], map);
                            if (Objects.equals(type6, typeArr[i])) {
                                if (!z) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z = true;
                                }
                                typeArr[i] = type6;
                            }
                            i++;
                        }
                        if (!zEquals && !z) {
                            break;
                        }
                        type5 = new ᛶᛵᲁ(type9, (Class) type2.getRawType(), typeArr);
                        type2 = type5;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    type7 = ᲈᛶᛱᛳ(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, type7)) {
                        break;
                    }
                    type5 = new ᲀᛵᛳᛸ(type7);
                    type2 = type5;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type type10 = ᲈᛶᛱᛳ(type, cls, componentType, map);
                if (!Objects.equals(componentType, type10)) {
                    type5 = new ᲀᛵᛳᛸ(type10);
                    type2 = type5;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type11 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type11 != null) {
                return type11 == cls3 ? type2 : type11;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls4 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls4 != null) {
                Type type12 = ᲁᛱᲇᛳ(type, cls, cls4);
                if (type12 instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls4.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (true) {
                        if (i >= length2) {
                            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                            return null;
                        }
                        if (typeVariable.equals(typeParameters[i])) {
                            type2 = ((ParameterizedType) type12).getActualTypeArguments()[i];
                            break;
                        }
                        i++;
                    }
                } else {
                    type2 = typeVariable;
                }
            } else {
                type2 = typeVariable;
            }
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }
}

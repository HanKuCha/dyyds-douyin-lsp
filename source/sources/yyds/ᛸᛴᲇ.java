package yyds;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.awemes.WardDatabase;
import com.thegrizzlylabs.sardineandroid.model.Propstat;
import com.thegrizzlylabs.sardineandroid.model.Resourcetype;
import com.thegrizzlylabs.sardineandroid.model.Response;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.simpleframework.xml.strategy.Name;
import org.w3c.dom.Element;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public class ᛸᛴᲇ implements ᛱᲁᲀᲀ, ᛷᛵᲇᛴ, ᛳᲁᛶᲁ, ᛷᛱᛴᲇ, ᛵᲀᛷᛸ, ᲈᛵᲈᲈ, ᛷᛷᛳᛱ, ᛱᛸᲇᛳ, ᛴᛲᛲᛱ {
    public static volatile ᛸᛴᲇ ᛵᲇᛴᲇ;
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᲁᲈᲁᛶ;
    public static final int[] ᛸᛳᛱᛷ = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final ᲀᛱᲈᛵ ᲀᛵᛵᲁ = new ᲀᛱᲈᛵ((byte) 11);
    public static final ᲀᛱᲈᛵ ᛷᲈᛸᲀ = new ᲀᛱᲈᛵ((byte) 12);
    public static final ᲀᛱᲈᛵ ᲁᲈᛳᛸ = new ᲀᛱᲈᛵ((byte) 13);
    public static final ᲀᛱᲈᛵ ᛶᛲᲁᲀ = new ᲀᛱᲈᛵ((byte) 14);
    public static final ᲀᛱᲈᛵ ᲁᛱᲇᛳ = new ᲀᛱᲈᛵ((byte) 15);
    public static final ᲀᛱᲈᛵ ᛲᛴᲁᛷ = new ᲀᛱᲈᛵ((byte) 16);
    public static final ᲀᛱᲈᛵ ᲇᲈᛱᛵ = new ᲀᛱᲈᛵ((byte) 17);
    public static final ᲀᛱᲈᛵ ᛵᛷᛶ = new ᲀᛱᲈᛵ((byte) 1);
    public static final ᲀᛱᲈᛵ ᛸᛳᛶᲁ = new ᲀᛱᲈᛵ((byte) 0);
    public static final ᲀᛱᲈᛵ ᲁᛵᲀᛵ = new ᲀᛱᲈᛵ((byte) 18);
    public static final ᲁᛷᛱᲀ ᲈᛶᛱᛳ = new ᲁᛷᛱᲀ(21);

    public ᛸᛴᲇ(ᛵᛸᲀᲀ r6, Response response) {
        String creationdate;
        Resourcetype resourcetype;
        String getcontentlength;
        this.ᛴᛱᛲᛵ = (byte) 19;
        List<Propstat> propstat = response.getPropstat();
        String getlastmodified = null;
        if (propstat.isEmpty()) {
            creationdate = null;
            break;
        }
        Iterator<Propstat> it = propstat.iterator();
        while (true) {
            if (!it.hasNext()) {
                creationdate = null;
                break;
            }
            Propstat next = it.next();
            if (next.getProp() != null) {
                creationdate = next.getProp().getCreationdate();
                break;
            }
        }
        ᛵᲁᛵᛵ.ᲈᛵᲇᛶ(creationdate);
        List<Propstat> propstat2 = response.getPropstat();
        if (!propstat2.isEmpty()) {
            for (Propstat propstat3 : propstat2) {
                if (propstat3.getProp() != null) {
                    getlastmodified = propstat3.getProp().getGetlastmodified();
                    break;
                }
            }
        }
        this.ᛲᛲᛸᲈ = ᛵᲁᛵᛵ.ᲈᛵᲇᛶ(getlastmodified);
        List<Propstat> propstat4 = response.getPropstat();
        if (!propstat4.isEmpty()) {
            for (Propstat propstat5 : propstat4) {
                if (propstat5.getProp() != null) {
                    Resourcetype resourcetype2 = propstat5.getProp().getResourcetype();
                    if (resourcetype2 != null && resourcetype2.getCollection() != null) {
                        break;
                    } else if (propstat5.getProp().getGetcontenttype() != null) {
                        propstat5.getProp().getGetcontenttype();
                        break;
                    }
                }
            }
        }
        List<Propstat> propstat6 = response.getPropstat();
        long j = -1;
        if (!propstat6.isEmpty()) {
            for (Propstat propstat7 : propstat6) {
                if (propstat7.getProp() != null && (getcontentlength = propstat7.getProp().getGetcontentlength()) != null) {
                    try {
                        j = Long.parseLong(getcontentlength);
                        break;
                    } catch (NumberFormatException unused) {
                        ᛵᛸᲀᲀ.ᲇᛲᛲᛳ.warning("Failed to parse content length ".concat(getcontentlength));
                    }
                }
            }
        }
        this.ᲁᲈᲁᛶ = Long.valueOf(j);
        List<Propstat> propstat8 = response.getPropstat();
        if (!propstat8.isEmpty()) {
            for (Propstat propstat9 : propstat8) {
                if (propstat9.getProp() != null) {
                    propstat9.getProp().getGetetag();
                    break;
                }
            }
        }
        List<Propstat> propstat10 = response.getPropstat();
        if (!propstat10.isEmpty()) {
            for (Propstat propstat11 : propstat10) {
                if (propstat11.getProp() != null) {
                    propstat11.getProp().getDisplayname();
                    break;
                }
            }
        }
        List<Propstat> propstat12 = response.getPropstat();
        if (propstat12.isEmpty()) {
            List list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Propstat propstat13 : propstat12) {
                if (propstat13.getProp() != null && (resourcetype = propstat13.getProp().getResourcetype()) != null) {
                    if (resourcetype.getCollection() != null) {
                        arrayList.add(new ᲈᛵᲈᛶ("DAV:", "collection", "D"));
                    }
                    if (resourcetype.getPrincipal() != null) {
                        arrayList.add(new ᲈᛵᲈᛶ("DAV:", "principal", "D"));
                    }
                    Iterator<Element> it2 = resourcetype.getAny().iterator();
                    while (it2.hasNext()) {
                        arrayList.add(ᛵᲁᛵᛵ.ᲇᛲᛲᛳ(it2.next()));
                    }
                }
            }
        }
        List<Propstat> propstat14 = response.getPropstat();
        if (!propstat14.isEmpty()) {
            for (Propstat propstat15 : propstat14) {
                if (propstat15.getProp() != null) {
                    Resourcetype resourcetype3 = propstat15.getProp().getResourcetype();
                    if (resourcetype3 != null && resourcetype3.getCollection() != null) {
                        break;
                    }
                    propstat15.getProp().getGetcontentlanguage();
                    break;
                }
            }
        }
        List<Propstat> propstat16 = response.getPropstat();
        if (!propstat16.isEmpty()) {
            HashMap map = new HashMap();
            for (Propstat propstat17 : propstat16) {
                if (propstat17.getProp() != null) {
                    for (Element element : propstat17.getProp().getAny()) {
                        map.put(ᛵᲁᛵᛵ.ᲇᛲᛲᛳ(element), element.getTextContent());
                    }
                }
            }
        }
        List<Propstat> propstat18 = response.getPropstat();
        if (!propstat18.isEmpty()) {
            for (Propstat propstat19 : propstat18) {
                if (propstat19.getProp() != null) {
                    propstat19.getProp().getLockdiscovery();
                    break;
                }
            }
        }
        List<Propstat> propstat20 = response.getPropstat();
        if (propstat20.isEmpty()) {
            return;
        }
        for (Propstat propstat21 : propstat20) {
            if (propstat21.getProp() != null) {
                propstat21.getProp().getSupportedlock();
                return;
            }
        }
    }

    public static int ᛳᲈᲁᛲ(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public static ᲀᲁᲈᲇ ᛵᛷᛶ(ImageDecoder.Source source, int i, int i2, ᛲᛷᛴᛶ r4) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ᛳᛴᛳᛳ(i, i2, r4));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new ᲀᲁᲈᲇ((AnimatedImageDrawable) drawableDecodeDrawable, (byte) 0);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    public static void ᛸᛲᲁᲀ(String str, Object obj, StringBuilder sb, ᛱᛳᛳᛶ r5) {
        if (str == null) {
            sb.append("null");
        } else if (r5.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ(str)) {
            sb.append('\"');
            ᛱᛳᛳᛶ r1 = ᛱᛸᛸ.ᛶᛴᛵᲁ;
            r5.ᛸᛲᛵᲁ.ᲀᛵᛵᲁ(str, sb);
            sb.append('\"');
        } else {
            sb.append((CharSequence) str);
        }
        r5.getClass();
        sb.append(':');
        if (obj instanceof String) {
            r5.ᛶᛴᛵᲁ((String) obj, sb);
        } else {
            ᛱᛸᛸ.ᛶᛴᛵᲁ(obj, sb, r5);
        }
    }

    public static ᛸᛴᲇ ᲀᛵᛵᲁ(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        ImageView imageView = (ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(view, 1711865978);
        if (imageView != null) {
            return new ᛸᛴᲇ(linearLayout, imageView, (byte) 8);
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1430503827181568L).concat(view.getResources().getResourceName(1711865978)));
        return null;
    }

    public static String ᲇᲈᛱᛵ(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#r8-abstract-class";
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case 8:
                break;
        }
        return (LinearLayout) this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛳᛵᛳᲁ getSource() {
        return (ᛸᲈᛷᛲ) this.ᲁᲈᲁᛶ;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 16:
                return ((Map) this.ᛲᛲᛸᲈ).toString();
            case 28:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                Object obj = (ᛷᛷᲇᛳ) this.ᛲᛲᛸᲈ;
                ᛷᛷᲇᛳ r3 = obj;
                boolean z = false;
                while (true) {
                    r3 = r3.ᲇᛲᛲᛳ;
                    if (r3.equals(obj)) {
                        if (z) {
                            sb.delete(sb.length() - 2, sb.length());
                        }
                        sb.append(" )");
                        return sb.toString();
                    }
                    sb.append('{');
                    sb.append(r3.ᛶᛴᛵᲁ);
                    sb.append(':');
                    ArrayList arrayList = r3.ᲈᛵᲇᛶ;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    z = true;
                }
                break;
            default:
                return super.toString();
        }
    }

    public final AutofillId ᛱᛸᛷᛸ(long j) {
        return ((ContentCaptureSession) this.ᛲᛲᛸᲈ).newAutofillId(((View) this.ᲁᲈᲁᛶ).getAutofillId(), j);
    }

    public final void ᛲᲀᛳᛶ() {
        ((SparseIntArray) this.ᛲᛲᛸᲈ).clear();
    }

    public final void ᛳᲁᲇ(int i, int i2, int i3, int i4) {
        ᛵᛷᛸᛳ r2 = (ᛵᛷᛸᛳ) this.ᲁᲈᲁᛶ;
        r2.ᛸᛳᛱᛷ.set(i, i2, i3, i4);
        Rect rect = r2.ᲁᲈᲁᛶ;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    public final void ᛴᛸᲁᛷ(boolean z) {
        ᲁᲀᲇᛱ r4 = (ᲁᲀᲇᛱ) ((ᛸᛴᲇ) ((ᛷᛲᛴᛵ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ).ᲁᲈᲁᛶ;
        if (r4.ᲁᲈᲁᛶ != z) {
            if (r4.ᛲᛲᛸᲈ != null) {
                ᛵᲁᛲᛱ r0 = ᛵᲁᛲᛱ.ᛶᛴᛵᲁ();
                ᲇᛶᛶᲀ r1 = r4.ᛲᛲᛸᲈ;
                r0.getClass();
                ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(r1, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = r0.ᛶᛴᛵᲁ;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    r0.ᲈᛵᲇᛶ.remove(r1);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            r4.ᲁᲈᲁᛶ = z;
            if (z) {
                ᲁᲀᲇᛱ.ᛶᛴᛵᲁ(r4.ᛴᛱᛲᛵ, ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ());
            }
        }
    }

    public final void ᛵᛱᛲᛴ(ᲀᛱᲈᛵ r5, Class... clsArr) {
        for (Class cls : clsArr) {
            ((ConcurrentHashMap) this.ᛲᛲᛸᲈ).put(cls, r5);
        }
    }

    public final void ᛵᛸᛵᛴ(ᛸᛶᲈᛲ r5) {
        ᛶᛳᛶᛶ r0 = (ᛶᛳᛶᛶ) this.ᲁᲈᲁᛶ;
        ᲁᲀᛵᲀ r4 = (ᲁᲀᛵᲀ) this.ᛲᛲᛸᲈ;
        int i = r5.ᲈᛵᲇᛶ;
        if (i != 0) {
            r0.execute(new ᲈᛳᲈᛳ(r4, i));
        } else {
            r0.execute(new ᛲᲀᛱᲁ((byte) 2, r4, r5.ᛶᛴᛵᲁ, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0133  */
    /* JADX WARN: Code duplicated, block: B:65:0x013b  */
    public final ᲀᛴᲁᛴ ᛵᲇᛴᲇ(ᛳᛶᲀᛲ r8, boolean z) {
        ᲀᛴᲁᛴ r1;
        String str;
        ᲀᛴᲁᛴ r7;
        final Type type = r8.ᲈᛵᲇᛶ;
        Class cls = r8.ᛶᛴᛵᲁ;
        Map map = (Map) this.ᛲᛲᛸᲈ;
        ᛱᛶᲁᛸ r3 = null;
        if (map.get(type) != null) {
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            return null;
        }
        if (map.get(cls) != null) {
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            return null;
        }
        final byte b = 1;
        final byte b2 = 0;
        if (EnumSet.class.isAssignableFrom(cls)) {
            r1 = new ᲀᛴᲁᛴ() { // from class: yyds.ᛲᲀᛴᛶ
                @Override // yyds.ᲀᛴᲁᛴ
                public final Object ᲈᛵᲇᛶ() {
                    byte b3 = b2;
                    Type type2 = type;
                    switch (b3) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            if (!(type2 instanceof ParameterizedType)) {
                                throw new ᲁᛶᲇᛲ("Invalid EnumSet type: " + type2);
                            }
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return EnumSet.noneOf((Class) type3);
                            }
                            throw new ᲁᛶᲇᛲ("Invalid EnumSet type: " + type2);
                        default:
                            if (!(type2 instanceof ParameterizedType)) {
                                throw new ᲁᛶᲇᛲ("Invalid EnumMap type: " + type2);
                            }
                            Type type4 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type4 instanceof Class) {
                                return new EnumMap((Class) type4);
                            }
                            throw new ᲁᛶᲇᛲ("Invalid EnumMap type: " + type2);
                    }
                }
            };
        } else {
            r1 = cls == EnumMap.class ? new ᲀᛴᲁᛴ() { // from class: yyds.ᛲᲀᛴᛶ
                @Override // yyds.ᲀᛴᲁᛴ
                public final Object ᲈᛵᲇᛶ() {
                    byte b3 = b;
                    Type type2 = type;
                    switch (b3) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            if (!(type2 instanceof ParameterizedType)) {
                                throw new ᲁᛶᲇᛲ("Invalid EnumSet type: " + type2);
                            }
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return EnumSet.noneOf((Class) type3);
                            }
                            throw new ᲁᛶᲇᛲ("Invalid EnumSet type: " + type2);
                        default:
                            if (!(type2 instanceof ParameterizedType)) {
                                throw new ᲁᛶᲇᛲ("Invalid EnumMap type: " + type2);
                            }
                            Type type4 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type4 instanceof Class) {
                                return new EnumMap((Class) type4);
                            }
                            throw new ᲁᛶᲇᛲ("Invalid EnumMap type: " + type2);
                    }
                }
            } : null;
        }
        if (r1 != null) {
            return r1;
        }
        ᲈᛳᛷᛷ.ᲈᛶᛱᛳ((List) this.ᲁᲈᲁᛶ);
        if (Modifier.isAbstract(cls.getModifiers())) {
            r7 = null;
        } else {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                ᛳᛴᛱᛸ r2 = ᛴᛱᛱᛸ.ᛶᛴᛵᲁ;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e) {
                    str = "Failed making constructor '" + ᛴᛱᛱᛸ.ᲈᛵᲇᛶ(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage() + ᛴᛱᛱᛸ.ᲇᛸᛵᛶ(e);
                }
                r7 = str != null ? new ᛸᛲᲈᛴ(str, b2) : new ᛵᛱᛵ(declaredConstructor, b2);
            } catch (NoSuchMethodException unused) {
                r7 = null;
            }
        }
        if (r7 != null) {
            return r7;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (cls.isAssignableFrom(ArrayList.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 14);
            } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 17);
            } else if (cls.isAssignableFrom(TreeSet.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 18);
            } else if (cls.isAssignableFrom(ArrayDeque.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 19);
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (cls.isAssignableFrom(ᛱᛳᛱᛶ.class)) {
                if (type instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    if (actualTypeArguments.length == 0 || ᛷᛵᛷᛳ.ᛲᛴᲁᛷ(actualTypeArguments[0]) != String.class) {
                        if (cls.isAssignableFrom(LinkedHashMap.class)) {
                            r3 = new ᛱᛶᲁᛸ((byte) 21);
                        } else if (cls.isAssignableFrom(TreeMap.class)) {
                            r3 = new ᛱᛶᲁᛸ((byte) 22);
                        } else if (cls.isAssignableFrom(ConcurrentHashMap.class)) {
                            r3 = new ᛱᛶᲁᛸ((byte) 15);
                        } else if (cls.isAssignableFrom(ConcurrentSkipListMap.class)) {
                            r3 = new ᛱᛶᲁᛸ((byte) 16);
                        }
                    }
                }
                r3 = new ᛱᛶᲁᛸ((byte) 20);
            } else if (cls.isAssignableFrom(LinkedHashMap.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 21);
            } else if (cls.isAssignableFrom(TreeMap.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 22);
            } else if (cls.isAssignableFrom(ConcurrentHashMap.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 15);
            } else if (cls.isAssignableFrom(ConcurrentSkipListMap.class)) {
                r3 = new ᛱᛶᲁᛸ((byte) 16);
            }
        }
        if (r3 != null) {
            return r3;
        }
        String str2 = ᲇᲈᛱᛵ(cls);
        if (str2 != null) {
            return new ᛸᛲᲈᛴ(str2, b2);
        }
        if (z) {
            return new ᛵᛱᛵ(cls, b);
        }
        return new ᛸᛲᲈᛴ("Unable to create instance of " + cls + "; Register an InstanceCreator or a TypeAdapter for this type.", b2);
    }

    @Override // yyds.ᲈᛵᲈᲈ
    public final void ᛶᛱᛳᛸ() {
        Context context = (Context) this.ᛲᛲᛸᲈ;
        if (ᛶᛲᛲᛶ.ᲀᛵᛵᲁ == null) {
            synchronized (ᛶᛲᛲᛶ.class) {
                if (ᛶᛲᛲᛶ.ᲀᛵᛵᲁ == null) {
                    ᛶᛲᛲᛶ.ᲀᛵᛵᲁ = new ᛶᛲᛲᛶ(context.getApplicationContext());
                }
            }
        }
        ᛶᛲᛲᛶ r0 = ᛶᛲᛲᛶ.ᲀᛵᛵᲁ;
        ᛱᲈᛲᛴ r3 = (ᛱᲈᛲᛴ) this.ᲁᲈᲁᛶ;
        synchronized (r0) {
            ((HashSet) r0.ᛸᛳᛱᛷ).add(r3);
            r0.ᲈᛵᲇᛶ();
        }
    }

    public final Drawable ᛶᛱᛸᛲ(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.ᲁᲈᲁᛶ) == null) {
                this.ᲁᲈᲁᛶ = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = ᛶᛱᛸᛲ(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // yyds.ᛵᲁᲀᲁ
    public final boolean ᛶᛲᲁᲀ(Object obj, File file, ᛲᛷᛴᛶ r5) {
        return ((ᛵᛱᛴᛲ) this.ᲁᲈᲁᛶ).ᛶᛲᲁᲀ(new ᛷᛸᲇᲇ(((BitmapDrawable) ((ᛳᛶᛴᲁ) obj).get()).getBitmap(), (ᲇᛷᛴᛴ) this.ᛲᛲᛸᲈ), file, r5);
    }

    public final void ᛶᛲᲈᲈ(Class cls, ᲀᛱᲈᛵ r3) {
        LinkedList linkedList = (LinkedList) this.ᲁᲈᲁᛶ;
        ᛴᲀᛸᲀ r0 = new ᛴᲀᛸᲀ();
        r0.ᛶᛴᛵᲁ = cls;
        r0.ᲈᛵᲇᛶ = r3;
        linkedList.addLast(r0);
    }

    @Override // yyds.ᛷᛷᛳᛱ
    public final Object ᛶᛴᛵᲁ() {
        return (ᲈᛶᛵᲇ) this.ᛲᛲᛸᲈ;
    }

    public final void ᛶᛵ(String str, int i, int i2, int i3, String str2, ᲀᛸᲁᛱ r16) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331466176303104L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331500536041472L);
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, (ᛲᲁᲇᛱ) this.ᲁᲈᲁᛶ, new ᛸᛴᛱᲀ(i, i2, str2, str, this, i3, r16, null));
    }

    public final boolean ᛶᲈᛸ(ᲇᛲᛳᲀ r4, ᛳᛱᛶᲈ r5) {
        ViewGroup viewGroup = ((ᲇᛷᲀᛳ) this.ᲁᲈᲁᛶ).ᲀᲈᛳᲁ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        viewGroup.requestApplyInsets();
        ᛶᛴᛲᲀ r3 = (ᛶᛴᛲᲀ) this.ᛲᛲᛸᲈ;
        ActionMode.Callback callback = (ActionMode.Callback) r3.ᛲᛲᛸᲈ;
        ᛷᲁᲇᛴ r6 = r3.ᲁᛱᲇᛳ(r4);
        ᛶᲀᲈᛳ r1 = (ᛶᲀᲈᛳ) r3.ᛸᛳᛱᛷ;
        Menu menu = (Menu) r1.get(r5);
        if (menu == null) {
            menu = new ᛷᲁᛶ((Context) r3.ᲁᲈᲁᛶ, r5);
            r1.put(r5, menu);
        }
        return callback.onPrepareActionMode(r6, menu);
    }

    public final void ᛷᲀᛴᛱ(ᛸᛱᲀᲇ r4, Object obj) {
        HashMap map = (HashMap) this.ᲁᲈᲁᛶ;
        ᛷᛷᲇᛳ r1 = (ᛷᛷᲇᛳ) map.get(r4);
        if (r1 == null) {
            r1 = new ᛷᛷᲇᛳ(r4);
            r1.ᛸᛲᛵᲁ = r1;
            ᛷᛷᲇᛳ r3 = (ᛷᛷᲇᛳ) this.ᛲᛲᛸᲈ;
            r1.ᛸᛲᛵᲁ = r3.ᛸᛲᛵᲁ;
            r1.ᲇᛲᛲᛳ = r3;
            r3.ᛸᛲᛵᲁ = r1;
            r1.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ = r1;
            map.put(r4, r1);
        } else {
            r4.ᛶᛴᛵᲁ();
        }
        ArrayList arrayList = r1.ᲈᛵᲇᛶ;
        if (arrayList == null) {
            arrayList = new ArrayList();
            r1.ᲈᛵᲇᛶ = arrayList;
        }
        arrayList.add(obj);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᛸᛲᛵᲁ(ᲀᛲᲁᛸ r23) {
        ᛵᛱᲀᲇ r5;
        Object obj;
        long j;
        long[] jArr;
        Object obj2;
        Object obj3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328528418672640L);
        synchronized (ᛶᲇᲈᛴ.ᛸᛴᲈᛳ) {
            Object obj4 = r23.ᛶᛴᛵᲁ;
            r5 = obj4 != null ? (ᛵᛱᲀᲇ) ᛶᲇᲈᛴ.ᛵᲇᛴᲇ.get(obj4) : null;
        }
        Object obj5 = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r23.ᲈᛵᲇᛶ);
        if (obj5 != null) {
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            boolean z = ᛷᛸᛵᛴ.ᲈᛸᲇᛴ();
            if (r5 != null) {
                ᛳᲇᲈᛲ r7 = r5.ᛸᛲᛵᲁ;
                ᛶᲀᲇᲁ r0 = (ᛶᲀᲇᲁ) this.ᛲᛲᛸᲈ;
                synchronized (r7) {
                    try {
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1026845620834304L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1026871390638080L);
                        ᲇᲀᛶᛲ r8 = (ᲇᲀᛶᛲ) ((IdentityHashMap) r7.ᲇᛲᛲᛳ).get(obj5);
                        if (z) {
                            if (r8 != null) {
                                obj3 = r8.ᛲᛲᛸᲈ;
                            } else {
                                try {
                                    obj3 = r0.ᛴᛱᛲᛵ(obj5, Integer.valueOf(r7.ᲈᛵᲇᛶ));
                                } catch (Throwable th) {
                                    obj3 = new ᛴᲇᛴᛶ(th);
                                }
                                if (obj3 instanceof ᛴᲇᛴᛶ) {
                                    obj3 = null;
                                }
                                if (obj3 == null) {
                                    obj3 = obj5;
                                } else {
                                    ᲇᲀᛶᛲ r9 = new ᲇᲀᛶᛲ(obj5, obj3);
                                    ((IdentityHashMap) r7.ᲇᛲᛲᛳ).put(obj5, r9);
                                    ((IdentityHashMap) r7.ᲇᛲᛲᛳ).put(obj3, r9);
                                }
                            }
                        } else if (r8 == null || (obj3 = r8.ᛴᛱᛲᛵ) == null) {
                            obj3 = obj5;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (obj3 != null) {
                    obj = obj3;
                } else {
                    obj = obj5;
                }
            } else {
                obj = obj5;
            }
            int i = 0;
            if (z && r5 != null && obj == obj5) {
                ᲇᛳᛵᛶ r1 = (ᲇᛳᛵᛶ) this.ᲁᲈᲁᛶ;
                int i2 = r5.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ;
                ArrayList arrayList = r1.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-988384188698624L);
                try {
                    int size = arrayList.size();
                    j = -940602677530624L;
                    try {
                        long[] jArr2 = new long[size];
                        for (int i3 = 0; i3 < size; i3++) {
                            jArr2[i3] = ((Field) arrayList.get(i3)).getLong(obj5);
                        }
                        ((Field) arrayList.get(0)).setLong(obj5, ((jArr2[0] >>> 56) << 56) | ((((long) i2) & 16777215) << 32));
                        ((Field) arrayList.get(1)).setLong(obj5, 0L);
                        obj2 = jArr2;
                    } catch (Throwable th3) {
                        th = th3;
                        obj2 = new ᛴᲇᛴᛶ(th);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = -940602677530624L;
                }
                jArr = (long[]) (obj2 instanceof ᛴᲇᛴᛶ ? null : obj2);
                if (jArr != null && ᛶᲇᲈᛴ.ᲁᛱᲀᲈ.compareAndSet(false, true)) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328567073378304L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str, -940568317792256L) != 0) {
                        int length = str.length();
                        int i4 = 0;
                        while (i4 < length) {
                            int i5 = i4 + 2000;
                            if (i5 > length) {
                                i5 = length;
                            }
                            String strSubstring = str.substring(i4, i5);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i4 = i5;
                        }
                    }
                }
            } else {
                j = -940602677530624L;
                jArr = null;
            }
            ArrayDeque arrayDeque = (ArrayDeque) ᛶᲇᲈᛴ.ᛷᲀᛴᛱ.get();
            if (arrayDeque != null) {
                arrayDeque.addLast(new ᲀᲀᲁᛷ(obj5, (ᲇᛳᛵᛶ) this.ᲁᲈᲁᛶ, jArr));
                r23.ᲈᛵᲇᛶ.set(0, obj);
                if (z && obj5 != obj && ᛶᲇᲈᛴ.ᛵᛸᛵᛴ.compareAndSet(false, true)) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328648677756928L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                        int length2 = str2.length();
                        while (i < length2) {
                            int i6 = i + 2000;
                            if (i6 > length2) {
                                i6 = length2;
                            }
                            String strSubstring2 = str2.substring(i, i6);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                            i = i6;
                        }
                    }
                }
            }
        }
    }

    @Override // yyds.ᛱᛸᲇᛳ
    public final ᛶᲇᲇᛲ ᛸᛳᛱᛷ() {
        return (ᛱᛶᛷᛱ) this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛷᛱᛴᲇ
    public final int ᛸᛴᲈᛳ(ᛲᛷᛴᛶ r1) {
        return 2;
    }

    public final void ᲀᲈᛳᲁ(ᲇᛲᛳᲀ r4) {
        ᛶᛴᛲᲀ r0 = (ᛶᛴᛲᲀ) this.ᛲᛲᛸᲈ;
        ((ActionMode.Callback) r0.ᛲᛲᛸᲈ).onDestroyActionMode(r0.ᲁᛱᲇᛳ(r4));
        ᲇᛷᲀᛳ r5 = (ᲇᛷᲀᛳ) this.ᲁᲈᲁᛶ;
        if (r5.ᛲᲀᛳᛶ != null) {
            r5.ᛵᛷᛶ.getDecorView().removeCallbacks(r5.ᲁᛵᛵᛶ);
        }
        if (r5.ᛳᲈᲁᛲ != null) {
            ᲀᲀᛴᛱ r1 = r5.ᲇᲀᛴᛸ;
            if (r1 != null) {
                r1.ᲈᛵᲇᛶ();
            }
            ᲀᲀᛴᛱ r2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(r5.ᛳᲈᲁᛲ);
            r2.ᛶᛴᛵᲁ(0.0f);
            r5.ᲇᲀᛴᛸ = r2;
            r2.ᛸᛲᛵᲁ(new ᛶᛷ(this, (byte) 2));
        }
        r5.ᲇᲈᛷᲈ = null;
        ViewGroup viewGroup = r5.ᲀᲈᛳᲁ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        viewGroup.requestApplyInsets();
        r5.ᲇᲀᛴᛸ();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff A[Catch: IOException -> 0x0205, XmlPullParserException -> 0x020a, TryCatch #2 {IOException -> 0x0205, XmlPullParserException -> 0x020a, blocks: (B:19:0x0060, B:26:0x0070, B:27:0x007e, B:29:0x0083, B:32:0x008d, B:40:0x00a7, B:35:0x0096, B:38:0x009f, B:91:0x01ff, B:41:0x00b5, B:45:0x00c4, B:47:0x00cc, B:48:0x00d6, B:57:0x00ff, B:58:0x0106, B:59:0x011e, B:51:0x00df, B:53:0x00e7, B:54:0x00f5, B:60:0x011f, B:62:0x0127, B:63:0x0135, B:66:0x013f, B:67:0x014a, B:68:0x0162, B:69:0x0163, B:72:0x016d, B:73:0x0178, B:74:0x0190, B:75:0x0191, B:77:0x0199, B:78:0x01a2, B:81:0x01ac, B:82:0x01b6, B:83:0x01ce, B:84:0x01cf, B:87:0x01d9, B:88:0x01e3, B:89:0x01fb, B:90:0x01fc), top: B:101:0x0060 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void ᲁᛱᲀᲈ(Context context, XmlResourceParser xmlResourceParser) {
        ᛲᲀᛷᲈ r0 = new ᛲᲀᛷᲈ();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlResourceParser.getAttributeName(i);
            String attributeValue = xmlResourceParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && Name.MARK.equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), Name.MARK, context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    ᲇᛱᛶᲁ r8 = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        if (r8 == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        r8.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        if (r8 == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        r8.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        r8 = ᛲᲀᛷᲈ.ᲇᛲᛲᛳ(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        if (r8 == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        r8.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        if (r8 == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        r8.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        r8 = ᛲᲀᛷᲈ.ᲇᛲᛲᛳ(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        r8.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ = true;
                                    }
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        if (r8 != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        ᲁᛳᛷᛳ.ᛶᛴᛵᲁ(context, xmlResourceParser, r8.ᛴᛱᛲᛵ);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        r8 = ᛲᲀᛷᲈ.ᲇᛲᛲᛳ(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        r8.ᛸᛲᛵᲁ.ᛶᛵᛵᛷ = 1;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        if (r8 != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        ᲁᛳᛷᛳ.ᛶᛴᛵᲁ(context, xmlResourceParser, r8.ᛴᛱᛲᛵ);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        r8 = ᛲᲀᛷᲈ.ᲇᛲᛲᛳ(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    }
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        r0.ᲈᛵᲇᛶ.put(Integer.valueOf(r8.ᛶᛴᛵᲁ), r8);
                                        r8 = null;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        r0.ᲈᛵᲇᛶ.put(Integer.valueOf(r8.ᛶᛴᛵᲁ), r8);
                                        r8 = null;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        r0.ᲈᛵᲇᛶ.put(Integer.valueOf(r8.ᛶᛴᛵᲁ), r8);
                                        r8 = null;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        ((SparseArray) this.ᲁᲈᲁᛶ).put(identifier, r0);
                                        return;
                                    }
                                    break;
                                    break;
                                default:
                                    break;
                            }
                        } else {
                            continue;
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e);
                } catch (XmlPullParserException e2) {
                    Log.e("ConstraintSet", "Error parsing XML resource", e2);
                }
                ((SparseArray) this.ᲁᲈᲁᛶ).put(identifier, r0);
                return;
            }
        }
    }

    @Override // yyds.ᛴᛲᛲᛱ
    public final Object ᲁᛱᲇᛳ(ᛷᲁᲈᲈ r5, ᛲᛲᛷ r6) {
        Object obj = ((ᛲᛸᛶᛲ) this.ᛲᛲᛸᲈ).ᲁᛱᲇᛳ(new ᛳᛶᛸᛵ(new ᲇᲇᛱᛱ(), r5, (ᛱᛷᲀᛶ) this.ᲁᲈᲁᛶ, (byte) 1), r6);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public final Object ᲁᛳᛵᲀ() {
        Object obj = (ᛷᛷᲇᛳ) this.ᛲᛲᛸᲈ;
        ᛷᛷᲇᛳ r1 = obj;
        while (true) {
            r1 = r1.ᛸᛲᛵᲁ;
            boolean zEquals = r1.equals(obj);
            ᛸᛱᲀᲇ r3 = r1.ᛶᛴᛵᲁ;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = r1.ᲈᛵᲇᛶ;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? r1.ᲈᛵᲇᛶ.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            ᛷᛷᲇᛳ r2 = r1.ᛸᛲᛵᲁ;
            r2.ᲇᛲᛲᛳ = r1.ᲇᛲᛲᛳ;
            r1.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ = r2;
            ((HashMap) this.ᲁᲈᲁᛶ).remove(r3);
            r3.ᛶᛴᛵᲁ();
        }
    }

    public final boolean ᲁᛵᛵᛶ(String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332204910678016L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332239270416384L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332028817018880L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1332063176757248L);
        return ((ᛲᲁᛶᛱ) ᲀᛷᛷᛱ.ᛶᲈᛸ(ᛲᛲᲈᛶ.ᛴᛱᛲᛵ, new ᛸᛴᲀᛸ(this, str, str2, null, (byte) 1))) != null;
    }

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᲁᲈᛳᛸ(ᲀᛶᲀᛶ r7) {
        ᲀᲀᲁᛷ r6;
        long[] jArr;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328713102266368L);
        ArrayDeque arrayDeque = (ArrayDeque) ᛶᲇᲈᛴ.ᛷᲀᛴᛱ.get();
        if (arrayDeque == null || arrayDeque.isEmpty() || (jArr = (r6 = (ᲀᲀᲁᛷ) arrayDeque.removeLast()).ᲇᛲᛲᛳ) == null) {
            return;
        }
        try {
            ᲇᛳᛵᛶ r0 = r6.ᲈᛵᲇᛶ;
            Object obj = r6.ᛶᛴᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-988409958502400L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-988435728306176L);
            int i = 0;
            for (Object obj2 : r0.ᛶᛴᛵᲁ) {
                int i2 = i + 1;
                if (i < 0) {
                    ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                    throw null;
                }
                ((Field) obj2).setLong(obj, jArr[i]);
                i = i2;
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean ᲁᲈᲁᛶ(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((ᲇᛱᛳᛶ) this.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (ᛶᛸᛵᛶ.ᛲᛴᲁᛷ(((ᛴᲀᛸᲁ) obj).ᛶᛴᛵᲁ, j)) {
                break;
            }
            i++;
        }
        ᛴᲀᛸᲁ r3 = (ᛴᲀᛸᲁ) obj;
        if (r3 != null) {
            return r3.ᲁᲈᲁᛶ;
        }
        return false;
    }

    public final void ᲇᛱᲈᛵ(String str) {
        ᲇᛵᲈᛴ r2;
        synchronized (this) {
            r2 = (ᲇᛵᲈᛴ) ((HashMap) this.ᛲᛲᛸᲈ).get(str);
            ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r2, "Argument must not be null");
            int i = r2.ᲈᛵᲇᛶ;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + r2.ᲈᛵᲇᛶ);
            }
            int i2 = i - 1;
            r2.ᲈᛵᲇᛶ = i2;
            if (i2 == 0) {
                ᲇᛵᲈᛴ r1 = (ᲇᛵᲈᛴ) ((HashMap) this.ᛲᛲᛸᲈ).remove(str);
                if (!r1.equals(r2)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + r2 + ", but actually removed: " + r1 + ", safeKey: " + str);
                }
                ᛷᛲᛴᛵ r6 = (ᛷᛲᛴᛵ) this.ᲁᲈᲁᛶ;
                synchronized (((ArrayDeque) r6.ᛲᛲᛸᲈ)) {
                    try {
                        if (((ArrayDeque) r6.ᛲᛲᛸᲈ).size() < 10) {
                            ((ArrayDeque) r6.ᛲᛲᛸᲈ).offer(r1);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        r2.ᛶᛴᛵᲁ.unlock();
    }

    @Override // yyds.ᛷᛷᛳᛱ
    public final boolean ᲇᛲᛲᛳ(CharSequence charSequence, int i, int i2, ᛵᛸᲇᲇ r7) {
        if ((r7.ᲇᛲᛲᛳ & 4) > 0) {
            return true;
        }
        if (((ᲈᛶᛵᲇ) this.ᛲᛲᛸᲈ) == null) {
            this.ᛲᛲᛸᲈ = new ᲈᛶᛵᲇ(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((ᛱᲇᛵ) this.ᲁᲈᲁᛶ).getClass();
        ((ᲈᛶᛵᲇ) this.ᛲᛲᛸᲈ).setSpan(new ᲀᛶᛵᲀ(r7), i, i2, 33);
        return true;
    }

    public final ᲇᲈᲀᛶ ᲇᛵᲀᛷ(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        ᛷᛲᛴᛵ r1 = (ᛷᛲᛴᛵ) this.ᲁᲈᲁᛶ;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            ᛸᛴᲇ r2 = (ᛸᛴᲇ) r1.ᛲᛲᛸᲈ;
            if (!(inputConnection instanceof ᲇᲈᲀᛶ)) {
                inputConnection = new ᲇᲈᲀᛶ(editorInfo, inputConnection, (EditText) r2.ᛲᛲᛸᲈ);
            }
            inputConnection2 = inputConnection;
        }
        return (ᲇᲈᲀᛶ) inputConnection2;
    }

    @Override // yyds.ᛳᲁᛶᲁ
    public final ᛵᛳᛴᛳ ᲇᛸᛵᛶ(ᲁᲈᲁᲈ r11, ᛸᲈᛸᛷ r12) {
        String str;
        Object obj;
        ᛵᛳᛴᛳ r13 = r12.ᛴᛱᛲᛵ;
        if (r13.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ("Authorization") != null) {
            return null;
        }
        System.out.println("Authenticating for response: " + r12);
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("Challenges: ");
        ᛱᛳᛸᲈ r3 = r12.ᛷᲈᛸᲀ;
        int i = r12.ᛸᛳᛱᛷ;
        if (i != 401) {
            if (i != 407) {
                obj = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            } else {
                str = "Proxy-Authenticate";
            }
            sb.append(obj);
            printStream.println(sb.toString());
            String str2 = (String) this.ᛲᛲᛸᲈ;
            String str3 = (String) this.ᲁᲈᲁᛶ;
            String strConcat = "Basic ".concat(new ᲈᲇᛱᲈ((str2 + ':' + str3).getBytes(ᛱᛶᛵᛷ.ᲇᛸᛵᛶ)).ᛶᛴᛵᲁ());
            ᛲᛷᛷᲈ r14 = r13.ᛶᛴᛵᲁ();
            ((ᲇᛳᛵᛶ) r14.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ("Authorization", strConcat);
            return new ᛵᛳᛴᛳ(r14);
        }
        str = "WWW-Authenticate";
        ᲈᲇᛱᲈ r4 = ᲇᲁᛷᲀ.ᛶᛴᛵᲁ;
        ArrayList arrayList = new ArrayList();
        int size = r3.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (str.equalsIgnoreCase(ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(r3, i2))) {
                ᲀᛷᛴᛴ r7 = new ᲀᛷᛴᛴ();
                r7.ᛷᲀᛴᛱ(ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(r3, i2));
                try {
                    ᲇᲁᛷᲀ.ᲈᛵᲇᛶ(r7, arrayList);
                } catch (EOFException e) {
                    ᛴᛸᲈᲀ r8 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                    ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
                    Log.w("OkHttp", "Unable to parse challenge", e);
                }
            }
        }
        obj = arrayList;
        sb.append(obj);
        printStream.println(sb.toString());
        String str4 = (String) this.ᛲᛲᛸᲈ;
        String str5 = (String) this.ᲁᲈᲁᛶ;
        String strConcat2 = "Basic ".concat(new ᲈᲇᛱᲈ((str4 + ':' + str5).getBytes(ᛱᛶᛵᛷ.ᲇᛸᛵᛶ)).ᛶᛴᛵᲁ());
        ᛲᛷᛷᲈ r15 = r13.ᛶᛴᛵᲁ();
        ((ᲇᛳᛵᛶ) r15.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ("Authorization", strConcat2);
        return new ᛵᛳᛴᛳ(r15);
    }

    public void ᲇᲀᛴᛸ(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.ᛲᛲᛸᲈ;
                ᲁᛴᛱᛵ r9 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(absSeekBar.getContext(), attributeSet, ᛸᛳᛱᛷ, i);
                Drawable drawable = r9.ᛸᛳᛶᲁ(0);
                if (drawable != null) {
                    if (drawable instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawable2 = ᛶᛱᛸᛲ(animationDrawable.getFrame(i2), true);
                            drawable2.setLevel(10000);
                            animationDrawable2.addFrame(drawable2, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawable = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawable);
                }
                Drawable drawable3 = r9.ᛸᛳᛶᲁ(1);
                if (drawable3 != null) {
                    absSeekBar.setProgressDrawable(ᛶᛱᛸᛲ(drawable3, false));
                }
                r9.ᲈᛴᛱᲇ();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.ᛲᛲᛸᲈ).getContext().obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᛸᛳᛱᛷ, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    ᛴᛸᲁᛷ(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public final KeyListener ᲇᲈᛷᲈ(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof ᲇᲇᛱᛵ)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new ᲇᲇᛱᛵ(keyListener);
    }

    public final Object ᲈᛶᛱᛳ(ᛸᛱᲀᲇ r3) {
        HashMap map = (HashMap) this.ᲁᲈᲁᛶ;
        ᛷᛷᲇᛳ r1 = (ᛷᛷᲇᛳ) map.get(r3);
        if (r1 == null) {
            r1 = new ᛷᛷᲇᛳ(r3);
            map.put(r3, r1);
        } else {
            r3.ᛶᛴᛵᲁ();
        }
        ᛷᛷᲇᛳ r4 = r1.ᛸᛲᛵᲁ;
        r4.ᲇᛲᛲᛳ = r1.ᲇᛲᛲᛳ;
        r1.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ = r4;
        ᛷᛷᲇᛳ r2 = (ᛷᛷᲇᛳ) this.ᛲᛲᛸᲈ;
        r1.ᛸᛲᛵᲁ = r2;
        ᛷᛷᲇᛳ r5 = r2.ᲇᛲᛲᛳ;
        r1.ᲇᛲᛲᛳ = r5;
        r5.ᛸᛲᛵᲁ = r1;
        r1.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ = r1;
        ArrayList arrayList = r1.ᲈᛵᲇᛶ;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return r1.ᲈᛵᲇᛶ.remove(size - 1);
        }
        return null;
    }

    public /* synthetic */ ᛸᛴᲇ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
    }

    public ᛸᛴᲇ(Context context) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331225658134528L);
        this.ᛲᛲᛸᲈ = WardDatabase.ᛷᲈᛸᲀ.ᲈᛵᲇᛶ(context).ᲁᛱᲇᛳ();
        ᛳᛶᲈᲇ r3 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
        this.ᲁᲈᲁᛶ = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, ᲈᛳᛷᛷ.ᛸᛲᛵᲁ()));
    }

    public ᛸᛴᲇ(Context context, ᛱᲈᛲᛴ r3) {
        this.ᛴᛱᛲᛵ = (byte) 20;
        this.ᛲᛲᛸᲈ = context.getApplicationContext();
        this.ᲁᲈᲁᛶ = r3;
    }

    public ᛸᛴᲇ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 27:
                this.ᛲᛲᛸᲈ = new SparseIntArray();
                this.ᲁᲈᲁᛶ = new SparseIntArray();
                break;
            case 28:
                this.ᛲᛲᛸᲈ = new ᛷᛷᲇᛳ(null);
                this.ᲁᲈᲁᛶ = new HashMap();
                break;
            default:
                this.ᛲᛲᛸᲈ = new HashMap();
                this.ᲁᲈᲁᛶ = new ᛷᛲᛴᛵ((byte) 11);
                break;
        }
    }

    public ᛸᛴᲇ(AbsSeekBar absSeekBar) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = absSeekBar;
    }

    public ᛸᛴᲇ(EditText editText, byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 22:
                this.ᛲᛲᛸᲈ = editText;
                ᲁᲀᲇᛱ r5 = new ᲁᲀᲇᛱ(editText);
                this.ᲁᲈᲁᛶ = r5;
                editText.addTextChangedListener(r5);
                if (ᛱᛳᛸᛸ.ᲈᛵᲇᛶ == null) {
                    synchronized (ᛱᛳᛸᛸ.ᛶᛴᛵᲁ) {
                        if (ᛱᛳᛸᛸ.ᲈᛵᲇᛶ == null) {
                            ᛱᛳᛸᛸ r6 = new ᛱᛳᛸᛸ();
                            try {
                                ᛱᛳᛸᛸ.ᲇᛲᛲᛳ = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, ᛱᛳᛸᛸ.class.getClassLoader());
                                break;
                            } catch (Throwable unused) {
                            }
                            ᛱᛳᛸᛸ.ᲈᛵᲇᛶ = r6;
                        }
                        break;
                    }
                }
                editText.setEditableFactory(ᛱᛳᛸᛸ.ᲈᛵᲇᛶ);
                return;
            default:
                this.ᛲᛲᛸᲈ = editText;
                this.ᲁᲈᲁᛶ = new ᛷᛲᛴᛵ(editText);
                return;
        }
    }

    public ᛸᛴᲇ(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, CustomRecyclerView customRecyclerView, TextView textView) {
        this.ᛴᛱᛲᛵ = (byte) 14;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = textView;
    }

    public /* synthetic */ ᛸᛴᲇ(byte b, boolean z) {
        this.ᛴᛱᛲᛵ = b;
    }

    public ᛸᛴᲇ(ᲀᲇᲈ r14) {
        this.ᛴᛱᛲᛵ = (byte) 24;
        ᲁᛳᛱᲁ r0 = (ᲁᛳᛱᲁ) r14.ᛸᛲᛵᲁ;
        this.ᛲᛲᛸᲈ = new ᛱᛶᛷᛱ(r14, r0.ᲇᛸᛵᛶ().ᛸᛳᛱᛷ(), -1L, true);
        this.ᲁᲈᲁᛶ = new ᛸᲈᛷᛲ(r14, r0.ᲇᛸᛵᛶ().getSource(), -1L, true);
    }

    public ᛸᛴᲇ(ᛵᛷᛸᛳ r2) {
        this.ᛴᛱᛲᛵ = (byte) 13;
        this.ᲁᲈᲁᛶ = r2;
    }

    public ᛸᛴᲇ(ᛴᛷᛲᛲ r2) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = r2;
    }

    public ᛸᛴᲇ(ᲇᛷᲀᛳ r2, ᛶᛴᛲᲀ r3) {
        this.ᛴᛱᛲᛵ = (byte) 4;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛲᛲᛸᲈ = r3;
    }
}

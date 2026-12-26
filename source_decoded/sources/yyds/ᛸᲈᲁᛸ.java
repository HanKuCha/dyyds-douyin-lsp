package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᲁᛸ extends MenuInflater {
    public static final Class[] ᛴᛱᛲᛵ;
    public static final Class[] ᲇᛸᛵᛶ;
    public final Object[] ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public final Context ᲇᛲᛲᛳ;
    public final Object[] ᲈᛵᲇᛶ;

    static {
        Class[] clsArr = {Context.class};
        ᲇᛸᛵᛶ = clsArr;
        ᛴᛱᛲᛵ = clsArr;
    }

    public ᛸᲈᲁᛸ(Context context) {
        super(context);
        this.ᲇᛲᛲᛳ = context;
        Object[] objArr = {context};
        this.ᛶᛴᛵᲁ = objArr;
        this.ᲈᛵᲇᛶ = objArr;
    }

    public static Object ᛶᛴᛵᲁ(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? ᛶᛴᛵᲁ(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof ᛳᛱᛶᲈ)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                layout = this.ᲇᛲᛲᛳ.getResources().getLayout(i);
                ᲈᛵᲇᛶ(layout, Xml.asAttributeSet(layout), menu);
                layout.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    public final void ᲈᛵᲇᛶ(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        XmlResourceParser xmlResourceParser2;
        ColorStateList colorStateList;
        int resourceId;
        ᛶᛸᲈᛳ r2 = new ᛶᛸᲈᛳ(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = r2.ᛶᛴᛵᲁ;
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        z2 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            r2.ᲈᛵᲇᛶ = 0;
                            r2.ᲇᛲᛲᛳ = 0;
                            r2.ᛸᛲᛵᲁ = 0;
                            r2.ᲇᛸᛵᛶ = 0;
                            r2.ᛴᛱᛲᛵ = true;
                            r2.ᛲᛲᛸᲈ = true;
                        } else if (name2.equals("item")) {
                            if (!r2.ᲁᲈᲁᛶ) {
                                ᛶᛴᲈᛶ r3 = r2.ᛳᲈᲁᛲ;
                                if (r3 == null || !r3.ᛶᛴᛵᲁ.hasSubMenu()) {
                                    r2.ᲁᲈᲁᛶ = true;
                                    r2.ᲈᛵᲇᛶ(menu2.add(r2.ᲈᛵᲇᛶ, r2.ᛸᛳᛱᛷ, r2.ᲀᛵᛵᲁ, r2.ᛷᲈᛸᲀ));
                                } else {
                                    r2.ᲁᲈᲁᛶ = true;
                                    r2.ᲈᛵᲇᛶ(menu2.addSubMenu(r2.ᲈᛵᲇᛶ, r2.ᛸᛳᛱᛷ, r2.ᲀᛵᛵᲁ, r2.ᛷᲈᛸᲀ).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            z = true;
                        }
                        xmlResourceParser2 = xmlResourceParser;
                    }
                } else {
                    xmlResourceParser2 = xmlResourceParser;
                }
            } else if (z2) {
                xmlResourceParser2 = xmlResourceParser;
            } else {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                Context context = this.ᲇᛲᛲᛳ;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᲇᲈᛱᛵ);
                    r2.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    r2.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getInt(3, 0);
                    r2.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getInt(4, 0);
                    r2.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes.getInt(5, 0);
                    r2.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    r2.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᛵᛷᛶ);
                    r2.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                    r2.ᲀᛵᛵᲁ = (typedArrayObtainStyledAttributes2.getInt(5, r2.ᲇᛲᛲᛳ) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, r2.ᛸᛲᛵᲁ) & 65535);
                    r2.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes2.getText(7);
                    r2.ᲁᲈᛳᛸ = typedArrayObtainStyledAttributes2.getText(8);
                    r2.ᛶᛲᲁᲀ = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                    String string = typedArrayObtainStyledAttributes2.getString(9);
                    r2.ᲁᛱᲇᛳ = string == null ? (char) 0 : string.charAt(0);
                    r2.ᛲᛴᲁᛷ = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                    String string2 = typedArrayObtainStyledAttributes2.getString(10);
                    r2.ᲇᲈᛱᛵ = string2 == null ? (char) 0 : string2.charAt(0);
                    r2.ᛵᛷᛶ = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                    if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                        r2.ᛸᛳᛶᲁ = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                    } else {
                        r2.ᛸᛳᛶᲁ = r2.ᲇᛸᛵᛶ;
                    }
                    r2.ᲁᛵᲀᛵ = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                    r2.ᲈᛶᛱᛳ = typedArrayObtainStyledAttributes2.getBoolean(4, r2.ᛴᛱᛲᛵ);
                    r2.ᛵᲇᛴᲇ = typedArrayObtainStyledAttributes2.getBoolean(1, r2.ᛲᛲᛸᲈ);
                    r2.ᛸᛴᲈᛳ = typedArrayObtainStyledAttributes2.getInt(21, -1);
                    r2.ᲇᲈᛷᲈ = typedArrayObtainStyledAttributes2.getString(12);
                    r2.ᲈᛴᛱᲇ = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                    r2.ᛶᛱᛳᛸ = typedArrayObtainStyledAttributes2.getString(15);
                    String string3 = typedArrayObtainStyledAttributes2.getString(14);
                    boolean z3 = string3 != null;
                    if (z3 && r2.ᲈᛴᛱᲇ == 0 && r2.ᛶᛱᛳᛸ == null) {
                        r2.ᛳᲈᲁᛲ = (ᛶᛴᲈᛶ) r2.ᛶᛴᛵᲁ(string3, ᛴᛱᛲᛵ, this.ᲈᛵᲇᛶ);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        r2.ᛳᲈᲁᛲ = null;
                    }
                    r2.ᛲᲀᛳᛶ = typedArrayObtainStyledAttributes2.getText(17);
                    r2.ᲁᛵᛵᛶ = typedArrayObtainStyledAttributes2.getText(22);
                    if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                        r2.ᛱᛸᛷᛸ = ᲀᛸᛳᛸ.ᲈᛵᲇᛶ(typedArrayObtainStyledAttributes2.getInt(19, -1), r2.ᛱᛸᛷᛸ);
                    } else {
                        r2.ᛱᛸᛷᛸ = null;
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                        if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, resourceId)) == null) {
                            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                        }
                        r2.ᲇᲀᛴᛸ = colorStateList;
                    } else {
                        r2.ᲇᲀᛴᛸ = null;
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    r2.ᲁᲈᲁᛶ = false;
                } else if (name3.equals("menu")) {
                    r2.ᲁᲈᲁᛶ = true;
                    SubMenu subMenuAddSubMenu = menu2.addSubMenu(r2.ᲈᛵᲇᛶ, r2.ᛸᛳᛱᛷ, r2.ᲀᛵᛵᲁ, r2.ᛷᲈᛸᲀ);
                    r2.ᲈᛵᲇᛶ(subMenuAddSubMenu.getItem());
                    xmlResourceParser2 = xmlResourceParser;
                    ᲈᛵᲇᛶ(xmlResourceParser2, attributeSet, subMenuAddSubMenu);
                } else {
                    xmlResourceParser2 = xmlResourceParser;
                    str = name3;
                    z2 = true;
                }
                xmlResourceParser2 = xmlResourceParser;
            }
            eventType = xmlResourceParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }
}

package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᛷᛳ {
    public int ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public boolean ᛶᛴᛵᲁ = false;
    public float ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public String ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᲁᛳᛷᛳ(ᲁᛳᛷᛳ r2, Object obj) {
        r2.getClass();
        this.ᲈᛵᲇᛶ = r2.ᲈᛵᲇᛶ;
        ᲈᛵᲇᛶ(obj);
    }

    public static void ᛶᛴᛵᲁ(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), ᛴᲇᲇᲀ.ᛸᛲᛵᲁ);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i = 0;
        boolean z = false;
        Object objValueOf = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            int i3 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i = 6;
            } else {
                int i4 = 3;
                if (index == 3) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else {
                    i4 = 4;
                    if (index == 2) {
                        objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                        } else {
                            i4 = 5;
                            if (index == 5) {
                                objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                                i = 2;
                            } else {
                                if (index == 6) {
                                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                                } else {
                                    i3 = 8;
                                    if (index == 8) {
                                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                                        }
                                        objValueOf = Integer.valueOf(resourceId);
                                    }
                                }
                                i = i3;
                            }
                        }
                        i = 7;
                    }
                }
                i = i4;
            }
        }
        if (string != null && objValueOf != null) {
            ᲁᛳᛷᛳ r1 = new ᲁᛳᛷᛳ();
            r1.ᲈᛵᲇᛶ = i;
            r1.ᛶᛴᛵᲁ = z;
            r1.ᲈᛵᲇᛶ(objValueOf);
            map.put(string, r1);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void ᲈᛵᲇᛶ(Object obj) {
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(this.ᲈᛵᲇᛶ)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 7:
                this.ᲇᛲᛲᛳ = ((Integer) obj).intValue();
                break;
            case 1:
                this.ᛸᛲᛵᲁ = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.ᛲᛲᛸᲈ = ((Integer) obj).intValue();
                break;
            case 4:
                this.ᲇᛸᛵᛶ = (String) obj;
                break;
            case 5:
                this.ᛴᛱᛲᛵ = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.ᛸᛲᛵᲁ = ((Float) obj).floatValue();
                break;
        }
    }
}

package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.CustomConstraintLayout;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᛳᛲᲈ extends ViewGroup {
    public static ᛲᲁᛵᲇ ᛵᲇᛴᲇ;
    public ArrayList ᛲᛲᛸᲈ;
    public ᛲᲀᛷᲈ ᛲᛴᲁᛷ;
    public SparseArray ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public boolean ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public HashMap ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public SparseArray ᲁᛵᲀᛵ;
    public int ᲁᲈᛳᛸ;
    public ᛱᛳᲁᲇ ᲁᲈᲁᛶ;
    public ᛸᛴᲇ ᲇᲈᛱᛵ;
    public ᛳᛶᛳᛶ ᲈᛶᛱᛳ;

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static ᛲᲁᛵᲇ getSharedValues() {
        ᛲᲁᛵᲇ r0 = ᛵᲇᛴᲇ;
        if (r0 != null) {
            return r0;
        }
        ᛲᲁᛵᲇ r1 = new ᛲᲁᛵᲇ();
        ᛵᲇᛴᲇ = r1;
        return r1;
    }

    public static ᛶᛵᲁᲀ ᛲᛲᛸᲈ() {
        ᛶᛵᲁᲀ r0 = new ᛶᛵᲁᲀ(-2, -2);
        r0.ᛶᛴᛵᲁ = -1;
        r0.ᲈᛵᲇᛶ = -1;
        r0.ᲇᛲᛲᛳ = -1.0f;
        r0.ᛸᛲᛵᲁ = true;
        r0.ᲇᛸᛵᛶ = -1;
        r0.ᛴᛱᛲᛵ = -1;
        r0.ᛲᛲᛸᲈ = -1;
        r0.ᲁᲈᲁᛶ = -1;
        r0.ᛸᛳᛱᛷ = -1;
        r0.ᲀᛵᛵᲁ = -1;
        r0.ᛷᲈᛸᲀ = -1;
        r0.ᲁᲈᛳᛸ = -1;
        r0.ᛶᛲᲁᲀ = -1;
        r0.ᲁᛱᲇᛳ = -1;
        r0.ᛲᛴᲁᛷ = -1;
        r0.ᲇᲈᛱᛵ = -1;
        r0.ᛵᛷᛶ = 0;
        r0.ᛸᛳᛶᲁ = 0.0f;
        r0.ᲁᛵᲀᛵ = -1;
        r0.ᲈᛶᛱᛳ = -1;
        r0.ᛵᲇᛴᲇ = -1;
        r0.ᛸᛴᲈᛳ = -1;
        r0.ᲈᛴᛱᲇ = Integer.MIN_VALUE;
        r0.ᛶᛱᛳᛸ = Integer.MIN_VALUE;
        r0.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
        r0.ᛳᲈᲁᛲ = Integer.MIN_VALUE;
        r0.ᛲᲀᛳᛶ = Integer.MIN_VALUE;
        r0.ᲁᛵᛵᛶ = Integer.MIN_VALUE;
        r0.ᲇᲀᛴᛸ = Integer.MIN_VALUE;
        r0.ᛱᛸᛷᛸ = 0;
        r0.ᲇᛵᲀᛷ = 0.5f;
        r0.ᲀᲈᛳᲁ = 0.5f;
        r0.ᛶᲈᛸ = null;
        r0.ᛵᛸᛵᛴ = -1.0f;
        r0.ᲁᛱᲀᲈ = -1.0f;
        r0.ᛷᲀᛴᛱ = 0;
        r0.ᛵᛱᛲᛴ = 0;
        r0.ᛶᛲᲈᲈ = 0;
        r0.ᲇᛱᲈᛵ = 0;
        r0.ᲁᛳᛵᲀ = 0;
        r0.ᛶᛵ = 0;
        r0.ᛴᛸᲁᛷ = 0;
        r0.ᛳᲁᲇ = 0;
        r0.ᛶᛱᛸᛲ = 1.0f;
        r0.ᛸᛲᲁᲀ = 1.0f;
        r0.ᛶᛷᛷᛶ = -1;
        r0.ᲀᛱᛶ = -1;
        r0.ᛳᛱᲈᛳ = -1;
        r0.ᛷᲀᛸᛶ = false;
        r0.ᲇᛳᛸᛱ = false;
        r0.ᛷᲇᛲᛷ = null;
        r0.ᛲᲁᛷᛶ = 0;
        r0.ᲀᛷᛲᲈ = true;
        r0.ᛸᲁᲈᲀ = true;
        r0.ᲈᛴᛸᲀ = false;
        r0.ᛸᛲᛱᲀ = false;
        r0.ᛸᲀᲇᛲ = false;
        r0.ᲇᛴᲈᲈ = -1;
        r0.ᛲᛲᛱᲀ = -1;
        r0.ᛶᛵᛵᛷ = -1;
        r0.ᛳᛵᲀᛶ = -1;
        r0.ᛱᲀᛲᲀ = Integer.MIN_VALUE;
        r0.ᛵᛵᛴ = Integer.MIN_VALUE;
        r0.ᲈᛵᛷᛶ = 0.5f;
        r0.ᛸᛸᛶᲈ = new ᛷᛶᲈᛲ();
        return r0;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ᛶᛵᲁᲀ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.ᛲᛲᛸᲈ;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((ᛵᲈᛶᲈ) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.ᛶᛲᲁᲀ = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return ᛲᛲᛸᲈ();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ᛶᛵᲁᲀ r0 = new ᛶᛵᲁᲀ(context, attributeSet);
        r0.ᛶᛴᛵᲁ = -1;
        r0.ᲈᛵᲇᛶ = -1;
        r0.ᲇᛲᛲᛳ = -1.0f;
        r0.ᛸᛲᛵᲁ = true;
        r0.ᲇᛸᛵᛶ = -1;
        r0.ᛴᛱᛲᛵ = -1;
        r0.ᛲᛲᛸᲈ = -1;
        r0.ᲁᲈᲁᛶ = -1;
        r0.ᛸᛳᛱᛷ = -1;
        r0.ᲀᛵᛵᲁ = -1;
        r0.ᛷᲈᛸᲀ = -1;
        r0.ᲁᲈᛳᛸ = -1;
        r0.ᛶᛲᲁᲀ = -1;
        r0.ᲁᛱᲇᛳ = -1;
        r0.ᛲᛴᲁᛷ = -1;
        r0.ᲇᲈᛱᛵ = -1;
        r0.ᛵᛷᛶ = 0;
        r0.ᛸᛳᛶᲁ = 0.0f;
        r0.ᲁᛵᲀᛵ = -1;
        r0.ᲈᛶᛱᛳ = -1;
        r0.ᛵᲇᛴᲇ = -1;
        r0.ᛸᛴᲈᛳ = -1;
        r0.ᲈᛴᛱᲇ = Integer.MIN_VALUE;
        r0.ᛶᛱᛳᛸ = Integer.MIN_VALUE;
        r0.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
        r0.ᛳᲈᲁᛲ = Integer.MIN_VALUE;
        r0.ᛲᲀᛳᛶ = Integer.MIN_VALUE;
        r0.ᲁᛵᛵᛶ = Integer.MIN_VALUE;
        r0.ᲇᲀᛴᛸ = Integer.MIN_VALUE;
        r0.ᛱᛸᛷᛸ = 0;
        r0.ᲇᛵᲀᛷ = 0.5f;
        r0.ᲀᲈᛳᲁ = 0.5f;
        r0.ᛶᲈᛸ = null;
        r0.ᛵᛸᛵᛴ = -1.0f;
        r0.ᲁᛱᲀᲈ = -1.0f;
        r0.ᛷᲀᛴᛱ = 0;
        r0.ᛵᛱᛲᛴ = 0;
        r0.ᛶᛲᲈᲈ = 0;
        r0.ᲇᛱᲈᛵ = 0;
        r0.ᲁᛳᛵᲀ = 0;
        r0.ᛶᛵ = 0;
        r0.ᛴᛸᲁᛷ = 0;
        r0.ᛳᲁᲇ = 0;
        r0.ᛶᛱᛸᛲ = 1.0f;
        r0.ᛸᛲᲁᲀ = 1.0f;
        r0.ᛶᛷᛷᛶ = -1;
        r0.ᲀᛱᛶ = -1;
        r0.ᛳᛱᲈᛳ = -1;
        r0.ᛷᲀᛸᛶ = false;
        r0.ᲇᛳᛸᛱ = false;
        r0.ᛷᲇᛲᛷ = null;
        r0.ᛲᲁᛷᛶ = 0;
        r0.ᲀᛷᛲᲈ = true;
        r0.ᛸᲁᲈᲀ = true;
        r0.ᲈᛴᛸᲀ = false;
        r0.ᛸᛲᛱᲀ = false;
        r0.ᛸᲀᲇᛲ = false;
        r0.ᲇᛴᲈᲈ = -1;
        r0.ᛲᛲᛱᲀ = -1;
        r0.ᛶᛵᛵᛷ = -1;
        r0.ᛳᛵᲀᛶ = -1;
        r0.ᛱᲀᛲᲀ = Integer.MIN_VALUE;
        r0.ᛵᛵᛴ = Integer.MIN_VALUE;
        r0.ᲈᛵᛷᛶ = 0.5f;
        r0.ᛸᛸᛶᲈ = new ᛷᛶᲈᛲ();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛴᲇᲇᲀ.ᲈᛵᲇᛶ);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = ᛷᛱᲁᲁ.ᛶᛴᛵᲁ.get(index);
            switch (i2) {
                case 1:
                    r0.ᛳᛱᲈᛳ = typedArrayObtainStyledAttributes.getInt(index, r0.ᛳᛱᲈᛳ);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲇᲈᛱᛵ);
                    r0.ᲇᲈᛱᛵ = resourceId;
                    if (resourceId == -1) {
                        r0.ᲇᲈᛱᛵ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    r0.ᛵᛷᛶ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛵᛷᛶ);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, r0.ᛸᛳᛶᲁ) % 360.0f;
                    r0.ᛸᛳᛶᲁ = f;
                    if (f < 0.0f) {
                        r0.ᛸᛳᛶᲁ = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    r0.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r0.ᛶᛴᛵᲁ);
                    break;
                case 6:
                    r0.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r0.ᲈᛵᲇᛶ);
                    break;
                case 7:
                    r0.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getFloat(index, r0.ᲇᛲᛲᛳ);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲇᛸᛵᛶ);
                    r0.ᲇᛸᛵᛶ = resourceId2;
                    if (resourceId2 == -1) {
                        r0.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛴᛱᛲᛵ);
                    r0.ᛴᛱᛲᛵ = resourceId3;
                    if (resourceId3 == -1) {
                        r0.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛲᛲᛸᲈ);
                    r0.ᛲᛲᛸᲈ = resourceId4;
                    if (resourceId4 == -1) {
                        r0.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲁᲈᲁᛶ);
                    r0.ᲁᲈᲁᛶ = resourceId5;
                    if (resourceId5 == -1) {
                        r0.ᲁᲈᲁᛶ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛸᛳᛱᛷ);
                    r0.ᛸᛳᛱᛷ = resourceId6;
                    if (resourceId6 == -1) {
                        r0.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲀᛵᛵᲁ);
                    r0.ᲀᛵᛵᲁ = resourceId7;
                    if (resourceId7 == -1) {
                        r0.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛷᲈᛸᲀ);
                    r0.ᛷᲈᛸᲀ = resourceId8;
                    if (resourceId8 == -1) {
                        r0.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲁᲈᛳᛸ);
                    r0.ᲁᲈᛳᛸ = resourceId9;
                    if (resourceId9 == -1) {
                        r0.ᲁᲈᛳᛸ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛶᛲᲁᲀ);
                    r0.ᛶᛲᲁᲀ = resourceId10;
                    if (resourceId10 == -1) {
                        r0.ᛶᛲᲁᲀ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲁᛵᲀᛵ);
                    r0.ᲁᛵᲀᛵ = resourceId11;
                    if (resourceId11 == -1) {
                        r0.ᲁᛵᲀᛵ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲈᛶᛱᛳ);
                    r0.ᲈᛶᛱᛳ = resourceId12;
                    if (resourceId12 == -1) {
                        r0.ᲈᛶᛱᛳ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛵᲇᛴᲇ);
                    r0.ᛵᲇᛴᲇ = resourceId13;
                    if (resourceId13 == -1) {
                        r0.ᛵᲇᛴᲇ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛸᛴᲈᛳ);
                    r0.ᛸᛴᲈᛳ = resourceId14;
                    if (resourceId14 == -1) {
                        r0.ᛸᛴᲈᛳ = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    r0.ᲈᛴᛱᲇ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᲈᛴᛱᲇ);
                    break;
                case 22:
                    r0.ᛶᛱᛳᛸ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛶᛱᛳᛸ);
                    break;
                case 23:
                    r0.ᲇᲈᛷᲈ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᲇᲈᛷᲈ);
                    break;
                case 24:
                    r0.ᛳᲈᲁᛲ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛳᲈᲁᛲ);
                    break;
                case 25:
                    r0.ᛲᲀᛳᛶ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛲᲀᛳᛶ);
                    break;
                case 26:
                    r0.ᲁᛵᛵᛶ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᲁᛵᛵᛶ);
                    break;
                case 27:
                    r0.ᛷᲀᛸᛶ = typedArrayObtainStyledAttributes.getBoolean(index, r0.ᛷᲀᛸᛶ);
                    break;
                case 28:
                    r0.ᲇᛳᛸᛱ = typedArrayObtainStyledAttributes.getBoolean(index, r0.ᲇᛳᛸᛱ);
                    break;
                case 29:
                    r0.ᲇᛵᲀᛷ = typedArrayObtainStyledAttributes.getFloat(index, r0.ᲇᛵᲀᛷ);
                    break;
                case 30:
                    r0.ᲀᲈᛳᲁ = typedArrayObtainStyledAttributes.getFloat(index, r0.ᲀᲈᛳᲁ);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    r0.ᛶᛲᲈᲈ = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    r0.ᲇᛱᲈᛵ = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        r0.ᲁᛳᛵᲀ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᲁᛳᛵᲀ);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r0.ᲁᛳᛵᲀ) == -2) {
                            r0.ᲁᛳᛵᲀ = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        r0.ᛴᛸᲁᛷ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛴᛸᲁᛷ);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r0.ᛴᛸᲁᛷ) == -2) {
                            r0.ᛴᛸᲁᛷ = -2;
                        }
                    }
                    break;
                case 35:
                    r0.ᛶᛱᛸᛲ = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, r0.ᛶᛱᛸᛲ));
                    r0.ᛶᛲᲈᲈ = 2;
                    break;
                case 36:
                    try {
                        r0.ᛶᛵ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛶᛵ);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r0.ᛶᛵ) == -2) {
                            r0.ᛶᛵ = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        r0.ᛳᲁᲇ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛳᲁᲇ);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, r0.ᛳᲁᲇ) == -2) {
                            r0.ᛳᲁᲇ = -2;
                        }
                    }
                    break;
                case 38:
                    r0.ᛸᛲᲁᲀ = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, r0.ᛸᛲᲁᲀ));
                    r0.ᲇᛱᲈᛵ = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            ᛲᲀᛷᲈ.ᛲᛲᛸᲈ(r0, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            r0.ᛵᛸᛵᛴ = typedArrayObtainStyledAttributes.getFloat(index, r0.ᛵᛸᛵᛴ);
                            break;
                        case 46:
                            r0.ᲁᛱᲀᲈ = typedArrayObtainStyledAttributes.getFloat(index, r0.ᲁᛱᲀᲈ);
                            break;
                        case 47:
                            r0.ᛷᲀᛴᛱ = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            r0.ᛵᛱᛲᛴ = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            r0.ᛶᛷᛷᛶ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r0.ᛶᛷᛷᛶ);
                            break;
                        case 50:
                            r0.ᲀᛱᛶ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r0.ᲀᛱᛶ);
                            break;
                        case 51:
                            r0.ᛷᲇᛲᛷ = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᲁᛱᲇᛳ);
                            r0.ᲁᛱᲇᛳ = resourceId15;
                            if (resourceId15 == -1) {
                                r0.ᲁᛱᲇᛳ = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛲᛴᲁᛷ);
                            r0.ᛲᛴᲁᛷ = resourceId16;
                            if (resourceId16 == -1) {
                                r0.ᛲᛴᲁᛷ = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            r0.ᛱᛸᛷᛸ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᛱᛸᛷᛸ);
                            break;
                        case 55:
                            r0.ᲇᲀᛴᛸ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r0.ᲇᲀᛴᛸ);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    ᛲᲀᛷᲈ.ᛴᛱᛲᛵ(r0, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    ᛲᲀᛷᲈ.ᛴᛱᛲᛵ(r0, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    r0.ᛲᲁᛷᛶ = typedArrayObtainStyledAttributes.getInt(index, r0.ᛲᲁᛷᛶ);
                                    break;
                                case 67:
                                    r0.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getBoolean(index, r0.ᛸᛲᛵᲁ);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        r0.ᛶᛴᛵᲁ();
        return r0;
    }

    public int getMaxHeight() {
        return this.ᲁᲈᛳᛸ;
    }

    public int getMaxWidth() {
        return this.ᛷᲈᛸᲀ;
    }

    public int getMinHeight() {
        return this.ᲀᛵᛵᲁ;
    }

    public int getMinWidth() {
        return this.ᛸᛳᛱᛷ;
    }

    public int getOptimizationLevel() {
        return this.ᲁᲈᲁᛶ.ᛲᲈᛳᲀ;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        ᛱᛳᲁᲇ r1 = this.ᲁᲈᲁᛶ;
        String resourceEntryName = r1.ᲀᛵᛵᲁ;
        if (resourceEntryName == null) {
            int id2 = getId();
            if (id2 != -1) {
                resourceEntryName = getContext().getResources().getResourceEntryName(id2);
                r1.ᲀᛵᛵᲁ = resourceEntryName;
            } else {
                resourceEntryName = "parent";
                r1.ᲀᛵᛵᲁ = "parent";
            }
        }
        if (r1.ᛲᛲᛱᲀ == null) {
            r1.ᛲᛲᛱᲀ = resourceEntryName;
            Log.v("ConstraintLayout", " setDebugName " + r1.ᛲᛲᛱᲀ);
        }
        for (ᛷᛶᲈᛲ r4 : r1.ᛸᛸᛶᲈ) {
            View view = r4.ᛸᲀᲇᛲ;
            if (view != null) {
                if (r4.ᲀᛵᛵᲁ == null && (id = view.getId()) != -1) {
                    r4.ᲀᛵᛵᲁ = getContext().getResources().getResourceEntryName(id);
                }
                if (r4.ᛲᛲᛱᲀ == null) {
                    r4.ᛲᛲᛱᲀ = r4.ᲀᛵᛵᲁ;
                    Log.v("ConstraintLayout", " setDebugName " + r4.ᛲᛲᛱᲀ);
                }
            }
        }
        r1.ᲁᲈᛳᛸ(sb);
        return sb.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.ᛲᛲᛸᲈ;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            ᛶᛵᲁᲀ r1 = (ᛶᛵᲁᲀ) childAt.getLayoutParams();
            ᛷᛶᲈᛲ r2 = r1.ᛸᛸᛶᲈ;
            if (childAt.getVisibility() != 8 || r1.ᛸᛲᛱᲀ || r1.ᛸᲀᲇᛲ || zIsInEditMode) {
                int i6 = r2.ᲇᲈᛱᛵ();
                int i7 = r2.ᛵᛷᛶ();
                childAt.layout(i6, i7, r2.ᛲᛴᲁᛷ() + i6, r2.ᛸᛳᛱᛷ() + i7);
            }
        }
        int size = arrayList.size();
        if (size > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                ((ᛵᲈᛶᲈ) arrayList.get(i8)).getClass();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:236:0x063d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0641  */
    /* JADX WARN: Code duplicated, block: B:276:0x070a  */
    /* JADX WARN: Code duplicated, block: B:278:0x0713  */
    /* JADX WARN: Code duplicated, block: B:280:0x071b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0733  */
    /* JADX WARN: Code duplicated, block: B:289:0x073c  */
    /* JADX WARN: Code duplicated, block: B:290:0x0748  */
    /* JADX WARN: Code duplicated, block: B:292:0x074f  */
    /* JADX WARN: Code duplicated, block: B:297:0x076e  */
    /* JADX WARN: Code duplicated, block: B:300:0x0775  */
    /* JADX WARN: Code duplicated, block: B:302:0x077e  */
    /* JADX WARN: Code duplicated, block: B:304:0x0788  */
    /* JADX WARN: Code duplicated, block: B:311:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:312:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:314:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:316:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:318:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:321:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:324:0x07de  */
    /* JADX WARN: Code duplicated, block: B:395:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ᛱᛳᲁᲇ r7;
        boolean z;
        boolean z2;
        SparseArray sparseArray;
        ArrayList arrayList;
        SparseArray sparseArray2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        ᛷᛶᲈᛲ r14;
        int i7;
        int i8;
        int i9;
        int i10;
        ᛷᛶᲈᛲ r15;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ᛷᛶᲈᛲ r16;
        int i17;
        int i18;
        int i19;
        ᛷᛶᲈᛲ r17;
        float f2;
        int i20;
        ᛷᛶᲈᛲ r2;
        int i21;
        int i22;
        int i23;
        float f3;
        float f4;
        ᛷᛶᲈᛲ r18;
        ᛷᛶᲈᛲ r19;
        int i24;
        ᛷᛶᲈᛲ r110;
        float f5;
        int i25;
        int i26;
        int i27;
        float fAbs;
        int i28;
        float f6;
        SparseArray sparseArray3;
        String str;
        int i29;
        boolean z4;
        SparseArray sparseArray4;
        ArrayList arrayList2;
        SparseArray sparseArray5;
        HashSet hashSet;
        ᛱᛳᲁᲇ r32;
        int i30;
        int i31;
        ᛱᛳᲁᲇ r33;
        String resourceEntryName;
        ᛷᛶᲈᛲ r6;
        ᲀᛳᛲᲈ r1 = this;
        SparseArray sparseArray6 = r1.ᛴᛱᛲᛵ;
        SparseArray sparseArray7 = r1.ᲁᛵᲀᛵ;
        ᛱᛳᲁᲇ r9 = r1.ᲁᲈᲁᛶ;
        boolean z5 = r1.ᛶᛲᲁᲀ;
        r1.ᛶᛲᲁᲀ = z5;
        if (!z5) {
            int childCount = r1.getChildCount();
            for (int i32 = 0; i32 < childCount; i32++) {
                if (r1.getChildAt(i32).isLayoutRequested()) {
                    r1.ᛶᛲᲁᲀ = true;
                    break;
                }
            }
        }
        r9.ᲈᲇᛱᲀ = (r1.getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == r1.getLayoutDirection();
        if (r1.ᛶᛲᲁᲀ) {
            r1.ᛶᛲᲁᲀ = false;
            int childCount2 = r1.getChildCount();
            int i33 = 0;
            while (true) {
                if (i33 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (r1.getChildAt(i33).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i33++;
                }
            }
            if (z) {
                ArrayList arrayList3 = r1.ᛲᛲᛸᲈ;
                boolean zIsInEditMode = r1.isInEditMode();
                int childCount3 = r1.getChildCount();
                for (int i34 = 0; i34 < childCount3; i34++) {
                    ᛷᛶᲈᛲ r5 = r1.ᲁᲈᲁᛶ(r1.getChildAt(i34));
                    if (r5 != null) {
                        r5.ᛲᲀᛳᛶ();
                    }
                }
                int i35 = -1;
                if (zIsInEditMode) {
                    int i36 = 0;
                    while (i36 < childCount3) {
                        View childAt = r1.getChildAt(i36);
                        try {
                            String resourceName = r1.getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (r1.ᛸᛳᛶᲁ == null) {
                                    r1.ᛸᛳᛶᲁ = new HashMap();
                                }
                                int iIndexOf = resourceName.indexOf("/");
                                r1.ᛸᛳᛶᲁ.put(iIndexOf != i35 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                r6 = r9;
                            } else {
                                View viewFindViewById = (View) sparseArray6.get(id);
                                if (viewFindViewById == null && (viewFindViewById = r1.findViewById(id)) != null && viewFindViewById != r1 && viewFindViewById.getParent() == r1) {
                                    r1.onViewAdded(viewFindViewById);
                                }
                                if (viewFindViewById == r1) {
                                    r6 = r9;
                                } else {
                                    r6 = viewFindViewById == null ? null : ((ᛶᛵᲁᲀ) viewFindViewById.getLayoutParams()).ᛸᛸᛶᲈ;
                                }
                            }
                            r6.ᛲᛲᛱᲀ = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                        i36++;
                        i35 = -1;
                    }
                }
                if (r1.ᛵᛷᛶ != -1) {
                    for (int i37 = 0; i37 < childCount3; i37++) {
                        r1.getChildAt(i37).getId();
                    }
                }
                ᛲᲀᛷᲈ r0 = r1.ᛲᛴᲁᛷ;
                if (r0 != null) {
                    int childCount4 = r1.getChildCount();
                    HashMap map = r0.ᲈᛵᲇᛶ;
                    HashSet<Integer> hashSet2 = new HashSet(map.keySet());
                    int i38 = 0;
                    while (i38 < childCount4) {
                        View childAt2 = r1.getChildAt(i38);
                        int id2 = childAt2.getId();
                        boolean z6 = z;
                        if (map.containsKey(Integer.valueOf(id2))) {
                            z4 = zIsInEditMode;
                            if (id2 == -1) {
                                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                            }
                            if (id2 != -1) {
                                if (map.containsKey(Integer.valueOf(id2))) {
                                    hashSet2.remove(Integer.valueOf(id2));
                                    ᲇᛱᛶᲁ r12 = (ᲇᛱᛶᲁ) map.get(Integer.valueOf(id2));
                                    if (r12 != null) {
                                        ᲀᛶᲁᛳ r13 = r12.ᲈᛵᲇᛶ;
                                        hashSet = hashSet2;
                                        ᛲᛶᛱᛸ r8 = r12.ᛸᛲᛵᲁ;
                                        i31 = i38;
                                        ᲈᛴᛸᛴ r111 = r12.ᲇᛸᛵᛶ;
                                        if (childAt2 instanceof ᲇᲁᛳᲇ) {
                                            r8.ᛶᛵᛵᛷ = 1;
                                            ᲇᲁᛳᲇ r10 = (ᲇᲁᛳᲇ) childAt2;
                                            r10.setId(id2);
                                            r10.setType(r8.ᲇᛴᲈᲈ);
                                            r10.setMargin(r8.ᛲᛲᛱᲀ);
                                            r10.setAllowsGoneWidget(r8.ᛸᛷᛶᛳ);
                                            int[] iArr = r8.ᛳᛵᲀᛶ;
                                            if (iArr != null) {
                                                r10.setReferencedIds(iArr);
                                            } else {
                                                String str2 = r8.ᛱᲀᛲᲀ;
                                                if (str2 != null) {
                                                    int[] iArr2 = ᛲᲀᛷᲈ.ᲈᛵᲇᛶ(r10, str2);
                                                    r8.ᛳᛵᲀᛶ = iArr2;
                                                    r10.setReferencedIds(iArr2);
                                                }
                                            }
                                        }
                                        ᛶᛵᲁᲀ r11 = (ᛶᛵᲁᲀ) childAt2.getLayoutParams();
                                        r11.ᛶᛴᛵᲁ();
                                        r12.ᛶᛴᛵᲁ(r11);
                                        HashMap map2 = r12.ᛴᛱᛲᛵ;
                                        sparseArray5 = sparseArray7;
                                        i30 = childCount3;
                                        Class<?> cls = childAt2.getClass();
                                        for (String str3 : map2.keySet()) {
                                            SparseArray sparseArray8 = sparseArray6;
                                            ᲁᛳᛷᛳ r3 = (ᲁᛳᛷᛳ) map2.get(str3);
                                            HashMap map3 = map2;
                                            String str4 = r3.ᛶᛴᛵᲁ ? str3 : "set" + str3;
                                            try {
                                                int i39 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r3.ᲈᛵᲇᛶ);
                                                Class cls2 = Float.TYPE;
                                                Class cls3 = Integer.TYPE;
                                                switch (i39) {
                                                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                                        r33 = r9;
                                                        cls.getMethod(str4, cls3).invoke(childAt2, Integer.valueOf(r3.ᲇᛲᛲᛳ));
                                                        break;
                                                    case 1:
                                                        r33 = r9;
                                                        cls.getMethod(str4, cls2).invoke(childAt2, Float.valueOf(r3.ᛸᛲᛵᲁ));
                                                        break;
                                                    case 2:
                                                        r33 = r9;
                                                        cls.getMethod(str4, cls3).invoke(childAt2, Integer.valueOf(r3.ᛲᛲᛸᲈ));
                                                        break;
                                                    case 3:
                                                        Method method = cls.getMethod(str4, Drawable.class);
                                                        r33 = r9;
                                                        try {
                                                            ColorDrawable colorDrawable = new ColorDrawable();
                                                            colorDrawable.setColor(r3.ᛲᛲᛸᲈ);
                                                            method.invoke(childAt2, colorDrawable);
                                                        } catch (IllegalAccessException e) {
                                                            e = e;
                                                            StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ(" Custom Attribute \"", str3, "\" not found on ");
                                                            sb.append(cls.getName());
                                                            Log.e("TransitionLayout", sb.toString(), e);
                                                        } catch (NoSuchMethodException e2) {
                                                            e = e2;
                                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + str4, e);
                                                        } catch (InvocationTargetException e3) {
                                                            e = e3;
                                                            StringBuilder sb2 = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ(" Custom Attribute \"", str3, "\" not found on ");
                                                            sb2.append(cls.getName());
                                                            Log.e("TransitionLayout", sb2.toString(), e);
                                                        }
                                                        break;
                                                    case 4:
                                                        cls.getMethod(str4, CharSequence.class).invoke(childAt2, r3.ᲇᛸᛵᛶ);
                                                        r33 = r9;
                                                        break;
                                                    case 5:
                                                        cls.getMethod(str4, Boolean.TYPE).invoke(childAt2, Boolean.valueOf(r3.ᛴᛱᛲᛵ));
                                                        r33 = r9;
                                                        break;
                                                    case 6:
                                                        cls.getMethod(str4, cls2).invoke(childAt2, Float.valueOf(r3.ᛸᛲᛵᲁ));
                                                        r33 = r9;
                                                        break;
                                                    case 7:
                                                        cls.getMethod(str4, cls3).invoke(childAt2, Integer.valueOf(r3.ᲇᛲᛲᛳ));
                                                        r33 = r9;
                                                        break;
                                                    default:
                                                        r33 = r9;
                                                        break;
                                                }
                                            } catch (IllegalAccessException e4) {
                                                e = e4;
                                                r33 = r9;
                                            } catch (NoSuchMethodException e5) {
                                                e = e5;
                                                r33 = r9;
                                            } catch (InvocationTargetException e6) {
                                                e = e6;
                                                r33 = r9;
                                            }
                                            sparseArray6 = sparseArray8;
                                            map2 = map3;
                                            arrayList3 = arrayList3;
                                            r9 = r33;
                                        }
                                        sparseArray4 = sparseArray6;
                                        arrayList2 = arrayList3;
                                        r32 = r9;
                                        childAt2.setLayoutParams(r11);
                                        if (r13.ᲈᛵᲇᛶ == 0) {
                                            childAt2.setVisibility(r13.ᛶᛴᛵᲁ);
                                        }
                                        childAt2.setAlpha(r13.ᲇᛲᛲᛳ);
                                        childAt2.setRotation(r111.ᛶᛴᛵᲁ);
                                        childAt2.setRotationX(r111.ᲈᛵᲇᛶ);
                                        childAt2.setRotationY(r111.ᲇᛲᛲᛳ);
                                        childAt2.setScaleX(r111.ᛸᛲᛵᲁ);
                                        childAt2.setScaleY(r111.ᲇᛸᛵᛶ);
                                        if (r111.ᲁᲈᲁᛶ != -1) {
                                            View viewFindViewById2 = ((View) childAt2.getParent()).findViewById(r111.ᲁᲈᲁᛶ);
                                            if (viewFindViewById2 != null) {
                                                float bottom = (viewFindViewById2.getBottom() + viewFindViewById2.getTop()) / 2.0f;
                                                float right = (viewFindViewById2.getRight() + viewFindViewById2.getLeft()) / 2.0f;
                                                if (childAt2.getRight() - childAt2.getLeft() > 0 && childAt2.getBottom() - childAt2.getTop() > 0) {
                                                    float left = right - childAt2.getLeft();
                                                    float top = bottom - childAt2.getTop();
                                                    childAt2.setPivotX(left);
                                                    childAt2.setPivotY(top);
                                                }
                                            }
                                        } else {
                                            if (!Float.isNaN(r111.ᛴᛱᛲᛵ)) {
                                                childAt2.setPivotX(r111.ᛴᛱᛲᛵ);
                                            }
                                            if (!Float.isNaN(r111.ᛲᛲᛸᲈ)) {
                                                childAt2.setPivotY(r111.ᛲᛲᛸᲈ);
                                            }
                                        }
                                        childAt2.setTranslationX(r111.ᛸᛳᛱᛷ);
                                        childAt2.setTranslationY(r111.ᲀᛵᛵᲁ);
                                        childAt2.setTranslationZ(r111.ᛷᲈᛸᲀ);
                                        if (r111.ᲁᲈᛳᛸ) {
                                            childAt2.setElevation(r111.ᛶᛲᲁᲀ);
                                        }
                                    }
                                } else {
                                    sparseArray4 = sparseArray6;
                                    arrayList2 = arrayList3;
                                    sparseArray5 = sparseArray7;
                                    hashSet = hashSet2;
                                    r32 = r9;
                                    i30 = childCount3;
                                    i31 = i38;
                                    Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                                }
                            }
                            i38 = i31 + 1;
                            z = z6;
                            zIsInEditMode = z4;
                            hashSet2 = hashSet;
                            sparseArray7 = sparseArray5;
                            childCount3 = i30;
                            sparseArray6 = sparseArray4;
                            arrayList3 = arrayList2;
                            r9 = r32;
                        } else {
                            z4 = zIsInEditMode;
                            StringBuilder sb3 = new StringBuilder("id unknown ");
                            try {
                                resourceEntryName = childAt2.getContext().getResources().getResourceEntryName(childAt2.getId());
                            } catch (Exception unused2) {
                                resourceEntryName = "UNKNOWN";
                            }
                            sb3.append(resourceEntryName);
                            Log.w("ConstraintSet", sb3.toString());
                        }
                        sparseArray4 = sparseArray6;
                        arrayList2 = arrayList3;
                        sparseArray5 = sparseArray7;
                        hashSet = hashSet2;
                        r32 = r9;
                        i30 = childCount3;
                        i31 = i38;
                        i38 = i31 + 1;
                        z = z6;
                        zIsInEditMode = z4;
                        hashSet2 = hashSet;
                        sparseArray7 = sparseArray5;
                        childCount3 = i30;
                        sparseArray6 = sparseArray4;
                        arrayList3 = arrayList2;
                        r9 = r32;
                    }
                    sparseArray = sparseArray6;
                    arrayList = arrayList3;
                    sparseArray2 = sparseArray7;
                    ᛱᛳᲁᲇ r34 = r9;
                    z2 = z;
                    z3 = zIsInEditMode;
                    i3 = childCount3;
                    for (Integer num : hashSet2) {
                        ᲇᛱᛶᲁ r4 = (ᲇᛱᛶᲁ) map.get(num);
                        if (r4 != null) {
                            ᛲᛶᛱᛸ r20 = r4.ᛸᛲᛵᲁ;
                            if (r20.ᛶᛵᛵᛷ == 1) {
                                Context context = r1.getContext();
                                ᲇᲁᛳᲇ r21 = new ᲇᲁᛳᲇ(context);
                                r21.ᛴᛱᛲᛵ = new int[32];
                                r21.ᲁᲈᛳᛸ = new HashMap();
                                r21.ᲁᲈᲁᛶ = context;
                                ᲈᛴᛷᛵ r22 = new ᲈᛴᛷᛵ();
                                r22.ᛸᛸᛶᲈ = new ᛷᛶᲈᛲ[4];
                                r22.ᛲᛸᛱᛷ = 0;
                                r22.ᛲᛶᲀᲀ = 0;
                                r22.ᲇᲀᛵᛴ = true;
                                r22.ᛷᛵᲈᛱ = 0;
                                r22.ᲈᲇᛱᲀ = false;
                                r21.ᲁᛱᲇᛳ = r22;
                                r21.ᛸᛳᛱᛷ = r22;
                                r21.ᲇᛸᛵᛶ();
                                r21.setVisibility(8);
                                r21.setId(num.intValue());
                                int[] iArr3 = r20.ᛳᛵᲀᛶ;
                                if (iArr3 != null) {
                                    r21.setReferencedIds(iArr3);
                                } else {
                                    String str5 = r20.ᛱᲀᛲᲀ;
                                    if (str5 != null) {
                                        int[] iArr4 = ᛲᲀᛷᲈ.ᲈᛵᲇᛶ(r21, str5);
                                        r20.ᛳᛵᲀᛶ = iArr4;
                                        r21.setReferencedIds(iArr4);
                                    }
                                }
                                r21.setType(r20.ᲇᛴᲈᲈ);
                                r21.setMargin(r20.ᛲᛲᛱᲀ);
                                ᛶᛵᲁᲀ r23 = ᛲᛲᛸᲈ();
                                r21.ᲇᛸᛵᛶ();
                                r4.ᛶᛴᛵᲁ(r23);
                                r1.addView(r21, r23);
                            }
                            if (r20.ᛶᛴᛵᲁ) {
                                ᲇᲀᛴᲁ r24 = new ᲇᲀᛴᲁ(r1.getContext());
                                r24.setId(num.intValue());
                                ᛶᛵᲁᲀ r25 = ᛲᛲᛸᲈ();
                                r4.ᛶᛴᛵᲁ(r25);
                                r1.addView(r24, r25);
                            }
                        }
                    }
                    for (int i40 = 0; i40 < childCount4; i40++) {
                        r1.getChildAt(i40);
                    }
                    r7 = r34;
                } else {
                    sparseArray = sparseArray6;
                    arrayList = arrayList3;
                    sparseArray2 = sparseArray7;
                    z2 = z;
                    z3 = zIsInEditMode;
                    i3 = childCount3;
                    r7 = r9;
                }
                r7.ᛸᛸᛶᲈ.clear();
                int size = arrayList.size();
                if (size > 0) {
                    int i41 = 0;
                    while (i41 < size) {
                        ArrayList arrayList4 = arrayList;
                        ᛵᲈᛶᲈ r26 = (ᛵᲈᛶᲈ) arrayList4.get(i41);
                        HashMap map4 = r26.ᲁᲈᛳᛸ;
                        if (r26.isInEditMode()) {
                            r26.setIds(r26.ᲀᛵᛵᲁ);
                        }
                        ᲈᛴᛷᛵ r27 = r26.ᛸᛳᛱᛷ;
                        if (r27 == null) {
                            sparseArray3 = sparseArray;
                        } else {
                            r27.ᛲᛸᛱᛷ = 0;
                            Arrays.fill(r27.ᛸᛸᛶᲈ, (Object) null);
                            int i42 = 0;
                            while (i42 < r26.ᛲᛲᛸᲈ) {
                                int i43 = r26.ᛴᛱᛲᛵ[i42];
                                SparseArray sparseArray9 = sparseArray;
                                View view = (View) sparseArray9.get(i43);
                                if (view == null && (i29 = r26.ᛸᛲᛵᲁ(r1, (str = (String) map4.get(Integer.valueOf(i43))))) != 0) {
                                    r26.ᛴᛱᛲᛵ[i42] = i29;
                                    map4.put(Integer.valueOf(i29), str);
                                    view = (View) sparseArray9.get(i29);
                                }
                                if (view != null) {
                                    ᲈᛴᛷᛵ r28 = r26.ᛸᛳᛱᛷ;
                                    ᛷᛶᲈᛲ r112 = r1.ᲁᲈᲁᛶ(view);
                                    r28.getClass();
                                    if (r112 != r28 && r112 != null) {
                                        int i44 = r28.ᛲᛸᛱᛷ + 1;
                                        ᛷᛶᲈᛲ[] r113 = r28.ᛸᛸᛶᲈ;
                                        if (i44 > r113.length) {
                                            r113 = (ᛷᛶᲈᛲ[]) Arrays.copyOf(r113, r113.length << 1);
                                            r28.ᛸᛸᛶᲈ = r113;
                                        }
                                        int i45 = r28.ᛲᛸᛱᛷ;
                                        r113[i45] = r112;
                                        r28.ᛲᛸᛱᛷ = i45 + 1;
                                    }
                                }
                                i42++;
                                sparseArray = sparseArray9;
                            }
                            sparseArray3 = sparseArray;
                            r26.ᛸᛳᛱᛷ.getClass();
                        }
                        i41++;
                        arrayList = arrayList4;
                        sparseArray = sparseArray3;
                    }
                }
                int i46 = i3;
                for (int i47 = 0; i47 < i46; i47++) {
                    r1.getChildAt(i47);
                }
                sparseArray2.clear();
                SparseArray sparseArray10 = sparseArray2;
                sparseArray10.put(0, r7);
                sparseArray10.put(r1.getId(), r7);
                for (int i48 = 0; i48 < i46; i48++) {
                    View childAt3 = r1.getChildAt(i48);
                    sparseArray10.put(childAt3.getId(), r1.ᲁᲈᲁᛶ(childAt3));
                }
                for (int i49 = 0; i49 < i46; i49++) {
                    View childAt4 = r1.getChildAt(i49);
                    ᛷᛶᲈᛲ r29 = r1.ᲁᲈᲁᛶ(childAt4);
                    if (r29 != null) {
                        ᛶᛵᲁᲀ r30 = (ᛶᛵᲁᲀ) childAt4.getLayoutParams();
                        r7.ᛸᛸᛶᲈ.add(r29);
                        ᛱᛳᲁᲇ r31 = r29.ᛸᛲᲁᲀ;
                        if (r31 != null) {
                            r31.ᛸᛸᛶᲈ.remove(r29);
                            r29.ᛲᲀᛳᛶ();
                        }
                        r29.ᛸᛲᲁᲀ = r7;
                        r30.ᛶᛴᛵᲁ();
                        r29.ᲇᛴᲈᲈ = childAt4.getVisibility();
                        r29.ᛸᲀᲇᛲ = childAt4;
                        if (childAt4 instanceof ᛵᲈᛶᲈ) {
                            boolean z7 = r7.ᲈᲇᛱᲀ;
                            int i50 = ((ᲇᲁᛳᲇ) ((ᛵᲈᛶᲈ) childAt4)).ᛶᛲᲁᲀ;
                            if (z7) {
                                if (i50 == 5) {
                                    i50 = 1;
                                } else if (i50 == 6) {
                                    i50 = 0;
                                }
                            } else if (i50 == 5) {
                                i50 = 0;
                            } else if (i50 == 6) {
                                i50 = 1;
                            }
                            if (r29 instanceof ᲈᛴᛷᛵ) {
                                ((ᲈᛴᛷᛵ) r29).ᛲᛶᲀᲀ = i50;
                            }
                        }
                        if (r30.ᛸᛲᛱᲀ) {
                            ᛷᛲᛷᛸ r35 = (ᛷᛲᛷᛸ) r29;
                            int i51 = r30.ᛶᛱᲇᛶ;
                            int i52 = r30.ᛸᛷᛶᛳ;
                            float f7 = r30.ᛳᛶᲇᛵ;
                            if (f7 != -1.0f) {
                                if (f7 > -1.0f) {
                                    r35.ᛸᛸᛶᲈ = f7;
                                    r35.ᛲᛸᛱᛷ = -1;
                                    r35.ᛲᛶᲀᲀ = -1;
                                }
                            } else if (i51 != -1) {
                                if (i51 > -1) {
                                    r35.ᛸᛸᛶᲈ = -1.0f;
                                    r35.ᛲᛸᛱᛷ = i51;
                                    r35.ᛲᛶᲀᲀ = -1;
                                }
                            } else if (i52 != -1 && i52 > -1) {
                                r35.ᛸᛸᛶᲈ = -1.0f;
                                r35.ᛲᛸᛱᛷ = -1;
                                r35.ᛲᛶᲀᲀ = i52;
                            }
                        } else {
                            int i53 = r30.ᲇᛴᲈᲈ;
                            int i54 = r30.ᛲᛲᛱᲀ;
                            int i55 = r30.ᛶᛵᛵᛷ;
                            int i56 = r30.ᛳᛵᲀᛶ;
                            int i57 = r30.ᛱᲀᛲᲀ;
                            int i58 = r30.ᛵᛵᛴ;
                            float f8 = r30.ᲈᛵᛷᛶ;
                            int i59 = r30.ᲇᲈᛱᛵ;
                            if (i59 != -1) {
                                ᛷᛶᲈᛲ r114 = (ᛷᛶᲈᛲ) sparseArray10.get(i59);
                                if (r114 != null) {
                                    float f9 = r30.ᛸᛳᛶᲁ;
                                    f6 = 0.0f;
                                    r29.ᲈᛶᛱᛳ(7, 7, r30.ᛵᛷᛶ, 0, r114);
                                    r29.ᛱᛸᛷᛸ = f9;
                                } else {
                                    f6 = 0.0f;
                                }
                                r2 = r29;
                                i11 = 4;
                                i10 = 2;
                                i16 = 5;
                                i22 = 3;
                                f3 = f6;
                            } else {
                                if (i53 != -1) {
                                    ᛷᛶᲈᛲ r115 = (ᛷᛶᲈᛲ) sparseArray10.get(i53);
                                    if (r115 != null) {
                                        f = f8;
                                        i4 = i58;
                                        i5 = -1;
                                        i6 = 2;
                                        r29.ᲈᛶᛱᛳ(2, 2, ((ViewGroup.MarginLayoutParams) r30).leftMargin, i57, r115);
                                    } else {
                                        i4 = i58;
                                        f = f8;
                                        i5 = -1;
                                        i6 = 2;
                                    }
                                } else {
                                    i4 = i58;
                                    i5 = -1;
                                    i6 = 2;
                                    if (i54 == -1 || (r14 = (ᛷᛶᲈᛲ) sparseArray10.get(i54)) == null) {
                                        f = f8;
                                    } else {
                                        f = f8;
                                        r29.ᲈᛶᛱᛳ(2, 4, ((ViewGroup.MarginLayoutParams) r30).leftMargin, i57, r14);
                                        i7 = 2;
                                        i8 = 4;
                                    }
                                    if (i55 != i5) {
                                        r110 = (ᛷᛶᲈᛲ) sparseArray10.get(i55);
                                        if (r110 != null) {
                                            r29.ᲈᛶᛱᛳ(i8, i7, ((ViewGroup.MarginLayoutParams) r30).rightMargin, i4, r110);
                                        }
                                        i10 = i7;
                                    } else {
                                        i9 = i4;
                                        i10 = i7;
                                        if (i56 != i5 && (r15 = (ᛷᛶᲈᛲ) sparseArray10.get(i56)) != null) {
                                            r29.ᲈᛶᛱᛳ(i8, i8, ((ViewGroup.MarginLayoutParams) r30).rightMargin, i9, r15);
                                        }
                                    }
                                    i11 = i8;
                                    i12 = r30.ᛸᛳᛱᛷ;
                                    if (i12 != i5) {
                                        r19 = (ᛷᛶᲈᛲ) sparseArray10.get(i12);
                                        if (r19 != null) {
                                            i24 = 3;
                                            r29.ᲈᛶᛱᛳ(3, 3, ((ViewGroup.MarginLayoutParams) r30).topMargin, r30.ᛶᛱᛳᛸ, r19);
                                        } else {
                                            i24 = 3;
                                        }
                                        i15 = i24;
                                        i16 = 5;
                                        i14 = -1;
                                    } else {
                                        i13 = r30.ᲀᛵᛵᲁ;
                                        i14 = -1;
                                        if (i13 != -1 || (r16 = (ᛷᛶᲈᛲ) sparseArray10.get(i13)) == null) {
                                            i15 = 3;
                                            i16 = 5;
                                        } else {
                                            r29.ᲈᛶᛱᛳ(3, 5, ((ViewGroup.MarginLayoutParams) r30).topMargin, r30.ᛶᛱᛳᛸ, r16);
                                            i15 = 3;
                                            i16 = 5;
                                        }
                                    }
                                    i17 = r30.ᛷᲈᛸᲀ;
                                    if (i17 != i14) {
                                        r18 = (ᛷᛶᲈᛲ) sparseArray10.get(i17);
                                        if (r18 != null) {
                                            r29.ᲈᛶᛱᛳ(i16, i15, ((ViewGroup.MarginLayoutParams) r30).bottomMargin, r30.ᛳᲈᲁᛲ, r18);
                                        }
                                        i18 = i15;
                                    } else {
                                        i18 = i15;
                                        i19 = r30.ᲁᲈᛳᛸ;
                                        if (i19 != i14 && (r17 = (ᛷᛶᲈᛲ) sparseArray10.get(i19)) != null) {
                                            r29.ᲈᛶᛱᛳ(i16, i16, ((ViewGroup.MarginLayoutParams) r30).bottomMargin, r30.ᛳᲈᲁᛲ, r17);
                                        }
                                    }
                                    f2 = f;
                                    i20 = r30.ᛶᛲᲁᲀ;
                                    if (i20 != -1) {
                                        r2 = r29;
                                        r1 = this;
                                        r1.ᲁᲈᛳᛸ(r2, r30, sparseArray10, i20, 6);
                                        f3 = 0.0f;
                                        i22 = i18;
                                    } else {
                                        r2 = r29;
                                        i21 = r30.ᲁᛱᲇᛳ;
                                        if (i21 != -1) {
                                            r1 = this;
                                            int i60 = i18;
                                            r1.ᲁᲈᛳᛸ(r2, r30, sparseArray10, i21, i60);
                                            i22 = i60;
                                        } else {
                                            i22 = i18;
                                            i23 = r30.ᛲᛴᲁᛷ;
                                            r1 = this;
                                            if (i23 != -1) {
                                                r1.ᲁᲈᛳᛸ(r2, r30, sparseArray10, i23, i16);
                                            }
                                        }
                                        f3 = 0.0f;
                                    }
                                    if (f2 >= f3) {
                                        r2.ᲈᛴᛸᲀ = f2;
                                    }
                                    f4 = r30.ᲀᲈᛳᲁ;
                                    if (f4 >= f3) {
                                        r2.ᛸᛲᛱᲀ = f4;
                                    }
                                }
                                i7 = i6;
                                i8 = 4;
                                if (i55 != i5) {
                                    r110 = (ᛷᛶᲈᛲ) sparseArray10.get(i55);
                                    if (r110 != null) {
                                        r29.ᲈᛶᛱᛳ(i8, i7, ((ViewGroup.MarginLayoutParams) r30).rightMargin, i4, r110);
                                    }
                                    i10 = i7;
                                } else {
                                    i9 = i4;
                                    i10 = i7;
                                    if (i56 != i5) {
                                        r29.ᲈᛶᛱᛳ(i8, i8, ((ViewGroup.MarginLayoutParams) r30).rightMargin, i9, r15);
                                    }
                                }
                                i11 = i8;
                                i12 = r30.ᛸᛳᛱᛷ;
                                if (i12 != i5) {
                                    r19 = (ᛷᛶᲈᛲ) sparseArray10.get(i12);
                                    if (r19 != null) {
                                        i24 = 3;
                                        r29.ᲈᛶᛱᛳ(3, 3, ((ViewGroup.MarginLayoutParams) r30).topMargin, r30.ᛶᛱᛳᛸ, r19);
                                    } else {
                                        i24 = 3;
                                    }
                                    i15 = i24;
                                    i16 = 5;
                                    i14 = -1;
                                } else {
                                    i13 = r30.ᲀᛵᛵᲁ;
                                    i14 = -1;
                                    if (i13 != -1) {
                                        i15 = 3;
                                        i16 = 5;
                                    } else {
                                        i15 = 3;
                                        i16 = 5;
                                    }
                                }
                                i17 = r30.ᛷᲈᛸᲀ;
                                if (i17 != i14) {
                                    r18 = (ᛷᛶᲈᛲ) sparseArray10.get(i17);
                                    if (r18 != null) {
                                        r29.ᲈᛶᛱᛳ(i16, i15, ((ViewGroup.MarginLayoutParams) r30).bottomMargin, r30.ᛳᲈᲁᛲ, r18);
                                    }
                                    i18 = i15;
                                } else {
                                    i18 = i15;
                                    i19 = r30.ᲁᲈᛳᛸ;
                                    if (i19 != i14) {
                                        r29.ᲈᛶᛱᛳ(i16, i16, ((ViewGroup.MarginLayoutParams) r30).bottomMargin, r30.ᛳᲈᲁᛲ, r17);
                                    }
                                }
                                f2 = f;
                                i20 = r30.ᛶᛲᲁᲀ;
                                if (i20 != -1) {
                                    r2 = r29;
                                    r1 = this;
                                    r1.ᲁᲈᛳᛸ(r2, r30, sparseArray10, i20, 6);
                                    f3 = 0.0f;
                                    i22 = i18;
                                } else {
                                    r2 = r29;
                                    i21 = r30.ᲁᛱᲇᛳ;
                                    if (i21 != -1) {
                                        r1 = this;
                                        int i61 = i18;
                                        r1.ᲁᲈᛳᛸ(r2, r30, sparseArray10, i21, i61);
                                        i22 = i61;
                                    } else {
                                        i22 = i18;
                                        i23 = r30.ᛲᛴᲁᛷ;
                                        r1 = this;
                                        if (i23 != -1) {
                                            r1.ᲁᲈᛳᛸ(r2, r30, sparseArray10, i23, i16);
                                        }
                                    }
                                    f3 = 0.0f;
                                }
                                if (f2 >= f3) {
                                    r2.ᲈᛴᛸᲀ = f2;
                                }
                                f4 = r30.ᲀᲈᛳᲁ;
                                if (f4 >= f3) {
                                    r2.ᛸᛲᛱᲀ = f4;
                                }
                            }
                            if (z3 && ((i28 = r30.ᛶᛷᛷᛶ) != -1 || r30.ᲀᛱᛶ != -1)) {
                                int i62 = r30.ᲀᛱᛶ;
                                r2.ᲇᛳᛸᛱ = i28;
                                r2.ᛷᲇᛲᛷ = i62;
                            }
                            if (r30.ᲀᛷᛲᲈ) {
                                f5 = f3;
                                r2.ᲁᛱᲀᲈ(1);
                                r2.ᛵᛱᛲᛴ(((ViewGroup.MarginLayoutParams) r30).width);
                                if (((ViewGroup.MarginLayoutParams) r30).width == -2) {
                                    r2.ᲁᛱᲀᲈ(2);
                                }
                            } else {
                                f5 = f3;
                                if (((ViewGroup.MarginLayoutParams) r30).width == -1) {
                                    if (r30.ᛷᲀᛸᛶ) {
                                        r2.ᲁᛱᲀᲈ(3);
                                    } else {
                                        r2.ᲁᛱᲀᲈ(4);
                                    }
                                    r2.ᛲᛲᛸᲈ(i10).ᛲᛲᛸᲈ = ((ViewGroup.MarginLayoutParams) r30).leftMargin;
                                    r2.ᛲᛲᛸᲈ(i11).ᛲᛲᛸᲈ = ((ViewGroup.MarginLayoutParams) r30).rightMargin;
                                } else {
                                    r2.ᲁᛱᲀᲈ(3);
                                    r2.ᛵᛱᛲᛴ(0);
                                }
                            }
                            if (r30.ᛸᲁᲈᲀ) {
                                i25 = -1;
                                r2.ᛷᲀᛴᛱ(1);
                                r2.ᛵᛸᛵᛴ(((ViewGroup.MarginLayoutParams) r30).height);
                                if (((ViewGroup.MarginLayoutParams) r30).height == -2) {
                                    r2.ᛷᲀᛴᛱ(2);
                                }
                            } else {
                                i25 = -1;
                                if (((ViewGroup.MarginLayoutParams) r30).height == -1) {
                                    if (r30.ᲇᛳᛸᛱ) {
                                        r2.ᛷᲀᛴᛱ(3);
                                    } else {
                                        r2.ᛷᲀᛴᛱ(4);
                                    }
                                    r2.ᛲᛲᛸᲈ(i22).ᛲᛲᛸᲈ = ((ViewGroup.MarginLayoutParams) r30).topMargin;
                                    r2.ᛲᛲᛸᲈ(i16).ᛲᛲᛸᲈ = ((ViewGroup.MarginLayoutParams) r30).bottomMargin;
                                } else {
                                    r2.ᛷᲀᛴᛱ(3);
                                    r2.ᛵᛸᛵᛴ(0);
                                }
                            }
                            String str6 = r30.ᛶᲈᛸ;
                            if (str6 == null || str6.length() == 0) {
                                r2.ᛳᛱᲈᛳ = f5;
                            } else {
                                int length = str6.length();
                                int iIndexOf3 = str6.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i26 = i25;
                                    i27 = 0;
                                } else {
                                    String strSubstring = str6.substring(0, iIndexOf3);
                                    i26 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i25;
                                    i27 = iIndexOf3 + 1;
                                }
                                int iIndexOf4 = str6.indexOf(58);
                                if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                    String strSubstring2 = str6.substring(i27);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = f5;
                                    }
                                } else {
                                    String strSubstring3 = str6.substring(i27, iIndexOf4);
                                    String strSubstring4 = str6.substring(iIndexOf4 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = f5;
                                    } else {
                                        try {
                                            float f10 = Float.parseFloat(strSubstring3);
                                            float f11 = Float.parseFloat(strSubstring4);
                                            if (f10 <= f5 || f11 <= f5) {
                                                fAbs = f5;
                                            } else {
                                                fAbs = i26 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                }
                                if (fAbs > f5) {
                                    r2.ᛳᛱᲈᛳ = fAbs;
                                    r2.ᛷᲀᛸᛶ = i26;
                                }
                            }
                            float f12 = r30.ᛵᛸᛵᛴ;
                            float[] fArr = r2.ᛱᲀᛲᲀ;
                            fArr[0] = f12;
                            fArr[1] = r30.ᲁᛱᲀᲈ;
                            r2.ᛶᛵᛵᛷ = r30.ᛷᲀᛴᛱ;
                            r2.ᛳᛵᲀᛶ = r30.ᛵᛱᛲᛴ;
                            int i63 = r30.ᛲᲁᛷᛶ;
                            if (i63 >= 0 && i63 <= 3) {
                                r2.ᛵᛷᛶ = i63;
                            }
                            int i64 = r30.ᛶᛲᲈᲈ;
                            int i65 = r30.ᲁᛳᛵᲀ;
                            int i66 = r30.ᛴᛸᲁᛷ;
                            float f13 = r30.ᛶᛱᛸᛲ;
                            r2.ᛸᛳᛶᲁ = i64;
                            r2.ᛵᲇᛴᲇ = i65;
                            if (i66 == Integer.MAX_VALUE) {
                                i66 = 0;
                            }
                            r2.ᛸᛴᲈᛳ = i66;
                            r2.ᲈᛴᛱᲇ = f13;
                            if (f13 > 0.0f && f13 < 1.0f && i64 == 0) {
                                r2.ᛸᛳᛶᲁ = 2;
                            }
                            int i67 = r30.ᲇᛱᲈᛵ;
                            int i68 = r30.ᛶᛵ;
                            int i69 = r30.ᛳᲁᲇ;
                            float f14 = r30.ᛸᛲᲁᲀ;
                            r2.ᲁᛵᲀᛵ = i67;
                            r2.ᛶᛱᛳᛸ = i68;
                            if (i69 == Integer.MAX_VALUE) {
                                i69 = 0;
                            }
                            r2.ᲇᲈᛷᲈ = i69;
                            r2.ᛳᲈᲁᛲ = f14;
                            if (f14 > 0.0f && f14 < 1.0f && i67 == 0) {
                                r2.ᲁᛵᲀᛵ = 2;
                            }
                        }
                    }
                }
            } else {
                r7 = r9;
                z2 = z;
            }
            if (z2) {
                r7.ᛲᛸᛱᛷ.ᛶᛵ(r7);
            }
        } else {
            r7 = r9;
        }
        r7.ᲈᛸᲇᛴ.getClass();
        r1.ᛷᲈᛸᲀ(r7, r1.ᲁᛱᲇᛳ, i, i2);
        int i70 = r7.ᛲᛴᲁᛷ();
        int i71 = r7.ᛸᛳᛱᛷ();
        boolean z8 = r7.ᛵᛳᛲᛴ;
        boolean z9 = r7.ᛴᲀᛵᲈ;
        ᛳᛶᛳᛶ r36 = r1.ᲈᛶᛱᛳ;
        int i72 = r36.ᲇᛸᛵᛶ;
        int iResolveSizeAndState = View.resolveSizeAndState(i70 + r36.ᛸᛲᛵᲁ, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i71 + i72, i2, 0) & 16777215;
        int iMin = Math.min(r1.ᛷᲈᛸᲀ, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(r1.ᲁᲈᛳᛸ, iResolveSizeAndState2);
        if (z8) {
            iMin |= 16777216;
        }
        if (z9) {
            iMin2 |= 16777216;
        }
        r1.setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        ArrayList arrayList = this.ᛲᛲᛸᲈ;
        super.onViewAdded(view);
        ᛷᛶᲈᛲ r1 = ᲁᲈᲁᛶ(view);
        if ((view instanceof ᲇᲀᛴᲁ) && !(r1 instanceof ᛷᛲᛷᛸ)) {
            ᛶᛵᲁᲀ r2 = (ᛶᛵᲁᲀ) view.getLayoutParams();
            ᛷᛲᛷᛸ r3 = new ᛷᛲᛷᛸ();
            r2.ᛸᛸᛶᲈ = r3;
            r2.ᛸᛲᛱᲀ = true;
            r3.ᛶᛵ(r2.ᛳᛱᲈᛳ);
        }
        if (view instanceof ᛵᲈᛶᲈ) {
            ᛵᲈᛶᲈ r4 = (ᛵᲈᛶᲈ) view;
            r4.ᲇᛸᛵᛶ();
            ((ᛶᛵᲁᲀ) view.getLayoutParams()).ᛸᲀᲇᛲ = true;
            if (!arrayList.contains(r4)) {
                arrayList.add(r4);
            }
        }
        this.ᛴᛱᛲᛵ.put(view.getId(), view);
        this.ᛶᛲᲁᲀ = true;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.ᛴᛱᛲᛵ.remove(view.getId());
        ᛷᛶᲈᛲ r0 = ᲁᲈᲁᛶ(view);
        this.ᲁᲈᲁᛶ.ᛸᛸᛶᲈ.remove(r0);
        r0.ᛲᲀᛳᛶ();
        this.ᛲᛲᛸᲈ.remove(view);
        this.ᛶᛲᲁᲀ = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.ᛶᛲᲁᲀ = true;
        super.requestLayout();
    }

    public void setConstraintSet(ᛲᲀᛷᲈ r1) {
        this.ᛲᛴᲁᛷ = r1;
    }

    @Override // android.view.View
    public void setId(int i) {
        SparseArray sparseArray = this.ᛴᛱᛲᛵ;
        sparseArray.remove(getId());
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.ᲁᲈᛳᛸ) {
            return;
        }
        this.ᲁᲈᛳᛸ = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.ᛷᲈᛸᲀ) {
            return;
        }
        this.ᛷᲈᛸᲀ = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.ᲀᛵᛵᲁ) {
            return;
        }
        this.ᲀᛵᛵᲁ = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.ᛸᛳᛱᛷ) {
            return;
        }
        this.ᛸᛳᛱᛷ = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(ᛸᲁᛵᛶ r1) {
        ᛸᛴᲇ r0 = this.ᲇᲈᛱᛵ;
        if (r0 != null) {
            r0.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.ᲁᛱᲇᛳ = i;
        ᛱᛳᲁᲇ r0 = this.ᲁᲈᲁᛶ;
        r0.ᛲᲈᛳᲀ = i;
        ᛷᛱᛸᲁ.ᛵᛷᛶ = r0.ᛸᛲᲁᲀ(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:152:0x0313  */
    /* JADX WARN: Code duplicated, block: B:154:0x0316  */
    /* JADX WARN: Code duplicated, block: B:159:0x033a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0356  */
    /* JADX WARN: Code duplicated, block: B:231:0x0471  */
    /* JADX WARN: Code duplicated, block: B:350:0x0382 A[SYNTHETIC] */
    public final void ᛷᲈᛸᲀ(ᛱᛳᲁᲇ r27, int i, int i2, int i3) {
        int iMin;
        int iMax;
        int iMin2;
        int iMax2;
        int i4;
        char c;
        boolean z;
        int i5;
        int i6;
        ᛳᛶᛳᛶ r24;
        int i7;
        boolean z2;
        int i8;
        boolean z3;
        boolean z4;
        int i9;
        int i10;
        ᛳᛶᛳᛶ r8;
        int i11;
        ᛴᛵᲀᛵ r9;
        ᛷᛵᛸᛴ r10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z5;
        Iterator it;
        boolean z6;
        ᛵᲇᛷᲀ r11;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i18 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        ᛳᛶᛳᛶ r12 = this.ᲈᛶᛱᛳ;
        r12.ᲈᛵᲇᛶ = iMax3;
        r12.ᲇᛲᛲᛳ = iMax4;
        r12.ᛸᛲᛵᲁ = paddingWidth;
        r12.ᲇᛸᛵᛶ = i18;
        r12.ᛴᛱᛲᛵ = i2;
        r12.ᛲᛲᛸᲈ = i3;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        int i19 = 1;
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i20 = size - paddingWidth;
        int i21 = size2 - i18;
        int i22 = r12.ᲇᛸᛵᛶ;
        int i23 = r12.ᛸᛲᛵᲁ;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax = Math.max(0, this.ᛸᛳᛱᛷ);
                iMin = iMax;
            } else {
                iMin = i20;
            }
            i19 = 2;
        } else if (mode == 0) {
            if (childCount == 0) {
                iMax = Math.max(0, this.ᛸᛳᛱᛷ);
                iMin = iMax;
            } else {
                iMin = 0;
            }
            i19 = 2;
        } else if (mode != 1073741824) {
            iMin = 0;
        } else {
            iMin = Math.min(this.ᛷᲈᛸᲀ - i23, i20);
            i19 = 1;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.ᲀᛵᛵᲁ);
                iMin2 = iMax2;
            } else {
                iMin2 = i21;
            }
            i4 = 2;
        } else if (mode2 != 0) {
            iMin2 = mode2 != 1073741824 ? 0 : Math.min(this.ᲁᲈᛳᛸ - i22, i21);
            i4 = 1;
        } else {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.ᲀᛵᛵᲁ);
                iMin2 = iMax2;
            } else {
                iMin2 = 0;
            }
            i4 = 2;
        }
        int i24 = r27.ᛲᛴᲁᛷ();
        ᛴᛴᛴᛸ r13 = r27.ᛲᛶᲀᲀ;
        int[] iArr = r27.ᲇᲀᛴᛸ;
        int i25 = iMin;
        if (i25 == i24 && iMin2 == r27.ᛸᛳᛱᛷ()) {
            c = 1;
        } else {
            r13.ᲈᛵᲇᛶ = true;
            c = 1;
        }
        r27.ᲇᛳᛸᛱ = 0;
        r27.ᛷᲇᛲᛷ = 0;
        iArr[0] = this.ᛷᲈᛸᲀ - i23;
        iArr[c] = this.ᲁᲈᛳᛸ - i22;
        r27.ᲀᛷᛲᲈ = 0;
        r27.ᛸᲁᲈᲀ = 0;
        r27.ᲁᛱᲀᲈ(i19);
        r27.ᛵᛱᛲᛴ(i25);
        r27.ᛷᲀᛴᛱ(i4);
        r27.ᛵᛸᛵᛴ(iMin2);
        int i26 = this.ᛸᛳᛱᛷ - i23;
        if (i26 < 0) {
            r27.ᲀᛷᛲᲈ = 0;
        } else {
            r27.ᲀᛷᛲᲈ = i26;
        }
        int i27 = this.ᲀᛵᛵᲁ - i22;
        if (i27 < 0) {
            r27.ᛸᲁᲈᲀ = 0;
        } else {
            r27.ᛸᲁᲈᲀ = i27;
        }
        r27.ᛵᲈᛲᛴ = iMax5;
        r27.ᲈᛲᛵᛶ = iMax3;
        ᛸᲀᲈᛷ r0 = r27.ᛲᛸᛱᛷ;
        ᛱᛳᲁᲇ r7 = (ᛱᛳᲁᲇ) r0.ᛸᛳᛱᛷ;
        ArrayList arrayList = (ArrayList) r0.ᲁᲈᲁᛶ;
        ᛳᛶᛳᛶ r14 = r27.ᛷᛵᲈᛱ;
        int size3 = r27.ᛸᛸᛶᲈ.size();
        int i28 = r27.ᛲᛴᲁᛷ();
        int i29 = r27.ᛸᛳᛱᛷ();
        boolean z7 = ᛸᛴᛷᛷ.ᲀᛵᛵᲁ(i, 128);
        boolean z8 = z7 || ᛸᛴᛷᛷ.ᲀᛵᛵᲁ(i, 64);
        if (z8) {
            int i30 = 0;
            while (true) {
                if (i30 < size3) {
                    boolean z9 = z8;
                    ᛷᛶᲈᛲ r2 = (ᛷᛶᲈᛲ) r27.ᛸᛸᛶᲈ.get(i30);
                    i5 = size3;
                    int[] iArr2 = r2.ᛳᛶᲇᛵ;
                    int i31 = i30;
                    boolean z10 = (iArr2[0] == 3) && (iArr2[1] == 3) && r2.ᛳᛱᲈᛳ > 0.0f;
                    if ((r2.ᛸᛴᲈᛳ() && z10) || ((r2.ᲈᛴᛱᲇ() && z10) || r2.ᛸᛴᲈᛳ() || r2.ᲈᛴᛱᲇ())) {
                        i6 = 1073741824;
                        z = false;
                    } else {
                        i30 = i31 + 1;
                        z8 = z9;
                        size3 = i5;
                    }
                } else {
                    z = z8;
                    i5 = size3;
                    i6 = 1073741824;
                }
            }
        } else {
            z = z8;
            i5 = size3;
            i6 = 1073741824;
        }
        boolean z11 = z & ((mode == i6 && mode2 == i6) || z7);
        if (z11) {
            int iMin3 = Math.min(iArr[0], i20);
            int iMin4 = Math.min(iArr[1], i21);
            if (mode == 1073741824 && r27.ᛲᛴᲁᛷ() != iMin3) {
                r27.ᛵᛱᛲᛴ(iMin3);
                r13.ᛶᛴᛵᲁ = true;
            }
            if (mode2 == 1073741824 && r27.ᛸᛳᛱᛷ() != iMin4) {
                r27.ᛵᛸᛵᛴ(iMin4);
                r13.ᛶᛴᛵᲁ = true;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                ArrayList<ᛵᲇᛷᲀ> arrayList2 = (ArrayList) r13.ᲇᛸᛵᛶ;
                ᛱᛳᲁᲇ r4 = (ᛱᛳᲁᲇ) r13.ᲇᛲᛲᛳ;
                if (r13.ᛶᛴᛵᲁ || r13.ᲈᛵᲇᛶ) {
                    for (ᛷᛶᲈᛲ r15 : r4.ᛸᛸᛶᲈ) {
                        r15.ᛴᛱᛲᛵ();
                        r15.ᛶᛴᛵᲁ = false;
                        r15.ᛸᛲᛵᲁ.ᲁᛱᲇᛳ();
                        r15.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ();
                    }
                    r4.ᛴᛱᛲᛵ();
                    i14 = 0;
                    r4.ᛶᛴᛵᲁ = false;
                    r4.ᛸᛲᛵᲁ.ᲁᛱᲇᛳ();
                    r4.ᲇᛸᛵᛶ.ᛶᛲᲁᲀ();
                    r13.ᲈᛵᲇᛶ = false;
                } else {
                    i14 = 0;
                }
                r13.ᲈᛵᲇᛶ((ᛱᛳᲁᲇ) r13.ᛸᛲᛵᲁ);
                r4.ᲇᛳᛸᛱ = i14;
                int[] iArr3 = r4.ᛳᛶᲇᛵ;
                r4.ᛷᲇᛲᛷ = i14;
                int i32 = r4.ᲁᲈᲁᛶ(i14);
                int i33 = r4.ᲁᲈᲁᛶ(1);
                if (r13.ᛶᛴᛵᲁ) {
                    r13.ᲇᛲᛲᛳ();
                }
                int i34 = r4.ᲇᲈᛱᛵ();
                int i35 = r4.ᛵᛷᛶ();
                r24 = r14;
                r4.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ(i34);
                r4.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ(i35);
                r13.ᛸᛳᛶᲁ();
                if (i32 == 2 || i33 == 2) {
                    if (z7) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!((ᛵᲇᛷᲀ) it2.next()).ᛷᲈᛸᲀ()) {
                                z7 = false;
                                break;
                            }
                        }
                    }
                    if (z7 && i32 == 2) {
                        r4.ᲁᛱᲀᲈ(1);
                        r4.ᛵᛱᛲᛴ(r13.ᛸᛲᛵᲁ(r4, 0));
                        r4.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r4.ᛲᛴᲁᛷ());
                    }
                    if (z7 && i33 == 2) {
                        i15 = 1;
                        r4.ᛷᲀᛴᛱ(1);
                        r4.ᛵᛸᛵᛴ(r13.ᛸᛲᛵᲁ(r4, 1));
                        r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r4.ᛸᛳᛱᛷ());
                    }
                    i16 = iArr3[0];
                    if (i16 != i15 || i16 == 4) {
                        int i36 = r4.ᛲᛴᲁᛷ() + i34;
                        r4.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i36);
                        r4.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i36 - i34);
                        r13.ᛸᛳᛶᲁ();
                        i17 = iArr3[1];
                        if (i17 != 1 || i17 == 4) {
                            int i37 = r4.ᛸᛳᛱᛷ() + i35;
                            r4.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i37);
                            r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i37 - i35);
                        }
                        r13.ᛸᛳᛶᲁ();
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    for (ᛵᲇᛷᲀ r16 : arrayList2) {
                        if (r16.ᲈᛵᲇᛶ == r4 || r16.ᛲᛲᛸᲈ) {
                            r16.ᲇᛸᛵᛶ();
                        }
                    }
                    it = arrayList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z6 = true;
                            break;
                        }
                        r11 = (ᛵᲇᛷᲀ) it.next();
                        if (!z5 || r11.ᲈᛵᲇᛶ != r4) {
                            if (r11.ᲁᲈᲁᛶ.ᲀᛵᛵᲁ || ((!r11.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ && !(r11 instanceof ᛵᛷᛶᛵ)) || (!r11.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ && !(r11 instanceof ᲇᛷᛵᛳ) && !(r11 instanceof ᛵᛷᛶᛵ)))) {
                                z6 = false;
                                break;
                            }
                        }
                    }
                    r4.ᲁᛱᲀᲈ(i32);
                    r4.ᛷᲀᛴᛱ(i33);
                    z2 = z6;
                    i7 = 2;
                    i13 = 1073741824;
                } else {
                    i35 = i35;
                }
                i15 = 1;
                i16 = iArr3[0];
                if (i16 != i15) {
                    int i38 = r4.ᛲᛴᲁᛷ() + i34;
                    r4.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i38);
                    r4.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i38 - i34);
                    r13.ᛸᛳᛶᲁ();
                    i17 = iArr3[1];
                    if (i17 != 1) {
                        int i39 = r4.ᛸᛳᛱᛷ() + i35;
                        r4.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i39);
                        r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i39 - i35);
                    } else {
                        int i310 = r4.ᛸᛳᛱᛷ() + i35;
                        r4.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i310);
                        r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i310 - i35);
                    }
                    r13.ᛸᛳᛶᲁ();
                    z5 = true;
                } else {
                    int i311 = r4.ᛲᛴᲁᛷ() + i34;
                    r4.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i311);
                    r4.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i311 - i34);
                    r13.ᛸᛳᛶᲁ();
                    i17 = iArr3[1];
                    if (i17 != 1) {
                        int i312 = r4.ᛸᛳᛱᛷ() + i35;
                        r4.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i312);
                        r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i312 - i35);
                    } else {
                        int i313 = r4.ᛸᛳᛱᛷ() + i35;
                        r4.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i313);
                        r4.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i313 - i35);
                    }
                    r13.ᛸᛳᛶᲁ();
                    z5 = true;
                }
                while (r8.hasNext()) {
                    if (r16.ᲈᛵᲇᛶ == r4) {
                    }
                    r16.ᲇᛸᛵᛶ();
                }
                it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z6 = true;
                        break;
                    }
                    r11 = (ᛵᲇᛷᲀ) it.next();
                    if (!z5) {
                    }
                    if (r11.ᲁᲈᲁᛶ.ᲀᛵᛵᲁ) {
                    }
                    z6 = false;
                    break;
                }
                r4.ᲁᛱᲀᲈ(i32);
                r4.ᛷᲀᛴᛱ(i33);
                z2 = z6;
                i7 = 2;
                i13 = 1073741824;
            } else {
                r24 = r14;
                ᛱᛳᲁᲇ r3 = (ᛱᛳᲁᲇ) r13.ᲇᛲᛲᛳ;
                if (r13.ᛶᛴᛵᲁ) {
                    for (ᛷᛶᲈᛲ r6 : r3.ᛸᛸᛶᲈ) {
                        r6.ᛴᛱᛲᛵ();
                        r6.ᛶᛴᛵᲁ = false;
                        ᛴᛵᲀᛵ r17 = r6.ᛸᛲᛵᲁ;
                        r17.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ = false;
                        r17.ᛲᛲᛸᲈ = false;
                        r17.ᲁᛱᲇᛳ();
                        ᛷᛵᛸᛴ r18 = r6.ᲇᛸᛵᛶ;
                        r18.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ = false;
                        r18.ᛲᛲᛸᲈ = false;
                        r18.ᛶᛲᲁᲀ();
                    }
                    i12 = 0;
                    r3.ᛴᛱᛲᛵ();
                    r3.ᛶᛴᛵᲁ = false;
                    ᛴᛵᲀᛵ r5 = r3.ᛸᛲᛵᲁ;
                    r5.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ = false;
                    r5.ᛲᛲᛸᲈ = false;
                    r5.ᲁᛱᲇᛳ();
                    ᛷᛵᛸᛴ r19 = r3.ᲇᛸᛵᛶ;
                    r19.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ = false;
                    r19.ᛲᛲᛸᲈ = false;
                    r19.ᛶᛲᲁᲀ();
                    r13.ᲇᛲᛲᛳ();
                } else {
                    i12 = 0;
                }
                r13.ᲈᛵᲇᛶ((ᛱᛳᲁᲇ) r13.ᛸᛲᛵᲁ);
                r3.ᲇᛳᛸᛱ = i12;
                r3.ᛷᲇᛲᛷ = i12;
                r3.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ(i12);
                r3.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ(i12);
                i13 = 1073741824;
                if (mode == 1073741824) {
                    z2 = r27.ᛴᛸᲁᛷ(i12, z7);
                    i7 = 1;
                } else {
                    i7 = 0;
                    z2 = true;
                }
                if (mode2 == 1073741824) {
                    z2 &= r27.ᛴᛸᲁᛷ(1, z7);
                    i7++;
                }
            }
            if (z2) {
                r27.ᛶᛲᲈᲈ(mode == i13, mode2 == i13);
            }
        } else {
            r24 = r14;
            i7 = 0;
            z2 = false;
        }
        if (z2 && i7 == 2) {
            return;
        }
        int i40 = r27.ᛲᲈᛳᲀ;
        if (i5 > 0) {
            int size4 = r27.ᛸᛸᛶᲈ.size();
            boolean z12 = r27.ᛸᛲᲁᲀ(64);
            ᛳᛶᛳᛶ r20 = r27.ᛷᛵᲈᛱ;
            int i41 = 0;
            while (i41 < size4) {
                ᛷᛶᲈᛲ r21 = (ᛷᛶᲈᛲ) r27.ᛸᛸᛶᲈ.get(i41);
                if ((r21 instanceof ᛷᛲᛷᛸ) || (r21 instanceof ᲈᛴᛷᛵ)) {
                    i11 = size4;
                } else {
                    r21.getClass();
                    if (z12 && (r9 = r21.ᛸᛲᛵᲁ) != null && (r10 = r21.ᲇᛸᛵᛶ) != null && r9.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ && r10.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ) {
                        i11 = size4;
                    } else {
                        int i42 = r21.ᲁᲈᲁᛶ(0);
                        int i43 = r21.ᲁᲈᲁᛶ(1);
                        i11 = size4;
                        boolean z13 = i42 == 3 && r21.ᛸᛳᛶᲁ != 1 && i43 == 3 && r21.ᲁᛵᲀᛵ != 1;
                        if (!z13 && r27.ᛸᛲᲁᲀ(1)) {
                            if (i42 == 3 && r21.ᛸᛳᛶᲁ == 0 && i43 != 3 && !r21.ᛸᛴᲈᛳ()) {
                                z13 = true;
                            }
                            if (i43 == 3 && r21.ᲁᛵᲀᛵ == 0 && i42 != 3 && !r21.ᛸᛴᲈᛳ()) {
                                z13 = true;
                            }
                            if ((i42 == 3 || i43 == 3) && r21.ᛳᛱᲈᛳ > 0.0f) {
                                z13 = true;
                            }
                        }
                        if (!z13) {
                            r0.ᛲᲀᛳᛶ(0, r20, r21);
                        }
                    }
                }
                i41++;
                size4 = i11;
            }
            CustomConstraintLayout customConstraintLayout = r20.ᛶᛴᛵᲁ;
            int childCount2 = customConstraintLayout.getChildCount();
            ArrayList arrayList3 = customConstraintLayout.ᛲᛲᛸᲈ;
            for (int i44 = 0; i44 < childCount2; i44++) {
                customConstraintLayout.getChildAt(i44);
            }
            int size5 = arrayList3.size();
            if (size5 > 0) {
                for (int i45 = 0; i45 < size5; i45++) {
                    ((ᛵᲈᛶᲈ) arrayList3.get(i45)).getClass();
                }
            }
        }
        r0.ᛶᛵ(r27);
        int size6 = arrayList.size();
        int i46 = 0;
        if (i5 > 0) {
            r0.ᛵᛱᛲᛴ(r27, 0, i28, i29);
        }
        if (size6 > 0) {
            int[] iArr4 = r27.ᛳᛶᲇᛵ;
            boolean z14 = iArr4[0] == 2;
            boolean z15 = iArr4[1] == 2;
            int iMax7 = Math.max(r27.ᛲᛴᲁᛷ(), r7.ᲀᛷᛲᲈ);
            int iMax8 = Math.max(r27.ᛸᛳᛱᛷ(), r7.ᛸᲁᲈᲀ);
            for (int i47 = 0; i47 < size6; i47++) {
            }
            int i48 = 0;
            while (i48 < 2) {
                int i49 = i46;
                int i50 = i49;
                while (i49 < size6) {
                    ᛷᛶᲈᛲ r110 = (ᛷᛶᲈᛲ) arrayList.get(i49);
                    if ((r110 instanceof ᲈᛴᛷᛵ) || (r110 instanceof ᛷᛲᛷᛸ)) {
                        i8 = size6;
                    } else {
                        i8 = size6;
                        if (r110.ᲇᛴᲈᲈ != 8 && (!z11 || !r110.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ || !r110.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ)) {
                            int i51 = r110.ᛲᛴᲁᛷ();
                            int i52 = r110.ᛸᛳᛱᛷ();
                            z3 = z15;
                            int i53 = r110.ᛲᲁᛷᛶ;
                            z4 = z14;
                            int i54 = i48 == 1 ? 2 : 1;
                            i9 = i48;
                            r8 = r24;
                            int i55 = (r0.ᛲᲀᛳᛶ(i54, r8, r110) ? 1 : 0) | i50;
                            int i56 = r110.ᛲᛴᲁᛷ();
                            int i57 = i55;
                            int i58 = r110.ᛸᛳᛱᛷ();
                            if (i56 != i51) {
                                r110.ᛵᛱᛲᛴ(i56);
                                if (z4 && r110.ᲇᲈᛱᛵ() + r110.ᛶᛷᛷᛶ > iMax7) {
                                    iMax7 = Math.max(iMax7, r110.ᛲᛲᛸᲈ(4).ᛸᛲᛵᲁ() + r110.ᲇᲈᛱᛵ() + r110.ᛶᛷᛷᛶ);
                                }
                                i57 = 1;
                            }
                            if (i58 != i52) {
                                r110.ᛵᛸᛵᛴ(i58);
                                if (z3 && r110.ᛵᛷᛶ() + r110.ᲀᛱᛶ > iMax8) {
                                    iMax8 = Math.max(iMax8, r110.ᛲᛲᛸᲈ(5).ᛸᛲᛵᲁ() + r110.ᛵᛷᛶ() + r110.ᲀᛱᛶ);
                                }
                                i10 = 1;
                            } else {
                                i10 = i57;
                            }
                            if (r110.ᲇᛵᲀᛷ && i53 != r110.ᛲᲁᛷᛶ) {
                                i10 = 1;
                            }
                        }
                        i49++;
                        size6 = i8;
                        z15 = z3;
                        r24 = r8;
                        i50 = i10;
                        z14 = z4;
                        i48 = i9;
                    }
                    z3 = z15;
                    z4 = z14;
                    i9 = i48;
                    i10 = i50;
                    r8 = r24;
                    i49++;
                    size6 = i8;
                    z15 = z3;
                    r24 = r8;
                    i50 = i10;
                    z14 = z4;
                    i48 = i9;
                }
                int i59 = size6;
                boolean z16 = z15;
                boolean z17 = z14;
                int i60 = i48;
                ᛳᛶᛳᛶ r22 = r24;
                if (i50 == 0) {
                    break;
                }
                int i61 = i60 + 1;
                r0.ᛵᛱᛲᛴ(r27, i61, i28, i29);
                z15 = z16;
                r24 = r22;
                z14 = z17;
                i46 = 0;
                i48 = i61;
                size6 = i59;
            }
        }
        r27.ᛲᲈᛳᲀ = i40;
        ᛷᛱᛸᲁ.ᛵᛷᛶ = r27.ᛸᛲᲁᲀ(512);
    }

    public final void ᛸᛳᛱᛷ(AttributeSet attributeSet) {
        ᛱᛳᲁᲇ r0 = this.ᲁᲈᲁᛶ;
        r0.ᛸᲀᲇᛲ = this;
        ᛳᛶᛳᛶ r1 = this.ᲈᛶᛱᛳ;
        r0.ᛷᛵᲈᛱ = r1;
        r0.ᛲᛶᲀᲀ.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ.put(getId(), this);
        this.ᛲᛴᲁᛷ = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, ᛴᲇᲇᲀ.ᲈᛵᲇᛶ, 0, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 16) {
                    this.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ᛸᛳᛱᛷ);
                } else if (index == 17) {
                    this.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ᲀᛵᛵᲁ);
                } else if (index == 14) {
                    this.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ᛷᲈᛸᲀ);
                } else if (index == 15) {
                    this.ᲁᲈᛳᛸ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ᲁᲈᛳᛸ);
                } else if (index == 113) {
                    this.ᲁᛱᲇᛳ = typedArrayObtainStyledAttributes.getInt(index, this.ᲁᛱᲇᛳ);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            ᲀᛵᛵᲁ(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.ᲇᲈᛱᛵ = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ᛲᲀᛷᲈ r6 = new ᛲᲀᛷᲈ();
                        this.ᛲᛴᲁᛷ = r6;
                        r6.ᛸᛲᛵᲁ(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.ᛲᛴᲁᛷ = null;
                    }
                    this.ᛵᛷᛶ = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        r0.ᛲᲈᛳᲀ = this.ᲁᛱᲇᛳ;
        ᛷᛱᛸᲁ.ᛵᛷᛶ = r0.ᛸᛲᲁᲀ(512);
    }

    public final void ᲀᛵᛵᲁ(int i) {
        String str;
        Context context = getContext();
        ᛸᛴᲇ r0 = new ᛸᛴᲇ((byte) 15, false);
        r0.ᛲᛲᛸᲈ = new SparseArray();
        r0.ᲁᲈᲁᛶ = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            ᲁᛷᛸᛸ r6 = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                r0.ᲁᛱᲀᲈ(context, xml);
                                continue;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                ᲁᛷᛸᛸ r5 = new ᲁᛷᛸᛸ(context, xml);
                                ((SparseArray) r0.ᛲᛲᛸᲈ).put(r5.ᛲᛲᛸᲈ, r5);
                                r6 = r5;
                            } else {
                                continue;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                ᛴᛲᛴᲀ r7 = new ᛴᛲᛴᲀ(context, xml);
                                if (r6 != null) {
                                    ((ArrayList) r6.ᛸᛳᛱᛷ).add(r7);
                                }
                            } else {
                                continue;
                            }
                            break;
                        default:
                            continue;
                    }
                    name.equals(str);
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        this.ᲇᲈᛱᛵ = r0;
    }

    public final void ᲁᲈᛳᛸ(ᛷᛶᲈᛲ r2, ᛶᛵᲁᲀ r3, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.ᛴᛱᛲᛵ.get(i);
        ᛷᛶᲈᛲ r4 = (ᛷᛶᲈᛲ) sparseArray.get(i);
        if (r4 == null || view == null || !(view.getLayoutParams() instanceof ᛶᛵᲁᲀ)) {
            return;
        }
        r3.ᲈᛴᛸᲀ = true;
        if (i2 == 6) {
            ᛶᛵᲁᲀ r1 = (ᛶᛵᲁᲀ) view.getLayoutParams();
            r1.ᲈᛴᛸᲀ = true;
            r1.ᛸᛸᛶᲈ.ᲇᛵᲀᛷ = true;
        }
        r2.ᛲᛲᛸᲈ(6).ᛶᛴᛵᲁ(r4.ᛲᛲᛸᲈ(i2), r3.ᛱᛸᛷᛸ, r3.ᲇᲀᛴᛸ);
        r2.ᲇᛵᲀᛷ = true;
        r2.ᛲᛲᛸᲈ(3).ᛲᛲᛸᲈ();
        r2.ᛲᛲᛸᲈ(5).ᛲᛲᛸᲈ();
    }

    public final ᛷᛶᲈᛲ ᲁᲈᲁᛶ(View view) {
        if (view == this) {
            return this.ᲁᲈᲁᛶ;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof ᛶᛵᲁᲀ) {
            return ((ᛶᛵᲁᲀ) view.getLayoutParams()).ᛸᛸᛶᲈ;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof ᛶᛵᲁᲀ) {
            return ((ᛶᛵᲁᲀ) view.getLayoutParams()).ᛸᛸᛶᲈ;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ᛶᛵᲁᲀ r7 = new ᛶᛵᲁᲀ(layoutParams);
        r7.ᛶᛴᛵᲁ = -1;
        r7.ᲈᛵᲇᛶ = -1;
        r7.ᲇᛲᛲᛳ = -1.0f;
        r7.ᛸᛲᛵᲁ = true;
        r7.ᲇᛸᛵᛶ = -1;
        r7.ᛴᛱᛲᛵ = -1;
        r7.ᛲᛲᛸᲈ = -1;
        r7.ᲁᲈᲁᛶ = -1;
        r7.ᛸᛳᛱᛷ = -1;
        r7.ᲀᛵᛵᲁ = -1;
        r7.ᛷᲈᛸᲀ = -1;
        r7.ᲁᲈᛳᛸ = -1;
        r7.ᛶᛲᲁᲀ = -1;
        r7.ᲁᛱᲇᛳ = -1;
        r7.ᛲᛴᲁᛷ = -1;
        r7.ᲇᲈᛱᛵ = -1;
        r7.ᛵᛷᛶ = 0;
        r7.ᛸᛳᛶᲁ = 0.0f;
        r7.ᲁᛵᲀᛵ = -1;
        r7.ᲈᛶᛱᛳ = -1;
        r7.ᛵᲇᛴᲇ = -1;
        r7.ᛸᛴᲈᛳ = -1;
        r7.ᲈᛴᛱᲇ = Integer.MIN_VALUE;
        r7.ᛶᛱᛳᛸ = Integer.MIN_VALUE;
        r7.ᲇᲈᛷᲈ = Integer.MIN_VALUE;
        r7.ᛳᲈᲁᛲ = Integer.MIN_VALUE;
        r7.ᛲᲀᛳᛶ = Integer.MIN_VALUE;
        r7.ᲁᛵᛵᛶ = Integer.MIN_VALUE;
        r7.ᲇᲀᛴᛸ = Integer.MIN_VALUE;
        r7.ᛱᛸᛷᛸ = 0;
        r7.ᲇᛵᲀᛷ = 0.5f;
        r7.ᲀᲈᛳᲁ = 0.5f;
        r7.ᛶᲈᛸ = null;
        r7.ᛵᛸᛵᛴ = -1.0f;
        r7.ᲁᛱᲀᲈ = -1.0f;
        r7.ᛷᲀᛴᛱ = 0;
        r7.ᛵᛱᛲᛴ = 0;
        r7.ᛶᛲᲈᲈ = 0;
        r7.ᲇᛱᲈᛵ = 0;
        r7.ᲁᛳᛵᲀ = 0;
        r7.ᛶᛵ = 0;
        r7.ᛴᛸᲁᛷ = 0;
        r7.ᛳᲁᲇ = 0;
        r7.ᛶᛱᛸᛲ = 1.0f;
        r7.ᛸᛲᲁᲀ = 1.0f;
        r7.ᛶᛷᛷᛶ = -1;
        r7.ᲀᛱᛶ = -1;
        r7.ᛳᛱᲈᛳ = -1;
        r7.ᛷᲀᛸᛶ = false;
        r7.ᲇᛳᛸᛱ = false;
        r7.ᛷᲇᛲᛷ = null;
        r7.ᛲᲁᛷᛶ = 0;
        r7.ᲀᛷᛲᲈ = true;
        r7.ᛸᲁᲈᲀ = true;
        r7.ᲈᛴᛸᲀ = false;
        r7.ᛸᛲᛱᲀ = false;
        r7.ᛸᲀᲇᛲ = false;
        r7.ᲇᛴᲈᲈ = -1;
        r7.ᛲᛲᛱᲀ = -1;
        r7.ᛶᛵᛵᛷ = -1;
        r7.ᛳᛵᲀᛶ = -1;
        r7.ᛱᲀᛲᲀ = Integer.MIN_VALUE;
        r7.ᛵᛵᛴ = Integer.MIN_VALUE;
        r7.ᲈᛵᛷᛶ = 0.5f;
        r7.ᛸᛸᛶᲈ = new ᛷᛶᲈᛲ();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) r7).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) r7).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) r7).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) r7).bottomMargin = marginLayoutParams.bottomMargin;
            r7.setMarginStart(marginLayoutParams.getMarginStart());
            r7.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof ᛶᛵᲁᲀ)) {
            return r7;
        }
        ᛶᛵᲁᲀ r8 = (ᛶᛵᲁᲀ) layoutParams;
        r7.ᛶᛴᛵᲁ = r8.ᛶᛴᛵᲁ;
        r7.ᲈᛵᲇᛶ = r8.ᲈᛵᲇᛶ;
        r7.ᲇᛲᛲᛳ = r8.ᲇᛲᛲᛳ;
        r7.ᛸᛲᛵᲁ = r8.ᛸᛲᛵᲁ;
        r7.ᲇᛸᛵᛶ = r8.ᲇᛸᛵᛶ;
        r7.ᛴᛱᛲᛵ = r8.ᛴᛱᛲᛵ;
        r7.ᛲᛲᛸᲈ = r8.ᛲᛲᛸᲈ;
        r7.ᲁᲈᲁᛶ = r8.ᲁᲈᲁᛶ;
        r7.ᛸᛳᛱᛷ = r8.ᛸᛳᛱᛷ;
        r7.ᲀᛵᛵᲁ = r8.ᲀᛵᛵᲁ;
        r7.ᛷᲈᛸᲀ = r8.ᛷᲈᛸᲀ;
        r7.ᲁᲈᛳᛸ = r8.ᲁᲈᛳᛸ;
        r7.ᛶᛲᲁᲀ = r8.ᛶᛲᲁᲀ;
        r7.ᲁᛱᲇᛳ = r8.ᲁᛱᲇᛳ;
        r7.ᛲᛴᲁᛷ = r8.ᛲᛴᲁᛷ;
        r7.ᲇᲈᛱᛵ = r8.ᲇᲈᛱᛵ;
        r7.ᛵᛷᛶ = r8.ᛵᛷᛶ;
        r7.ᛸᛳᛶᲁ = r8.ᛸᛳᛶᲁ;
        r7.ᲁᛵᲀᛵ = r8.ᲁᛵᲀᛵ;
        r7.ᲈᛶᛱᛳ = r8.ᲈᛶᛱᛳ;
        r7.ᛵᲇᛴᲇ = r8.ᛵᲇᛴᲇ;
        r7.ᛸᛴᲈᛳ = r8.ᛸᛴᲈᛳ;
        r7.ᲈᛴᛱᲇ = r8.ᲈᛴᛱᲇ;
        r7.ᛶᛱᛳᛸ = r8.ᛶᛱᛳᛸ;
        r7.ᲇᲈᛷᲈ = r8.ᲇᲈᛷᲈ;
        r7.ᛳᲈᲁᛲ = r8.ᛳᲈᲁᛲ;
        r7.ᛲᲀᛳᛶ = r8.ᛲᲀᛳᛶ;
        r7.ᲁᛵᛵᛶ = r8.ᲁᛵᛵᛶ;
        r7.ᲇᲀᛴᛸ = r8.ᲇᲀᛴᛸ;
        r7.ᛱᛸᛷᛸ = r8.ᛱᛸᛷᛸ;
        r7.ᲇᛵᲀᛷ = r8.ᲇᛵᲀᛷ;
        r7.ᲀᲈᛳᲁ = r8.ᲀᲈᛳᲁ;
        r7.ᛶᲈᛸ = r8.ᛶᲈᛸ;
        r7.ᛵᛸᛵᛴ = r8.ᛵᛸᛵᛴ;
        r7.ᲁᛱᲀᲈ = r8.ᲁᛱᲀᲈ;
        r7.ᛷᲀᛴᛱ = r8.ᛷᲀᛴᛱ;
        r7.ᛵᛱᛲᛴ = r8.ᛵᛱᛲᛴ;
        r7.ᛷᲀᛸᛶ = r8.ᛷᲀᛸᛶ;
        r7.ᲇᛳᛸᛱ = r8.ᲇᛳᛸᛱ;
        r7.ᛶᛲᲈᲈ = r8.ᛶᛲᲈᲈ;
        r7.ᲇᛱᲈᛵ = r8.ᲇᛱᲈᛵ;
        r7.ᲁᛳᛵᲀ = r8.ᲁᛳᛵᲀ;
        r7.ᛴᛸᲁᛷ = r8.ᛴᛸᲁᛷ;
        r7.ᛶᛵ = r8.ᛶᛵ;
        r7.ᛳᲁᲇ = r8.ᛳᲁᲇ;
        r7.ᛶᛱᛸᛲ = r8.ᛶᛱᛸᛲ;
        r7.ᛸᛲᲁᲀ = r8.ᛸᛲᲁᲀ;
        r7.ᛶᛷᛷᛶ = r8.ᛶᛷᛷᛶ;
        r7.ᲀᛱᛶ = r8.ᲀᛱᛶ;
        r7.ᛳᛱᲈᛳ = r8.ᛳᛱᲈᛳ;
        r7.ᲀᛷᛲᲈ = r8.ᲀᛷᛲᲈ;
        r7.ᛸᲁᲈᲀ = r8.ᛸᲁᲈᲀ;
        r7.ᲈᛴᛸᲀ = r8.ᲈᛴᛸᲀ;
        r7.ᛸᛲᛱᲀ = r8.ᛸᛲᛱᲀ;
        r7.ᲇᛴᲈᲈ = r8.ᲇᛴᲈᲈ;
        r7.ᛲᛲᛱᲀ = r8.ᛲᛲᛱᲀ;
        r7.ᛶᛵᛵᛷ = r8.ᛶᛵᛵᛷ;
        r7.ᛳᛵᲀᛶ = r8.ᛳᛵᲀᛶ;
        r7.ᛱᲀᛲᲀ = r8.ᛱᲀᛲᲀ;
        r7.ᛵᛵᛴ = r8.ᛵᛵᛴ;
        r7.ᲈᛵᛷᛶ = r8.ᲈᛵᛷᛶ;
        r7.ᛷᲇᛲᛷ = r8.ᛷᲇᛲᛷ;
        r7.ᛲᲁᛷᛶ = r8.ᛲᲁᛷᛶ;
        r7.ᛸᛸᛶᲈ = r8.ᛸᛸᛶᲈ;
        return r7;
    }
}

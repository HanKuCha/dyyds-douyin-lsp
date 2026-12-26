package yyds;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛲᛶ extends ᲇᲀᛷᛸ implements View.OnClickListener {
    public static final /* synthetic */ int ᲇᲀᛴᛸ = 0;
    public final LayoutInflater ᛲᛴᲁᛷ;
    public int ᛲᲀᛳᛶ;
    public int ᛳᲈᲁᛲ;
    public final SearchableInfo ᛵᛷᛶ;
    public byte ᛵᲇᛴᲇ;
    public int ᛶᛱᛳᛸ;
    public final int ᛶᛲᲁᲀ;
    public final Context ᛸᛳᛶᲁ;
    public ColorStateList ᛸᛴᲈᛳ;
    public final int ᲁᛱᲇᛳ;
    public int ᲁᛵᛵᛶ;
    public final WeakHashMap ᲁᛵᲀᛵ;
    public final SearchView ᲇᲈᛱᛵ;
    public int ᲇᲈᛷᲈ;
    public int ᲈᛴᛱᲇ;
    public final int ᲈᛶᛱᛳ;

    public ᛵᛴᛲᛶ(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.ᛲᛲᛸᲈ = true;
        this.ᲁᲈᲁᛶ = null;
        this.ᛴᛱᛲᛵ = false;
        this.ᛸᛳᛱᛷ = -1;
        this.ᲀᛵᛵᲁ = new ᛳᲁᛴᛳ(this);
        this.ᛷᲈᛸᲀ = new ᲈᲇᛳᛶ(this, (byte) 0);
        this.ᲁᛱᲇᛳ = suggestionRowLayout;
        this.ᛶᛲᲁᲀ = suggestionRowLayout;
        this.ᛲᛴᲁᛷ = (LayoutInflater) context.getSystemService("layout_inflater");
        this.ᛵᲇᛴᲇ = (byte) 1;
        this.ᲈᛴᛱᲇ = -1;
        this.ᛶᛱᛳᛸ = -1;
        this.ᲇᲈᛷᲈ = -1;
        this.ᛳᲈᲁᛲ = -1;
        this.ᛲᲀᛳᛶ = -1;
        this.ᲁᛵᛵᛶ = -1;
        this.ᲇᲈᛱᛵ = searchView;
        this.ᛵᛷᛶ = searchableInfo;
        this.ᲈᛶᛱᛳ = searchView.getSuggestionCommitIconResId();
        this.ᛸᛳᛶᲁ = context;
        this.ᲁᛵᲀᛵ = weakHashMap;
    }

    public static String ᛲᛲᛸᲈ(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    @Override // yyds.ᲇᲀᛷᛸ, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewInflate = this.ᛲᛴᲁᛷ.inflate(this.ᲁᛱᲇᛳ, viewGroup, false);
            if (viewInflate != null) {
                ((ᛸᛶᛶᲀ) viewInflate.getTag()).ᛶᛴᛵᲁ.setText(e.toString());
            }
            return viewInflate;
        }
    }

    @Override // yyds.ᲇᲀᛷᛸ, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewInflate = this.ᛲᛴᲁᛷ.inflate(this.ᛶᛲᲁᲀ, viewGroup, false);
            viewInflate.setTag(new ᛸᛶᛶᲀ(viewInflate));
            ((ImageView) viewInflate.findViewById(1711866348)).setImageResource(this.ᲈᛶᛱᛳ);
            ((ᛸᛶᛶᲀ) viewInflate.getTag()).ᛶᛴᛵᲁ.setText(e.toString());
            return viewInflate;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.ᲁᲈᲁᛶ;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.ᲁᲈᲁᛶ;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.ᲇᲈᛱᛵ.ᲁᛱᲇᛳ((CharSequence) tag);
        }
    }

    public final Cursor ᛴᛱᛲᛵ(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.ᛸᛳᛶᲁ.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // yyds.ᲇᲀᛷᛸ
    public final void ᛶᛴᛵᲁ(View view, Cursor cursor) {
        byte b;
        Drawable defaultActivityIcon;
        CharSequence charSequence;
        ᛸᛶᛶᲀ r3 = (ᛸᛶᛶᲀ) view.getTag();
        int i = this.ᲁᛵᛵᛶ;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        TextView textView = r3.ᛶᛴᛵᲁ;
        TextView textView2 = r3.ᲈᛵᲇᛶ;
        ImageView imageView = r3.ᲇᛸᛵᛶ;
        if (textView != null) {
            String str = ᛲᛲᛸᲈ(cursor, this.ᲈᛴᛱᲇ);
            textView.setText(str);
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.ᛸᛳᛶᲁ;
        if (textView2 != null) {
            String str2 = ᛲᛲᛸᲈ(cursor, this.ᲇᲈᛷᲈ);
            if (str2 != null) {
                if (this.ᛸᛴᲈᛳ == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(1711538930, typedValue, true);
                    this.ᛸᛴᲈᛳ = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(str2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.ᛸᛴᲈᛳ, null), 0, str2.length(), 33);
                charSequence = spannableString;
            } else {
                charSequence = ᛲᛲᛸᲈ(cursor, this.ᛶᛱᛳᛸ);
            }
            if (TextUtils.isEmpty(charSequence)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequence);
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView2 = r3.ᲇᛲᛲᛳ;
        if (imageView2 != null) {
            int i3 = this.ᛳᲈᲁᛲ;
            if (i3 == -1) {
                defaultActivityIcon = null;
            } else {
                defaultActivityIcon = ᲇᛸᛵᛶ(cursor.getString(i3));
                if (defaultActivityIcon == null) {
                    ComponentName searchActivity = this.ᛵᛷᛶ.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap weakHashMap = this.ᲁᛵᲀᛵ;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(strFlattenToShortString);
                        defaultActivityIcon = constantState == null ? null : constantState.newDrawable(context.getResources());
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Invalid icon resource ", iconResource, " for ");
                                    sb.append(searchActivity.flattenToShortString());
                                    Log.w("SuggestionsAdapter", sb.toString());
                                    defaultActivityIcon = null;
                                } else {
                                    defaultActivityIcon = drawable;
                                }
                            } else {
                                defaultActivityIcon = null;
                            }
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.w("SuggestionsAdapter", e.toString());
                        }
                        weakHashMap.put(strFlattenToShortString, defaultActivityIcon == null ? null : defaultActivityIcon.getConstantState());
                    }
                    if (defaultActivityIcon == null) {
                        defaultActivityIcon = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView2.setImageDrawable(defaultActivityIcon);
            if (defaultActivityIcon == null) {
                imageView2.setVisibility(4);
            } else {
                imageView2.setVisibility(0);
                defaultActivityIcon.setVisible(false, false);
                defaultActivityIcon.setVisible(true, false);
            }
        }
        ImageView imageView3 = r3.ᛸᛲᛵᲁ;
        if (imageView3 == null) {
            b = 1;
        } else {
            int i4 = this.ᛲᲀᛳᛶ;
            Drawable drawable2 = i4 == -1 ? null : ᲇᛸᛵᛶ(cursor.getString(i4));
            imageView3.setImageDrawable(drawable2);
            if (drawable2 == null) {
                imageView3.setVisibility(8);
                b = 1;
            } else {
                imageView3.setVisibility(0);
                drawable2.setVisible(false, false);
                b = 1;
                drawable2.setVisible(true, false);
            }
        }
        byte b2 = this.ᛵᲇᛴᲇ;
        if (b2 != 2 && (b2 != b || (i2 & b) == 0)) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        imageView.setTag(textView.getText());
        imageView.setOnClickListener(this);
    }

    public final Drawable ᛸᛲᛵᲁ(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "No authority: ");
            return null;
        }
        try {
            Resources resourcesForApplication = this.ᛸᛳᛶᲁ.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "No path: ");
                return null;
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "Single path segment is not a resource ID: ");
                    return null;
                }
            } else {
                if (size != 2) {
                    ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "More than two path segments: ");
                    return null;
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "No resource found for: ");
            return null;
        } catch (PackageManager.NameNotFoundException unused2) {
            ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "No package found for authority: ");
            return null;
        }
    }

    @Override // yyds.ᲇᲀᛷᛸ
    public final String ᲇᛲᛲᛳ(Cursor cursor) {
        String str;
        String str2;
        if (cursor == null) {
            return null;
        }
        String str3 = ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (str3 != null) {
            return str3;
        }
        SearchableInfo searchableInfo = this.ᛵᛷᛶ;
        if (searchableInfo.shouldRewriteQueryFromData() && (str2 = ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return str2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (str = ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return str;
    }

    public final Drawable ᲇᛸᛵᛶ(String str) {
        WeakHashMap weakHashMap = this.ᲁᛵᲀᛵ;
        Context context = this.ᛸᛳᛶᲁ;
        Drawable drawable = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + i;
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawable2 = context.getDrawable(i);
                if (drawable2 != null) {
                    weakHashMap.put(str2, drawable2.getConstantState());
                }
                return drawable2;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) weakHashMap.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawable = ᛸᛲᛵᲁ(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e);
                            }
                            drawable = drawableCreateFromStream;
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e2) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e2);
                            }
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e3) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e3.getMessage());
                }
                if (drawable != null) {
                    weakHashMap.put(str, drawable.getConstantState());
                }
            }
        }
        return drawable;
    }

    @Override // yyds.ᲇᲀᛷᛸ
    public final void ᲈᛵᲇᛶ(Cursor cursor) {
        try {
            super.ᲈᛵᲇᛶ(cursor);
            if (cursor != null) {
                this.ᲈᛴᛱᲇ = cursor.getColumnIndex("suggest_text_1");
                this.ᛶᛱᛳᛸ = cursor.getColumnIndex("suggest_text_2");
                this.ᲇᲈᛷᲈ = cursor.getColumnIndex("suggest_text_2_url");
                this.ᛳᲈᲁᛲ = cursor.getColumnIndex("suggest_icon_1");
                this.ᛲᲀᛳᛶ = cursor.getColumnIndex("suggest_icon_2");
                this.ᲁᛵᛵᛶ = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }
}

package com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0;
import com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oOoO0O0O0o0oOoOoO0 implements View.OnFocusChangeListener {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ Object oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oOoO0O0O0o0oOoOoO0(int i, Object obj) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        Drawable layerDrawable;
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                ImageView imageView = (ImageView) view;
                Context context = (Context) ((oOo0Oo0oO0Oo0O0Oo0) obj).oOo0Oo0oO0Oo0O0Oo0;
                if (!z) {
                    Object tag = imageView.getTag();
                    if (tag instanceof Drawable) {
                        imageView.setBackground((Drawable) tag);
                    } else {
                        imageView.setBackgroundResource(o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(context));
                    }
                    imageView.setScaleX(1.0f);
                    imageView.setScaleY(1.0f);
                    imageView.setElevation(0.0f);
                    imageView.setImageDrawable(o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(context, o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 26), o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(context)));
                    break;
                } else {
                    imageView.setTag(imageView.getBackground());
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(Color.parseColor(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(context)));
                    imageView.setBackground(gradientDrawable);
                    imageView.setScaleX(1.1f);
                    imageView.setScaleY(1.1f);
                    imageView.setElevation(o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 4));
                    imageView.setImageDrawable(o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(context, o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 26), -1));
                    break;
                }
            default:
                Context context2 = (Context) obj;
                TextView textView = (TextView) view;
                if (!z) {
                    Object tag2 = textView.getTag();
                    if (tag2 instanceof Drawable) {
                        textView.setBackground((Drawable) tag2);
                    } else {
                        textView.setBackground(o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(context2));
                    }
                    textView.setTextColor(Color.parseColor(o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(context2)));
                    textView.setElevation(0.0f);
                    textView.setScaleX(1.0f);
                    textView.setScaleY(1.0f);
                    textView.setSelected(false);
                    break;
                } else {
                    Drawable background = textView.getBackground();
                    textView.setTag(background);
                    String strO0o0o0oOoO0oOo0OoO = o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(context2);
                    if (background instanceof GradientDrawable) {
                        GradientDrawable gradientDrawable2 = (GradientDrawable) background.getConstantState().newDrawable().mutate();
                        gradientDrawable2.setColor(Color.parseColor(strO0o0o0oOoO0oOo0OoO));
                        layerDrawable = gradientDrawable2;
                    } else if (background instanceof LayerDrawable) {
                        GradientDrawable gradientDrawableO0o0oOoOo0oOoO0o0O = o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(context2, strO0o0o0oOoO0oOo0OoO, 8, o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(context2));
                        TypedValue typedValue = new TypedValue();
                        context2.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
                        layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawableO0o0oOoOo0oOoO0o0O, context2.getDrawable(typedValue.resourceId)});
                    } else {
                        layerDrawable = background instanceof ColorDrawable ? new ColorDrawable(Color.parseColor(strO0o0o0oOoO0oOo0OoO)) : o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O(context2, strO0o0o0oOoO0oOo0OoO, 8, o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(context2));
                    }
                    textView.setBackground(layerDrawable);
                    textView.setTextColor(-1);
                    textView.setElevation(o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context2, 2));
                    textView.setScaleX(1.05f);
                    textView.setScaleY(1.05f);
                    textView.setSelected(true);
                    break;
                }
        }
    }
}

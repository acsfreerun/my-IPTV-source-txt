package com.github.catvod.spider.merge.oO0o0O0O0o0o0oOo0o;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0o0o0oOoO0oOo0OoO implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oOoOo0oOoO0o0O;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView;
        ImageView imageView;
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        int i2 = 0;
        switch (i) {
            case 0:
                Activity activity = o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
                LinearLayout linearLayout = (LinearLayout) o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o;
                if (!o0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O()) {
                    if (linearLayout.findViewWithTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28486, new byte[]{-6, 112, -6, 109, -6, 105, -6, 91, -6, 103, -6, 113, -6, 119, -6, 112, -6, 107, -6, 105, -6, 91, -6, 119, -6, 97, -6, 112, -6, 112, -6, 109, -6, 106, -6, 99, -6, 91, -6, 109, -6, 112, -6, 97, -6, 105})) == null) {
                        LinearLayout linearLayout2 = (LinearLayout) com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(activity, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21038, new byte[]{23, 101, 23, 115, 23, 98, 23, 98, 23, 127, 23, 120, 23, 113, 23, 82, 23, 115, 23, 98, 23, 119, 23, 127, 23, 122}), LinearLayout.class);
                        if (linearLayout2 != null) {
                            LinearLayout linearLayout3 = new LinearLayout(activity);
                            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
                            if (layoutParams != null) {
                                linearLayout3.setLayoutParams(layoutParams instanceof LinearLayout.LayoutParams ? new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams) : new ViewGroup.LayoutParams(layoutParams));
                            }
                            linearLayout3.setOrientation(linearLayout2.getOrientation());
                            linearLayout3.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
                            Drawable background = linearLayout2.getBackground();
                            if (background != null) {
                                Drawable.ConstantState constantState = background.getConstantState();
                                Objects.requireNonNull(constantState);
                                linearLayout3.setBackground(constantState.newDrawable());
                            }
                            if (Build.VERSION.SDK_INT >= 24) {
                                linearLayout3.setGravity(linearLayout2.getGravity());
                            }
                            linearLayout3.setFocusable(linearLayout2.isFocusable());
                            linearLayout3.setFocusableInTouchMode(linearLayout2.isFocusableInTouchMode());
                            linearLayout3.setOnClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(8, o0o0oOoOo0oOoO0o0O));
                            linearLayout3.setOnLongClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O(7, o0o0oOoOo0oOoO0o0O));
                            linearLayout3.setTag(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12289), new byte[]{2, 113, 1, 107, 0, -20, -128, 31, 64, 67, -96, 101, 80, 123, -88, 112, -44, 109, 106, 108, -75, 95, 90, -13, 45, 37, 22, -44, -117, 36, 69, -63, 34, -70, -111, 13, 72, -22, -92, 51, -46, 89, 105, 115, -76, -26}));
                            int i3 = 0;
                            while (true) {
                                textView = null;
                                if (i3 < linearLayout2.getChildCount()) {
                                    View childAt = linearLayout2.getChildAt(i3);
                                    if (childAt instanceof ImageView) {
                                        imageView = (ImageView) childAt;
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    imageView = null;
                                }
                            }
                            ImageView imageView2 = new ImageView(activity);
                            if (imageView != null) {
                                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                if (layoutParams2 != null) {
                                    imageView2.setLayoutParams(layoutParams2 instanceof LinearLayout.LayoutParams ? new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams2) : new ViewGroup.LayoutParams(layoutParams2));
                                }
                                int height = imageView.getHeight() - (imageView.getPaddingBottom() + imageView.getPaddingTop());
                                if (height <= 0) {
                                    imageView2 = null;
                                } else {
                                    imageView2.setPadding(imageView.getPaddingLeft(), imageView.getPaddingTop(), imageView.getPaddingRight(), imageView.getPaddingBottom());
                                    imageView2.setScaleType(imageView.getScaleType());
                                    imageView2.setImageDrawable(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(activity, height, -1));
                                }
                            }
                            if (imageView2 != null) {
                                while (true) {
                                    if (i2 < linearLayout2.getChildCount()) {
                                        View childAt2 = linearLayout2.getChildAt(i2);
                                        if (childAt2 instanceof TextView) {
                                            textView = (TextView) childAt2;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                                TextView textView2 = new TextView(activity);
                                if (textView != null) {
                                    ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                                    if (layoutParams3 != null) {
                                        textView2.setLayoutParams(layoutParams3 instanceof LinearLayout.LayoutParams ? new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams3) : new ViewGroup.LayoutParams(layoutParams3));
                                    }
                                    textView2.setTextColor(textView.getCurrentTextColor());
                                    textView2.setTextSize(textView.getTextSize() / activity.getResources().getDisplayMetrics().scaledDensity);
                                    textView2.setGravity(textView.getGravity());
                                    textView2.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
                                    textView2.setTypeface(textView.getTypeface());
                                }
                                textView2.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21313, new byte[]{88, 49, -46, -65, 28, 72, 127, -19}));
                                linearLayout3.addView(imageView2);
                                linearLayout3.addView(textView2);
                                linearLayout.addView(linearLayout3);
                                o0o0oOoOo0oOoO0o0O.o0o0o0oOoO0oOo0OoO();
                                break;
                            }
                        }
                    } else {
                        o0o0oOoOo0oOoO0o0O.o0o0o0oOoO0oOo0OoO();
                        break;
                    }
                }
                break;
            default:
                try {
                    o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(o0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(), false);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
        }
    }
}

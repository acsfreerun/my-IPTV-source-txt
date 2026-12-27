package com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0O0o0OoOo0oO0oO0o implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0oOoOoO0O0O0O0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0O0o0OoOo0oO0oO0o(O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0oOoOoO0O0O0O0o0O;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        ImageView imageView;
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                ImageView imageView2 = (ImageView) o0oOoOoO0O0O0O0o0O.O0O0o0OoOo0oO0oO0o;
                if (!o0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O() && (viewGroup = (ViewGroup) imageView2.getParent()) != null) {
                    if (viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1510, new byte[]{-54, 95, -54, 72, -54, 99, -54, 89, -54, 91, -54, 85, -54, 85, -54, 76, -54, 105, -54, 68, -54, 81, -54, 84, -54, 64, -54, 80, -54, 88, -54, 110, -54, 76, -54, 90, -54, 88, -54, 89, -54, 69, -54, 69})) == null) {
                        Activity activity = o0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO;
                        if (o0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O()) {
                            imageView = null;
                        } else {
                            int height = imageView2.getHeight() - (imageView2.getPaddingBottom() + imageView2.getPaddingTop());
                            if (height <= 0) {
                                height = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 24);
                            }
                            ImageView imageView3 = new ImageView(activity);
                            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                            if (layoutParams != null) {
                                imageView3.setLayoutParams(layoutParams instanceof LinearLayout.LayoutParams ? new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams) : new ViewGroup.LayoutParams(layoutParams));
                            }
                            imageView3.setPadding(imageView2.getPaddingLeft(), imageView2.getPaddingTop(), imageView2.getPaddingRight(), imageView2.getPaddingBottom());
                            imageView3.setFocusable(imageView2.isFocusable());
                            imageView3.setFocusableInTouchMode(imageView2.isFocusableInTouchMode());
                            imageView3.setClickable(imageView2.isClickable());
                            Drawable background = imageView2.getBackground();
                            if (background != null) {
                                Drawable.ConstantState constantState = background.getConstantState();
                                Objects.requireNonNull(constantState);
                                imageView3.setBackground(constantState.newDrawable());
                            }
                            imageView3.setScaleType(imageView2.getScaleType());
                            imageView3.setAdjustViewBounds(imageView2.getAdjustViewBounds());
                            imageView3.setCropToPadding(imageView2.getCropToPadding());
                            imageView3.setAlpha(imageView2.getAlpha());
                            imageView3.setImageDrawable(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0(activity, height, -1));
                            int i2 = 1;
                            imageView3.setOnClickListener(new O0OoO0OoOoOo0oO0oO(i2, o0oOoOoO0O0O0O0o0O));
                            imageView3.setOnLongClickListener(new O0o0oOoOo0oOoO0o0O(i2, o0oOoOoO0O0O0O0o0O));
                            imageView3.setTag(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15499, new byte[]{112, 45, 56, 81, 28, 76, -114, 109, 71, 101, -93, -20, 81, -84, -88, -107, -44, 47, -22, 75, 117, 121, 58, -17, 29, 53, 14, -64, 7, 57, -125, -9, 65, -74, -96, -97, 80, 1, -88, 78, 84, 114, -86, 96}));
                            imageView = imageView3;
                        }
                        if (imageView != null) {
                            viewGroup.addView(imageView);
                            o0oOoOoO0O0O0O0o0O.o0o0o0oOoO0oOo0OoO();
                            break;
                        }
                    } else {
                        o0oOoOoO0O0O0O0o0O.o0o0o0oOoO0oOo0OoO();
                        break;
                    }
                }
                break;
            default:
                try {
                    o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(o0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(), false);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
        }
    }
}

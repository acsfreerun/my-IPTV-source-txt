package com.github.catvod.spider.merge.oO0o0O0O0o0o0oOo0o;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0OoO0OoOoOo0oO0oO implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oOoOo0oOoO0o0O;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        ImageView imageView;
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                ImageView imageView2 = (ImageView) o0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o;
                if (!o0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O() && (viewGroup = (ViewGroup) imageView2.getParent()) != null) {
                    if (viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20708, new byte[]{-87, 118, 84, -4, 42, 26, 21, 70, -118, -16, -59, 38, -30, -55, 113, 39, 56, -10, -100, 39, -50, 79, 103, 116, 51, -8, -103, -90, 76, -118, -90, 46, 83, 90, 41, -23, 20, -70, 10, 19, -123, 92, 66, -9})) == null) {
                        Activity activity = o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
                        if (o0o0oOoOo0oOoO0o0O.O0oOoOoO0O0O0O0o0O()) {
                            imageView = null;
                        } else {
                            Drawable drawable = imageView2.getDrawable();
                            int height = (drawable == null || drawable.getIntrinsicHeight() <= 0) ? imageView2.getHeight() - (imageView2.getPaddingBottom() + imageView2.getPaddingTop()) : drawable.getIntrinsicHeight();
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
                            imageView3.setOnClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(7, o0o0oOoOo0oOoO0o0O));
                            imageView3.setOnLongClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O(6, o0o0oOoOo0oOoO0o0O));
                            imageView3.setTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11059), new byte[]{-78, -42, -78, -63, -78, -22, -78, -48, -78, -46, -78, -36, -78, -36, -78, -59, -78, -32, -78, -51, -78, -40, -78, -35, -78, -55, -78, -39, -78, -47, -78, -25, -78, -59, -78, -45, -78, -47, -78, -48, -78, -52, -78, -52}));
                            imageView = imageView3;
                        }
                        if (imageView != null) {
                            if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14575, new byte[]{-1, 100, -1, 111, -1, 96, -1, 109, -1, 122, -1, 93, -1, 111, -1, 109, -1, 96, -1, 107, -1, 110, -1, 103}).equals(com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO())) {
                                viewGroup.addView(imageView);
                                o0o0oOoOo0oOoO0o0O.o0o0o0oOoO0oOo0OoO();
                                break;
                            } else {
                                viewGroup.addView(imageView, Math.max(0, viewGroup.indexOfChild(imageView2) - 1));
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

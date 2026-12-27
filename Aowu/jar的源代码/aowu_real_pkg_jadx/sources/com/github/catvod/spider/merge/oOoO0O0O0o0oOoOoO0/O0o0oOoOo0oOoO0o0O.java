package com.github.catvod.spider.merge.oOoO0O0O0o0oOoOoO0;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0o0oOoOo0oOoO0o0O implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0oOoOoO0O0O0O0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0o0oOoOo0oOoO0o0O(O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0oOoOoO0O0O0O0o0O;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        TextView textView;
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                Activity activity = o0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO;
                if (o0oOoOoO0O0O0O0o0O.o0o0oO0o0O0O0OoOo0 != null && !o0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O() && !o0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0) {
                    TextView textView2 = (TextView) com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(activity, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1175, new byte[]{51, 114, 51, 110, 51, 99, 51, 123, 51, 93, 51, 108, 51, 103, 51, 122, 51, 118}), TextView.class);
                    if (textView2 != null && (viewGroup = (ViewGroup) textView2.getParent()) != null) {
                        if (viewGroup.findViewWithTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14546, new byte[]{-123, 70, -123, 76, -123, 92, -123, 96, -123, 91, -123, 94, -123, 81, -123, 82, -123, 74, -123, 96, -123, 76, -123, 90, -123, 94, -123, 77, -123, 92, -123, 87, -123, 96, -123, 93, -123, 74, -123, 75, -123, 75, -123, 80, -123, 81})) == null) {
                            if (o0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O()) {
                                textView = null;
                            } else {
                                TextView textView3 = new TextView(activity);
                                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                                if (layoutParams != null) {
                                    textView3.setLayoutParams(layoutParams instanceof LinearLayout.LayoutParams ? new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams) : new ViewGroup.LayoutParams(layoutParams));
                                }
                                textView3.setTextColor(textView2.getCurrentTextColor());
                                textView3.setTextSize(textView2.getTextSize() / activity.getResources().getDisplayMetrics().scaledDensity);
                                textView3.setGravity(textView2.getGravity());
                                textView3.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
                                Drawable background = textView2.getBackground();
                                if (background != null) {
                                    Drawable.ConstantState constantState = background.getConstantState();
                                    Objects.requireNonNull(constantState);
                                    textView3.setBackground(constantState.newDrawable());
                                }
                                textView3.setFocusable(textView2.isFocusable());
                                textView3.setFocusableInTouchMode(textView2.isFocusableInTouchMode());
                                textView3.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14476), new byte[]{-40, -65, -110, -8, 60, 107, 111, -4}));
                                textView3.setTextColor(Color.parseColor(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22689), new byte[]{-1, -82, -1, -53, -1, -53, -1, -53, -1, -53, -1, -56, -1, -49, -1, -66, -1, -49})));
                                textView3.setOnClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(11, o0oOoOoO0O0O0O0o0O));
                                textView3.setOnLongClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O(8, o0oOoOoO0O0O0O0o0O));
                                textView3.setTag(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2812, new byte[]{28, 56, -114, 83, -57, 115, 99, -41, -79, -96, -40, -125, -20, 31, 118, 85, 59, 105, 29, -47, 14, -76, 7, 6, 3, -48, 1, -86, -128, -113, -64, 30, 96, 100, -80, 127, -40, 123, 108, 115, 54, 119, -101, 110, -51, -18}));
                                textView = textView3;
                            }
                            if (textView != null) {
                                int iMax = Math.max(0, viewGroup.getChildCount() - 3);
                                if (activity.getPackageName().contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4961, new byte[]{-46, -19, -46, -4, -46, -8, -46, -16, -46, -28, -46, -28}))) {
                                    TextView textView4 = (TextView) com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(activity, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5740, new byte[]{-126, 101, 65, 102, -96, -28, 80, 59, 40, 126, 20, 116, 10, 105, -123, 106, -62, -17, 97, 52, -80, -1, -40, 35, 108, 77, 54, 117, -101, 120, -51, -26, 102, -86}), TextView.class);
                                    if (textView4 != null) {
                                        iMax = Math.max(0, viewGroup.indexOfChild(textView4) + 1);
                                    }
                                }
                                viewGroup.addView(textView, iMax);
                                o0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0 = true;
                                o0oOoOoO0O0O0O0o0O.o0o0o0oOoO0oOo0OoO();
                                break;
                            }
                        } else {
                            o0oOoOoO0O0O0O0o0O.oOoO0O0O0o0oOoOoO0 = true;
                            break;
                        }
                    }
                }
                break;
            default:
                try {
                    o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(o0oOoOoO0O0O0O0o0O.O0o0oOoOo0oOoO0o0O(), o0oOoOoO0O0O0O0o0O.oO0O0O0O0oOoO0O0Oo);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
        }
    }
}

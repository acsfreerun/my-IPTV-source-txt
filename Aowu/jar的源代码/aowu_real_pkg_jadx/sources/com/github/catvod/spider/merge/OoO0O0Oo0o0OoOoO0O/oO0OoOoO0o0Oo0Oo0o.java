package com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.github.catvod.spider.AwInit;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oO0OoOoO0o0Oo0Oo0o {
    public static WeakReference oO0O0O0O0oOoO0O0Oo;
    public int O0O0o0OoOo0oO0oO0o;
    public final ArrayList O0OoO0OoOoOo0oO0oO;
    public AlertDialog O0o0oOoOo0oOoO0o0O;
    public o0Oo0o0O0o0o0o0O0o O0oOoOoO0O0O0O0o0O;
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0OoO0oO0oOoO0O0oO;
    public SeekBar o0o0o0oOoO0oOo0OoO;
    public final float[] o0o0oO0o0O0O0OoOo0;
    public int oO0o0O0O0o0o0oOo0o;
    public final ArrayList oOo0Oo0oO0Oo0O0Oo0;
    public float oOoO0O0O0o0oOoOoO0;

    public oO0OoOoO0o0Oo0Oo0o(Activity activity) {
        this.o0OoO0oO0oOoO0O0oO = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(activity, -11890462);
        ArrayList arrayListO0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O().O0oOoOoO0O0O0O0o0O();
        ArrayList arrayList = new ArrayList();
        int size = arrayListO0oOoOoO0O0O0O0o0O.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListO0oOoOoO0O0O0O0o0O.get(i);
            i++;
            String str = (String) obj;
            if (arrayList.size() >= 7) {
                break;
            } else if (!TextUtils.isEmpty(str)) {
                try {
                    Integer.parseInt(str);
                    arrayList.add(String.valueOf(((-16777216) | Integer.parseInt(str)) & 16777215));
                } catch (Throwable unused) {
                }
            }
        }
        while (arrayList.size() < 7) {
            arrayList.add(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11382), new byte[]{-7, 18, 124, -89, -66, 127, -33, 19, 111, -91, 55, -5, 27, -43, 13, -57}));
        }
        this.oOo0Oo0oO0Oo0O0Oo0 = arrayList;
        this.O0OoO0OoOoOo0oO0oO = new ArrayList();
        this.O0O0o0OoOo0oO0oO0o = 3;
        int i2 = Integer.parseInt((String) arrayList.get(3)) | (-16777216);
        this.oO0o0O0O0o0o0oOo0o = i2;
        float[] fArr = new float[3];
        this.o0o0oO0o0O0O0OoOo0 = fArr;
        Color.colorToHSV(i2, fArr);
        float[] fArr2 = new float[3];
        Color.colorToHSV(this.oO0o0O0O0o0o0oOo0o, fArr2);
        this.oOoO0O0O0o0oOoOoO0 = fArr2[2];
    }

    public static void O0OoO0OoOoOo0oO0oO(Activity activity) {
        if (activity.isFinishing()) {
            return;
        }
        WeakReference weakReference = oO0O0O0O0oOoO0O0Oo;
        oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o = weakReference == null ? null : (oO0OoOoO0o0Oo0Oo0o) weakReference.get();
        if (oo0ooooo0o0oo0oo0o != null) {
            oo0ooooo0o0oo0oo0o.o0OoO0oO0oOoO0O0oO();
        }
        final oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o2 = new oO0OoOoO0o0Oo0Oo0o(activity);
        oO0O0O0O0oOoO0O0Oo = new WeakReference(oo0ooooo0o0oo0oo0o2);
        TextView textView = new TextView(activity);
        textView.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12631), new byte[]{76, 51, -24, 37, -92, 102, -27, -5}));
        TextView textView2 = new TextView(activity);
        textView2.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22804, new byte[]{-126, -33, 48, -90, -90, 52, -28, -46, -110, -34, 50, -64, -91, -8, -2, -127, 84, 65, 100, 28, -111, 122, 121, 102, 9, -46, -37, 46}));
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = oo0ooooo0o0oo0oo0o2.o0OoO0oO0oOoO0O0oO;
        LinearLayout linearLayoutOoO0oOoO0O0Oo0oO0o = o0o0oOoOo0oOoO0o0O.OoO0oOoO0O0Oo0oO0o(textView, textView2, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        final int i = 1;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(10), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(10), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(10), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(6));
        linearLayout.setBackground(o0o0oOoOo0oOoO0o0O.O0oOoO0O0Oo0OoOo0o(-789516, 18));
        o0Oo0o0O0o0o0o0O0o o0oo0o0o0o0o0o0o0o = new o0Oo0o0O0o0o0o0O0o(activity);
        oo0ooooo0o0oo0oo0o2.O0oOoOoO0O0O0O0o0O = o0oo0o0o0o0o0o0o0o;
        o0oo0o0o0o0o0o0o0o.O0o0oOoOo0oOoO0o0O = oo0ooooo0o0oo0oo0o2.oO0o0O0O0o0o0oOo0o;
        o0oo0o0o0o0o0o0o0o.invalidate();
        o0Oo0o0O0o0o0o0O0o o0oo0o0o0o0o0o0o0o2 = oo0ooooo0o0oo0oo0o2.O0oOoOoO0O0O0O0o0O;
        o0oo0o0o0o0o0o0o0o2.getClass();
        final int i2 = 0;
        o0oo0o0o0o0o0o0o0o2.O0oOoOoO0O0O0O0o0O = new o0OoOoOo0O0OoOoOo0(i2, oo0ooooo0o0oo0oo0o2);
        linearLayout.addView(o0oo0o0o0o0o0o0o0o2, new LinearLayout.LayoutParams(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(210), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(210)));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(0, o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(12), 0, 0);
        for (int i3 = 0; i3 < oo0ooooo0o0oo0oo0o2.oOo0Oo0oO0Oo0O0Oo0.size(); i3++) {
            View view = new View(activity);
            view.setOnClickListener(new OoO0oOoO0O0Oo0oO0o(oo0ooooo0o0oo0oo0o2, i3, i2));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(26), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(26));
            layoutParams.leftMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(4);
            layoutParams.rightMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(4);
            linearLayout2.addView(view, layoutParams);
            oo0ooooo0o0oo0oo0o2.O0OoO0OoOoOo0oO0oO.add(view);
        }
        oo0ooooo0o0oo0oo0o2.oOo0Oo0oO0Oo0O0Oo0();
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        SeekBar seekBar = new SeekBar(activity);
        oo0ooooo0o0oo0oo0o2.o0o0o0oOoO0oOo0OoO = seekBar;
        seekBar.setMax(100);
        oo0ooooo0o0oo0oo0o2.o0o0o0oOoO0oOo0OoO.setProgress((int) (oo0ooooo0o0oo0oo0o2.oOoO0O0O0o0oOoOoO0 * 100.0f));
        oo0ooooo0o0oo0oo0o2.o0o0o0oOoO0oOo0OoO.setPadding(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(16), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(10), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(16), 0);
        oo0ooooo0o0oo0oo0o2.o0o0o0oOoO0oOo0OoO.setOnSeekBarChangeListener(new oO0o0o0O0O0oOoOo0o(oo0ooooo0o0oo0oo0o2));
        linearLayout.addView(oo0ooooo0o0oo0oo0o2.o0o0o0oOoO0oOo0OoO, new LinearLayout.LayoutParams(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(270), -2));
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        TextView textView3 = new TextView(activity);
        textView3.setText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4307, new byte[]{-49, 12, -10, 99, 49, -74, 36, -54}));
        textView3.setTextSize(2, 15.0f);
        textView3.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{-1, -1, -14540254}));
        textView3.setGravity(17);
        textView3.setMinHeight(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(34));
        textView3.setBackground(o0o0oOoOo0oOoO0o0O.o0O0oO0O0oO0O0o0Oo(-789516, -11890462, 10));
        textView3.setFocusable(true);
        textView3.setClickable(true);
        textView3.setOnClickListener(new View.OnClickListener(oo0ooooo0o0oo0oo0o2) { // from class: com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.O0oOo0OoOo0o0o0o0o
            public final /* synthetic */ oO0OoOoO0o0Oo0Oo0o oOo0Oo0oO0Oo0O0Oo0;

            {
                this.oOo0Oo0oO0Oo0O0Oo0 = oo0ooooo0o0oo0oo0o2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i2;
                int i5 = 7;
                oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o3 = this.oOo0Oo0oO0Oo0O0Oo0;
                switch (i4) {
                    case 0:
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        List list = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o;
                        ArrayList arrayList = new ArrayList(com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o);
                        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4567, new byte[]{-31, -43, -36, 68, -27, 40, 34, -4, 55, -121, 36, -66, 62, 83});
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                        o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O.o0O0oO0O0oO0O0o0Oo(arrayList);
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.o0o0o0OoOo0o0oO0oO(o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O);
                        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(arrayList, strO0o0oO0o0O0O0OoOo0, i5));
                        break;
                    case 1:
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        break;
                    default:
                        ArrayList arrayList2 = oo0ooooo0o0oo0oo0o3.oOo0Oo0oO0Oo0O0Oo0;
                        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31412, new byte[]{-119, 14, -109, -31, -128, -35, 110, -1, 76, 100, 94, 74, 74, -52});
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                        o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2.o0O0oO0O0oO0O0o0Oo(arrayList2);
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.o0o0o0OoOo0o0oO0oO(o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2);
                        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(arrayList2, strO0o0oO0o0O0O0OoOo02, i5));
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        break;
                }
            }
        });
        textView3.setOnFocusChangeListener(new o0OoO0oO0oOoO0O0oO(0));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(8), 0, 0);
        linearLayout3.addView(textView3, layoutParams2);
        TextView textViewO0OoO0OoOoOo0oO0oO = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO();
        textViewO0OoO0OoOoOo0oO0oO.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26720), new byte[]{34, -92, -43, 49}));
        textViewO0OoO0OoOoOo0oO0oO.setOnClickListener(new View.OnClickListener(oo0ooooo0o0oo0oo0o2) { // from class: com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.O0oOo0OoOo0o0o0o0o
            public final /* synthetic */ oO0OoOoO0o0Oo0Oo0o oOo0Oo0oO0Oo0O0Oo0;

            {
                this.oOo0Oo0oO0Oo0O0Oo0 = oo0ooooo0o0oo0oo0o2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i;
                int i5 = 7;
                oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o3 = this.oOo0Oo0oO0Oo0O0Oo0;
                switch (i4) {
                    case 0:
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        List list = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o;
                        ArrayList arrayList = new ArrayList(com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o);
                        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4567, new byte[]{-31, -43, -36, 68, -27, 40, 34, -4, 55, -121, 36, -66, 62, 83});
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                        o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O.o0O0oO0O0oO0O0o0Oo(arrayList);
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.o0o0o0OoOo0o0oO0oO(o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O);
                        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(arrayList, strO0o0oO0o0O0O0OoOo0, i5));
                        break;
                    case 1:
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        break;
                    default:
                        ArrayList arrayList2 = oo0ooooo0o0oo0oo0o3.oOo0Oo0oO0Oo0O0Oo0;
                        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31412, new byte[]{-119, 14, -109, -31, -128, -35, 110, -1, 76, 100, 94, 74, 74, -52});
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                        o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2.o0O0oO0O0oO0O0o0Oo(arrayList2);
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.o0o0o0OoOo0o0oO0oO(o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2);
                        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(arrayList2, strO0o0oO0o0O0O0OoOo02, i5));
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        break;
                }
            }
        });
        textViewO0OoO0OoOoOo0oO0oO.setOnFocusChangeListener(new o0OoO0oO0oOoO0O0oO(0));
        TextView textViewO0OoO0OoOoOo0oO0oO2 = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO();
        textViewO0OoO0OoOoOo0oO0oO2.setText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25161), new byte[]{119, 49, 84, -60}));
        final int i4 = 2;
        textViewO0OoO0OoOoOo0oO0oO2.setOnClickListener(new View.OnClickListener(oo0ooooo0o0oo0oo0o2) { // from class: com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.O0oOo0OoOo0o0o0o0o
            public final /* synthetic */ oO0OoOoO0o0Oo0Oo0o oOo0Oo0oO0Oo0O0Oo0;

            {
                this.oOo0Oo0oO0Oo0O0Oo0 = oo0ooooo0o0oo0oo0o2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i42 = i4;
                int i5 = 7;
                oO0OoOoO0o0Oo0Oo0o oo0ooooo0o0oo0oo0o3 = this.oOo0Oo0oO0Oo0O0Oo0;
                switch (i42) {
                    case 0:
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        List list = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o;
                        ArrayList arrayList = new ArrayList(com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o);
                        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4567, new byte[]{-31, -43, -36, 68, -27, 40, 34, -4, 55, -121, 36, -66, 62, 83});
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                        o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O.o0O0oO0O0oO0O0o0Oo(arrayList);
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.o0o0o0OoOo0o0oO0oO(o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O);
                        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(arrayList, strO0o0oO0o0O0O0OoOo0, i5));
                        break;
                    case 1:
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        break;
                    default:
                        ArrayList arrayList2 = oo0ooooo0o0oo0oo0o3.oOo0Oo0oO0Oo0O0Oo0;
                        String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31412, new byte[]{-119, 14, -109, -31, -128, -35, 110, -1, 76, 100, 94, 74, 74, -52});
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                        o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2.o0O0oO0O0oO0O0o0Oo(arrayList2);
                        com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0O0o0OoOo0oO0oO0o.o0o0o0OoOo0o0oO0oO(o0O0o0OoOo0oO0oO0oO0o0oOoOo0oOoO0o0O2);
                        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(arrayList2, strO0o0oO0o0O0O0OoOo02, i5));
                        oo0ooooo0o0oo0oo0o3.o0OoO0oO0oOoO0O0oO();
                        break;
                }
            }
        });
        textViewO0OoO0OoOoOo0oO0oO2.setOnFocusChangeListener(new o0OoO0oO0oOoO0O0oO(0));
        linearLayout3.addView(o0o0oOoOo0oOoO0o0O.O0oOo0OoOo0o0o0o0o(textViewO0OoO0OoOoOo0oO0oO, textViewO0OoO0OoOoOo0oO0oO2), new LinearLayout.LayoutParams(-1, -2));
        oo0ooooo0o0oo0oo0o2.O0o0oOoOo0oOoO0o0O = o0o0oOoOo0oOoO0o0O.o0o0o0OoOo0o0oO0oO(o0o0oOoOo0oOoO0o0O.oO0OoOoO0o0Oo0Oo0o(linearLayoutOoO0oOoO0O0Oo0oO0o, linearLayout, linearLayout3), new com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0OoO0o0Oo0o0o0OoO(i4, oo0ooooo0o0oo0oo0o2), false);
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        AlertDialog alertDialog = this.O0o0oOoOo0oOoO0o0O;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.O0o0oOoOo0oOoO0o0O.dismiss();
        }
        this.O0o0oOoOo0oOoO0o0O = null;
        WeakReference weakReference = oO0O0O0O0oOoO0O0Oo;
        if (weakReference == null || weakReference.get() != this) {
            return;
        }
        oO0O0O0O0oOoO0O0Oo = null;
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.O0OoO0OoOoOo0oO0oO;
            if (i >= arrayList.size()) {
                return;
            }
            View view = (View) arrayList.get(i);
            boolean z = i == this.O0O0o0OoOo0oO0oO0o;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            int i2 = z ? 34 : 26;
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.o0OoO0oO0oOoO0O0oO;
            int iOO0oO0oOo0oO0oO0Oo = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(i2);
            layoutParams.width = iOO0oO0oOo0oO0oO0Oo;
            layoutParams.height = iOO0oO0oOo0oO0oO0Oo;
            view.setLayoutParams(layoutParams);
            view.setBackground(o0o0oOoOo0oOoO0o0O.O0oOoO0O0Oo0OoOo0o(Integer.parseInt((String) this.oOo0Oo0oO0Oo0O0Oo0.get(i)) | (-16777216), 999));
            i++;
        }
    }
}

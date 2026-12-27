package com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO;

import android.app.Activity;
import android.app.AlertDialog;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.Bili;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0o0oOoOo0oOoO0o0O implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ String oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0o0oOoOo0oOoO0o0O(Bili bili, String str) {
        this.o0OoO0oO0oOoO0O0oO = 2;
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        int i2 = 2;
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                String str = this.oOo0Oo0oO0Oo0O0Oo0;
                try {
                    Activity activity = AwInit.getActivity();
                    if (activity != null && !activity.isFinishing()) {
                        AlertDialog alertDialog = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
                        if (alertDialog != null && alertDialog.isShowing()) {
                            alertDialog.dismiss();
                        }
                        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(activity, -14176672);
                        TextView textViewO0OoO0OoOoOo0oO0oO = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO();
                        textViewO0OoO0OoOoOo0oO0oO.setText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12072), new byte[]{-14, -81, 10, -49}));
                        textViewO0OoO0OoOoOo0oO0oO.setOnClickListener(new O0oOoOoO0O0O0O0o0O(str, i));
                        TextView textViewO0OoO0OoOoOo0oO0oO2 = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO();
                        textViewO0OoO0OoOoOo0oO0oO2.setText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28848), new byte[]{-100, 64, -120, -60}));
                        TextView textView = new TextView(activity);
                        textView.setText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19725), new byte[]{35, 71, -51, 100, -27, 58, -27, 74}));
                        TextView textView2 = new TextView(activity);
                        textView2.setText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16770), new byte[]{-50, 104, -17, 43, -16, -40, -37, 107, -35, -36, 42, 122, -39, 50, -55, -35, -57, -29, -15, 83, -17, 94, -27, 99}));
                        LinearLayout linearLayoutOoO0oOoO0O0Oo0oO0o = o0o0oOoOo0oOoO0o0O.OoO0oOoO0O0Oo0oO0o(textView, textView2, null);
                        LinearLayout linearLayout = new LinearLayout(activity);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(o0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2537), new byte[]{17, 45, -52, 111, 36, -120, -31, 82}), -12542209, new O0oOoOoO0O0O0O0o0O(str, 1)));
                        linearLayout.addView(o0o0oOoOo0oOoO0o0O.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3621), new byte[]{-37, 66, -92, -107, 97, -39, -90, 64}), -14176672, new com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0o0o0OoOo0o0oO0oO(i2)));
                        LinearLayout linearLayoutO0Oo0o0O0o0o0o0O0o = o0o0oOoOo0oOoO0o0O.o0Oo0o0O0o0o0o0O0o();
                        EditText editText = new EditText(activity);
                        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0 = new WeakReference(editText);
                        editText.setHint(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11341, new byte[]{53, -56, -48, -116, -2, -22, 88, 27, 17, -24, 98, -63, 77, -72}));
                        editText.setSingleLine(true);
                        editText.setTextSize(2, 15.0f);
                        editText.setPadding(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(12), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(12));
                        editText.setBackground(o0o0oOoOo0oOoO0o0O.o0OoOoOo0O0OoOoOo0(-1510657, 14, -2499101, -14176672));
                        editText.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));
                        String strOoO0O0OoOo0oOoO0Oo = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(str);
                        if (!TextUtils.isEmpty(strOoO0O0OoOo0oOoO0Oo)) {
                            editText.setText(strOoO0O0OoOo0oOoO0Oo);
                        }
                        linearLayoutO0Oo0o0O0o0o0o0O0o.addView(editText, new LinearLayout.LayoutParams(-1, -2));
                        linearLayout.addView(linearLayoutO0Oo0o0O0o0o0o0O0o, new LinearLayout.LayoutParams(-1, -2));
                        com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0OO0OoOoO0o0Oo0Oo0o = o0o0oOoOo0oOoO0o0O.oO0OoOoO0o0Oo0Oo0o(linearLayoutOoO0oOoO0O0Oo0oO0o, linearLayout, o0o0oOoOo0oOoO0o0O.O0oOo0OoOo0o0o0o0o(textViewO0OoO0OoOoOo0oO0oO, textViewO0OoO0OoOoOo0oO0oO2));
                        textViewO0OoO0OoOoOo0oO0oO2.setOnClickListener(new com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0O0oO0O0oO0O0o0Oo(editText, str, 5));
                        AlertDialog alertDialogO0o0o0OoOo0o0oO0oO = o0o0oOoOo0oOoO0o0O.o0o0o0OoOo0o0oO0oO(ooo0oo0oo0oo0o0oo0OO0OoOoO0o0Oo0Oo0o, new o0o0o0oOoO0oOo0OoO(0), true);
                        alertDialogO0o0o0OoOo0o0oO0oO.setCanceledOnTouchOutside(true);
                        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO = alertDialogO0o0o0OoOo0o0oO0oO;
                        break;
                    }
                } catch (Throwable th) {
                    com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(th.getMessage() == null ? com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15991, new byte[]{-116, -31, -87, 78, -79, -119, -116, -37, -118, -19, 94, -8}) : th.getMessage());
                    return;
                }
                break;
            case 1:
                String str2 = this.oOo0Oo0oO0Oo0O0Oo0;
                EditText editText2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0 == null ? null : (EditText) com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOo0Oo0oO0Oo0O0Oo0.get();
                if (editText2 != null) {
                    editText2.setText(str2.trim());
                    break;
                }
                break;
            case 2:
                String str3 = this.oOo0Oo0oO0Oo0O0Oo0;
                if (!Bili.oO0o0O0O0o0o0oOo0o.isEmpty()) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25648), new byte[]{-35, 12, -35, 36, -35, 8, -35, 15, -35, 26, -35, 9, -35, 15, -35, 36, -35, 15, -35, 8}), String.valueOf(System.currentTimeMillis() / 1000));
                        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3720, new byte[]{-22, 8, 117, 96, 58, -14, -99, 38, -50, -61}), Bili.oO0o0O0O0o0o0oOo0o);
                        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25083, new byte[]{-82, -34, -41, 11, -21, -53, 117, -68, 58, -114}), str3);
                        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31501, new byte[]{85, -65, -86, -69, 85, 22, -86, -51}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29095, new byte[]{60, -91}));
                        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4810), new byte[]{90, 52, -83, 126, 86, -30, 43, 45, -107, -59, 74, -66, 37, 29, -110, -35, 73, 55, -92, -56}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30563), new byte[]{78, 111}));
                        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27912, new byte[]{100, 57, 100, 17, 100, 62, 100, 34, 100, 47, 100, 55, 100, 43, 100, 42, 100, 17, 100, 58, 100, 39, 100, 35, 100, 43}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1891), new byte[]{123, -77}));
                        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3780, new byte[]{-97, 50, -97, 26, -97, 55, -97, 32, -97, 36, -97, 41, -97, 26, -97, 53, -97, 41, -97, 36, -97, 60, -97, 32, -97, 33, -97, 26, -97, 49, -97, 44, -97, 40, -97, 32}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8339), new byte[]{-29, 127}));
                        linkedHashMap.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16335), new byte[]{-53, -102, 101, -87, 50, -115, -103, 20, 76, -38, -90, 58, -45, 64, 105, -56, 52, -81, 26, 16, -115, 64, -58, -8, 99, 56, 49, -49, 24, -68, -116, 7}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30490), new byte[]{-94, 89}));
                        linkedHashMap.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23420), new byte[]{74, 38, 74, 14, 74, 61, 74, 48, 74, 34, 74, 37, 74, 14, 74, 33, 74, 61, 74, 48, 74, 40, 74, 14, 74, 33, 74, 35, 74, 62, 74, 54, 74, 35, 74, 52, 74, 34, 74, 34, 74, 14, 74, 37, 74, 56, 74, 60, 74, 52}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16894, new byte[]{-92, -47}));
                        linkedHashMap.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 20121, new byte[]{127, -96, 127, -77, 127, -73, 127, -117, 127, -65, 127, -67, 127, -78, 127, -79, 127, -85, 127, -73, 127, -78, 127, -78}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8357), new byte[]{-107, 7, -107, 4, -107, 5, -107, 0, -107, 10, -107, 4, -107, 3}));
                        Map<String, String> header = Bili.getHeader();
                        header.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26467), new byte[]{75, -96, 37, -98, 18, -106, 9, 8, -124, -37, -62, 49, -31, 91, 112, -70, 56, 31, 28, 92, -114, 98, 71, 108}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23815, new byte[]{74, 64, 74, 81, 74, 81, 74, 77, 74, 72, 74, 66, 74, 64, 74, 85, 74, 72, 74, 78, 74, 79, 74, 14, 74, 89, 74, 12, 74, 86, 74, 86, 74, 86, 74, 12, 74, 71, 74, 78, 74, 83, 74, 76, 74, 12, 74, 84, 74, 83, 74, 77, 74, 68, 74, 79, 74, 66, 74, 78, 74, 69, 74, 68, 74, 69}));
                        byte[] bArr = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0oOo0oOo0O0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4247), new byte[]{-63, 12, -63, 17, -63, 18, -63, 23, -63, 19, -63, 91, -63, 77, -63, 76, -63, 13, -63, 29, -63, 7, -63, 65, -63, 10, -63, 0, -63, 6, -63, 2, -63, 22, -63, 28, -63, 26, -63, 30, -63, 94, -63, 18, -63, 29, -63, 30, -63, 83, -63, 5, -63, 81, -63, 28, -63, 20, -63, 16, -63, 25, -63, 16, -63, 105, -63, 44, -63, 40, -63, 51, -63, 37, -63, 51, -63, 36, -63, 34, -63, 47, -63, 40, -63, 97, -63, 56, -63, 45, -63, 43, -63, 101, -63, 35, -63, 49, -63, 52, -63, 36, -63, 35, -63, 50, -63, 52, -63, 51, -63, 39, -63, 99}).concat(Bili.o0o0oO0o0O0O0OoOo0.o0OoO0oO0oOoO0O0oO(linkedHashMap)), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18483, new byte[]{55, 94, 55, 86, 55, 91, 55, 2}) + str3, header).O0OoO0OoOoOo0oO0oO;
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22754), new byte[]{125, -4}).equals(new JSONObject(new String(bArr, StandardCharsets.UTF_8)).optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5943, new byte[]{-39, -44, -20, -71, 118, 29, -69, 68, -35, -6, 110, -86, -73, 3})))) {
                            SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21950, new byte[]{-95, 118, 117, -110, 115, -11, -89, -32, -43, -40}) + str3);
                            break;
                        } else {
                            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12083, new byte[]{-37, 65, 15, -92, 50, -31, 2, 110, -81, -21}) + str3);
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                String str4 = this.oOo0Oo0oO0Oo0O0Oo0;
                try {
                    com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
                    com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
                    com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(str4, true);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 4:
                String str5 = this.oOo0Oo0oO0Oo0O0Oo0;
                SpiderDebug.log(str5.concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2856), new byte[]{-72, -112, -72, -122, -72, -109, -72, -107, -72, -119, -72, -107, -72, -127, -72, -59, -72, -99, -72, -124, -72, -102, -72, -126, -72, -117, -72, -99, -72, -52, -72, -98, -72, -122, -72, -110, -72, -126, -72, -123})));
                com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0o0o0oOoO0oOo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo();
                SpiderDebug.log(str5.concat(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2970), new byte[]{-122, -128, -61, 28, -31, -49, -16, -86, 120, 0, 60, 69, -98, 126, 79, 45, -89, -15, -45, -84, -23, -109, 116, -101, -70, 29, 93, 78, -82, -66, 87, 61, -85, -62, -43, -89, -22, -100, -11, 6, 122, -44, 61, 56, -98, -54})));
                break;
            case 5:
                String str6 = this.oOo0Oo0oO0Oo0O0Oo0;
                com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO.setText(str6);
                ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).O0OoOoO0OoO0o0O0Oo(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0O0O0O0oOoO0O0Oo(str6));
                break;
            default:
                String str7 = this.oOo0Oo0oO0Oo0O0Oo0;
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO;
                if (!TextUtils.isEmpty(str7)) {
                    Toast toast = (Toast) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO;
                    if (toast != null) {
                        toast.cancel();
                    }
                    Toast toastMakeText = Toast.makeText(AwInit.context(), str7, 1);
                    o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO = toastMakeText;
                    toastMakeText.show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ O0o0oOoOo0oOoO0o0O(String str, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }
}

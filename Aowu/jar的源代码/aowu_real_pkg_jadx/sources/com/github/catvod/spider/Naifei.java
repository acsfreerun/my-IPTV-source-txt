package com.github.catvod.spider;

import android.content.Context;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Naifei extends Spider {
    public static int oO0o0O0O0o0o0oOo0o = 681859460;
    public String O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8103), new byte[]{-82, 34, -82, 63, -82, 60, -82, 57, -82, 116, -82, 96, -82, 99, -82, 126, -82, 122, -82, 109, -82, 121, -82, 115, -82, 104, -82, 127, -82, 106, -82, 116, -82, 109, -82, 97, -82, 96, -82, 97, -82, 104, -82, 109});
    public String O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8284, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(392, "꺦꺢꺢꺩꺢꺁꺪꺥꺩꺌꺀꺚꺃꺀꺂꺬껒꺜껛꺩꺪꺺꺮꺭꺪꺪꺤꺨꺪꺺껓꺪꺦꺢꺢꺩꺨꺌꺠꺨꺪꺺꺮꺪껞꺼껞꺯껒껚꺇꺨꺙꺇꺜껀꺹꺽꺥꺪껞꺅껓꺂꺹껝꺮꺏꺿꺂꺦꺊꺹껙꺃꺸꺼꺛꺟꺠꺻꺧꺣꺭껄꺨꺻꺇껀꺡꺈꺲꺮껙꺬꺡꺙꺱꺞꺍꺥꺹꺘꺢껜꺡꺥꺇꺉꺳꺢꺧껝꺚꺯꺾꺈꺂꺼꺉꺈껄꺡꺹껞꺨꺂꺡꺪꺪꺃꺇꺥꺡껟꺉꺇꺞껟꺂꺘껀꺂껟꺅꺠꺿껀꺿꺊꺈껒껚꺩꺁꺘꺒꺭꺽꺾꺄꺳꺭껚꺉꺏껚꺄꺤껛꺬꺜껚꺱꺎꺨꺞꺜꺝꺹껞꺓꺂꺨꺥꺟꺀꺺꺼껜꺇꺾껛꺝꺺꺀꺝꺁꺈꺌꺃꺸껓꺡꺝꺨껓꺇꺓꺙꺞꺣꺇꺾꺽껄꺉꺸껜꺍껛꺙꺮꺲꺦꺉꺺껝꺊껀꺥꺯꺭꺻꺡껓꺣꺠껛꺣꺽꺟껓꺙꺦꺤꺞꺦꺝꺑꺳껀꺌꺊꺇꺓꺠껟께꺽껞꺸꺼꺺꺓꺅꺙꺍꺪꺬꺅꺉껛꺧꺯꺢꺒꺜꺣꺲꺇꺏껄꺌꺁꺄꺙꺄꺀꺣꺟꺝꺢껓꺯꺳꺏껛꺣꺺껜꺛꺢꺠꺼꺯꺩꺒꺉꺤꺃꺒꺪꺅꺬꺈꺬꺏꺭꺦꺧꺂꺮꺠꺅꺭껛꺇꺻꺢꺚꺸꺄껄꺜꺧꺙꺅꺯꺦껜껄꺩꺪꺛껛껞꺧껀꺂꺒껚꺀껛꺇꺽껀꺪꺽께꺢껀꺜꺆꺒꺬껙꺺꺌꺃꺠꺦꺱꺎껝꺧꺳꺠껓꺍꺾꺹꺲꺑꺍꺺꺢꺯꺪꺺꺪꺩"));
    public String O0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8323), new byte[0]);
    public byte[] o0o0o0oOoO0oOo0OoO = null;
    public byte[] O0O0o0OoOo0oO0oO0o = null;

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6680), new byte[]{-128, 69, 64, 96, 32, 108, 16, 101}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26207, new byte[]{9, 29, -124, -52, -62, 58, -31, 78}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14192, new byte[]{-97, -22, 94, 106})));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12067, new byte[]{106, -41, 106, -54, 106, -51, 106, -33}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-388), new byte[]{-32, 101, -32, 121, -32, 125, -32, 110}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25811), new byte[]{-85, 80, -19, -12})));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27489, new byte[]{49, -102, -104, -114, -52, 11, -26, 88, 115, 65, 57, -26, -100, -93}), str);
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3809), new byte[]{-3, 56, 126, -54, -65, 32, 95, -35}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30632), new byte[]{6, -30, -125, 39, -63, -42, 96, -90}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19303), new byte[]{62, -51, -55, 86})));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13064), new byte[]{-64, -62, -64, -46, -64, -41, -64, -44}), str2);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10891), new byte[]{-39, 32, -39, 47, -39, 34, -39, 48, -39, 48}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32723, new byte[]{-38, -100, -38, -110, -38, -100, -38, -113, -38, -120}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28138), new byte[]{19, -119, -46, 8})));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-115, 28, 70, -8, 35, 60, 17, -49, 8, -3, -124, 25, -62, 92, 97, 106, -80, -94, -40, 55, -20, 74, 118, 123, -69, 97, -35, -27, -18, -78, 119, 17, 59, -47, -99, -88, -50, -123, -25, 88, 115, -46, -71, -77, -36, -118, -18, 18, -9, 67, -5, -78, -3, -70, 126, -98, -65, 3, 95, -36, -81, -102, 87, -121, -85, -101, -43, -113, -22, -104, 117, 12, -70, -23, 93, 48, -82, -53, 87, 27, 43, -62, -107, -90, 74, -98}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3601), sb), oOo0Oo0oO0Oo0O0Oo0(), map2).o0OoO0oO0oOoO0O0oO()).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5860), new byte[]{55, 32, 55, 55, 55, 49, 55, 61, 55, 63, 55, 63, 55, 55, 55, 60, 55, 54, 55, 13, 55, 62, 55, 59, 55, 33, 55, 38}))));
    }

    public String detailContent(List<String> list) throws JSONException {
        int i;
        int i2;
        HashMap map = new HashMap();
        int i3 = 0;
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21766), new byte[]{-94, 10, -94, 18, -94, 26, -94, 32, -94, 17, -94, 29}), list.get(0));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-23, -24, 116, -126, 58, 1, 29, 81, 14, -78, 7, 62, 3, -49, -127, -93, -64, -58, -32, 5, 112, 83, 56, 119, -100, 103, 78, 102, 39, 115, -109, -15, -55, -95, 100, -112, -78, 25, -39, 22, 108, -11, 54, 32, 27, 67, -115, -10, -58, -79, 99, 75, 49, -60, -104, -74, 76, 8, -90, 114, 83, 126, 41, -7, -108, -89, -54, 10, 101, 93, 50, -50, -103, 121}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2552), sb), oOo0Oo0oO0Oo0O0Oo0(), map).o0OoO0oO0oOoO0O0oO());
        int i4 = 6;
        JSONObject jSONObject = jSONObjectO0OoO0oO0oOoO0O0oO.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12183), new byte[]{-28, 35, -28, 58, -28, 49}));
        String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17515), new byte[]{119, 8, 119, 17, 119, 26, 119, 33, 119, 10, 119, 31, 119, 25}));
        String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27888, new byte[]{35, 87, 17, -1, 8, -84, -124, 59, 66, 81, -95, 117, 80, -19, 40, 53, -108, 80}));
        int i5 = 8;
        if (oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(strOptString) || oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(strOptString2)) {
            return O0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21044), new byte[]{-84, -92, -91, -112, -82, -93, -66, 76}));
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0ooOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.oO0o0O0O0o0o0oOo0o(jSONObject.toString());
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new oOoO0O0O0o0oOoOoO0(0);
        JSONArray jSONArray = jSONObjectO0OoO0oO0oOoO0O0oO.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16148), new byte[]{-28, -56, -28, -48, -28, -40, -28, -30, -28, -54, -28, -41, -28, -39, -28, -64, -28, -23, -28, -37, -28, -35, -28, -58, -28, -58}));
        int i6 = 0;
        while (i6 < jSONArray.length()) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
            JSONObject jSONObject3 = jSONObject2.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15058), new byte[]{-42, 23, -21, 95, 117, -8, 58, -75, 29, 3, 14, -63, 7, 6, 3, -59, -127, -72, -64, -115, -32, 26}));
            byte[] bArr = new byte[i5];
            // fill-array-data instruction
            bArr[0] = -14;
            bArr[1] = -12;
            bArr[2] = -14;
            bArr[3] = -13;
            bArr[4] = -14;
            bArr[5] = -19;
            bArr[6] = -14;
            bArr[7] = -14;
            JSONArray jSONArray2 = jSONObject2.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28610, bArr));
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            while (i7 < jSONArray2.length()) {
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i7);
                JSONObject jSONObject5 = new JSONObject();
                byte[] bArr2 = new byte[i4];
                // fill-array-data instruction
                bArr2[0] = -50;
                bArr2[1] = -123;
                bArr2[2] = -50;
                bArr2[3] = -126;
                bArr2[4] = -50;
                bArr2[5] = -100;
                String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 874, bArr2);
                byte[] bArr3 = new byte[i4];
                // fill-array-data instruction
                bArr3[0] = -72;
                bArr3[1] = -61;
                bArr3[2] = -72;
                bArr3[3] = -60;
                bArr3[4] = -72;
                bArr3[5] = -38;
                jSONObject5.put(strOO0o0o0O0O0oOoOo0o, jSONObject4.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12616, bArr3)));
                jSONObject5.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6515, new byte[]{-26, -85, -26, -78, -26, -71, -26, -126, -26, -76, -26, -71}), list.get(i3));
                jSONObject5.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22100), new byte[]{23, 19, 23, 2, 23, 17, 23, 16, 23, 6, 23, 60, 23, 2, 23, 19, 23, 10}), jSONObject3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19972, new byte[]{70, 9, -93, 93, -47, -20, 104, -68, -76, 2})));
                jSONObject5.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11647, new byte[]{-54, -55, -54, -40, -54, -53, -54, -54, -54, -36, -54, -26, -54, -51, -54, -64, -54, -55, -54, -36}), jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9518), new byte[]{-126, -60, -126, -39, -126, -41, -126, -50, -126, -43, -126, -61, -126, -19, -126, -61, -126, -35, -126, -49, -126, -51, -126, -38, -126, -25, -126, -51, -126, -61, -126, -53, -126, -63})));
                o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
                o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = jSONObject4.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32042), new byte[]{-46, 110, -46, 96, -46, 111, -46, 102}));
                o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(jSONObject5.toString().getBytes(StandardCharsets.UTF_8));
                arrayList.add(o0o0oo0o0o0o0oooo0);
                i7++;
                oO0o0O0O0o0o0oOo0o = 2;
                if ((13 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                    int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1023505160);
                    if (iO0O0oO0O0oO0O0o0Oo == -1023505160) {
                        i = oO0o0O0O0o0o0oOo0o + 174;
                    } else if (iO0O0oO0O0oO0O0o0Oo == -983005222) {
                        i = oO0o0O0O0o0o0oOo0o + 206;
                    } else if (iO0O0oO0O0oO0O0o0Oo != 799528455) {
                        i2 = (oO0o0O0O0o0o0oOo0o + 10) & (-2);
                        oO0o0O0O0o0o0oOo0o = i2;
                    } else {
                        i = oO0o0O0O0o0o0oOo0o + 76;
                    }
                    i2 = i & (-2);
                    oO0o0O0O0o0o0oOo0o = i2;
                }
                i3 = 0;
                i4 = 6;
            }
            oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(jSONObject3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18950), new byte[]{-67, 49, -67, 43, -67, 47, -67, 54})), arrayList);
            i6++;
            i3 = 0;
            i4 = 6;
            i5 = 8;
        }
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
        oo0o0o0o0oooo0o0ooOO0o0O0O0o0o0oOo0o.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0ooOO0o0O0O0o0o0oOo0o.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0ooOO0o0O0O0o0o0oOo0o);
    }

    public String homeContent(boolean z) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        String str = null;
        JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{12, -77, 12, -3, 12, -20, 12, -11, 12, -78, 12, -20, 12, -12, 12, -20, 12, -77, 12, -19, 12, -11, 12, -10, 12, -11, 12, -3, 12, -20, 12, -20, 12, -3, 12, -20, 12, -11, 12, -78, 12, -11, 12, -14, 12, -8, 12, -7, 12, -28, 12, -77, 12, -11, 12, -14, 12, -11, 12, -24, 12, -54, 12, -88}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14191), sb), null, oOo0Oo0oO0Oo0O0Oo0()));
        int i5 = 18;
        JSONArray jSONArray = jSONObjectO0OoO0oO0oOoO0O0oO.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18575), new byte[]{48, 78, 24, 100, -116, 126, 70, 98, 35, 92, -111, -19, -56, -87, 100, 19, -78, 68}));
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i6 = 0;
        while (i6 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i6);
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25965), new byte[]{64, 1, 64, 13, 64, 7, 64, 19, 64, 46, 64, 25, 64, 23}));
            byte[] bArr = new byte[i5];
            // fill-array-data instruction
            bArr[0] = -38;
            bArr[1] = 20;
            bArr[2] = -19;
            bArr[3] = 73;
            bArr[4] = -10;
            bArr[5] = -24;
            bArr[6] = -5;
            bArr[7] = 41;
            bArr[8] = 125;
            bArr[9] = -7;
            bArr[10] = 62;
            bArr[11] = -67;
            bArr[12] = -97;
            bArr[13] = 8;
            bArr[14] = -49;
            bArr[15] = -39;
            bArr[16] = 103;
            bArr[17] = -65;
            String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2235, bArr));
            if (!strOptString.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18256, new byte[]{-28, 61}))) {
                int i7 = 4;
                if (!strOptString2.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14746), new byte[]{-89, 81, 102, -48}))) {
                    if (strOptString2.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19681), new byte[]{42, -3, 74, -87}))) {
                        oO0o0O0O0o0o0oOo0o = i5;
                        if ((25 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                            switch ((-207448) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                                case -207448:
                                    i4 = oO0o0O0O0o0o0oOo0o + 10;
                                    break;
                                case 833749341:
                                    i4 = oO0o0O0O0o0o0oOo0o + 64;
                                    break;
                                case 959388010:
                                    i4 = ((oO0o0O0O0o0o0oOo0o + 228) & (-2)) + 160;
                                    break;
                                case 1192944456:
                                    i4 = ((oO0o0O0O0o0o0oOo0o + 72) & (-2)) + 214;
                                    break;
                                case 1382685567:
                                    i4 = ((oO0o0O0O0o0o0oOo0o + 206) & (-2)) + 38;
                                    break;
                                default:
                                    i4 = oO0o0O0O0o0o0oOo0o + 148;
                                    break;
                            }
                            oO0o0O0O0o0o0oOo0o = i4 & (-2);
                        }
                    } else {
                        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOptString, strOptString2, str));
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13808), new byte[]{12, 126, 12, 113, 12, 116, 12, 108, 12, 125, 12, 106, 12, 71, 12, 108, 12, 97, 12, 104, 12, 125, 12, 71, 12, 116, 12, 113, 12, 107, 12, 108}));
                        if (jSONArrayOptJSONArray != null) {
                            if (jSONArrayOptJSONArray.length() == 0) {
                                int i8 = oO0o0O0O0o0o0oOo0o;
                                if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i8, 126, 7, 1, i8) == 0) {
                                    switch ((-1813802477) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                                        case -1813802477:
                                            i3 = oO0o0O0O0o0o0oOo0o + 148;
                                            break;
                                        case -1556223194:
                                            i3 = oO0o0O0O0o0o0oOo0o + 40;
                                            break;
                                        case -1119503461:
                                            i3 = oO0o0O0O0o0o0oOo0o + 22;
                                            break;
                                        case 4912361:
                                            i3 = oO0o0O0O0o0o0oOo0o + 92;
                                            break;
                                        case 1016118253:
                                            i3 = ((oO0o0O0O0o0o0oOo0o + 14) & (-2)) + 90;
                                            break;
                                        default:
                                            i3 = oO0o0O0O0o0o0oOo0o + 138;
                                            break;
                                    }
                                    oO0o0O0O0o0o0oOo0o = i3 & (-2);
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                int i9 = 0;
                                while (i9 < jSONArrayOptJSONArray.length()) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i9);
                                    String strOptString3 = jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13600, new byte[]{118, -9, 118, -7, 118, -10, 118, -1}));
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24653, new byte[]{24, 31, 12, 80, -122, 111, 67, 122}));
                                    ArrayList arrayList3 = new ArrayList();
                                    if (jSONArrayOptJSONArray2 != null) {
                                        int i10 = 0;
                                        while (i10 < jSONArrayOptJSONArray2.length()) {
                                            String string = jSONArrayOptJSONArray2.getString(i10);
                                            if (!string.isEmpty() && !oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(string)) {
                                                byte[] bArr2 = new byte[i7];
                                                // fill-array-data instruction
                                                bArr2[0] = 59;
                                                bArr2[1] = -72;
                                                bArr2[2] = -91;
                                                bArr2[3] = -128;
                                                if (!string.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7166), bArr2))) {
                                                    arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(string));
                                                } else if ((((oO0o0O0O0o0o0oOo0o + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                                                    int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 679416243;
                                                    oO0o0O0O0o0o0oOo0o = (iO0o0o0oOoO0oOo0OoO != 679416243 ? iO0o0o0oOoO0oOo0OoO != 1199069118 ? iO0o0o0oOoO0oOo0OoO != 1865212834 ? oO0o0O0O0o0o0oOo0o + 108 : ((oO0o0O0O0o0o0oOo0o + 62) & (-2)) + 208 : ((oO0o0O0O0o0o0oOo0o + 26) & (-2)) + 60 : oO0o0O0O0o0o0oOo0o + 42) & (-2);
                                                }
                                            }
                                            i10++;
                                            if ((oO0o0O0O0o0o0oOo0o + 1) % 2 == 0) {
                                                switch ((-1945366062) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                                                    case -1945366062:
                                                        i = oO0o0O0O0o0o0oOo0o + 118;
                                                        break;
                                                    case -1187759257:
                                                        i = oO0o0O0O0o0o0oOo0o + 114;
                                                        break;
                                                    case -1096165380:
                                                        i = oO0o0O0O0o0o0oOo0o + 134;
                                                        break;
                                                    case -487822230:
                                                        i = ((oO0o0O0O0o0o0oOo0o + 74) & (-2)) + 212;
                                                        break;
                                                    case 354076105:
                                                        i = ((oO0o0O0O0o0o0oOo0o + 92) & (-2)) + 158;
                                                        break;
                                                    default:
                                                        i = oO0o0O0O0o0o0oOo0o + 64;
                                                        break;
                                                }
                                                oO0o0O0O0o0o0oOo0o = i & (-2);
                                            }
                                            i7 = 4;
                                        }
                                        arrayList2.add(new O0o0oOoOo0oOoO0o0O(strOptString3, arrayList3));
                                    } else if ((oO0o0O0O0o0o0oOo0o + 1) % 2 == 0) {
                                        switch ((-2010556406) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                                            case -2010556406:
                                                i2 = oO0o0O0O0o0o0oOo0o + 236;
                                                break;
                                            case -1294994634:
                                                i2 = ((oO0o0O0O0o0o0oOo0o + 80) & (-2)) + 214;
                                                break;
                                            case -537222532:
                                                i2 = oO0o0O0O0o0o0oOo0o + 178;
                                                break;
                                            case 79823063:
                                                i2 = ((oO0o0O0O0o0o0oOo0o + 172) & (-2)) + 120;
                                                break;
                                            default:
                                                i2 = oO0o0O0O0o0o0oOo0o + 134;
                                                break;
                                        }
                                        oO0o0O0O0o0o0oOo0o = i2 & (-2);
                                    }
                                    i9++;
                                    int i11 = oO0o0O0O0o0o0oOo0o;
                                    if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i11, 68, 7, 1, i11) == 0) {
                                        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-972915000);
                                        oO0o0O0O0o0o0oOo0o = (iOOoO0O0O0o0oOoOoO0 != -1851322319 ? iOOoO0O0O0o0oOoOoO0 != -972915000 ? iOOoO0O0O0o0oOoOoO0 != 1342469702 ? oO0o0O0O0o0o0oOo0o + 236 : ((oO0o0O0O0o0o0oOo0o + 90) & (-2)) + 230 : oO0o0O0O0o0o0oOo0o + 62 : oO0o0O0O0o0o0oOo0o + 158) & (-2);
                                    }
                                    i7 = 4;
                                }
                                if (!arrayList2.isEmpty()) {
                                    linkedHashMap.put(strOptString, arrayList2);
                                }
                            }
                        }
                    }
                }
            }
            i6++;
            i5 = 18;
            str = null;
        }
        return O0oOoOoO0O0O0O0o0O.o0Oo0o0O0o0o0o0O0o(arrayList, com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(jSONObjectO0OoO0oO0oOoO0O0oO.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22950), new byte[]{-18, -90, -18, -91, -18, -77, -18, -93, -18, -90, -18, -81, -18, -79, -18, -69, -18, -110, -18, -96, -18, -82, -18, -84, -18, -84, -18, -92, -18, -72})).getJSONObject(0).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14903), new byte[]{-79, -78, -79, -65, -79, -68, -79, -69, -79, -78, -79, -127, -79, -78, -79, -73, -79, -83, -79, -86})).getJSONObject(1).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18928), new byte[]{106, -39, 106, -63, 106, -55, 106, -13, 106, -57, 106, -61, 106, -38, 106, -36}))), linkedHashMap);
    }

    public void init(Context context, String str) throws JSONException {
        int i;
        int i2;
        switch ((-706906872) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -1973825531:
                i = ((oO0o0O0O0o0o0oOo0o + 4) & (-2)) + 250;
                break;
            case -1285856795:
                i = oO0o0O0O0o0o0oOo0o + 220;
                break;
            case -859044048:
                i = oO0o0O0O0o0o0oOo0o + 100;
                break;
            case -706906872:
                i = oO0o0O0O0o0o0oOo0o + 170;
                break;
            case 1846389063:
                i = ((oO0o0O0O0o0o0oOo0o + 68) & (-2)) + 58;
                break;
            default:
                i = oO0o0O0O0o0o0oOo0o + 194;
                break;
        }
        oO0o0O0O0o0o0oOo0o = i & (-2);
        super.init(context, str);
        switch ((-477977462) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1493630441:
                i2 = ((oO0o0O0O0o0o0oOo0o + 188) & (-2)) + 234;
                break;
            case -626891074:
                i2 = oO0o0O0O0o0o0oOo0o + 168;
                break;
            case -477977462:
                i2 = oO0o0O0O0o0o0oOo0o + 174;
                break;
            case 1878822034:
                i2 = oO0o0O0O0o0o0oOo0o + 188;
                break;
            default:
                i2 = oO0o0O0O0o0o0oOo0o + 40;
                break;
        }
        oO0o0O0O0o0o0oOo0o = i2 & (-2);
        try {
            int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-848170960);
            if (iO0o0oOoOo0oOoO0o0O == -848170960) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 182) & (-2);
            } else if (iO0o0oOoOo0oOoO0o0O != -567664680) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 236) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 62) & (-2);
            }
            byte[] bArr = {-69, -64, -69, -35, -69, -34, -69, -37, -69, -33, -69, -105, -69, -127, -69, -128, -69, -50, -69, -57, -69, -59, -69, -64, -69, -48, -69, -45, -69, -120, -69, -56, -69, -53, -69, -54, -69, -105, -69, -40, -69, -46, -69, -112, -69, -42, -69, -48, -69, -34, -69, -42, -69, -39, -69, -36, -69, -38, -69, -46, -69, -104, -69, -42, -69, -28, -69, -32, -69, -13, -69, -2, -69, -30, -69, -18, -69, -3, -69, -95, -69, -29, -69, -18, -69, -17, -69, -84, -69, -25, -69, -22, -69, -24, -69, -31, -69, -15, -69, -2, -69, -76, -69, -17, -69, -28, -69, -23};
            int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5719;
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-938738492);
            if (iOOoO0O0O0o0oOoOoO0 == -938738492) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 172) & (-2);
            } else if (iOOoO0O0O0o0oOoOoO0 != 1364708160) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 12) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 86) & (-2)) + 2) & (-2);
            }
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0o0oOoOo0oOoO0o0O2, bArr);
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1137911365)) {
                case -1137911365:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 196) & (-2);
                    break;
                case -681365201:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 82) & (-2)) + 108) & (-2);
                    break;
                case 1053492800:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 208) & (-2);
                    break;
                case 1755224818:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 72) & (-2);
                    break;
                case 2067359576:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 86) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 104) & (-2);
                    break;
            }
            String strOo0Oo0o0oOoO0O0o0o = O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strO0o0oO0o0O0O0OoOo0, null, null);
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 958285667) {
                case -1902171492:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 36) & (-2);
                    break;
                case -1416160600:
                case 958285667:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 196) & (-2);
                    break;
                case 1319404981:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 160) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 86) & (-2);
                    break;
            }
            String strTrim = strOo0Oo0o0oOoO0O0o0o.trim();
            byte[] bArr2 = {-4, 95};
            int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1441684730;
            if (iO0o0o0oOoO0oOo0OoO == -1135962647) {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 170) & (-2)) + 4) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO == -177417995) {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 222) & (-2)) + 204) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO != 1441684730) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 204) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 30) & (-2);
            }
            int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10220;
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-118537430);
            if (iO0Oo0o0O0o0o0o0O0o == -118537430) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 70) & (-2);
            } else if (iO0Oo0o0O0o0o0o0O0o == 692190895) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 60) & (-2);
            } else if (iO0Oo0o0O0o0o0o0O0o != 1435756804) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 146) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 196) & (-2);
            }
            if (strTrim.endsWith(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0o0o0oOoO0oOo0OoO2, bArr2))) {
                switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-952406127)) {
                    case -952406127:
                        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 46) & (-2);
                        break;
                    case 1068098756:
                        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 162) & (-2);
                        break;
                    case 1402721492:
                        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 42) & (-2);
                        break;
                    case 2062917100:
                        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 172) & (-2);
                        break;
                    default:
                        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 2) & (-2);
                        break;
                }
                int length = strTrim.length() - 1;
                switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1913855856) {
                    case -227878961:
                        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 4) & (-2)) + 158) & (-2);
                        break;
                    case 627882311:
                        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 86) & (-2)) + 66) & (-2);
                        break;
                    case 875766455:
                        oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 10) & (-2)) + 214) & (-2);
                        break;
                    case 1913855856:
                        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 214) & (-2);
                        break;
                    case 2113173247:
                        oO0o0O0O0o0o0oOo0o = ((oO0o0O0O0o0o0oOo0o & (-2)) + 210) & (-2);
                        break;
                    default:
                        oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 24) & (-2);
                        break;
                }
                strTrim = strTrim.substring(0, length);
            }
            this.O0OoO0OoOoOo0oO0oO = strTrim;
        } catch (Exception unused) {
        }
        try {
            StringBuilder sb = new StringBuilder();
            String str2 = this.O0OoO0OoOoOo0oO0oO;
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1922546478)) {
                case -1922546478:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 244) & (-2);
                    break;
                case -1802177333:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 174) & (-2)) + 198) & (-2);
                    break;
                case 86720127:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 198) & (-2)) + 206) & (-2);
                    break;
                case 393842685:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 206) & (-2);
                    break;
                case 687711506:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 56) & (-2)) + 252) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 172) & (-2);
                    break;
            }
            sb.append(str2);
            String strO0o0oO0o0O0O0OoOo02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10022), new byte[]{-112, -105, -112, -40, -112, -54, -112, -46, -112, -110, -112, -51, -112, -42, -112, -49, -112, -97, -112, -98, -112, -61, -112, -38, -112, -34, -112, -36, -112, -41, -112, -57, -112, -40, -112, -56, -112, -38, -112, -62, -112, -126, -112, -60, -112, -64, -112, -53, -112, -59, -112, -39, -112, -115, -112, -60, -112, -63, -112, -47, -112, -10, -112, -46, -112, -6, -112, -11, -112, -13, -112, -8, -112, -41, -112, -8, -112, -25});
            switch (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 204601571) {
                case -1519369089:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 32) & (-2);
                    break;
                case 204601571:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 134) & (-2);
                    break;
                case 232338434:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 86) & (-2)) + 244) & (-2);
                    break;
                case 396911277:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 226) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 126) & (-2);
                    break;
            }
            sb.append(strO0o0oO0o0O0O0OoOo02);
            switch (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1683225529)) {
                case -1683225529:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 68) & (-2);
                    break;
                case -1025088781:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 120) & (-2);
                    break;
                case -20387753:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 32) & (-2)) + 114) & (-2);
                    break;
                case 944063260:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 86) & (-2);
                    break;
                case 1351883681:
                    oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 80) & (-2)) + 242) & (-2);
                    break;
                default:
                    oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 34) & (-2);
                    break;
            }
            JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(sb.toString(), null, null));
            byte[] bArr3 = {-30, -60, -15, 49, 120, -36, 60, 53};
            int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8553);
            int iO0o0o0oOoO0oOo0OoO3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1542629012;
            if (iO0o0o0oOoO0oOo0OoO3 == -14593896) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 106) & (-2);
            } else if (iO0o0o0oOoO0oOo0OoO3 != 1542629012) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 162) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 58) & (-2);
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iOOoO0O0O0o0oOoOoO02, bArr3));
            byte[] bArr4 = {-42, -75, -42, -80, -42, -89, -42, -87, -42, -84, -42, -90, -42, -102, -42, -82, -42, -96, -42, -68};
            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1748776763);
            if (iO0O0oO0O0oO0O0o0Oo == -1748776763) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 198) & (-2);
            } else if (iO0O0oO0O0oO0O0o0Oo == 320552089) {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 60) & (-2)) + 56) & (-2);
            } else if (iO0O0oO0O0oO0O0o0Oo != 1281180415) {
                oO0o0O0O0o0o0oOo0o = (oO0o0O0O0o0o0oOo0o + 252) & (-2);
            } else {
                oO0o0O0O0o0o0oOo0o = (((oO0o0O0O0o0o0oOo0o + 202) & (-2)) + 212) & (-2);
            }
            this.O0o0oOoOo0oOoO0o0O = jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6507, bArr4)).trim();
        } catch (Exception unused2) {
        }
        int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1510286025;
        oO0o0O0O0o0o0oOo0o = (iO0o0oOoOo0oOoO0o0O3 != -792343261 ? iO0o0oOoOo0oOoO0o0O3 != 983346773 ? iO0o0oOoOo0oOoO0o0O3 != 1510286025 ? oO0o0O0O0o0o0oOo0o + 12 : oO0o0O0O0o0o0oOo0o + 74 : ((oO0o0O0O0o0o0oOo0o + 32) & (-2)) + 126 : oO0o0O0O0o0o0oOo0o + 114) & (-2);
        StringBuilder sb2 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i3 = 0; i3 < 64; i3++) {
            sb2.append(String.format(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7973, new byte[]{76, -94, 76, -73, 76, -75, 76, -1}), Integer.valueOf(secureRandom.nextInt(256))));
        }
        String string = sb2.toString();
        this.o0o0o0oOoO0oOo0OoO = oO0O0O0O0oOoO0O0Oo.oO0oO0oOo0oO0oO0Oo(string.substring(0, 32));
        this.O0O0o0OoOo0oO0oO0o = oO0O0O0O0oOoO0O0Oo.oO0oO0oOo0oO0oO0Oo(string.substring(32, 64));
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30481), new byte[]{-80, 6, -80, 7, -80, 20, -80, 11, -80, 1, -80, 7, -80, 61, -80, 11, -80, 6}), oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o().toUpperCase());
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6547), new byte[]{-64, 6, -64, 26, -64, 29, -64, 20, -64, 5, -64, 3, -64, 21, -64, 24, -64, 10}), String.valueOf(System.currentTimeMillis() / 1000));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13872, new byte[]{79, -91, 79, -82, 79, -93, 79, -78, 79, -71, 79, -80, 79, -76, 79, -91, 79, -92, 79, -97, 79, -85, 79, -91, 79, -71}), oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0Oo0oO0o0oO0OoO0o(string.getBytes(StandardCharsets.UTF_8), this.O0o0oOoOo0oOoO0o0O)));
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.O0OoO0OoOoOo0oO0oO);
        this.O0oOoOoO0O0O0O0o0O = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-30, -52, -30, -126, -30, -109, -30, -118, -30, -51, -30, -109, -30, -117, -30, -109, -30, -52, -30, -52, -30, -110, -30, -118, -30, -119, -30, -118, -30, -126, -30, -109, -30, -109, -30, -126, -30, -109, -30, -118, -30, -51, -30, -118, -30, -115, -30, -121, -30, -122, -30, -101, -30, -52, -30, -117, -30, -126, -30, -115, -30, -121, -30, -112, -30, -117, -30, -126, -30, -120, -30, -122}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 381, sb3), oOo0Oo0oO0Oo0O0Oo0(), map).o0OoO0oO0oOoO0O0oO()).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29581, new byte[]{-47, -28, 104, -95, 52, 20, -102, 81})).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10563), new byte[]{80, -80, 80, -89, 80, -78, 80, -77, 80, -82, 80, -87, 80, -85, 80, -101, 80, -94, 80, -82}));
    }

    public final JSONObject o0OoO0oO0oOoO0O0oO(String str) {
        return new JSONObject(new String(MyCrypto.aesCbcDecrypt(Base64.decode(new JSONObject(str).optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5807), new byte[]{63, 16, 31, -37, 15, -87, -121, -113})), 2), this.o0o0o0oOoO0oOo0OoO, this.O0O0o0OoOo0oO0oO0o)));
    }

    public final HashMap oOo0Oo0oO0Oo0O0Oo0() {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26703), new byte[]{19, 99, 19, 114, 19, 114, 19, 47, 19, 116, 19, 103, 19, 112, 19, 113, 19, 107, 19, 109, 19, 108, 19, 47, 19, 97, 19, 109, 19, 102, 19, 103}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26113), new byte[]{-87, 98}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32152, new byte[]{84, -98, 84, -113, 84, -113, 84, -46, 84, -113, 84, -109, 84, -98, 84, -117, 84, -103, 84, -112, 84, -115, 84, -110}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4721), new byte[]{15, -13, 15, -16}));
        if (!this.O0oOoOoO0O0O0O0o0O.isEmpty()) {
            map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8806, new byte[]{18, 69, 9, 98, 4, -7, 2, 105, -127, 81, -64, -12, -32, 59, -16, 87, 120, 123, 60, 102, 30, 106, -113, 47, 71, -24, -93, -92}), this.O0oOoOoO0O0O0O0o0O);
        }
        return map;
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(str2));
        String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14233, new byte[]{6, 85, 6, 69, 6, 85, 6, 85, 6, 68, 6, 127, 6, 87, 6, 91, 6, 93, 6, 73}));
        String string = jSONObject.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8516, new byte[]{-86, -96, -86, -90, -86, -69}));
        if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26221, new byte[]{-65, 66}).equals(strOptString)) {
            try {
                HashMap map = new HashMap();
                map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7446), new byte[]{-48, -41, -48, -42, -48, -59, -48, -38, -48, -48, -48, -42, -48, -20, -48, -38, -48, -41}), oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o().toUpperCase());
                map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22873), new byte[]{-18, -74, 119, 15, -69, -44, -35, -121, -18, -123, -9, 18}), jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21862, new byte[]{-87, -91, -44, -122, -22, 16, 117, 101, 58, -12, -99, 42})));
                map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13272, new byte[]{-128, 8, -128, 8, -128, 24, -128, 6, -128, 11, -128, 12, -128, 53, -128, 31, -128, 29, -128, 21, -128, 3}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31562), new byte[]{-18, -98, 119, 3}));
                map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14260), new byte[]{-78, -85, 89, 12, 44, -60, 22, 40, 11, 72, 5, -55, -126, -86, 65, 21, -96, -37}), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23731, new byte[]{35, -26, 35, -9, 35, -28, 35, -27, 35, -13, 35, -55, 35, -9, 35, -26, 35, -1})));
                map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2940), new byte[]{26, -124, 26, -125, 26, -99}), new String(oO0Oo0o0oO0o0Oo0Oo.O0OoO0OoOoOo0oO0oO(string, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8110, new byte[]{68, -109, 34, 31, -111, 86, 72, -7, -92, 42, -46, 78}), null)));
                map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28243, new byte[]{1, 2, -128, -43, -64, 61, 96, 87, -80, 114, 88, 121, 44, 90, 22, 114, 11, 96, -123, -14, 66, -77, 33, 5, -112, -17, -56, 44, -28, 85, -14, 102, -7, 110}), strOptString);
                string = o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(this.O0OoO0OoOoOo0oO0oO + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29336, new byte[]{-60, 36, 98, 100, 49, 114, 24, -24, -116, 110, 70, 80, -93, 120, 81, -8, -88, -21, -44, 19, -22, 88, 117, 114, -70, -27, 93, 39, -82, -45, 87, 33, -85, -55, 85, -92, -86, -125, 85, 91, -86, -45, 85, 51, -86, -54, -43, 50, 106, -45, -75, 122, 90, -36, 45, 58, 22, -50, 11, 5, 5, -53, 2, -89, 1, 25, 0, -48, -128, 12, -64, 24}), oOo0Oo0oO0Oo0O0Oo0(), map).o0OoO0oO0oOoO0O0oO()).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29750, new byte[]{27, 120, 27, 126, 27, 99}), jSONObject.getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6613, new byte[]{-86, 15, -86, 8, -86, 22})));
            } catch (Exception unused) {
            }
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(string);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9113, new byte[]{18, 102, 18, 105, 18, 118, 18, 121, 18, 102, 18, 122, 18, 111, 18, 121}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9338, new byte[]{-45, -107, -45, -103, -45, -109, -45, -121, -45, -70, -45, -115, -45, -125}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8324, new byte[]{49, 105}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32328), new byte[]{13, 4, 13, 0, 13, 7, 13, 2, 13, 24}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30871), new byte[]{48, 52, -104, 51}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24420, new byte[]{-108, 121, -108, 105, -108, 108, -108, 111}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6838, new byte[]{117, 97}));
        StringBuilder sb = new StringBuilder();
        sb.append(this.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO(o0OoO0oO0oOoO0O0oO(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{-28, -14, -28, -68, -28, -83, -28, -76, -28, -13, -28, -83, -28, -75, -28, -83, -28, -14, -28, -84, -28, -76, -28, -73, -28, -76, -28, -68, -28, -83, -28, -83, -28, -68, -28, -83, -28, -76, -28, -13, -28, -76, -28, -77, -28, -71, -28, -72, -28, -91, -28, -14, -28, -87, -28, -85, -28, -114, -28, -72, -28, -68, -28, -81, -28, -66, -28, -75, -28, -111, -28, -76, -28, -82, -28, -87}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32703), sb), map, oOo0Oo0oO0Oo0O0Oo0())).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15184, new byte[]{-104, -122, -104, -111, -104, -106, -104, -124, -104, -110, -104, -104, -104, -84, -104, -98, -104, -108, -104, -113, -104, -117}))));
    }
}

package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import com.github.catvod.spider.KuGou;
import com.github.catvod.spider.NewNox;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oO0o0O0O0o0o0oOo0o implements Comparator {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ Object oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oO0o0O0O0o0o0oOo0o(JSONObject jSONObject) {
        this.o0OoO0oO0oOoO0O0oO = 2;
        this.oOo0Oo0oO0Oo0O0Oo0 = jSONObject;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj3 = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                String str = (String) obj3;
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                double dO0OoO0oO0oOoO0O0oO = 0.0d;
                double dO0OoO0oO0oOoO0O0oO2 = (entry.getValue() == null || ((List) entry.getValue()).isEmpty()) ? 0.0d : o0O0oO0O0oO0O0o0Oo.o0OoO0oO0oOoO0O0oO(((com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o) ((List) entry.getValue()).get(0)).oOo0Oo0oO0Oo0O0Oo0, str);
                if (entry2.getValue() != null && !((List) entry2.getValue()).isEmpty()) {
                    dO0OoO0oO0oOoO0O0oO = o0O0oO0O0oO0O0o0Oo.o0OoO0oO0oOoO0O0oO(((com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o) ((List) entry2.getValue()).get(0)).oOo0Oo0oO0Oo0O0Oo0, str);
                }
                return Double.compare(dO0OoO0oO0oOoO0O0oO, dO0OoO0oO0oOoO0O0oO2);
            case 1:
                HashMap map = (HashMap) obj3;
                com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0) obj;
                com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo02 = (com.github.catvod.spider.merge.o0o0o0O0O0OoO0oOo0.oOo0Oo0oO0Oo0O0Oo0) obj2;
                int iO0o0o0o0o0oOoOoOo0 = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0o0o0o0o0oOoOoOo0(Integer.MAX_VALUE, ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0, map) - com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0o0o0o0o0oOoOoOo0(Integer.MAX_VALUE, ooo0oo0oo0oo0o0oo02.oOo0Oo0oO0Oo0O0Oo0, map);
                if (iO0o0o0o0o0oOoOoOo0 != 0) {
                    return iO0o0o0o0o0oOoOoOo0;
                }
                int iCompareTo = ooo0oo0oo0oo0o0oo0.oOo0Oo0oO0Oo0O0Oo0.compareTo(ooo0oo0oo0oo0o0oo02.oOo0Oo0oO0Oo0O0Oo0);
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int i2 = ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO - ooo0oo0oo0oo0o0oo02.O0OoO0OoOoOo0oO0oO;
                return i2 != 0 ? i2 : ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO.compareTo(ooo0oo0oo0oo0o0oo02.o0OoO0oO0oOoO0O0oO);
            case 2:
                JSONObject jSONObject = (JSONObject) obj3;
                com.github.catvod.spider.merge.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO o0OoO0OoOoOo0oO0oO = KuGou.O0oOoOoO0O0O0O0o0O;
                return Long.compare(jSONObject.optLong(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{71, 102, 35, -13, 17, -99, 8, -110, 4, 25, -126, 66, 65, 121, 32, -47}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16638), new StringBuilder(), (String) obj2), 0L), jSONObject.optLong(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{-34, -93, -34, -71, -34, -109, -34, -66, -34, -93, -34, -79, -34, -83, -34, -106}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25054, new StringBuilder(), (String) obj), 0L));
            default:
                JSONArray jSONArray = (JSONArray) obj3;
                try {
                    return NewNox.o0o0o0oOoO0oOo0OoO(jSONArray.getJSONObject(((Integer) obj).intValue()).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6663), new byte[]{-21, -110, -21, -113, -21, -106, -21, -112, -21, -122, -21, -127, -21, -72, -21, -120, -21, -120, -21, -123, -21, -114}))) - NewNox.o0o0o0oOoO0oOo0OoO(jSONArray.getJSONObject(((Integer) obj2).intValue()).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12566, new byte[]{30, -44, 30, -55, 30, -48, 30, -42, 30, -64, 30, -57, 30, -2, 30, -50, 30, -50, 30, -61, 30, -56})));
                } catch (Exception unused) {
                    return 0;
                }
        }
    }

    public /* synthetic */ oO0o0O0O0o0o0oOo0o(Object obj, Object obj2, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = obj2;
    }
}

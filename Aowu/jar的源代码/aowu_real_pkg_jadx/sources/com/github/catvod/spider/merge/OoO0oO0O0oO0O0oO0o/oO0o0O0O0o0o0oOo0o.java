package com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o;

import com.github.catvod.spider.AppV7;
import com.github.catvod.spider.MyLocal;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oO0o0O0O0o0o0oOo0o implements Comparator {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                return ((o0o0oO0o0O0O0OoOo0) obj).O0oOoOoO0O0O0O0o0O.compareToIgnoreCase(((o0o0oO0o0O0O0OoOo0) obj2).O0oOoOoO0O0O0O0o0O);
            case 1:
                return ((Long) ((Map.Entry) obj).getValue()).compareTo((Long) ((Map.Entry) obj2).getValue());
            case 2:
                com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj2;
                List listO0OoO0oO0oOoO0O0oO = null;
                int size = ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) ? ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj).o0OoO0oO0oOoO0O0oO() : null).size();
                if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
                    listO0OoO0oO0oOoO0O0oO = o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO();
                }
                return Integer.compare(size, listO0OoO0oO0oOoO0O0oO.size());
            case 3:
                return AppV7.O0o0oOoOo0oOoO0o0O((JSONObject) obj) - AppV7.O0o0oOoOo0oOoO0o0O((JSONObject) obj2);
            case 4:
                File file = (File) obj;
                File file2 = (File) obj2;
                String str = MyLocal.O0o0oOoOo0oOoO0o0O;
                if (file.isDirectory() && file2.isFile()) {
                    return -1;
                }
                if (file.isFile() && file2.isDirectory()) {
                    return 1;
                }
                return file.getName().toLowerCase().compareTo(file2.getName().toLowerCase());
            case 5:
                return Integer.compare(((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj).o0OoO0oO0oOoO0O0oO().size(), ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj2).o0OoO0oO0oOoO0O0oO().size());
            case 6:
                return Integer.compare(((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj).o0OoO0oO0oOoO0O0oO().size(), ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj2).o0OoO0oO0oOoO0O0oO().size());
            case 7:
                return Integer.compare(((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj).o0OoO0oO0oOoO0O0oO().size(), ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj2).o0OoO0oO0oOoO0O0oO().size());
            case 8:
                return Integer.compare(((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj).o0OoO0oO0oOoO0O0oO().size(), ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj2).o0OoO0oO0oOoO0O0oO().size());
            case 9:
                JsonObject jsonObject = (JsonObject) obj;
                JsonObject jsonObject2 = (JsonObject) obj2;
                return Integer.compare(jsonObject.has(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19819, new byte[]{-104, 81, -104, 76, -104, 82, -104, 85})) ? jsonObject.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6615), new byte[]{82, 10, 82, 22, 82, 11, 82, 13})).getAsInt() : 0, jsonObject2.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11534), new byte[]{-48, -72, -48, -92, -48, -71, -48, -65})) ? jsonObject2.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1384), new byte[]{-1, -16, -1, -82, -1, -110, -1, -124})).getAsInt() : 0);
            default:
                return Integer.compare(((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj).o0OoO0oO0oOoO0O0oO().size(), ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O) obj2).o0OoO0oO0oOoO0O0oO().size());
        }
    }

    public /* synthetic */ oO0o0O0O0o0o0oOo0o(int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
    }
}

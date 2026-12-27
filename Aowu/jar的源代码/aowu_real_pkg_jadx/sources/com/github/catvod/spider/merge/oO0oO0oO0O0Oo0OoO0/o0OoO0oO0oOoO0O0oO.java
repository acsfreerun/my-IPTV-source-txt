package com.github.catvod.spider.merge.oO0oO0oO0O0Oo0OoO0;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0OoO0oO0oOoO0O0oO implements Runnable {
    public final /* synthetic */ String O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0OoO0oO0oOoO0O0oO(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O, String str, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oOoOo0oOoO0o0O;
        this.O0OoO0OoOoOo0oO0oO = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        String str = this.O0OoO0OoOoOo0oO0oO;
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                try {
                    o0o0oOoOo0oOoO0o0O.Oo0O0o0oO0o0oOoOo0(str);
                    o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo();
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    o0o0oOoOo0oOoO0o0O.Oo0Oo0o0O0Oo0O0O0o(str);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}

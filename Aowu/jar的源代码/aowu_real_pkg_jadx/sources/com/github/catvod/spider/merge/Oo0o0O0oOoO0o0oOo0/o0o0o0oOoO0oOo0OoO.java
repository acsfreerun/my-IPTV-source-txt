package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0oOoO0oOo0OoO {
    public final File o0OoO0oO0oOoO0O0oO;
    public final FileOutputStream oOo0Oo0oO0Oo0O0Oo0;

    public o0o0o0oOoO0oOo0OoO(File file) throws IOException {
        File fileCreateTempFile = File.createTempFile("NanoHTTPD-", "", file);
        this.o0OoO0oO0oOoO0O0oO = fileCreateTempFile;
        this.oOo0Oo0oO0Oo0O0Oo0 = new FileOutputStream(fileCreateTempFile);
    }
}

package com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0;

import java.io.File;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0O0o0OoOo0oO0oO0o extends RequestBody {
    public final /* synthetic */ File o0OoO0oO0oOoO0O0oO;

    public O0O0o0OoOo0oO0oO0o(File file) {
        this.o0OoO0oO0oOoO0O0oO = file;
    }

    public final long contentLength() {
        return this.o0OoO0oO0oOoO0O0oO.length();
    }

    public final MediaType contentType() {
        return oO0o0O0O0o0o0oOo0o.o0OoO0oO0oOoO0O0oO;
    }

    public final void writeTo(BufferedSink bufferedSink) {
        bufferedSink.writeAll(Okio.source(this.o0OoO0oO0oOoO0O0oO));
    }
}

package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO;
import java.io.FilterInputStream;
import java.io.InputStream;
import okhttp3.Response;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0O0oOo0o0OoOo0o0o extends FilterInputStream {
    public final /* synthetic */ Response o0OoO0oO0oOoO0O0oO;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0O0oOo0o0OoOo0o0o(InputStream inputStream, Response response) {
        super(inputStream);
        this.o0OoO0oO0oOoO0O0oO = response;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Response response = this.o0OoO0oO0oOoO0O0oO;
        try {
            o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
            super.close();
            o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
            response.close();
        } catch (Throwable th) {
            o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
            response.close();
            throw th;
        }
    }
}

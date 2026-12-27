package com.github.catvod.spider.merge.Oo0o0O0oOoO0o0oOo0;

import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoO0O0o0OoO0O0o;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract /* synthetic */ class oO0o0O0O0o0o0oOo0o {
    public static /* synthetic */ String O0OoO0OoOoOo0oO0oO(int i) {
        switch (i) {
            case 1:
                return "Switching Protocols";
            case 2:
                return "OK";
            case 3:
                return "Created";
            case 4:
                return "Accepted";
            case 5:
                return "No Content";
            case 6:
                return "Partial Content";
            case 7:
                return "Multi-Status";
            case 8:
                return "Moved Permanently";
            case 9:
                return "Found";
            case 10:
                return "See Other";
            case 11:
                return "Not Modified";
            case 12:
                return "Temporary Redirect";
            case 13:
                return "Bad Request";
            case 14:
                return "Unauthorized";
            case 15:
                return "Forbidden";
            case 16:
                return "Not Found";
            case 17:
                return "Method Not Allowed";
            case 18:
                return "Not Acceptable";
            case 19:
                return "Request Timeout";
            case 20:
                return "Conflict";
            case 21:
                return "Gone";
            case 22:
                return "Length Required";
            case 23:
                return "Precondition Failed";
            case 24:
                return "Payload Too Large";
            case 25:
                return "Unsupported Media Type";
            case 26:
                return "Requested Range Not Satisfiable";
            case 27:
                return "Expectation Failed";
            case 28:
                return "Too Many Requests";
            case 29:
                return "Internal Server Error";
            case 30:
                return "Not Implemented";
            case 31:
                return "Service Unavailable";
            case 32:
                return "HTTP Version Not Supported";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int O0o0oOoOo0oOoO0o0O(int i) {
        switch (i) {
            case 1:
                return 101;
            case 2:
                return 200;
            case 3:
                return 201;
            case 4:
                return 202;
            case 5:
                return 204;
            case 6:
                return 206;
            case 7:
                return 207;
            case 8:
                return 301;
            case 9:
                return 302;
            case 10:
                return 303;
            case 11:
                return 304;
            case 12:
                return 307;
            case 13:
                return 400;
            case 14:
                return 401;
            case 15:
                return 403;
            case 16:
                return 404;
            case 17:
                return 405;
            case 18:
                return 406;
            case 19:
                return 408;
            case 20:
                return 409;
            case 21:
                return 410;
            case 22:
                return 411;
            case 23:
                return 412;
            case 24:
                return 413;
            case 25:
                return 415;
            case 26:
                return 416;
            case 27:
                return 417;
            case 28:
                return 429;
            case 29:
                return 500;
            case 30:
                return 501;
            case 31:
                return 503;
            case 32:
                return 505;
            default:
                throw null;
        }
    }

    public static /* synthetic */ int O0oOoOoO0O0O0O0o0O(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static int o0OoO0oO0oOoO0O0oO(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return o0o0o0oOoO0oOo0OoO(str);
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public static /* synthetic */ int o0o0o0oOoO0oOo0OoO(String str) {
        if (str == null) {
            Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO("Name is null");
            return 0;
        }
        if (str.equals("GET")) {
            return 1;
        }
        if (str.equals("PUT")) {
            return 2;
        }
        if (str.equals("POST")) {
            return 3;
        }
        if (str.equals("DELETE")) {
            return 4;
        }
        if (str.equals("HEAD")) {
            return 5;
        }
        if (str.equals("OPTIONS")) {
            return 6;
        }
        if (str.equals("TRACE")) {
            return 7;
        }
        if (str.equals("CONNECT")) {
            return 8;
        }
        if (str.equals("PATCH")) {
            return 9;
        }
        if (str.equals("PROPFIND")) {
            return 10;
        }
        if (str.equals("PROPPATCH")) {
            return 11;
        }
        if (str.equals("MKCOL")) {
            return 12;
        }
        if (str.equals("MOVE")) {
            return 13;
        }
        if (str.equals("COPY")) {
            return 14;
        }
        if (str.equals("LOCK")) {
            return 15;
        }
        if (str.equals("UNLOCK")) {
            return 16;
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o("No enum constant fi.iki.elonen.NanoHTTPD.Method.".concat(str));
        return 0;
    }

    public static /* synthetic */ boolean oOo0Oo0oO0Oo0O0Oo0(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }
}

package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.github.catvod.crawler.SpiderDebug;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.io.File;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oO0o0o0O0O0oOoOo0o {
    public static final oO0o0o0O0O0oOoOo0o o0OoO0oO0oOoO0O0oO = new oO0o0o0O0O0oOoOo0o();
    public static final String[] oOo0Oo0oO0Oo0O0Oo0 = {com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1897, new byte[]{15, -18, -121, -73, -61, -107, 97, -128, -80, -62, 88, 83, -84, 17, -42, 103, -21, 97, -11, -86, 122, -18, -67, 15, 94, -61, -81, 42, -41, -97, -21, -26, -11, -119, -6, -37, -3, 25, 126, -34, 63, 113, 31, -37, 15, -95}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11232, new byte[]{-24, 12, -24, 17, -24, 18, -24, 23, -24, 90, -24, 78, -24, 77, -24, 20, -24, 27, -24, 26, -24, 64, -24, 23, -24, 6, -24, 68, -24, 71, -24, 5, -24, 7, -24, 7, -24, 69, -24, 71, -24, 18, -24, 95, -24, 17, -24, 16, -24, 83, -24, 9, -24, 8}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31155), new byte[]{20, -3, 10, 62, -123, 81, -62, -30, 97, 115, 48, -117, 24, 125, 89, -34, -46, 72, -61, 36, -31, -26, 112, -95, 56, 78, 28, 68, -114, 110}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27829), new byte[]{-29, -103, -29, -123, -29, -123, -29, -127, -29, -53, -29, -34, -29, -34, -29, -122, -29, -122, -29, -122, -29, -33, -74, 6, -73, -83, -29, -33, -29, -110, -29, -110, -29, -34, -29, -123, -29, -121}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12912), new byte[]{11, -1, 11, -29, 11, -29, 11, -25, 11, -83, 11, -72, 11, -72, 11, -17, 11, -7, 11, -70, 11, -70, 11, -7, 11, -28, 11, -27, 11, -92, 11, -89, 11, -11, 11, -5, 11, -81, 11, -7, 11, -11, 11, -91, 11, -4, 11, -18, 11, -29, 11, -96, 11, -10, 11, -81, 11, -31, 11, -28, 11, -71, 11, -29, 11, -8, 11, -25, 11, -72, 11, -29, 11, -31}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30114), new byte[]{1, -8, 0, -68, -128, 16, 64, 66, -96, 35, 80, 35, 40, 41, -108, 116, -54, 118, -27, 119, 114, -82, 57, 56, 28, -50, -114, 125, 71, 5, 35, -6, -111, -71, -56, -105, -28, 65, -14, 9, -7, 126, 124, -30, 62, 127, 31, 77, 15, -13, -121, -6, -61, -113, 97, -117, -80, -115, -40, 75, -20, 95, -10, 39, -5, 121, -3, -12, 126, -19, -65, 21, 95, -33, -81, -88, -41, -61, -21, -126, 117, -115}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28582), new byte[]{-40, -63, -40, -36, -40, -33, -40, -38, -40, -105, -40, -125, -40, -128, 90, 95, -80, -99, 73, 108, -122, -81, -115, 85, -116, -7, -40, -118, -40, -45, -40, -55, -40, -55, -40, -105, -40, -49, -40, -52}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26992, new byte[]{33, -116, 16, -122, -120, 13, -60, 76, -30, 36, 113, 32, -72, -88, 92, 52, -82, 86, 87, 103, 43, -90, 23, 53, -94, -34, 116, -67, 44, -76, 108, -85, 72, -14, -114, 121, 71, 95, -93, -6, 81, -70, -88, -54, -44, 6, -22, 79}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5828), new byte[]{82, 42, 41, 85, 20, -28, 10, 56, -123, 87, 66, -88, 33, 102, 16, -117, 8, 107, 4, 30, -126, 34, -63, 57, -32, -85, 112, 41, 56, 82, 28, 100, 14, 103, -121, 118, -61, -25, 97, -17, -80, -106, -40, 25, -20, 72, 118, 51, 59, 111, 29, -24, 14, -76, -121, 20, 67, -98, -95, -78, -48, -97, -24, 25, 116, 85}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5541, new byte[]{-54, -102, -27, 13, -14, -56, -7, 46, 124, -107, 62, 120, 31, 4, -113, -89, 71, -1, -93, -41, -47, -57, -24, -49, -12, 74, -6, 8, -3, 49, -2, -9, -1, 62, 127, -39, 63, -2, -97, -100, 79, -126}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28633, new byte[]{-34, -67, -34, -96, -34, -93, -34, -90, -34, -21, -34, -1, -34, -4, -34, -91, -34, -86, -34, -85, -34, -88, -34, -16, -34, -21, -34, -19, -34, -23, -34, -17, -34, -13, -34, -14, -34, -15, -34, -24, -34, -71, -34, -71, -34, -71, -34, -19, -34, -71, -34, -70})};
    public static final String[] O0OoO0OoOoOo0oO0oO = {com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16012, new byte[]{63, 6, 63, 8, 63, 20}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18470), new byte[]{-27, 95, -27, 70, -27, 77, -27, 121, -27, 64, -27, 74}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8418), new byte[]{107, 19, -75, -35, -38, -67, 109, 34, -74, -41, 91, 54, 45, -56}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19107, new byte[]{15, -109, 15, -117, 15, -125, 15, -96, 15, -115, 15, -127, 15, -124}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21321, new byte[]{-123, -76, 66, -114, 33, 20, -112, -22, 72, 57, 36, 67, -110, 118, 73, 121, 36, -18, 18, 49}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1726, new byte[]{99, 74, 99, 95, 99, 70, 99, 92, 99, 64, 99, 75, 99, 74, 99, 122, 99, 93, 99, 67}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32615), new byte[]{78, 57, 78, 47, 78, 63, 78, 27, 78, 32, 78, 60, 78, 57}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28414), new byte[]{105, -127, 105, -105, 105, -121, 105, -96, 105, -101, 105, -105, 105, -116}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9632, new byte[]{124, 20, 124, 5, 124, 18, 124, 22, 124, 3, 124, 18, 124, 35, 124, 30, 124, 26, 124, 18}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11490, new byte[]{17, 7, 8, -60, 4, 63, -126, 67, 65, 127, -96, -27, 80, 34}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24870, new byte[]{-13, -94, 121, -115, 60, -107, 30, 17, 15, 82, -121, -7}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7567), new byte[]{26, -97, 13, 24, -122, -56, -61, 52, -31, -38, -16, -66, 120, 4, -68, 91}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6306), new byte[]{-89, 39, -89, 55, -89, 51, -89, 33, -89, 51, -89, 47, -89, 42, -89, 42}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20985, new byte[]{52, -21, -102, 60, 77, 67, 38, -10, -109, 45}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10374, new byte[]{39, 116, 39, 105, 39, 103, 39, 126, 39, 101, 39, 115}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2496), new byte[]{33, -112, 16, -110, 8, 25, 4, 80, -126, 123})};
    public static final String[] O0o0oOoOo0oOoO0o0O = {com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7739), new byte[]{-115, -15, -115, -1, -115, -29}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8234), new byte[]{-107, -125, -107, -102, -107, -111, -107, -91, -107, -100, -107, -106}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11823, new byte[]{105, -103, 105, -128, 105, -117, 105, -95, 105, -114, 105, -126, 105, -118}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9473, new byte[]{36, -18, 36, -10, 36, -2, 36, -35, 36, -16, 36, -4, 36, -7}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13106, new byte[]{78, -66, 78, -89, 78, -84, 78, -102, 78, -83, 78, -91, 78, -87, 78, -70, 78, -93, 78, -69}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 23335, new byte[]{12, 104, 12, 125, 12, 100, 12, 126, 12, 98, 12, 105, 12, 104, 12, 88, 12, 127, 12, 97}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3870), new byte[]{0, -58, 0, 63, -128, 91, 64, 69, -96, 100, 80, 119, 40, 118}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 28620, new byte[]{-12, -78, -12, -92, -12, -76, -12, -109, -12, -88, -12, -92, -12, -65}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27678), new byte[]{-79, 52, 88, -39, -84, 48, 86, 75, 43, 97, 21, -17, -118, -111, 69, 11, -94, -36, 81, 61}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8322, new byte[]{119, 59, -69, -38, 93, -80, 46, -124, 23, 28, -117, -44, 69, -70}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7205), new byte[]{-77, -27, -77, -18, -77, -28, -77, -23, -77, -18, -77, -25}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8797, new byte[]{-101, -70, -101, -92, -101, -69, -101, -96, -101, -70, -101, -90, -101, -93, -101, -93}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3786, new byte[]{-125, 47, -125, 62, -125, 57, -125, 42, -125, 63, -125, 34, -125, 36, -125, 37}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15668), new byte[]{-73, -30, -37, -72, -19, -127, 118, -105, -69, 29}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7820, new byte[]{31, 94, 31, 78, 31, 76, 31, 65, 31, 72})};
    public static final String[] O0oOoOoO0O0O0O0o0O = {com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27896, new byte[]{-97, -103, -97, -106, -97, -119}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9349), new byte[]{12, 32, -122, 64, -61, 96, -31, -17, -16, -117, 120, 3, -68, 92, 94, 125}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2027, new byte[]{-46, 65, -46, 89, -46, 81, -46, 122, -46, 82, -46, 95, -46, 84}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17419), new byte[]{-78, 2, 89, 85, 44, -7, -106, 30, 75, 78, -91, -16}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27851), new byte[]{31, -20, 31, -3, 31, -22, 31, -18, 31, -5, 31, -22, 31, -37, 31, -26, 31, -30, 31, -22}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14809), new byte[]{116, 12, 116, 0, 116, 10, 116, 30})};

    public static boolean O0O0o0OoOo0oO0oO0o(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12833), new byte[]{-107, -120, -107, -118, -107, -103, -107, -97, -107, -107, -107, -103, -107, -8, -107, -84, -107, -71, -107, -70, -107, -76, -107, -67, -107, -121, -107, -79, -107, -74, -107, -66, -107, -73, -107, -16}) + str + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14412, new byte[]{-93, -58}), null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    int columnIndex = cursorRawQuery.getColumnIndex(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 597, new byte[]{49, 115, -104, -17, 76, 42, 38, 70}));
                    if (columnIndex >= 0 && str2.equals(cursorRawQuery.getString(columnIndex))) {
                        cursorRawQuery.close();
                        return true;
                    }
                } finally {
                }
            }
            cursorRawQuery.close();
            return false;
        } catch (Throwable th) {
            SpiderDebug.log(th);
            return false;
        }
    }

    public static int O0OoO0OoOoOo0oO0oO(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return -1;
        }
        StringBuilder sb = new StringBuilder(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12627), new byte[]{80, -2, 40, 19, -108, 103, -54, 80, 101, 73, -78, -47, 89, 98, 44, -56, 22, 52, 11, 8, 5, -46, -126, -104, -63, 42, -32, -1, -16, 121, 120, 111, -68, 121, -34, 101, 111, 99, 55, -21, 27, -90, -115, -64, -58, -89, -29, 48, 113, -7, -72, -116, 92, 42, 46, 23}));
        String[] strArr = oOo0Oo0oO0Oo0O0Oo0;
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            if (i > 0) {
                sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25217), new byte[]{-85, 55, 85, -60, 42, -105, 21, 66}));
            }
            sb.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18287, new byte[]{-102, 71, -102, 65, -102, 92, -102, 17, -102, 122, -102, 126, -102, 127, -102, 112, -102, 26, -102, 4}));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3454, new byte[]{-99, -94}));
            sb2.append(strArr[i]);
            strArr2[i] = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-53, -89}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6494), sb2);
        }
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{54, -109, 54, -4, 54, -31, 54, -9, 54, -10, 54, -31, 54, -109, 54, -15, 54, -22, 54, -109, 54, -57, 54, -38, 54, -34, 54, -42, 54, -109, 54, -9, 54, -10, 54, -32, 54, -16, 54, -109, 54, -1, 54, -6, 54, -2, 54, -6, 54, -25, 54, -109, 54, -126}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20400, sb), strArr2);
        try {
            int i2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : -1;
            cursorRawQuery.close();
            return i2;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static JsonArray O0o0oOoOo0oOoO0o0O(JsonObject jsonObject, String str) {
        if (jsonObject != null) {
            try {
                if (jsonObject.has(str) && jsonObject.get(str).isJsonArray()) {
                    return jsonObject.getAsJsonArray(str);
                }
            } catch (Throwable th) {
                SpiderDebug.log(th);
            }
        }
        return new JsonArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int O0oOo0OoOo0o0o0o0o(android.database.sqlite.SQLiteDatabase r16, com.google.gson.JsonArray r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oO0o0o0O0O0oOoOo0o.O0oOo0OoOo0o0o0o0o(android.database.sqlite.SQLiteDatabase, com.google.gson.JsonArray, int, boolean):int");
    }

    public static File O0oOoOoO0O0O0O0o0O() {
        return com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6881, new byte[]{-37, 104, -37, 109, -37, 103, -37, 101, -37, 96, -37, 105, -37, 116, -37, 112, -37, 33, -37, 100, -37, 126, -37, 99, -37, 101}));
    }

    public static int OoO0oOoO0O0Oo0oO0o(SQLiteDatabase sQLiteDatabase, JsonArray jsonArray, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < jsonArray.size(); i3++) {
            if (jsonArray.get(i3).isJsonObject()) {
                JsonObject asJsonObject = jsonArray.get(i3).getAsJsonObject();
                if (!com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(asJsonObject, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24506), new byte[]{12, -35, 6, 62, 3, 84})).isEmpty()) {
                    String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-39), new byte[]{-68, 109, 94, 118, -81, 108, 87, -12});
                    ContentValues contentValues = new ContentValues();
                    oOoO0O0O0o0oOoOoO0(contentValues, asJsonObject, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5805), new byte[]{-87, 118, -87, 120, -87, 100}));
                    oOoO0O0O0o0oOoOoO0(contentValues, asJsonObject, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23366), new byte[]{54, 28, 54, 6, 54, 27, 54, 10, 54, 33, 54, 14, 54, 2, 54, 10}));
                    oOoO0O0O0o0oOoOoO0(contentValues, asJsonObject, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11274, new byte[]{-7, 106, 124, -31, 62, 35, 31, 109, 15, -16, -121, -91, -61, -127}));
                    oOoO0O0O0o0oOoOoO0(contentValues, asJsonObject, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7121, new byte[]{-70, 67, -70, 91, -70, 83, -70, 102, -70, 88, -70, 83}));
                    contentValues.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13878), new byte[]{-69, -90, -69, -73, -69, -96, -69, -92, -69, -79, -69, -96, -69, -111, -69, -84, -69, -88, -69, -96}), Long.valueOf(o0o0oO0o0O0O0OoOo0(asJsonObject, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30056), new byte[]{92, 114, 92, 99, 92, 116, 92, 112, 92, 101, 92, 116, 92, 69, 92, 120, 92, 124, 92, 116}), 0L)));
                    contentValues.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8950, new byte[]{-126, 24, -63, 79, 96, -21, 48, 40}), Long.valueOf(o0o0oO0o0O0O0OoOo0(asJsonObject, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19217, new byte[]{106, 32, 106, 44, 106, 38, 106, 50}), 0L)));
                    contentValues.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7493, new byte[]{-108, -49, -108, -60, -108, -54}), Integer.valueOf(i));
                    sQLiteDatabase.replace(strOO0o0O0O0o0o0oOo0o, null, contentValues);
                    i2++;
                }
            }
        }
        return i2;
    }

    public static JsonArray o0O0oO0O0oO0O0o0Oo(SQLiteDatabase sQLiteDatabase, int i) {
        JsonArray jsonArray = new JsonArray();
        if (i < 0) {
            return jsonArray;
        }
        Cursor cursorQuery = sQLiteDatabase.query(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18761), new byte[]{118, -109, -69, 9, -35, -45, 110, -85}), O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23230, new byte[]{-10, 83, -5, 113, -3, -24, 126, -26, -65, 94, 95, -111, 47, -25}), new String[]{String.valueOf(i)}, null, null, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7444, new byte[]{127, -63, -65, -93, -33, -115, 111, -107, 55, -114, 27, -104, 13, -86, -122, -106, 67, 18, 33, -38, 16, -1, -120, 43, 68, 114, -94, 72, 81, 78}));
        while (cursorQuery.moveToNext()) {
            try {
                jsonArray.add(o0Oo0o0O0o0o0o0O0o(cursorQuery));
            } finally {
            }
        }
        cursorQuery.close();
        return jsonArray;
    }

    public static JsonObject o0Oo0o0O0o0o0o0O0o(Cursor cursor) {
        JsonObject jsonObject = new JsonObject();
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16301), new byte[]{-128, 36, -128, 42, -128, 54}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28957), new byte[]{-76, 94, -76, 69, -76, 91, -76, 75, -76, 103, -76, 73, -76, 70, -76, 79}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2332), new byte[]{-40, -29, -40, -6, -40, -15, -40, -37, -40, -12, -40, -8, -40, -16}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23761), new byte[]{1, -52, 1, -44, 1, -36, 1, -23, 1, -41, 1, -36}));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31727), new byte[]{64, -26, 64, -9, 64, -32, 64, -28, 64, -15, 64, -32, 64, -47, 64, -20, 64, -24, 64, -32}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8326, new byte[]{47, 119, 47, 103, 47, 115, 47, 118, 47, 100, 47, 116, 47, 70, 47, 122, 47, 113, 47, 120}), 0L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 12565, new byte[]{104, -6, 52, 62, 26, 83, 13, 116}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3029), new byte[]{75, -96, -91, -109, 82, -123, -87, 31}), 0L)));
        return jsonObject;
    }

    public static JsonObject o0OoO0o0Oo0o0o0OoO() {
        try {
            JsonElement jsonElementO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0O0O0OoO0oOo0(O0oOoOoO0O0O0O0o0O()));
            if (jsonElementO0o0o0oOoO0oOo0OoO != null && jsonElementO0o0o0oOoO0oOo0OoO.isJsonObject()) {
                return jsonElementO0o0o0oOoO0oOo0OoO.getAsJsonObject();
            }
        } catch (Throwable th) {
            SpiderDebug.log(th);
        }
        return new JsonObject();
    }

    public static JsonArray o0o0o0OoOo0o0oO0oO(SQLiteDatabase sQLiteDatabase, int i) {
        JsonArray jsonArray = new JsonArray();
        if (i < 0) {
            return jsonArray;
        }
        Cursor cursorQuery = sQLiteDatabase.query(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4709, new byte[]{-37, -38, -37, -6, -37, -29, -37, -27, -37, -7, -37, -27, -37, -19}), O0O0o0OoOo0oO0oO0o(sQLiteDatabase, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3262, new byte[]{93, 46, 46, -38, 23, 42, 11, -40, -123, -71, -62, -103, -31, 12}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7216, new byte[]{101, -28, 101, -8, 101, -11, 101, -19, 101, -15, 101, -26})) ? O0OoO0OoOoOo0oO0oO : O0o0oOoOo0oOoO0o0O, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28500, new byte[]{-34, 117, -34, 127, -34, 114, -34, 54, -34, 43, -34, 54, -34, 41}), new String[]{String.valueOf(i)}, null, null, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9829), new byte[]{19, -104, 19, -120, 19, -100, 19, -103, 19, -117, 19, -101, 19, -87, 19, -107, 19, -98, 19, -105, 19, -47, 19, -76, 19, -78, 19, -91, 19, -74}));
        while (cursorQuery.moveToNext()) {
            try {
                jsonArray.add(oO0o0o0O0O0oOoOo0o(cursorQuery));
            } finally {
            }
        }
        cursorQuery.close();
        return jsonArray;
    }

    public static long o0o0o0oOoO0oOo0OoO(Cursor cursor, String str, long j) {
        int columnIndex = cursor.getColumnIndex(str);
        return (columnIndex < 0 || cursor.isNull(columnIndex)) ? j : cursor.getLong(columnIndex);
    }

    public static long o0o0oO0o0O0O0OoOo0(JsonObject jsonObject, String str, long j) {
        if (jsonObject.has(str) && !jsonObject.get(str).isJsonNull()) {
            try {
                return jsonObject.get(str).getAsLong();
            } catch (Throwable unused) {
            }
        }
        return j;
    }

    public static void oO0O0O0O0oOoO0O0Oo(JsonObject jsonObject, Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0 || cursor.isNull(columnIndex)) {
            jsonObject.add(str, JsonNull.INSTANCE);
        } else {
            jsonObject.addProperty(str, cursor.getString(columnIndex));
        }
    }

    public static SQLiteDatabase oO0o0O0O0o0o0oOo0o(File file, int i) {
        if (file != null) {
            return SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, i);
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3769, new byte[]{127, 19, 127, 20, 127, 51, 127, 29, 127, 31, 127, 23, 127, 81, 127, 25, 127, 12, 127, 94, 127, 19, 127, 9, 127, 23, 127, 22}));
        return null;
    }

    public static JsonObject oO0o0o0O0O0oOoOo0o(Cursor cursor) {
        JsonObject jsonObject = new JsonObject();
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28579, new byte[]{42, -60, 42, -53, 42, -44}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23294), new byte[]{74, 103, -91, 103, -46, -32, -23, 18, 116, -56, 58, 51}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13481, new byte[]{101, 101, 101, 125, 101, 117, 101, 94, 101, 118, 101, 123, 101, 112}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5138), new byte[]{-53, -100, -53, -124, -53, -116, -53, -81, -53, -126, -53, -114, -53, -117}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11096), new byte[]{98, -21, 98, -14, 98, -7, 98, -49, 98, -8, 98, -16, 98, -4, 98, -17, 98, -10, 98, -18}));
        oO0O0O0O0oOoO0O0Oo(jsonObject, cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 32755, new byte[]{-102, -70, -102, -82, -102, -76, -102, -81, -102, -76, -102, -66, -102, -68, -102, -115, -102, -91, -102, -70}));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 31231, new byte[]{-124, -83, -124, -69, -124, -85, -124, -113, -124, -76, -124, -88, -124, -83}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21406), new byte[]{-82, -38, 87, 49, -85, -36, 85, -122, 42, -123, 21, 7, -118, -50}), 0L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27713, new byte[]{-110, 11, -55, 89, -28, -24, 114, 31, -71, 75, -36, -14, -18, 48}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32231), new byte[]{66, -55, -95, 56, -48, -40, -24, 7, 116, 71, -70, 116, 93, 115}), 0L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 5932, new byte[]{-62, -41, 97, 40, -80, -56, 88, 55, -84, 95, -42, 112, 107, 94, -75, -20, 90, -81, 45, 4}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22017), new byte[]{-85, 28, -85, 12, -85, 24, -85, 29, -85, 15, -85, 31, -85, 45, -85, 17, -85, 26, -85, 19}), 0L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11023), new byte[]{1, -10, 0, -68, 0, 3, 0, 93, 0, 112, 0, 98, 0, 97}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16708, new byte[]{-54, 122, -54, 100, -54, 114, -54, 120, -54, 120, -54, 126, -54, 116}), 0L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9472), new byte[]{-9, 11, -5, -39, -3, -65, 126, -124, 63, 24, 31, -36}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26566), new byte[]{108, -43, -74, 54, -37, 72, -19, -1, -10, -91, 123, 2}), 0L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27176), new byte[]{-61, 31, -61, 0, -61, 28, -61, 6, -61, 27, -61, 6, -61, 0, -61, 1}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11750, new byte[]{-8, 81, -8, 78, -8, 82, -8, 72, -8, 85, -8, 72, -8, 78, -8, 79}), 0L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5517, new byte[]{-30, -126, 113, 6, 56, -53, -100, 61, 78, 90, -89, 126, 83, -28, 41, -85}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21602), new byte[]{113, 49, 113, 32, 113, 39, 113, 52, 113, 33, 113, 60, 113, 58, 113, 59}), 0L)));
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5626), new byte[]{0, 61, 0, 62, 0, 43, 0, 43, 0, 42});
        int columnIndex = cursor.getColumnIndex(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2735), new byte[]{-85, 27, -85, 25, -85, 15, -85, 14, -85, 8}));
        jsonObject.addProperty(strOO0o0o0O0O0oOoOo0o, Double.valueOf((columnIndex < 0 || cursor.isNull(columnIndex)) ? 0.0d : cursor.getDouble(columnIndex)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3293), new byte[]{73, 102, 73, 123, 73, 117, 73, 108, 73, 119, 73, 97}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25520), new byte[]{-124, -15, -62, 44, 97, 65, -80, -23, 88, 45, -84, 86}), 2L)));
        jsonObject.addProperty(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13910, new byte[]{-103, -102, -103, -117, -103, -118, -103, -122, -103, -120}), Long.valueOf(o0o0o0oOoO0oOo0OoO(cursor, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9149, new byte[]{-55, -69, -28, -121, 114, 19, -71, 85, -36, -7}), 0L)));
        return jsonObject;
    }

    public static void oOo0Oo0oO0Oo0O0Oo0(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
            } catch (Throwable th) {
                SpiderDebug.log(th);
            }
        }
    }

    public static void oOoO0O0O0o0oOoOoO0(ContentValues contentValues, JsonObject jsonObject, String str) {
        if (!jsonObject.has(str) || jsonObject.get(str).isJsonNull()) {
            contentValues.putNull(str);
        } else {
            contentValues.put(str, com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.oOoO0O0O0o0oOoOoO0(jsonObject, str));
        }
    }

    public final synchronized void o0OoO0oO0oOoO0O0oO(File file) {
        SQLiteDatabase sQLiteDatabaseOO0o0O0O0o0o0oOo0o;
        JsonObject jsonObjectO0OoO0o0Oo0o0o0OoO;
        boolean z;
        boolean z2 = true;
        try {
            sQLiteDatabaseOO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(file, 1);
            try {
                int iO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(sQLiteDatabaseOO0o0O0O0o0o0oOo0o);
                JsonArray jsonArrayO0o0o0OoOo0o0oO0oO = o0o0o0OoOo0o0oO0oO(sQLiteDatabaseOO0o0O0O0o0o0oOo0o, iO0OoO0OoOoOo0oO0oO);
                JsonArray jsonArrayO0O0oO0O0oO0O0o0Oo = o0O0oO0O0oO0O0o0Oo(sQLiteDatabaseOO0o0O0O0o0o0oOo0o, iO0OoO0OoOoOo0oO0oO);
                jsonObjectO0OoO0o0Oo0o0o0OoO = o0OoO0o0Oo0o0o0OoO();
                if (jsonArrayO0o0o0OoOo0o0oO0oO.isEmpty()) {
                    z = false;
                } else {
                    jsonObjectO0OoO0o0Oo0o0o0OoO.add(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4213), new byte[]{5, -49, 5, -17, 5, -10, 5, -16, 5, -20, 5, -16, 5, -8}), jsonArrayO0o0o0OoOo0o0oO0oO);
                    z = true;
                }
                if (jsonArrayO0O0oO0O0oO0O0o0Oo.isEmpty()) {
                    z2 = z;
                } else {
                    jsonObjectO0OoO0o0Oo0o0o0OoO.add(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17983), new byte[]{7, 39, -125, -45, 65, -66, 32, -99}), jsonArrayO0O0oO0O0oO0O0o0Oo);
                }
            } catch (Throwable th) {
                th = th;
                try {
                    SpiderDebug.log(th);
                } finally {
                    oOo0Oo0oO0Oo0O0Oo0(sQLiteDatabaseOO0o0O0O0o0o0oOo0o);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabaseOO0o0O0O0o0o0oOo0o = null;
        }
        if (z2) {
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(O0oOoOoO0O0O0O0o0O(), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.toJson(jsonObjectO0OoO0o0Oo0o0o0OoO));
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23023, new byte[]{-63, -79, 23, 6, -30, 59, -52, -41, -51, 70, -51, 50, -57, -57, -48, 61, -4, -48, -52, 95}));
        }
    }

    public final synchronized int o0OoOoOo0O0OoOoOo0(File file) {
        SQLiteDatabase sQLiteDatabaseOO0o0O0O0o0o0oOo0o;
        try {
            sQLiteDatabaseOO0o0O0O0o0o0oOo0o = oO0o0O0O0o0o0oOo0o(file, 0);
            try {
                int iO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(sQLiteDatabaseOO0o0O0O0o0o0oOo0o);
                if (iO0OoO0OoOoOo0oO0oO < 0) {
                    return 0;
                }
                JsonObject jsonObjectO0OoO0o0Oo0o0o0OoO = o0OoO0o0Oo0o0o0OoO();
                JsonArray jsonArrayO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O(jsonObjectO0OoO0o0Oo0o0o0OoO, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17054), new byte[]{-97, -52, -97, -19, -97, -9, -97, -16, -97, -21, -97, -10, -97, -3}));
                JsonArray jsonArrayO0o0oOoOo0oOoO0o0O2 = O0o0oOoOo0oOoO0o0O(jsonObjectO0OoO0o0Oo0o0o0OoO, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21644, new byte[]{85, -14, 85, -36, 85, -36, 85, -55}));
                sQLiteDatabaseOO0o0O0O0o0o0oOo0o.beginTransaction();
                try {
                    int iO0oOo0OoOo0o0o0o0o = O0oOo0OoOo0o0o0o0o(sQLiteDatabaseOO0o0O0O0o0o0oOo0o, jsonArrayO0o0oOoOo0oOoO0o0O, iO0OoO0OoOoOo0oO0oO, O0O0o0OoOo0oO0oO0o(sQLiteDatabaseOO0o0O0O0o0o0oOo0o, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15628, new byte[]{-9, -58, 123, -82, 61, -112, 30, -123, 15, 23, 7, -50, -125, -89}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12373, new byte[]{40, 95, 20, 123, 10, 106, 5, 124, 2, -25, 1, 51}))) + OoO0oOoO0O0Oo0oO0o(sQLiteDatabaseOO0o0O0O0o0o0oOo0o, jsonArrayO0o0oOoOo0oOoO0o0O2, iO0OoO0OoOoOo0oO0oO);
                    sQLiteDatabaseOO0o0O0O0o0o0oOo0o.setTransactionSuccessful();
                    sQLiteDatabaseOO0o0O0O0o0o0oOo0o.endTransaction();
                    com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5813), new byte[]{-6, 8, 91, 122, -107, -91, 38, -72, 105, -47, 78, -39, -21, -27, 36, 36, -61, -57, -120, -33, 10, -7, -26, -21}));
                    return iO0oOo0OoOo0o0o0o0o;
                } catch (Throwable th) {
                    sQLiteDatabaseOO0o0O0O0o0o0oOo0o.endTransaction();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    SpiderDebug.log(th);
                    return -1;
                } finally {
                    oOo0Oo0oO0Oo0O0Oo0(sQLiteDatabaseOO0o0O0O0o0o0oOo0o);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseOO0o0O0O0o0o0oOo0o = null;
        }
    }
}

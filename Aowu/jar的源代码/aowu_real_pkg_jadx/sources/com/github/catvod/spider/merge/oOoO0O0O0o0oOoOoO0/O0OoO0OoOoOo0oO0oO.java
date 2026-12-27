package com.github.catvod.spider.merge.oOoO0O0O0o0oOoOoO0;

import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0OoO0OoOoOo0oO0oO extends o0OoO0oO0oOoO0O0oO {
    public volatile boolean o0OoO0o0Oo0o0o0OoO;
    public Object o0o0oO0o0O0O0OoOo0;
    public Method oO0O0O0O0oOoO0O0Oo;
    public View oOoO0O0O0o0oOoOoO0;

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view;
        if (O0oOoOoO0O0O0O0o0O() || (view = this.oOoO0O0O0o0oOoOoO0) == null) {
            return;
        }
        try {
            Method method = null;
            ((Integer) view.getClass().getMethod(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9164), new byte[]{72, 56, 72, 59, 72, 41, 72, 31, 72, 46, 72, 40, 72, 43, 72, 61, 72, 57, 72, 34, 72, 5, 72, 56, 72, 50, 72, 43, 72, 2, 72, 36, 72, 46, 72, 58, 72, 40}), null).invoke(this.oOoO0O0O0o0oOoOoO0, null)).getClass();
            Method[] methods = this.oOoO0O0O0o0oOoOoO0.getClass().getMethods();
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Method method2 = methods[i];
                if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28426), new byte[]{-128, 101, -128, 97, -128, 98, -128, 72, -128, 110, -128, 82, -128, 118, -128, 98, -128, 120, -128, 104, -128, 77, -128, 103, -128, 105, -128, 103, -128, 109, -128, 110, -128, 88, -128, 124, -128, 101, -128, 99, -128, 117, -128, 127, -128, 119, -128, 97}).equals(method2.getName()) && method2.getParameterTypes().length == 1) {
                    method = method2;
                    break;
                }
                i++;
            }
            if (method == null) {
                return;
            }
            Class<?> cls = method.getParameterTypes()[0];
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new com.github.catvod.spider.merge.o0o0o0oOoO0oOo0OoO.O0o0oOoOo0oOoO0o0O(this, 2));
            this.o0o0oO0o0O0O0OoOo0 = objNewProxyInstance;
            this.oO0O0O0O0oOoO0O0Oo = method;
            method.invoke(this.oOoO0O0O0o0oOoOoO0, objNewProxyInstance);
            if (this.o0OoO0oO0oOoO0O0oO.getPackageName().equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18383, new byte[]{-119, -10, 68, -91, -94, 8, -47, 28, -24, -2, 116, 37, 58, 82, 29, 123, -114, -4, 71, 38, -93, -116, -47, -88, -24, -127, 116, 26, 58, 93, 29, 105, -114, -5}))) {
                return;
            }
            o0o0oO0o0O0O0OoOo0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void o0o0oO0o0O0O0OoOo0() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field field;
        Class<? super Object> superclass;
        try {
            superclass = this.oOoO0O0O0o0oOoOoO0.getClass().getSuperclass();
        } catch (Exception unused) {
        }
        if (superclass != null) {
            Field[] declaredFields = superclass.getDeclaredFields();
            int length = declaredFields.length;
            for (int i = 0; i < length; i++) {
                field = declaredFields[i];
                if (field.getType() == ArrayList.class) {
                    break;
                }
            }
            field = null;
        } else {
            field = null;
        }
        if (field == null) {
            return;
        }
        try {
            field.setAccessible(true);
            ArrayList arrayList = (ArrayList) field.get(this.oOoO0O0O0o0oOoOoO0);
            if (arrayList == null) {
                return;
            }
            field.set(this.oOoO0O0O0o0oOoOoO0, new oOo0Oo0oO0Oo0O0Oo0(this, arrayList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void oOo0Oo0oO0Oo0O0Oo0() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view;
        Method method;
        this.o0OoO0o0Oo0o0o0OoO = true;
        if (this.o0o0oO0o0O0O0OoOo0 != null && (view = this.oOoO0O0O0o0oOoOoO0) != null) {
            try {
                Method[] methods = view.getClass().getMethods();
                int length = methods.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        method = null;
                        break;
                    }
                    method = methods[i];
                    if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1138), new byte[]{27, -40, 27, -50, 27, -59, 27, -58, 27, -40, 27, -54, 27, -29, 27, -61, 27, -15, 27, -41, 27, -63, 27, -43, 27, -61, 27, -28, 27, -52, 27, -60, 27, -44, 27, -36, 27, -35, 27, -11, 27, -41, 27, -52, 27, -56, 27, -40, 27, -36, 27, -42, 27, -62}).equals(method.getName()) && method.getParameterTypes().length == 1) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (method != null) {
                    method.invoke(this.oOoO0O0O0o0oOoOoO0, this.o0o0oO0o0O0O0OoOo0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.o0o0oO0o0O0O0OoOo0 = null;
        this.oOoO0O0O0o0oOoOoO0 = null;
        this.oO0O0O0O0oOoO0O0Oo = null;
        super.oOo0Oo0oO0Oo0O0Oo0();
    }
}

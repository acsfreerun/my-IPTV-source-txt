package com.github.catvod.spider.merge.o0o0o0oOoO0oOo0OoO;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0oOoOoO0O0O0O0o0O extends o0OoO0oO0oOoO0O0oO {
    public Object o0o0oO0o0O0O0OoOo0;
    public View oOoO0O0O0o0oOoOoO0;

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void o0OoO0oO0oOoO0O0oO() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view;
        if (O0oOoOoO0O0O0O0o0O() || (view = this.oOoO0O0O0o0oOoOoO0) == null) {
            return;
        }
        try {
            Method method = null;
            ((Integer) view.getClass().getMethod(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4957, new byte[]{49, -17, -104, -95, -52, 22, -26, 114, 115, 109, -71, -2, 92, -76, -82, 6, 87, 95, 43, -20, -107, -100, 74, -118, 37, 18, 18, -64, -119, 15, 68, -38, -94, 54, 81, 95, -88, -16}), null).invoke(this.oOoO0O0O0o0oOoOoO0, null)).getClass();
            Method[] methods = this.oOoO0O0O0o0oOoOoO0.getClass().getMethods();
            int length = methods.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Method method2 = methods[i2];
                if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25296, new byte[]{-63, -89, -63, -93, -63, -96, -63, -118, -63, -84, -63, -112, -63, -76, -63, -96, -63, -70, -63, -86, -63, -113, -63, -91, -63, -85, -63, -91, -63, -81, -63, -84, -63, -102, -63, -66, -63, -89, -63, -95, -63, -73, -63, -67, -63, -75, -63, -93}).equals(method2.getName()) && method2.getParameterTypes().length == 1) {
                    method = method2;
                    break;
                }
                i2++;
            }
            if (method == null) {
                return;
            }
            Class<?> cls = method.getParameterTypes()[0];
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new O0o0oOoOo0oOoO0o0O(this, i));
            this.o0o0oO0o0O0O0OoOo0 = objNewProxyInstance;
            method.invoke(this.oOoO0O0O0o0oOoOoO0, objNewProxyInstance);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO.o0OoO0oO0oOoO0O0oO
    public final void oOo0Oo0oO0Oo0O0Oo0() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view;
        Method method;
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
                    if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27340, new byte[]{-15, -72, -15, -82, -15, -91, -15, -90, -15, -72, -15, -86, -15, -125, -15, -93, -15, -111, -15, -73, -15, -95, -15, -75, -15, -93, -15, -124, -15, -84, -15, -92, -15, -76, -15, -68, -15, -67, -15, -107, -15, -73, -15, -84, -15, -88, -15, -72, -15, -68, -15, -74, -15, -94}).equals(method.getName()) && method.getParameterTypes().length == 1) {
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
        super.oOo0Oo0oO0Oo0O0Oo0();
    }
}

// SPDX-License-Identifier: GPL-3.0-or-later
package com.example.pixeltoolbox.shizuku;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class ShellDelegate {
    private ShellDelegate() {}

    public static void stop(Object manager) throws Throwable {
        stop(manager, android.app.IActivityManager.class, android.system.Os.getuid());
    }

    // Probe the interface because the Binder proxy class may be private.
    static void stop(Object manager, Class<?> api, int uid) throws Throwable {
        String name = "stopDelegateShellPermissionIdentity";
        Method method;
        try {
            method = api.getMethod(name, int.class);
        } catch (NoSuchMethodException legacy) {
            method = api.getMethod(name);
        }
        try {
            if (method.getParameterCount() == 0) method.invoke(manager);
            else method.invoke(manager, uid);
        } catch (InvocationTargetException error) {
            throw error.getCause();
        }
    }
}

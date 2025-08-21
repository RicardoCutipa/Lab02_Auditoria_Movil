package com.tencent.matrix.hook;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.tencent.matrix.hook.AbsHook;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public class HookManager {
    public static final HookManager e = new HookManager();
    public volatile boolean a = false;
    public byte[] b = new byte[0];
    public final Set c = new HashSet();
    public volatile boolean d = false;

    /* loaded from: classes4.dex */
    public static class HookFailedException extends Exception {
        public HookFailedException(String str) {
            super(str);
        }
    }

    public static String d(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (!stackTraceElement.getClassName().contains("java.lang.Thread")) {
                sb.append(stackTraceElement);
                sb.append(';');
            }
        }
        return sb.toString();
    }

    private native void doFinalInitializeNative(boolean z);

    private native boolean doPreHookInitializeNative(boolean z);

    @Keep
    public static String getStack() {
        try {
            return d(Thread.currentThread().getStackTrace());
        } catch (Throwable th) {
            return "ERROR: " + d(th.getStackTrace());
        }
    }

    public HookManager a(AbsHook absHook) {
        if (absHook != null && absHook.b() != AbsHook.Status.COMMIT_SUCCESS) {
            synchronized (this.c) {
                this.c.add(absHook);
            }
        }
        return this;
    }

    public void b() {
        synchronized (this.b) {
            synchronized (this.c) {
                if (this.c.isEmpty()) {
                    return;
                }
                if (!this.a) {
                    System.loadLibrary("matrix-hookcommon");
                    if (doPreHookInitializeNative(this.d)) {
                        c();
                        doFinalInitializeNative(this.d);
                        this.a = true;
                    } else {
                        throw new HookFailedException("Fail to do hook common pre-hook initialize.");
                    }
                } else {
                    c();
                }
            }
        }
    }

    public final void c() {
        synchronized (this.c) {
            try {
                for (AbsHook absHook : this.c) {
                    String a = absHook.a();
                    if (!TextUtils.isEmpty(a)) {
                        System.loadLibrary(a);
                    }
                }
                for (AbsHook absHook2 : this.c) {
                    if (absHook2.b() != AbsHook.Status.UNCOMMIT) {
                        Log.e("Matrix.HookManager", "%s has failed steps before, skip calling onConfigure on it." + absHook2.getClass().getName());
                    } else if (!absHook2.c()) {
                        Log.e("Matrix.HookManager", "Fail to configure %s, skip next steps" + absHook2.getClass().getName());
                        absHook2.e(AbsHook.Status.COMMIT_FAIL_ON_CONFIGURE);
                    }
                }
                for (AbsHook absHook3 : this.c) {
                    if (absHook3.b() != AbsHook.Status.UNCOMMIT) {
                        Log.e("Matrix.HookManager", "%s has failed steps before, skip calling onHook on it." + absHook3.getClass().getName());
                    } else if (absHook3.d(this.d)) {
                        Log.i("Matrix.HookManager", "%s is committed successfully." + absHook3.getClass().getName());
                        absHook3.e(AbsHook.Status.COMMIT_SUCCESS);
                    } else {
                        Log.e("Matrix.HookManager", "Fail to do hook in %s." + absHook3.getClass().getName());
                        absHook3.e(AbsHook.Status.COMMIT_FAIL_ON_HOOK);
                    }
                }
                this.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

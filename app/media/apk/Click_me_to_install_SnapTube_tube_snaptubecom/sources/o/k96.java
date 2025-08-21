package o;

import android.os.Build;
import android.os.Process;
import com.tencent.matrix.hook.HookManager;
import com.tencent.matrix.hook.pthread.PthreadHook;
/* loaded from: classes3.dex */
public class k96 {
    public static void a() {
        boolean is64Bit;
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                is64Bit = Process.is64Bit();
                if (is64Bit) {
                    return;
                }
            }
            PthreadHook.a a = new PthreadHook.a().a(true);
            PthreadHook pthreadHook = PthreadHook.j;
            pthreadHook.f(".*");
            pthreadHook.g(false);
            HookManager.e.a(pthreadHook.h(a)).b();
        } catch (HookManager.HookFailedException e) {
            e.printStackTrace();
        }
    }
}

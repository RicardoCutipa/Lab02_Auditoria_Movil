package o;

import android.os.Build;
import o.zb6;
/* loaded from: classes2.dex */
public final class qv7 implements zb6.b {
    @Override // o.zb6.b
    public void a(String str) {
        System.loadLibrary(str);
    }

    @Override // o.zb6.b
    public String b(String str) {
        if (str.startsWith("lib") && str.endsWith(".so")) {
            return str;
        }
        return System.mapLibraryName(str);
    }

    @Override // o.zb6.b
    public String c(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // o.zb6.b
    public String[] d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        if (!i08.a(str)) {
            return new String[]{Build.CPU_ABI, str};
        }
        return new String[]{Build.CPU_ABI};
    }

    @Override // o.zb6.b
    public void e(String str) {
        System.load(str);
    }
}

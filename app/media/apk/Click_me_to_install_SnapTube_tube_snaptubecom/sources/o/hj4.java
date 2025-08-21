package o;

import android.util.Log;
/* loaded from: classes4.dex */
public abstract class hj4 {
    public static b a;
    public static b b;

    /* loaded from: classes4.dex */
    public class a implements b {
        @Override // o.hj4.b
        public void a(String str, Throwable th, String str2, Object... objArr) {
            if (objArr != null && objArr.length != 0) {
                str2 = String.format(str2, objArr);
            }
            if (str2 == null) {
                str2 = "";
            }
            Log.e(str, str2 + "  " + Log.getStackTraceString(th));
        }

        @Override // o.hj4.b
        public void b(String str, String str2, Object... objArr) {
            if (objArr != null && objArr.length != 0) {
                str2 = String.format(str2, objArr);
            }
            Log.e(str, str2);
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(String str, Throwable th, String str2, Object... objArr);

        void b(String str, String str2, Object... objArr);
    }

    static {
        a aVar = new a();
        a = aVar;
        b = aVar;
    }

    public static void b(String str, String str2, Object... objArr) {
        b bVar = b;
        if (bVar != null) {
            bVar.b(str, str2, objArr);
        }
    }

    public static void d(String str, Throwable th, String str2, Object... objArr) {
        b bVar = b;
        if (bVar != null) {
            bVar.a(str, th, str2, objArr);
        }
    }

    public static void a(String str, String str2, Object... objArr) {
    }

    public static void c(String str, String str2, Object... objArr) {
    }

    public static void e(String str, String str2, Object... objArr) {
    }
}

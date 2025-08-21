package o;

import android.os.Trace;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public final class jj9 implements kj9 {
    public static Method a;
    public static Method b;

    static {
        try {
            Class[] clsArr = {Long.TYPE, String.class, Integer.TYPE};
            a = Trace.class.getDeclaredMethod("asyncTraceBegin", clsArr);
            b = Trace.class.getDeclaredMethod("asyncTraceEnd", clsArr);
            a.setAccessible(true);
            b.setAccessible(true);
            Trace.class.getDeclaredMethod("traceCounter", clsArr).setAccessible(true);
        } catch (Exception unused) {
        }
    }
}

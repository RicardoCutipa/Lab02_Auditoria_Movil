package v;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* compiled from: Trace.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static long f4531a;

    /* renamed from: b  reason: collision with root package name */
    public static Method f4532b;

    @SuppressLint({"NewApi"})
    public static boolean a() {
        try {
            if (f4532b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f4532b == null) {
                f4531a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f4532b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f4532b.invoke(null, Long.valueOf(f4531a))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}

package s3;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
/* compiled from: Cockroach.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static t3.a f4407a = null;

    /* renamed from: b  reason: collision with root package name */
    public static a2.a f4408b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f4409c = false;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f4410d;
    public static ArrayList e;

    /* compiled from: Cockroach.java */
    /* loaded from: classes.dex */
    public static class a implements Handler.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Handler f4411a;

        public a(Handler handler) {
            this.f4411a = handler;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (Build.VERSION.SDK_INT >= 28) {
                if (message.what != 159) {
                    return false;
                }
                try {
                    this.f4411a.handleMessage(message);
                } catch (Throwable th) {
                    b.f4407a.c(message);
                    b.a(th);
                }
                return true;
            }
            int i6 = message.what;
            if (i6 != 104) {
                if (i6 != 107) {
                    if (i6 != 109) {
                        switch (i6) {
                            case 100:
                                try {
                                    this.f4411a.handleMessage(message);
                                } catch (Throwable th2) {
                                    b.f4407a.c(message);
                                    b.a(th2);
                                }
                                return true;
                            case 101:
                                try {
                                    this.f4411a.handleMessage(message);
                                } catch (Throwable th3) {
                                    b.f4407a.a(message);
                                    b.a(th3);
                                }
                                return true;
                            case 102:
                                try {
                                    this.f4411a.handleMessage(message);
                                } catch (Throwable th4) {
                                    b.f4407a.a(message);
                                    b.a(th4);
                                }
                                return true;
                            default:
                                return false;
                        }
                    }
                    try {
                        this.f4411a.handleMessage(message);
                    } catch (Throwable th5) {
                        b.a(th5);
                    }
                    return true;
                }
                try {
                    this.f4411a.handleMessage(message);
                } catch (Throwable th6) {
                    b.f4407a.f(message);
                    b.a(th6);
                }
                return true;
            }
            try {
                this.f4411a.handleMessage(message);
            } catch (Throwable th7) {
                b.f4407a.b(message);
                b.a(th7);
            }
            return true;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        e = arrayList;
        arrayList.add(new c("android\\.view\\.Choreographer", "Choreographer\\.java", "doFrame"));
        e.add(new c("android\\.view\\.inputmethod\\.InputMethodManager", "InputMethodManager\\.java", null));
    }

    public static void a(Throwable th) {
        a2.a aVar = f4408b;
        if (aVar != null) {
            if (f4410d) {
                try {
                    aVar.j();
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            }
            try {
                aVar.o(Looper.getMainLooper().getThread(), th);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            d();
            throw null;
        }
    }

    public static void b() {
        Class<?> cls = Class.forName("android.app.ActivityThread");
        Object invoke = cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
        Field declaredField = cls.getDeclaredField("mH");
        declaredField.setAccessible(true);
        Handler handler = (Handler) declaredField.get(invoke);
        Field declaredField2 = Handler.class.getDeclaredField("mCallback");
        declaredField2.setAccessible(true);
        declaredField2.set(handler, new a(handler));
    }

    public static void c(Throwable th) {
        StackTraceElement[] stackTrace;
        if (th == null || f4408b == null || (stackTrace = th.getStackTrace()) == null) {
            return;
        }
        for (int length = stackTrace.length - 1; length > -1 && stackTrace.length - length <= 20; length--) {
            StackTraceElement stackTraceElement = stackTrace[length];
            Iterator it = e.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                Pattern pattern = cVar.f4412a;
                if (pattern == null || pattern.matcher(stackTraceElement.getClassName()).matches()) {
                    Pattern pattern2 = cVar.f4413b;
                    if (pattern2 == null || pattern2.matcher(stackTraceElement.getFileName()).matches()) {
                        Pattern pattern3 = cVar.f4414c;
                        if (pattern3 == null || pattern3.matcher(stackTraceElement.getMethodName()).matches()) {
                            a2.a aVar = f4408b;
                            aVar.getClass();
                            try {
                                aVar.n(th);
                                return;
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void d() {
        f4410d = true;
        a2.a aVar = f4408b;
        if (aVar != null) {
            try {
                aVar.k();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        while (true) {
            try {
                Looper.loop();
            } catch (Throwable th2) {
                c(th2);
                if (f4408b != null) {
                    a2.a aVar2 = f4408b;
                    aVar2.getClass();
                    try {
                        aVar2.j();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
            }
        }
    }
}

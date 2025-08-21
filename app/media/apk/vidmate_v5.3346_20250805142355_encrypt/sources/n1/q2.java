package n1;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public class q2 implements t3.a {

    /* renamed from: c  reason: collision with root package name */
    public static q2 f3004c;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3005b;

    public /* synthetic */ q2(int i6) {
        this.f3005b = i6;
    }

    @Override // t3.a
    public void a(Message message) {
        switch (this.f3005b) {
            case 2:
                e(message);
                return;
            default:
                return;
        }
    }

    @Override // t3.a
    public void b(Message message) {
        switch (this.f3005b) {
            case 2:
                e(message);
                return;
            default:
                return;
        }
    }

    @Override // t3.a
    public void c(Message message) {
        switch (this.f3005b) {
            case 2:
                try {
                    Object obj = message.obj;
                    Field declaredField = obj.getClass().getDeclaredField("token");
                    declaredField.setAccessible(true);
                    d((IBinder) declaredField.get(obj));
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                try {
                    ((a.a) message.obj).getClass();
                    d(null);
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    try {
                        Object obj2 = message.obj;
                        d((IBinder) obj2.getClass().getDeclaredMethod("getActivityToken", new Class[0]).invoke(obj2, new Object[0]));
                        return;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        try {
                            Object obj3 = message.obj;
                            d((IBinder) obj3.getClass().getDeclaredField("mActivityToken").get(obj3));
                            return;
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                            return;
                        }
                    }
                }
        }
    }

    public void d(IBinder iBinder) {
        switch (this.f3005b) {
            case 2:
                Object invoke = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", new Class[0]).invoke(null, new Object[0]);
                Class<?> cls = invoke.getClass();
                Class<?> cls2 = Integer.TYPE;
                cls.getDeclaredMethod("finishActivity", IBinder.class, cls2, Intent.class, cls2).invoke(invoke, iBinder, 0, null, 0);
                return;
            default:
                Object invoke2 = ActivityManager.class.getDeclaredMethod("getService", new Class[0]).invoke(null, new Object[0]);
                Class<?> cls3 = invoke2.getClass();
                Class<?> cls4 = Integer.TYPE;
                Method declaredMethod = cls3.getDeclaredMethod("finishActivity", IBinder.class, cls4, Intent.class, cls4);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(invoke2, iBinder, 0, null, 0);
                return;
        }
    }

    public void e(Message message) {
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField("arg1");
            declaredField.setAccessible(true);
            d((IBinder) declaredField.get(obj));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t3.a
    public void f(Message message) {
        switch (this.f3005b) {
            case 2:
                e(message);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q2(int i6, int i7) {
        this(0);
        this.f3005b = i6;
        if (i6 != 1) {
        } else {
            this(1);
        }
    }
}

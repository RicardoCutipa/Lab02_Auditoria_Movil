package l1;

import android.app.ActivityManager;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.IBinder;
import android.os.Message;
import com.nemo.vidmate.MyApplication;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import y4.f;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class d implements t3.a, v2.e {

    /* renamed from: c  reason: collision with root package name */
    public static ConnectivityManager f2248c;

    /* renamed from: b  reason: collision with root package name */
    public final int f2249b;

    public /* synthetic */ d(int i6) {
        this.f2249b = i6;
    }

    @Override // t3.a
    public void a(Message message) {
        switch (this.f2249b) {
            case 4:
                try {
                    g((IBinder) message.obj);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                h(message);
                return;
        }
    }

    @Override // t3.a
    public void b(Message message) {
        switch (this.f2249b) {
            case 4:
                try {
                    g((IBinder) message.obj);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                h(message);
                return;
        }
    }

    @Override // t3.a
    public void c(Message message) {
        switch (this.f2249b) {
            case 4:
                try {
                    Object obj = message.obj;
                    Field declaredField = obj.getClass().getDeclaredField("token");
                    declaredField.setAccessible(true);
                    g((IBinder) declaredField.get(obj));
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                try {
                    Object obj2 = message.obj;
                    Field declaredField2 = obj2.getClass().getDeclaredField("token");
                    declaredField2.setAccessible(true);
                    g((IBinder) declaredField2.get(obj2));
                    return;
                } catch (Exception e6) {
                    e6.printStackTrace();
                    return;
                }
        }
    }

    @Override // v2.e
    public boolean d(String str, w2.a aVar, ArrayList arrayList) {
        int e = aVar.e();
        boolean z5 = true;
        if (e <= 0) {
            return true;
        }
        if (e >= 10000) {
            return false;
        }
        if (this.f2249b <= e) {
            z5 = false;
        }
        f.f("ISample: uv_filter sample, actionCode - " + str + ", result: " + z5 + ", app_ratio: " + this.f2249b + ", uv_ratio: " + e, "msg");
        return z5;
    }

    @Override // t3.a
    public void f(Message message) {
        switch (this.f2249b) {
            case 4:
                try {
                    g((IBinder) message.obj);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                h(message);
                return;
        }
    }

    public void g(IBinder iBinder) {
        switch (this.f2249b) {
            case 4:
                Object invoke = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", new Class[0]).invoke(null, new Object[0]);
                invoke.getClass().getDeclaredMethod("finishActivity", IBinder.class, Integer.TYPE, Intent.class, Boolean.TYPE).invoke(invoke, iBinder, 0, null, Boolean.FALSE);
                return;
            default:
                Object invoke2 = ActivityManager.class.getDeclaredMethod("getService", new Class[0]).invoke(null, new Object[0]);
                Class<?> cls = invoke2.getClass();
                Class<?> cls2 = Integer.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("finishActivity", IBinder.class, cls2, Intent.class, cls2);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(invoke2, iBinder, 0, null, 0);
                return;
        }
    }

    public void h(Message message) {
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField("arg1");
            declaredField.setAccessible(true);
            g((IBinder) declaredField.get(obj));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // v2.e
    public String name() {
        throw null;
    }

    public /* synthetic */ d(MyApplication myApplication) {
        this.f2249b = 2;
        if (f2248c == null) {
            try {
                f2248c = (ConnectivityManager) myApplication.getSystemService("connectivity");
            } catch (Exception unused) {
            }
        }
    }
}

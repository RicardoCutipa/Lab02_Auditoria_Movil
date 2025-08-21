package o;

import android.text.TextUtils;
import com.dywx.hybrid.bridge.CallBack;
import com.dywx.hybrid.bridge.EventListener;
import com.dywx.hybrid.bridge.HandlerMethodError;
import com.dywx.hybrid.bridge.ResultObject;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes2.dex */
public class h13 {
    public static final String f = "h13";
    public static b03 g = new b03();
    public BaseUrlHandler a;
    public Method b;
    public Object[] c;
    public String d;
    public String e;

    /* loaded from: classes2.dex */
    public class a {
        public a() {
        }

        public void onEvent(Object obj) {
            h13.this.g(obj);
        }
    }

    /* loaded from: classes2.dex */
    public class b {
        public final String a;

        public b(String str) {
            this.a = str;
        }

        public void a(Object obj) {
            h13.this.f(obj, this.a);
        }
    }

    public h13(BaseUrlHandler baseUrlHandler, Method method, String str, String str2) {
        this.a = baseUrlHandler;
        this.b = method;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.d = str + "/" + str2;
        }
        this.e = str;
    }

    public final boolean c(Annotation annotation) {
        if (annotation != null && annotation.annotationType() == CallBack.class) {
            return true;
        }
        return false;
    }

    public final boolean d(Annotation annotation) {
        if (annotation != null && annotation.annotationType() == EventListener.class) {
            return true;
        }
        return false;
    }

    public void e(String str, String str2) {
        Object invoke;
        h(str, str2);
        try {
            Object[] objArr = this.c;
            if (objArr != null && objArr.length != 0) {
                invoke = this.b.invoke(this.a, objArr);
                if (TextUtils.isEmpty(str2) && this.b.getReturnType() != Void.TYPE) {
                    f(invoke, str2);
                    return;
                }
            }
            invoke = this.b.invoke(this.a, null);
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (IllegalAccessException e) {
            throw new HandlerMethodError(e);
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            throw new HandlerMethodError(e2);
        } catch (InvocationTargetException e3) {
            throw new HandlerMethodError(e3);
        }
    }

    public final void f(Object obj, String str) {
        ResultObject resultObject = new ResultObject();
        if (obj instanceof Boolean) {
            resultObject.setValue(Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0));
        } else {
            resultObject.setValue(obj);
        }
        resultObject.setRes_sn(str);
        p05.b("").c(this.d, resultObject, this.a.getWebView());
    }

    public final void g(Object obj) {
        ResultObject resultObject = new ResultObject();
        if (obj instanceof Boolean) {
            resultObject.setValue(Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0));
        } else {
            resultObject.setValue(obj);
        }
        p05.b("").d("notifyWeb").c(this.e, resultObject, this.a.getWebView());
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01bd A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.h13.h(java.lang.String, java.lang.String):void");
    }
}

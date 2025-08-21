package com.dywx.hybrid.handler.base;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.dywx.hybrid.bridge.CallBack;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.HandlerMethodError;
import com.dywx.hybrid.bridge.Parameter;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import o.b03;
import o.h13;
import o.j58;
import o.jb6;
import o.nv3;
import o.ou3;
/* loaded from: classes2.dex */
public abstract class BaseUrlHandler {
    public static final String e = "BaseUrlHandler";
    public Activity a;
    public WebView b;
    public final HashMap c = new LinkedHashMap();
    public Method[] d;

    public final h13 a(String str, String str2) {
        h13 h13Var;
        Method[] methodArr = this.d;
        int length = methodArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                Method method = methodArr[i];
                if (method.getName().equals(str2)) {
                    d(method);
                    h13Var = new h13(this, method, str, str2);
                    break;
                }
                i++;
            } else {
                h13Var = null;
                break;
            }
        }
        if (h13Var != null) {
            return h13Var;
        }
        String str3 = e;
        Log.e(str3, str2 + " has no defined in native interface");
        throw new HandlerMethodError("non method matched");
    }

    public void addMethodParam(nv3 nv3Var, String str, String str2) {
        if (nv3Var == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        nv3Var.t(str, str2);
    }

    public final void b() {
        if (this.d == null) {
            this.d = getClass().getMethods();
        }
    }

    public final void c(String str, String str2, String str3, String str4) {
        String str5 = str + "/" + str2;
        h13 h13Var = (h13) this.c.get(str5);
        if (h13Var == null) {
            b();
            try {
                h13Var = a(str, str2);
                this.c.put(str5, h13Var);
            } catch (HandlerMethodError e2) {
                e2.printStackTrace();
            }
        }
        if (h13Var != null) {
            try {
                h13Var.e(str3, str4);
            } catch (HandlerMethodError e3) {
                e3.printStackTrace();
            }
        }
    }

    public final void d(Method method) {
        if (method.getAnnotation(HandlerMethod.class) != null) {
            return;
        }
        throw new HandlerMethodError(method.getName() + "can't be invoke by Javascript! @HandlerMethod annotation couldn't be found!");
    }

    public String getHandlerKey() {
        return getClass().getName();
    }

    public String getQueryParam(Uri uri, String str) {
        if (uri != null && !TextUtils.isEmpty(str)) {
            return uri.getQueryParameter(str);
        }
        return "";
    }

    public WebView getWebView() {
        return this.b;
    }

    public final void handleUrl(Uri uri) {
        c(uri.getHost(), uri.getPathSegments().get(0), uri.getQueryParameter("value"), uri.getQueryParameter("req_sn"));
    }

    @HandlerMethod
    @SuppressLint({"StaticFieldLeak"})
    public void mergeRequest(@Parameter("requestInfo") final ou3 ou3Var, @CallBack final h13.b bVar) {
        new AsyncTask() { // from class: com.dywx.hybrid.handler.base.BaseUrlHandler.1
            @Override // android.os.AsyncTask
            /* renamed from: a */
            public Void doInBackground(Void... voidArr) {
                List list = (List) new b03().o(ou3Var, new TypeToken<List<Object>>() { // from class: com.dywx.hybrid.handler.base.BaseUrlHandler.1.1
                }.getType());
                if (list != null) {
                    HashMap hashMap = new HashMap();
                    new jb6(BaseUrlHandler.this);
                    Iterator it2 = list.iterator();
                    if (!it2.hasNext()) {
                        bVar.a(hashMap);
                    } else {
                        j58.a(it2.next());
                        throw null;
                    }
                } else {
                    bVar.a(null);
                }
                return null;
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void setActivity(Activity activity) {
        this.a = activity;
    }

    public void setWebView(WebView webView) {
        this.b = webView;
    }

    public void addMethodParam(nv3 nv3Var, String str, boolean z) {
        if (nv3Var == null || TextUtils.isEmpty(str)) {
            return;
        }
        nv3Var.q(str, Boolean.valueOf(z));
    }

    public void addMethodParam(nv3 nv3Var, String str, Number number) {
        if (nv3Var == null || TextUtils.isEmpty(str) || number == null) {
            return;
        }
        nv3Var.s(str, number);
    }

    public void addMethodParam(nv3 nv3Var, String str, char c) {
        if (nv3Var == null || TextUtils.isEmpty(str)) {
            return;
        }
        nv3Var.r(str, Character.valueOf(c));
    }
}

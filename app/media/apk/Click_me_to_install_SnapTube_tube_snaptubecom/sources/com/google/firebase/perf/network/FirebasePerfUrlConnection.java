package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import o.ac8;
import o.b98;
import o.bp3;
import o.cp3;
import o.q35;
import o.r35;
/* loaded from: classes2.dex */
public class FirebasePerfUrlConnection {
    public static Object a(ac8 ac8Var, b98 b98Var, Timer timer) {
        timer.i();
        long f = timer.f();
        q35 c = q35.c(b98Var);
        try {
            URLConnection a = ac8Var.a();
            if (a instanceof HttpsURLConnection) {
                return new cp3((HttpsURLConnection) a, timer, c).getContent();
            }
            if (a instanceof HttpURLConnection) {
                return new bp3((HttpURLConnection) a, timer, c).getContent();
            }
            return a.getContent();
        } catch (IOException e) {
            c.z(f);
            c.D(timer.c());
            c.F(ac8Var.toString());
            r35.d(c);
            throw e;
        }
    }

    public static Object b(ac8 ac8Var, Class[] clsArr, b98 b98Var, Timer timer) {
        timer.i();
        long f = timer.f();
        q35 c = q35.c(b98Var);
        try {
            URLConnection a = ac8Var.a();
            if (a instanceof HttpsURLConnection) {
                return new cp3((HttpsURLConnection) a, timer, c).getContent(clsArr);
            }
            if (a instanceof HttpURLConnection) {
                return new bp3((HttpURLConnection) a, timer, c).getContent(clsArr);
            }
            return a.getContent(clsArr);
        } catch (IOException e) {
            c.z(f);
            c.D(timer.c());
            c.F(ac8Var.toString());
            r35.d(c);
            throw e;
        }
    }

    public static InputStream c(ac8 ac8Var, b98 b98Var, Timer timer) {
        timer.i();
        long f = timer.f();
        q35 c = q35.c(b98Var);
        try {
            URLConnection a = ac8Var.a();
            if (a instanceof HttpsURLConnection) {
                return new cp3((HttpsURLConnection) a, timer, c).getInputStream();
            }
            if (a instanceof HttpURLConnection) {
                return new bp3((HttpURLConnection) a, timer, c).getInputStream();
            }
            return a.getInputStream();
        } catch (IOException e) {
            c.z(f);
            c.D(timer.c());
            c.F(ac8Var.toString());
            r35.d(c);
            throw e;
        }
    }

    @Keep
    public static Object getContent(URL url) throws IOException {
        return a(new ac8(url), b98.k(), new Timer());
    }

    @Keep
    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new cp3((HttpsURLConnection) obj, new Timer(), q35.c(b98.k()));
        }
        if (obj instanceof HttpURLConnection) {
            return new bp3((HttpURLConnection) obj, new Timer(), q35.c(b98.k()));
        }
        return obj;
    }

    @Keep
    public static InputStream openStream(URL url) throws IOException {
        return c(new ac8(url), b98.k(), new Timer());
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return b(new ac8(url), clsArr, b98.k(), new Timer());
    }
}

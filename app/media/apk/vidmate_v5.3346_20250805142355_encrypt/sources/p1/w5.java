package p1;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.boost_multidex.Constants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class w5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final URL f4042a;

    /* renamed from: b  reason: collision with root package name */
    public final e4 f4043b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u5 f4044c;

    public w5(u5 u5Var, String str, URL url, e4 e4Var) {
        this.f4044c = u5Var;
        a1.n.d(str);
        this.f4042a = url;
        this.f4043b = e4Var;
    }

    public final void a(final int i6, final IOException iOException, final byte[] bArr, final Map map) {
        this.f4044c.i().a(new Runnable(this, i6, iOException, bArr, map) { // from class: p1.v5

            /* renamed from: a  reason: collision with root package name */
            public final w5 f3982a;

            /* renamed from: b  reason: collision with root package name */
            public final int f3983b;

            /* renamed from: c  reason: collision with root package name */
            public final Exception f3984c;

            /* renamed from: d  reason: collision with root package name */
            public final byte[] f3985d;

            {
                this.f3982a = this;
                this.f3983b = i6;
                this.f3984c = iOException;
                this.f3985d = bArr;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z5;
                List<ResolveInfo> queryIntentActivities;
                w5 w5Var = this.f3982a;
                int i7 = this.f3983b;
                Exception exc = this.f3984c;
                byte[] bArr2 = this.f3985d;
                m4 m4Var = w5Var.f4043b.f3507a;
                boolean z6 = true;
                if ((i7 == 200 || i7 == 204 || i7 == 304) && exc == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    m4Var.k().f3770j.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i7), exc);
                    return;
                }
                m4Var.m().f4038z.a(true);
                if (bArr2.length == 0) {
                    m4Var.k().f3774n.b("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr2));
                    String optString = jSONObject.optString("deeplink", "");
                    String optString2 = jSONObject.optString("gclid", "");
                    double optDouble = jSONObject.optDouble(Constants.KEY_TIME_STAMP, 0.0d);
                    if (TextUtils.isEmpty(optString)) {
                        m4Var.k().f3774n.b("Deferred Deep Link is empty.");
                        return;
                    }
                    c7 o6 = m4Var.o();
                    o6.d();
                    if (TextUtils.isEmpty(optString) || (queryIntentActivities = o6.l().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) == null || queryIntentActivities.isEmpty()) {
                        z6 = false;
                    }
                    if (!z6) {
                        m4Var.k().f3770j.c("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("gclid", optString2);
                    bundle.putString("_cis", "ddp");
                    m4Var.f3790p.D("auto", "_cmp", bundle);
                    c7 o7 = m4Var.o();
                    if (!TextUtils.isEmpty(optString) && o7.W(optString, optDouble)) {
                        o7.l().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                    }
                } catch (JSONException e) {
                    m4Var.k().f3767g.a(e, "Failed to parse the Deferred Deep Link response. exception");
                }
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> map;
        IOException e;
        ((m4) this.f4044c.f98b).i().z();
        int i6 = 0;
        try {
            httpURLConnection = this.f4044c.v(this.f4042a);
            try {
                i6 = httpURLConnection.getResponseCode();
                map = httpURLConnection.getHeaderFields();
            } catch (IOException e6) {
                e = e6;
                map = null;
            } catch (Throwable th2) {
                th = th2;
                map = null;
            }
        } catch (IOException e7) {
            e = e7;
            httpURLConnection = null;
            map = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            map = null;
        }
        try {
            byte[] w5 = u5.w(httpURLConnection);
            httpURLConnection.disconnect();
            a(i6, null, w5, map);
        } catch (IOException e8) {
            e = e8;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            a(i6, e, null, map);
        } catch (Throwable th4) {
            th = th4;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            a(i6, null, null, map);
            throw th;
        }
    }
}

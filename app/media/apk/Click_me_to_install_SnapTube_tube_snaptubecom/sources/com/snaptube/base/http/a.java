package com.snaptube.base.http;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonSyntaxException;
import com.snaptube.base.http.HostResolveResult;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import o.d03;
import o.di6;
import o.ee5;
import o.gk6;
import o.m73;
import o.nf3;
import o.qo1;
/* loaded from: classes3.dex */
public class a implements qo1 {
    public static final String d = "a";
    public static a e;
    public final ee5 c = new ee5.a().h(new C0376a()).c();

    /* renamed from: com.snaptube.base.http.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0376a implements qo1 {
        public C0376a() {
        }

        @Override // o.qo1
        public List lookup(String str) {
            ArrayList arrayList = new ArrayList();
            if (TextUtils.equals(str, "dns.google.com")) {
                InetAddress byName = InetAddress.getByName("8.8.8.8");
                InetAddress byName2 = InetAddress.getByName("8.8.4.4");
                arrayList.add(byName);
                arrayList.add(byName2);
                return arrayList;
            }
            return qo1.b.lookup(str);
        }
    }

    public static a a() {
        if (e == null) {
            e = new a();
        }
        return e;
    }

    public final di6 b(String str) {
        return new di6.a().t(new m73.a().F("https").r("dns.google.com").b("resolve").e("name", str).f()).b();
    }

    public final List c(String str) {
        List<HostResolveResult.Answer> answer;
        try {
            gk6 execute = FirebasePerfOkHttpClient.execute(this.c.a(b(str)));
            try {
                String string = execute.a().string();
                try {
                    String str2 = d;
                    ProductionEnv.debugLog(str2, "response string: " + string);
                    HostResolveResult hostResolveResult = (HostResolveResult) d03.b(string, HostResolveResult.class);
                    if (hostResolveResult == null) {
                        nf3 property = ReportPropertyBuilder.e().setEventName("Trigger").setAction("OkHttpDnsError").setProperty("arg1", str);
                        property.setProperty("arg3", execute.v()).setProperty("arg4", Integer.valueOf(execute.f()));
                        property.reportEvent();
                        return null;
                    } else if (hostResolveResult.getStatus() != 0 || (answer = hostResolveResult.getAnswer()) == null || answer.isEmpty()) {
                        return null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (HostResolveResult.Answer answer2 : answer) {
                            String data = answer2.getData();
                            try {
                                InetAddress byName = InetAddress.getByName(data);
                                String str3 = d;
                                ProductionEnv.debugLog(str3, "data: " + data + ", address: " + byName);
                                arrayList.add(byName);
                            } catch (Exception unused) {
                            }
                        }
                        return arrayList;
                    }
                } catch (JsonSyntaxException e2) {
                    e2.printStackTrace();
                    return null;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                return null;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    @Override // o.qo1
    public List lookup(String str) {
        try {
            return qo1.b.lookup(str);
        } catch (UnknownHostException e2) {
            List<InetAddress> c = c(str);
            if (c != null) {
                StringBuilder sb = new StringBuilder();
                for (InetAddress inetAddress : c) {
                    sb.append(inetAddress.toString());
                    sb.append(", ");
                }
                if (sb.length() >= 2) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                String str2 = d;
                ProductionEnv.debugLog(str2, "resolve address: " + sb.toString());
                return c;
            }
            throw e2;
        }
    }
}

package u1;

import a1.m;
import a1.n;
import a1.p;
import android.content.Context;
import android.text.TextUtils;
import e1.g;
import java.util.Arrays;
/* compiled from: FirebaseOptions.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final String f4499a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4500b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4501c;

    /* renamed from: d  reason: collision with root package name */
    public final String f4502d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final String f4503f;

    /* renamed from: g  reason: collision with root package name */
    public final String f4504g;

    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        n.i("ApplicationId must be set.", !g.a(str));
        this.f4500b = str;
        this.f4499a = str2;
        this.f4501c = str3;
        this.f4502d = str4;
        this.e = str5;
        this.f4503f = str6;
        this.f4504g = str7;
    }

    public static e a(Context context) {
        p pVar = new p(context);
        String a6 = pVar.a("google_app_id");
        if (TextUtils.isEmpty(a6)) {
            return null;
        }
        return new e(a6, pVar.a("google_api_key"), pVar.a("firebase_database_url"), pVar.a("ga_trackingId"), pVar.a("gcm_defaultSenderId"), pVar.a("google_storage_bucket"), pVar.a("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!m.a(this.f4500b, eVar.f4500b) || !m.a(this.f4499a, eVar.f4499a) || !m.a(this.f4501c, eVar.f4501c) || !m.a(this.f4502d, eVar.f4502d) || !m.a(this.e, eVar.e) || !m.a(this.f4503f, eVar.f4503f) || !m.a(this.f4504g, eVar.f4504g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4500b, this.f4499a, this.f4501c, this.f4502d, this.e, this.f4503f, this.f4504g});
    }

    public final String toString() {
        m.a aVar = new m.a(this);
        aVar.a(this.f4500b, "applicationId");
        aVar.a(this.f4499a, "apiKey");
        aVar.a(this.f4501c, "databaseUrl");
        aVar.a(this.e, "gcmSenderId");
        aVar.a(this.f4503f, "storageBucket");
        aVar.a(this.f4504g, "projectId");
        return aVar.toString();
    }
}

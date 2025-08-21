package t2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: FirebaseRemoteConfig.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final v1.c f4438a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f4439b;

    /* renamed from: c  reason: collision with root package name */
    public final u2.c f4440c;

    /* renamed from: d  reason: collision with root package name */
    public final u2.c f4441d;
    public final com.google.firebase.remoteconfig.internal.a e;

    /* renamed from: f  reason: collision with root package name */
    public final u2.e f4442f;

    /* renamed from: g  reason: collision with root package name */
    public final com.google.firebase.remoteconfig.internal.b f4443g;

    /* renamed from: h  reason: collision with root package name */
    public final m2.c f4444h;

    public a(m2.c cVar, v1.c cVar2, ExecutorService executorService, u2.c cVar3, u2.c cVar4, u2.c cVar5, com.google.firebase.remoteconfig.internal.a aVar, u2.e eVar, com.google.firebase.remoteconfig.internal.b bVar) {
        this.f4444h = cVar;
        this.f4438a = cVar2;
        this.f4439b = executorService;
        this.f4440c = cVar3;
        this.f4441d = cVar4;
        this.e = aVar;
        this.f4442f = eVar;
        this.f4443g = bVar;
    }

    public static ArrayList a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i6);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
            arrayList.add(hashMap);
        }
        return arrayList;
    }
}

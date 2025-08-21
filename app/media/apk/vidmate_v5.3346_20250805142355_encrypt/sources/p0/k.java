package p0;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
/* compiled from: MetadataBackendRegistry.java */
/* loaded from: classes.dex */
public final class k implements e {

    /* renamed from: a  reason: collision with root package name */
    public final a f3416a;

    /* renamed from: b  reason: collision with root package name */
    public final i f3417b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f3418c;

    /* compiled from: MetadataBackendRegistry.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f3419a;

        /* renamed from: b  reason: collision with root package name */
        public Map<String, String> f3420b = null;

        public a(Context context) {
            this.f3419a = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final p0.d a(java.lang.String r15) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.k.a.a(java.lang.String):p0.d");
        }
    }

    public k(Context context, i iVar) {
        a aVar = new a(context);
        this.f3418c = new HashMap();
        this.f3416a = aVar;
        this.f3417b = iVar;
    }

    @Override // p0.e
    public final synchronized l a(String str) {
        if (this.f3418c.containsKey(str)) {
            return (l) this.f3418c.get(str);
        }
        d a6 = this.f3416a.a(str);
        if (a6 == null) {
            return null;
        }
        i iVar = this.f3417b;
        l create = a6.create(new c(iVar.f3410a, iVar.f3411b, iVar.f3412c, str));
        this.f3418c.put(str, create);
        return create;
    }
}

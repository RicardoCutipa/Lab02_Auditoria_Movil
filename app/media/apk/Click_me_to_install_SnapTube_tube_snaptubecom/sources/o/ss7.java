package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.premium.sites.SiteInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes4.dex */
public final class ss7 implements sg3 {
    public static final a b = new a(null);
    public final Context a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ss7(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066 A[Catch: ExecutionException -> 0x006b, TryCatch #0 {ExecutionException -> 0x006b, blocks: (B:15:0x004d, B:17:0x0066, B:21:0x006f, B:22:0x0073, B:24:0x0079, B:26:0x0088, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:33:0x00b0), top: B:37:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f A[Catch: ExecutionException -> 0x006b, TryCatch #0 {ExecutionException -> 0x006b, blocks: (B:15:0x004d, B:17:0x0066, B:21:0x006f, B:22:0x0073, B:24:0x0079, B:26:0x0088, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:33:0x00b0), top: B:37:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7 A[Catch: ExecutionException -> 0x006b, TryCatch #0 {ExecutionException -> 0x006b, blocks: (B:15:0x004d, B:17:0x0066, B:21:0x006f, B:22:0x0073, B:24:0x0079, B:26:0x0088, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:33:0x00b0), top: B:37:0x004d }] */
    @Override // o.sg3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List a(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "query"
            o.cr3.f(r7, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            if (r8 == 0) goto L48
            java.util.List r8 = r6.c(r7)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r8 = r8.iterator()
        L1a:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L39
            java.lang.Object r3 = r8.next()
            r4 = r3
            o.ld7 r4 = (o.ld7) r4
            o.gf r5 = o.gf.a
            java.lang.String r4 = r4.d()
            boolean r4 = r5.b(r4)
            r4 = r4 ^ 1
            if (r4 == 0) goto L1a
            r2.add(r3)
            goto L1a
        L39:
            r0.addAll(r2)
            o.ts7$a r8 = o.ts7.a
            o.rg3 r8 = r8.d(r7)
            if (r8 == 0) goto L48
            r0.add(r8)
            goto L49
        L48:
            r8 = r1
        L49:
            o.dk r2 = r6.d(r7)
            o.zf7 r3 = com.snaptube.premium.app.PhoenixApplication.A()     // Catch: java.util.concurrent.ExecutionException -> L6b
            java.lang.Object r2 = r3.a(r2)     // Catch: java.util.concurrent.ExecutionException -> L6b
            com.snaptube.premium.search.model.BaseSuggestions r2 = (com.snaptube.premium.search.model.BaseSuggestions) r2     // Catch: java.util.concurrent.ExecutionException -> L6b
            com.snaptube.premium.manager.SearchHistoryManager r3 = com.snaptube.premium.manager.SearchHistoryManager.d()     // Catch: java.util.concurrent.ExecutionException -> L6b
            java.util.List r7 = r3.c(r7)     // Catch: java.util.concurrent.ExecutionException -> L6b
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.util.concurrent.ExecutionException -> L6b
            r3.<init>()     // Catch: java.util.concurrent.ExecutionException -> L6b
            if (r2 == 0) goto L6d
            java.util.List r1 = r2.getSuggestionsStringList()     // Catch: java.util.concurrent.ExecutionException -> L6b
            goto L6d
        L6b:
            r7 = move-exception
            goto Lba
        L6d:
            if (r1 == 0) goto L91
            java.util.Iterator r1 = r1.iterator()     // Catch: java.util.concurrent.ExecutionException -> L6b
        L73:
            boolean r2 = r1.hasNext()     // Catch: java.util.concurrent.ExecutionException -> L6b
            if (r2 == 0) goto L91
            java.lang.Object r2 = r1.next()     // Catch: java.util.concurrent.ExecutionException -> L6b
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.util.concurrent.ExecutionException -> L6b
            o.cr3.c(r7)     // Catch: java.util.concurrent.ExecutionException -> L6b
            boolean r4 = r7.contains(r2)     // Catch: java.util.concurrent.ExecutionException -> L6b
            if (r4 != 0) goto L73
            java.lang.String r4 = "commonSuggestion"
            o.cr3.e(r2, r4)     // Catch: java.util.concurrent.ExecutionException -> L6b
            r3.add(r2)     // Catch: java.util.concurrent.ExecutionException -> L6b
            goto L73
        L91:
            if (r8 == 0) goto La5
            java.lang.String r1 = r8.a()     // Catch: java.util.concurrent.ExecutionException -> L6b
            boolean r1 = r3.contains(r1)     // Catch: java.util.concurrent.ExecutionException -> L6b
            if (r1 != 0) goto La5
            java.lang.String r8 = r8.a()     // Catch: java.util.concurrent.ExecutionException -> L6b
            r1 = 0
            r3.add(r1, r8)     // Catch: java.util.concurrent.ExecutionException -> L6b
        La5:
            if (r7 == 0) goto Lb0
            o.ts7$a r8 = o.ts7.a     // Catch: java.util.concurrent.ExecutionException -> L6b
            java.util.List r7 = r8.f(r7)     // Catch: java.util.concurrent.ExecutionException -> L6b
            r0.addAll(r7)     // Catch: java.util.concurrent.ExecutionException -> L6b
        Lb0:
            o.ts7$a r7 = o.ts7.a     // Catch: java.util.concurrent.ExecutionException -> L6b
            java.util.List r7 = r7.g(r3)     // Catch: java.util.concurrent.ExecutionException -> L6b
            r0.addAll(r7)     // Catch: java.util.concurrent.ExecutionException -> L6b
            return r0
        Lba:
            r7.printStackTrace()
            java.util.List r7 = o.vu0.j()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ss7.a(java.lang.String, boolean):java.util.List");
    }

    public final void b(ArrayList arrayList, List list) {
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
    }

    public final List c(String str) {
        if (str.length() < 3) {
            return vu0.j();
        }
        ArrayList arrayList = new ArrayList(2);
        List<SiteInfo> e = e();
        int i = 0;
        if (e != null) {
            for (SiteInfo siteInfo : e) {
                if (ts7.a.c(siteInfo.getUrl(), str)) {
                    String title = siteInfo.getTitle();
                    String url = siteInfo.getUrl();
                    cr3.e(url, "siteInfo.url");
                    arrayList.add(new ld7(title, url, siteInfo.getLargeIconUrl()));
                    i++;
                    if (i >= 2) {
                        return arrayList;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        com.snaptube.premium.sites.b h = com.snaptube.premium.sites.b.h(this.a);
        b(arrayList2, h.u());
        b(arrayList2, h.s());
        if (arrayList2.size() > 0) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                SiteInfo siteInfo2 = (SiteInfo) it2.next();
                if (ts7.a.c(siteInfo2.getUrl(), str)) {
                    String title2 = siteInfo2.getTitle();
                    String url2 = siteInfo2.getUrl();
                    cr3.e(url2, "siteInfo.url");
                    ld7 ld7Var = new ld7(title2, url2, siteInfo2.getSmallIconUrl());
                    if (arrayList.contains(ld7Var)) {
                        continue;
                    } else {
                        arrayList.add(ld7Var);
                        i++;
                        if (i >= 2) {
                            return arrayList;
                        }
                    }
                }
            }
        }
        List<t33> u = com.snaptube.premium.web.history.a.b.a(this.a).u(str, 3 - i);
        if (u.isEmpty()) {
            return arrayList;
        }
        for (t33 t33Var : u) {
            if (!arrayList.contains(new ld7(t33Var.b(), t33Var.c(), null))) {
                arrayList.add(new ld7(t33Var.b(), t33Var.c(), null));
                i++;
                if (i >= 2) {
                    break;
                }
            }
        }
        return arrayList;
    }

    public final dk d(String str) {
        zz6 zz6Var = new zz6(str);
        ((a07) zz6Var.c()).i(str);
        return zz6Var;
    }

    public final List e() {
        String N = di2.N(this.a, "full_sites.json");
        if (TextUtils.isEmpty(N)) {
            return null;
        }
        SiteInfo[] siteInfoArr = (SiteInfo[]) e03.a().k(N, SiteInfo[].class);
        cr3.e(siteInfoArr, "sitesArray");
        return ArraysKt___ArraysKt.T(siteInfoArr);
    }
}

package i5;

import g5.b0;
import g5.p;
import g5.r;
import g5.u;
import g5.v;
import g5.x;
import java.util.ArrayList;
import java.util.Collections;
import k5.f;
/* compiled from: CacheInterceptor.java */
/* loaded from: classes.dex */
public final class b implements r {
    public b(e eVar) {
    }

    public static boolean b(String str) {
        if (!"Content-Length".equalsIgnoreCase(str) && !"Content-Encoding".equalsIgnoreCase(str) && !"Content-Type".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static boolean c(String str) {
        if (!"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    public static b0 d(b0 b0Var) {
        if (b0Var != null && b0Var.f1550g != null) {
            b0.a aVar = new b0.a(b0Var);
            aVar.f1562g = null;
            return aVar.a();
        }
        return b0Var;
    }

    @Override // g5.r
    public final b0 a(f fVar) {
        System.currentTimeMillis();
        x xVar = fVar.f2188f;
        d dVar = new d(xVar, null);
        if (dVar.f1982a != null) {
            g5.c cVar = xVar.f1762f;
            if (cVar == null) {
                cVar = g5.c.a(xVar.f1760c);
                xVar.f1762f = cVar;
            }
            if (cVar.f1576j) {
                dVar = new d(null, null);
            }
        }
        x xVar2 = dVar.f1982a;
        b0 b0Var = dVar.f1983b;
        if (xVar2 == null && b0Var == null) {
            b0.a aVar = new b0.a();
            aVar.f1557a = fVar.f2188f;
            aVar.f1558b = v.f1745c;
            aVar.f1559c = 504;
            aVar.f1560d = "Unsatisfiable Request (only-if-cached)";
            aVar.f1562g = h5.c.f1849c;
            aVar.f1566k = -1L;
            aVar.f1567l = System.currentTimeMillis();
            return aVar.a();
        } else if (xVar2 == null) {
            b0Var.getClass();
            b0.a aVar2 = new b0.a(b0Var);
            b0 d2 = d(b0Var);
            if (d2 != null) {
                b0.a.b("cacheResponse", d2);
            }
            aVar2.f1564i = d2;
            return aVar2.a();
        } else {
            b0 a6 = fVar.a(xVar2);
            if (b0Var != null) {
                if (a6.f1547c == 304) {
                    b0.a aVar3 = new b0.a(b0Var);
                    p pVar = b0Var.f1549f;
                    p pVar2 = a6.f1549f;
                    ArrayList arrayList = new ArrayList(20);
                    int length = pVar.f1659a.length / 2;
                    for (int i6 = 0; i6 < length; i6++) {
                        String d6 = pVar.d(i6);
                        String f6 = pVar.f(i6);
                        if ((!"Warning".equalsIgnoreCase(d6) || !f6.startsWith("1")) && (b(d6) || !c(d6) || pVar2.c(d6) == null)) {
                            h5.a.f1845a.getClass();
                            arrayList.add(d6);
                            arrayList.add(f6.trim());
                        }
                    }
                    int length2 = pVar2.f1659a.length / 2;
                    for (int i7 = 0; i7 < length2; i7++) {
                        String d7 = pVar2.d(i7);
                        if (!b(d7) && c(d7)) {
                            u.a aVar4 = h5.a.f1845a;
                            String f7 = pVar2.f(i7);
                            aVar4.getClass();
                            arrayList.add(d7);
                            arrayList.add(f7.trim());
                        }
                    }
                    p.a aVar5 = new p.a();
                    Collections.addAll(aVar5.f1660a, (String[]) arrayList.toArray(new String[arrayList.size()]));
                    aVar3.f1561f = aVar5;
                    aVar3.f1566k = a6.f1554k;
                    aVar3.f1567l = a6.f1555l;
                    b0 d8 = d(b0Var);
                    if (d8 != null) {
                        b0.a.b("cacheResponse", d8);
                    }
                    aVar3.f1564i = d8;
                    b0 d9 = d(a6);
                    if (d9 != null) {
                        b0.a.b("networkResponse", d9);
                    }
                    aVar3.f1563h = d9;
                    aVar3.a();
                    a6.f1550g.close();
                    throw null;
                }
                h5.c.d(b0Var.f1550g);
            }
            b0.a aVar6 = new b0.a(a6);
            b0 d10 = d(b0Var);
            if (d10 != null) {
                b0.a.b("cacheResponse", d10);
            }
            aVar6.f1564i = d10;
            b0 d11 = d(a6);
            if (d11 != null) {
                b0.a.b("networkResponse", d11);
            }
            aVar6.f1563h = d11;
            return aVar6.a();
        }
    }
}

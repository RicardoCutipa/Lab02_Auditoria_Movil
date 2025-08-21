package p1;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import n1.b0;
import n1.c0;
import n1.d0;
import n1.f0;
import n1.i3;
import n1.k0;
import n1.l0;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class h4 extends w6 implements b {
    public final d.b e;

    /* renamed from: f  reason: collision with root package name */
    public final d.b f3595f;

    /* renamed from: g  reason: collision with root package name */
    public final d.b f3596g;

    /* renamed from: h  reason: collision with root package name */
    public final d.b f3597h;

    /* renamed from: i  reason: collision with root package name */
    public final d.b f3598i;

    /* renamed from: j  reason: collision with root package name */
    public final d.b f3599j;

    public h4(v6 v6Var) {
        super(v6Var);
        this.e = new d.b();
        this.f3595f = new d.b();
        this.f3596g = new d.b();
        this.f3597h = new d.b();
        this.f3599j = new d.b();
        this.f3598i = new d.b();
    }

    public static d.b x(n1.l0 l0Var) {
        d.b bVar = new d.b();
        for (n1.m0 m0Var : l0Var.B()) {
            bVar.put(m0Var.u(), m0Var.v());
        }
        return bVar;
    }

    public final void A(String str, String str2, byte[] bArr) {
        byte[] bArr2;
        Integer num;
        boolean z5;
        String str3;
        boolean z6;
        boolean z7;
        boolean z8;
        s();
        n();
        a1.n.d(str);
        l0.a t6 = z(str, bArr).t();
        B(str, t6);
        this.f3597h.put(str, (n1.l0) t6.m());
        this.f3599j.put(str, str2);
        this.e.put(str, x((n1.l0) t6.m()));
        d w5 = w();
        ArrayList arrayList = new ArrayList(Collections.unmodifiableList(((n1.l0) t6.f2874b).D()));
        w5.getClass();
        String str4 = "app_id=? and audience_id=?";
        int i6 = 0;
        while (i6 < arrayList.size()) {
            b0.a t7 = ((n1.b0) arrayList.get(i6)).t();
            if (((n1.b0) t7.f2874b).D() != 0) {
                int i7 = 0;
                while (i7 < ((n1.b0) t7.f2874b).D()) {
                    c0.a t8 = ((n1.b0) t7.f2874b).z(i7).t();
                    c0.a aVar = (c0.a) ((i3.a) t8.clone());
                    String s6 = c1.a.s(((n1.c0) t8.f2874b).z(), u1.a.f4473k, u1.a.f4474l);
                    if (s6 != null) {
                        if (aVar.f2875c) {
                            aVar.k();
                            aVar.f2875c = false;
                        }
                        n1.c0.w((n1.c0) aVar.f2874b, s6);
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    int i8 = 0;
                    while (i8 < ((n1.c0) t8.f2874b).B()) {
                        n1.d0 u5 = ((n1.c0) t8.f2874b).u(i8);
                        c0.a aVar2 = t8;
                        l0.a aVar3 = t6;
                        String str5 = str4;
                        String s7 = c1.a.s(u5.C(), c1.a.f365n, c1.a.f366o);
                        if (s7 != null) {
                            d0.a t9 = u5.t();
                            if (t9.f2875c) {
                                t9.k();
                                z8 = false;
                                t9.f2875c = false;
                            } else {
                                z8 = false;
                            }
                            n1.d0.u((n1.d0) t9.f2874b, s7);
                            n1.d0 d0Var = (n1.d0) t9.m();
                            if (aVar.f2875c) {
                                aVar.k();
                                aVar.f2875c = z8;
                            }
                            n1.c0.v((n1.c0) aVar.f2874b, i8, d0Var);
                            z7 = true;
                        }
                        i8++;
                        t8 = aVar2;
                        t6 = aVar3;
                        str4 = str5;
                    }
                    l0.a aVar4 = t6;
                    String str6 = str4;
                    if (z7) {
                        if (t7.f2875c) {
                            t7.k();
                            t7.f2875c = false;
                        }
                        n1.b0.v((n1.b0) t7.f2874b, i7, (n1.c0) aVar.m());
                        arrayList.set(i6, (n1.b0) t7.m());
                    }
                    i7++;
                    t6 = aVar4;
                    str4 = str6;
                }
            }
            l0.a aVar5 = t6;
            String str7 = str4;
            if (((n1.b0) t7.f2874b).B() != 0) {
                for (int i9 = 0; i9 < ((n1.b0) t7.f2874b).B(); i9++) {
                    n1.f0 u6 = ((n1.b0) t7.f2874b).u(i9);
                    String s8 = c1.a.s(u6.x(), c1.a.f369r, c1.a.f370s);
                    if (s8 != null) {
                        f0.a t10 = u6.t();
                        if (t10.f2875c) {
                            t10.k();
                            z6 = false;
                            t10.f2875c = false;
                        } else {
                            z6 = false;
                        }
                        n1.f0.u((n1.f0) t10.f2874b, s8);
                        if (t7.f2875c) {
                            t7.k();
                            t7.f2875c = z6;
                        }
                        n1.b0.w((n1.b0) t7.f2874b, i9, (n1.f0) t10.m());
                        arrayList.set(i6, (n1.b0) t7.m());
                    }
                }
            }
            i6++;
            t6 = aVar5;
            str4 = str7;
        }
        l0.a aVar6 = t6;
        String str8 = str4;
        w5.s();
        w5.n();
        a1.n.d(str);
        SQLiteDatabase y5 = w5.y();
        y5.beginTransaction();
        try {
            w5.s();
            w5.n();
            a1.n.d(str);
            SQLiteDatabase y6 = w5.y();
            y6.delete("property_filters", "app_id=?", new String[]{str});
            y6.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                n1.b0 b0Var = (n1.b0) it.next();
                w5.s();
                w5.n();
                a1.n.d(str);
                a1.n.g(b0Var);
                if (!b0Var.x()) {
                    w5.k().f3770j.a(m3.x(str), "Audience with no ID. appId");
                } else {
                    int y7 = b0Var.y();
                    Iterator<E> it2 = b0Var.C().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((n1.c0) it2.next()).x()) {
                                w5.k().f3770j.c("Event filter with no ID. Audience definition ignored. appId, audienceId", m3.x(str), Integer.valueOf(y7));
                                break;
                            }
                        } else {
                            Iterator<n1.f0> it3 = b0Var.A().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (!it3.next().v()) {
                                        w5.k().f3770j.c("Property filter with no ID. Audience definition ignored. appId, audienceId", m3.x(str), Integer.valueOf(y7));
                                        break;
                                    }
                                } else {
                                    Iterator<E> it4 = b0Var.C().iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (!w5.R(str, y7, (n1.c0) it4.next())) {
                                                z5 = false;
                                                break;
                                            }
                                        } else {
                                            z5 = true;
                                            break;
                                        }
                                    }
                                    if (z5) {
                                        Iterator<n1.f0> it5 = b0Var.A().iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                if (!w5.S(str, y7, it5.next())) {
                                                    z5 = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z5) {
                                        w5.s();
                                        w5.n();
                                        a1.n.d(str);
                                        SQLiteDatabase y8 = w5.y();
                                        str3 = str8;
                                        y8.delete("property_filters", str3, new String[]{str, String.valueOf(y7)});
                                        y8.delete("event_filters", str3, new String[]{str, String.valueOf(y7)});
                                    } else {
                                        str3 = str8;
                                    }
                                    str8 = str3;
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                n1.b0 b0Var2 = (n1.b0) it6.next();
                if (b0Var2.x()) {
                    num = Integer.valueOf(b0Var2.y());
                } else {
                    num = null;
                }
                arrayList2.add(num);
            }
            w5.b0(str, arrayList2);
            y5.setTransactionSuccessful();
            try {
                if (aVar6.f2875c) {
                    aVar6.k();
                    aVar6.f2875c = false;
                }
                n1.l0.v((n1.l0) aVar6.f2874b);
                bArr2 = ((n1.l0) aVar6.m()).j();
            } catch (RuntimeException e) {
                k().f3770j.c("Unable to serialize reduced-size config. Storing full config instead. appId", m3.x(str), e);
                bArr2 = bArr;
            }
            d w6 = w();
            a1.n.d(str);
            w6.n();
            w6.s();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArr2);
            try {
                if (w6.y().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    w6.k().f3767g.a(m3.x(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e6) {
                w6.k().f3767g.c("Error storing remote config. appId", m3.x(str), e6);
            }
            this.f3597h.put(str, (n1.l0) aVar6.m());
        } finally {
            y5.endTransaction();
        }
    }

    public final void B(String str, l0.a aVar) {
        d.b bVar = new d.b();
        d.b bVar2 = new d.b();
        d.b bVar3 = new d.b();
        for (int i6 = 0; i6 < ((n1.l0) aVar.f2874b).C(); i6++) {
            k0.a t6 = ((n1.l0) aVar.f2874b).u(i6).t();
            if (TextUtils.isEmpty(t6.n())) {
                k().f3770j.b("EventConfig contained null event name");
            } else {
                String s6 = c1.a.s(t6.n(), u1.a.f4473k, u1.a.f4474l);
                if (!TextUtils.isEmpty(s6)) {
                    if (t6.f2875c) {
                        t6.k();
                        t6.f2875c = false;
                    }
                    n1.k0.v((n1.k0) t6.f2874b, s6);
                    if (aVar.f2875c) {
                        aVar.k();
                        aVar.f2875c = false;
                    }
                    n1.l0.w((n1.l0) aVar.f2874b, i6, (n1.k0) t6.m());
                }
                bVar.put(t6.n(), Boolean.valueOf(((n1.k0) t6.f2874b).w()));
                bVar2.put(t6.n(), Boolean.valueOf(((n1.k0) t6.f2874b).x()));
                if (((n1.k0) t6.f2874b).y()) {
                    if (((n1.k0) t6.f2874b).z() >= 2 && ((n1.k0) t6.f2874b).z() <= 65535) {
                        bVar3.put(t6.n(), Integer.valueOf(((n1.k0) t6.f2874b).z()));
                    } else {
                        k().f3770j.c("Invalid sampling rate. Event name, sample rate", t6.n(), Integer.valueOf(((n1.k0) t6.f2874b).z()));
                    }
                }
            }
        }
        this.f3595f.put(str, bVar);
        this.f3596g.put(str, bVar2);
        this.f3598i.put(str, bVar3);
    }

    public final boolean C(String str, String str2) {
        Boolean bool;
        n();
        G(str);
        if ("1".equals(g(str, "measurement.upload.blacklist_internal")) && c7.s0(str2)) {
            return true;
        }
        if ("1".equals(g(str, "measurement.upload.blacklist_public")) && c7.V(str2)) {
            return true;
        }
        Map map = (Map) this.f3595f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean D(String str, String str2) {
        Boolean bool;
        n();
        G(str);
        if ("ecommerce_purchase".equals(str2)) {
            return true;
        }
        n1.b7.b();
        if (r().x(null, m.J0) && ("purchase".equals(str2) || "refund".equals(str2))) {
            return true;
        }
        Map map = (Map) this.f3596g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int E(String str, String str2) {
        Integer num;
        n();
        G(str);
        Map map = (Map) this.f3598i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final long F(String str) {
        String g6 = g(str, "measurement.account.time_zone_offset_minutes");
        if (!TextUtils.isEmpty(g6)) {
            try {
                return Long.parseLong(g6);
            } catch (NumberFormatException e) {
                k().f3770j.c("Unable to parse timezone offset. appId", m3.x(str), e);
                return 0L;
            }
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(java.lang.String r12) {
        /*
            r11 = this;
            r11.s()
            r11.n()
            a1.n.d(r12)
            d.b r0 = r11.f3597h
            java.lang.Object r0 = r0.get(r12)
            if (r0 != 0) goto Ld6
            p1.d r0 = r11.w()
            r0.getClass()
            a1.n.d(r12)
            r0.n()
            r0.s()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r0.y()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L68
            java.lang.String r3 = "apps"
            java.lang.String r4 = "remote_config"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L68
            java.lang.String r5 = "app_id=?"
            r6 = 1
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L68
            r10 = 0
            r6[r10] = r12     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L68
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L68
            boolean r3 = r2.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L64 java.lang.Throwable -> Lce
            if (r3 != 0) goto L47
            r2.close()
            goto L7f
        L47:
            byte[] r3 = r2.getBlob(r10)     // Catch: android.database.sqlite.SQLiteException -> L64 java.lang.Throwable -> Lce
            boolean r4 = r2.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L64 java.lang.Throwable -> Lce
            if (r4 == 0) goto L60
            p1.m3 r4 = r0.k()     // Catch: android.database.sqlite.SQLiteException -> L64 java.lang.Throwable -> Lce
            p1.o3 r4 = r4.f3767g     // Catch: android.database.sqlite.SQLiteException -> L64 java.lang.Throwable -> Lce
            java.lang.String r5 = "Got multiple records for app config, expected one. appId"
            p1.q3 r6 = p1.m3.x(r12)     // Catch: android.database.sqlite.SQLiteException -> L64 java.lang.Throwable -> Lce
            r4.a(r6, r5)     // Catch: android.database.sqlite.SQLiteException -> L64 java.lang.Throwable -> Lce
        L60:
            r2.close()
            goto L80
        L64:
            r3 = move-exception
            goto L6b
        L66:
            r12 = move-exception
            goto Ld0
        L68:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L6b:
            p1.m3 r0 = r0.k()     // Catch: java.lang.Throwable -> Lce
            p1.o3 r0 = r0.f3767g     // Catch: java.lang.Throwable -> Lce
            java.lang.String r4 = "Error querying remote config. appId"
            p1.q3 r5 = p1.m3.x(r12)     // Catch: java.lang.Throwable -> Lce
            r0.c(r4, r5, r3)     // Catch: java.lang.Throwable -> Lce
            if (r2 == 0) goto L7f
            r2.close()
        L7f:
            r3 = r1
        L80:
            if (r3 != 0) goto La1
            d.b r0 = r11.e
            r0.put(r12, r1)
            d.b r0 = r11.f3595f
            r0.put(r12, r1)
            d.b r0 = r11.f3596g
            r0.put(r12, r1)
            d.b r0 = r11.f3597h
            r0.put(r12, r1)
            d.b r0 = r11.f3599j
            r0.put(r12, r1)
            d.b r0 = r11.f3598i
            r0.put(r12, r1)
            return
        La1:
            n1.l0 r0 = r11.z(r12, r3)
            n1.i3$a r0 = r0.t()
            n1.l0$a r0 = (n1.l0.a) r0
            r11.B(r12, r0)
            d.b r2 = r11.e
            n1.i3 r3 = r0.m()
            n1.l0 r3 = (n1.l0) r3
            d.b r3 = x(r3)
            r2.put(r12, r3)
            d.b r2 = r11.f3597h
            n1.i3 r0 = r0.m()
            n1.l0 r0 = (n1.l0) r0
            r2.put(r12, r0)
            d.b r0 = r11.f3599j
            r0.put(r12, r1)
            goto Ld6
        Lce:
            r12 = move-exception
            r1 = r2
        Ld0:
            if (r1 == 0) goto Ld5
            r1.close()
        Ld5:
            throw r12
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.h4.G(java.lang.String):void");
    }

    @Override // p1.b
    public final String g(String str, String str2) {
        n();
        G(str);
        Map map = (Map) this.e.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // p1.w6
    public final boolean u() {
        return false;
    }

    public final n1.l0 y(String str) {
        s();
        n();
        a1.n.d(str);
        G(str);
        return (n1.l0) this.f3597h.get(str);
    }

    public final n1.l0 z(String str, byte[] bArr) {
        Long l6;
        if (bArr == null) {
            return n1.l0.G();
        }
        try {
            n1.l0 l0Var = (n1.l0) ((l0.a) z6.H(n1.l0.F(), bArr)).m();
            o3 o3Var = k().f3775o;
            String str2 = null;
            if (l0Var.x()) {
                l6 = Long.valueOf(l0Var.y());
            } else {
                l6 = null;
            }
            if (l0Var.z()) {
                str2 = l0Var.A();
            }
            o3Var.c("Parsed config. version, gmp_app_id", l6, str2);
            return l0Var;
        } catch (RuntimeException e) {
            k().f3770j.c("Unable to merge remote config. appId", m3.x(str), e);
            return n1.l0.G();
        } catch (n1.p3 e6) {
            k().f3770j.c("Unable to merge remote config. appId", m3.x(str), e6);
            return n1.l0.G();
        }
    }
}

package com.snaptube.extractor.pluginlib.youtube.potoken;

import com.snaptube.extractor.pluginlib.youtube.potoken.exception.BadWebViewException;
import com.snaptube.extractor.pluginlib.youtube.potoken.exception.PoTokenException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.c;
import o.az5;
import o.bz5;
import o.cr3;
import o.dd8;
import o.i14;
import o.rl1;
import o.tu2;
import o.xy5;
import o.yy5;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class BotGuardPoTokenProvider implements yy5 {
    public static boolean c;
    public static String d;
    public static String e;
    public static xy5 f;
    public static az5 h;
    public static final BotGuardPoTokenProvider a = new BotGuardPoTokenProvider();
    public static final i14 b = kotlin.b.b(new tu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.BotGuardPoTokenProvider$webViewSupported$2
        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(rl1.a());
        }
    });
    public static final AtomicInteger g = new AtomicInteger();

    /* loaded from: classes3.dex */
    public static final class a {
        public static final a a = new a();
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public final Object a;
        public final Object b;
        public final Object c;
        public final Object d;

        public b(Object obj, Object obj2, Object obj3, Object obj4) {
            this.a = obj;
            this.b = obj2;
            this.c = obj3;
            this.d = obj4;
        }

        public final Object a() {
            return this.a;
        }

        public final Object b() {
            return this.b;
        }

        public final Object c() {
            return this.c;
        }

        public final Object d() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b) && cr3.a(this.c, bVar.c) && cr3.a(this.d, bVar.d);
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.a;
            int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Object obj2 = this.b;
            int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
            Object obj3 = this.c;
            int hashCode3 = (hashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
            Object obj4 = this.d;
            return hashCode3 + (obj4 != null ? obj4.hashCode() : 0);
        }

        public String toString() {
            return "Quadruple(t1=" + this.a + ", t2=" + this.b + ", t3=" + this.c + ", t4=" + this.d + ')';
        }
    }

    public static final void e(xy5 xy5Var) {
        cr3.f(xy5Var, "$it");
        try {
            Result.a aVar = Result.Companion;
            xy5Var.close();
            Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.m508constructorimpl(c.a(th));
        }
    }

    @Override // o.yy5
    public az5 a(String str) {
        az5 az5Var = h;
        if (az5Var != null) {
            return az5Var;
        }
        az5 b2 = bz5.b();
        if (b2 != null) {
            d = b2.c;
            e = b2.b;
            h = b2;
            return b2;
        } else if (f() && !c) {
            if (g.get() < 3) {
                try {
                    return d(str, false);
                } catch (Throwable th) {
                    if (th instanceof BadWebViewException) {
                        c = true;
                    }
                    throw th;
                }
            }
            throw new PoTokenException("fail times reach max");
        } else {
            throw new PoTokenException("WebView not work");
        }
    }

    @Override // o.yy5
    public az5 b(String str) {
        return h;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:4:0x0003, B:7:0x0009, B:15:0x001b, B:17:0x002d, B:22:0x0068, B:28:0x0096, B:30:0x009c, B:31:0x00bb, B:32:0x00e3, B:33:0x00e4, B:34:0x010c, B:35:0x010d, B:24:0x006e, B:18:0x0035), top: B:41:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o.az5 d(java.lang.String r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.extractor.pluginlib.youtube.potoken.BotGuardPoTokenProvider.d(java.lang.String, boolean):o.az5");
    }

    public final boolean f() {
        return ((Boolean) b.getValue()).booleanValue();
    }
}

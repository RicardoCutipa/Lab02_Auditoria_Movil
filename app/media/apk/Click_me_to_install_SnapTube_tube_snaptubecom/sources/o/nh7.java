package o;

import com.snaptube.premium.configs.Config;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public abstract class nh7 {
    public static final a g = new a(null);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String a(String str) {
            cr3.f(str, "key");
            int hashCode = str.hashCode();
            if (hashCode != -1609903811) {
                if (hashCode != -1159089597) {
                    if (hashCode == -403628721 && str.equals("key.facebook_login_url")) {
                        return "https://m.facebook.com/login";
                    }
                } else if (str.equals("key.tiktok_login_url")) {
                    return "https://www.tiktok.com/login";
                }
            } else if (str.equals("key.instagram_login_url")) {
                return "https://www.instagram.com/accounts/login";
            }
            return "";
        }

        public final nh7 b(String str) {
            cr3.f(str, "key");
            c cVar = c.h;
            if (!cr3.a(str, cVar.b())) {
                b bVar = b.h;
                if (!cr3.a(str, bVar.b())) {
                    d dVar = d.h;
                    if (!cr3.a(str, dVar.b())) {
                        return null;
                    }
                    return dVar;
                }
                return bVar;
            }
            return cVar;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends nh7 {
        public static final b h = new b();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b() {
            /*
                r9 = this;
                java.lang.String r0 = "key.facebook_login_url"
                java.lang.String r4 = com.snaptube.premium.configs.Config.U1(r0)
                java.lang.String r0 = "getSocialSiteLoginUrl(KEY_FACEBOOK_LOGIN_URL)"
                o.cr3.e(r4, r0)
                java.lang.String r7 = "facebook"
                r8 = 0
                java.lang.String r2 = "client_facebook"
                java.lang.String r3 = "https://www.facebook.com"
                java.lang.String r5 = "site:facebook.com"
                r6 = 2131231429(0x7f0802c5, float:1.8078939E38)
                r1 = r9
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.nh7.b.<init>():void");
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends nh7 {
        public static final c h = new c();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c() {
            /*
                r9 = this;
                java.lang.String r0 = "key.instagram_login_url"
                java.lang.String r4 = com.snaptube.premium.configs.Config.U1(r0)
                java.lang.String r0 = "getSocialSiteLoginUrl(KEY_INSTAGRAM_LOGIN_URL)"
                o.cr3.e(r4, r0)
                java.lang.String r7 = "instagram"
                r8 = 0
                java.lang.String r2 = "client_instagram"
                java.lang.String r3 = "https://www.instagram.com"
                java.lang.String r5 = "site:instagram.com"
                r6 = 2131231508(0x7f080314, float:1.80791E38)
                r1 = r9
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.nh7.c.<init>():void");
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends nh7 {
        public static final d h = new d();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public d() {
            /*
                r9 = this;
                java.lang.String r0 = "key.tiktok_login_url"
                java.lang.String r4 = com.snaptube.premium.configs.Config.U1(r0)
                java.lang.String r0 = "getSocialSiteLoginUrl(KEY_TIKTOK_LOGIN_URL)"
                o.cr3.e(r4, r0)
                java.lang.String r7 = "tiktok"
                r8 = 0
                java.lang.String r2 = "client_tiktok"
                java.lang.String r3 = "https://www.tiktok.com"
                java.lang.String r5 = "site:tiktok.com"
                r6 = 2131231841(0x7f080461, float:1.8079774E38)
                r1 = r9
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.nh7.d.<init>():void");
        }
    }

    public /* synthetic */ nh7(String str, String str2, String str3, String str4, int i, String str5, nf1 nf1Var) {
        this(str, str2, str3, str4, i, str5);
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.f;
    }

    public final int e() {
        return this.e;
    }

    public final String f() {
        return this.d;
    }

    public final boolean g() {
        return dd7.b(this.b);
    }

    public final boolean h() {
        if (cr3.a(this, c.h)) {
            return Config.H3();
        }
        if (cr3.a(this, b.h)) {
            return Config.u3();
        }
        if (cr3.a(this, d.h)) {
            return Config.v4();
        }
        throw new NoWhenBranchMatchedException();
    }

    public nh7(String str, String str2, String str3, String str4, int i, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
    }
}

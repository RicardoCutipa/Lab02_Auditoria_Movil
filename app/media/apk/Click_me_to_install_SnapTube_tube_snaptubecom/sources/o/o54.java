package o;

import com.snaptube.extractor.pluginlib.common.ExtractException;
/* loaded from: classes3.dex */
public abstract class o54 {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final b a(Throwable th) {
            String str = "social_other";
            if (th instanceof ExtractException) {
                ExtractException extractException = (ExtractException) th;
                if (gb2.h(Integer.valueOf(extractException.getErrorCode()))) {
                    str = "social_content_unavailable";
                } else if (gb2.f(Integer.valueOf(extractException.getErrorCode()))) {
                    str = "social_login_required";
                } else if (gb2.j(Integer.valueOf(extractException.getErrorCode()))) {
                    str = "social_network_error";
                }
                return new b(extractException.getErrorCode(), str);
            }
            return new b(-3, "social_other");
        }

        public final b b() {
            return new b(-2, "social_login_required");
        }

        public final b c() {
            return new b(-1, "social_timeout");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends o54 {
        public final int b;
        public final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, String str) {
            super(null);
            cr3.f(str, "error");
            this.b = i;
            this.c = str;
        }

        public final int a() {
            return this.b;
        }

        public final String b() {
            return this.c;
        }

        public final boolean c() {
            if (this.b == -1) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends o54 {
        public static final c b = new c();

        public c() {
            super(null);
        }
    }

    /* loaded from: classes3.dex */
    public static final class d extends o54 {
        public static final d b = new d();

        public d() {
            super(null);
        }
    }

    /* loaded from: classes3.dex */
    public static final class e extends o54 {
        public static final e b = new e();

        public e() {
            super(null);
        }
    }

    /* loaded from: classes3.dex */
    public static final class f extends o54 {
        public static final f b = new f();

        public f() {
            super(null);
        }
    }

    public o54() {
    }

    public /* synthetic */ o54(nf1 nf1Var) {
        this();
    }
}

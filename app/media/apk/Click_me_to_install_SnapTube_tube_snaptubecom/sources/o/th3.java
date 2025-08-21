package o;

import com.snaptube.search.SearchResult;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public interface th3 {

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: o.th3$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class CallableC0565a implements Callable {
            public final /* synthetic */ th3 a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;
            public final /* synthetic */ String f;
            public final /* synthetic */ String g;
            public final /* synthetic */ String h;

            public CallableC0565a(th3 th3Var, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                this.a = th3Var;
                this.b = str;
                this.c = str2;
                this.d = str3;
                this.e = str4;
                this.f = str5;
                this.g = str6;
                this.h = str7;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public SearchResult call() {
                return this.a.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Callable {
            public final /* synthetic */ th3 a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            public b(th3 th3Var, String str, String str2) {
                this.a = th3Var;
                this.b = str;
                this.c = str2;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public SearchResult call() {
                return this.a.listPlaylist(this.b, this.c);
            }
        }

        /* loaded from: classes4.dex */
        public class c implements Callable {
            public final /* synthetic */ th3 a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            public c(th3 th3Var, String str, String str2) {
                this.a = th3Var;
                this.b = str;
                this.c = str2;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public SearchResult call() {
                return this.a.listChannel(this.b, this.c);
            }
        }

        public static rx.c a(th3 th3Var, String str, String str2) {
            return rx.c.K(new c(th3Var, str, str2));
        }

        public static rx.c b(th3 th3Var, String str, String str2) {
            return rx.c.K(new b(th3Var, str, str2));
        }

        public static rx.c c(th3 th3Var, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            return rx.c.K(new CallableC0565a(th3Var, str, str2, str3, str4, str5, str6, str7));
        }
    }

    SearchResult a(String str, String str2, String str3, String str4, String str5, String str6, String str7);

    String getName();

    SearchResult listChannel(String str, String str2);

    SearchResult listPlaylist(String str, String str2);
}

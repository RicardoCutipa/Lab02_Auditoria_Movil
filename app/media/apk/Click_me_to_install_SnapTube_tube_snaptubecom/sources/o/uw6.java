package o;

import android.content.Context;
import com.snaptube.search.IHttpHelper;
import com.snaptube.search.engine.IVideoSearchEngine;
import com.snaptube.search.exception.SearchIgnoreException;
import com.snaptube.search.youtube.IYoutubeWebSearchParser;
import java.util.LinkedList;
import o.mj2;
/* loaded from: classes4.dex */
public class uw6 {

    /* loaded from: classes4.dex */
    public static class a {
        public IVideoSearchEngine a;
        public mj2.a b;
        public boolean c;
        public boolean d;

        public a a(IVideoSearchEngine iVideoSearchEngine) {
            this.a = iVideoSearchEngine;
            return this;
        }

        public IVideoSearchEngine b() {
            fb4 fb4Var = this.a;
            if (this.d) {
                fb4Var = new vk6(fb4Var);
            }
            if (this.c) {
                fb4Var = new fb4(fb4Var);
            }
            mj2.a aVar = this.b;
            if (aVar != null) {
                return new mj2(fb4Var, aVar);
            }
            return fb4Var;
        }

        public a c(mj2.a aVar) {
            this.b = aVar;
            return this;
        }

        public a d(boolean z) {
            this.c = z;
            return this;
        }

        public a() {
            this.c = false;
            this.d = true;
        }
    }

    /* loaded from: classes4.dex */
    public static class b implements mj2.a {
        public b() {
        }

        @Override // o.mj2.a
        public void a(String str, String str2) {
            if (uw6.j(str2)) {
                return;
            }
            throw new SearchIgnoreException("ServerApi: nextOffset is not match, nextOffset = " + str2 + ", id = " + str);
        }
    }

    /* loaded from: classes4.dex */
    public static class c implements mj2.a {
        public c() {
        }

        @Override // o.mj2.a
        public void a(String str, String str2) {
            if (uw6.k(str2)) {
                return;
            }
            throw new SearchIgnoreException("WebApi: nextOffset is not match, nextOffset = " + str2 + ", id = " + str);
        }
    }

    /* loaded from: classes4.dex */
    public static class d implements mj2.a {
        public d() {
        }

        @Override // o.mj2.a
        public void a(String str, String str2) {
            if (uw6.l(str2)) {
                return;
            }
            throw new SearchIgnoreException("YoutubeApi: nextOffset is not match, nextOffset = " + str2 + ", id = " + str);
        }
    }

    public static IVideoSearchEngine d(IHttpHelper iHttpHelper) {
        return new a().a(new i47(iHttpHelper)).c(new b()).d(true).b();
    }

    public static IVideoSearchEngine e(IYoutubeWebSearchParser iYoutubeWebSearchParser, IHttpHelper iHttpHelper) {
        return new a().a(new vy8(iYoutubeWebSearchParser, iHttpHelper)).c(new c()).d(true).b();
    }

    public static IVideoSearchEngine f(IYoutubeWebSearchParser iYoutubeWebSearchParser, IHttpHelper iHttpHelper) {
        return new a().a(new qy8(iYoutubeWebSearchParser)).c(new c()).d(true).b();
    }

    public static IVideoSearchEngine g() {
        return new a().a(new x89()).c(new d()).d(true).b();
    }

    public static IVideoSearchEngine h(IYoutubeWebSearchParser iYoutubeWebSearchParser, IHttpHelper iHttpHelper) {
        return new a().a(new nb9(iYoutubeWebSearchParser, iHttpHelper)).c(new c()).d(true).b();
    }

    public static IVideoSearchEngine i(IHttpHelper iHttpHelper) {
        IVideoSearchEngine iVideoSearchEngine;
        LinkedList linkedList = new LinkedList();
        Context a2 = a51.a();
        rb9 rb9Var = new rb9();
        if (zy6.d(a51.a())) {
            linkedList.add(e(rb9Var, iHttpHelper));
        }
        if (zy6.f(a2)) {
            linkedList.add(h(rb9Var, iHttpHelper));
        }
        if (zy6.c(a2)) {
            iVideoSearchEngine = f(rb9Var, iHttpHelper);
            linkedList.add(iVideoSearchEngine);
        } else {
            iVideoSearchEngine = null;
        }
        if (zy6.e(a51.a())) {
            linkedList.add(g());
        }
        if (zy6.b(a2)) {
            linkedList.add(d(iHttpHelper));
        }
        LinkedList linkedList2 = new LinkedList(linkedList);
        if (iVideoSearchEngine != null) {
            linkedList2.remove(iVideoSearchEngine);
            linkedList2.add(0, iVideoSearchEngine);
        }
        return new ag0(new nv0(linkedList, linkedList2));
    }

    public static boolean j(String str) {
        if (str != null && !str.startsWith("{")) {
            return false;
        }
        return true;
    }

    public static boolean k(String str) {
        if (str != null && !str.contains("#")) {
            return false;
        }
        return true;
    }

    public static boolean l(String str) {
        if (str != null && (str.contains("#") || str.startsWith("{"))) {
            return false;
        }
        return true;
    }
}

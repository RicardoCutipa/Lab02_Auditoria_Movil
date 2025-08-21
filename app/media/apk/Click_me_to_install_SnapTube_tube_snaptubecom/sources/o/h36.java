package o;

import com.snaptube.dataadapter.plugin.YouTubePlugin;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.io.File;
import o.q66;
/* loaded from: classes4.dex */
public class h36 extends b36 {
    @Override // o.b36
    public String b() {
        return "task_youtube_home";
    }

    @Override // o.b36
    /* renamed from: c */
    public ListPageResponse a() {
        ud0 ud0Var;
        File d = d();
        ud0 ud0Var2 = null;
        if (d.exists()) {
            try {
                ud0Var = se5.d(se5.k(d));
            } catch (Exception unused) {
                ud0Var = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                ListPageResponse decode = ListPageResponse.ADAPTER.decode(ud0Var);
                jd3.b(ud0Var);
                return decode;
            } catch (Exception unused2) {
                jd3.b(ud0Var);
                return null;
            } catch (Throwable th2) {
                th = th2;
                ud0Var2 = ud0Var;
                jd3.b(ud0Var2);
                throw th;
            }
        }
        return null;
    }

    public final File d() {
        q66.a aVar = q66.a;
        PhoenixApplication B = PhoenixApplication.B();
        cr3.e(B, "getInstance()");
        return aVar.a(B, YouTubePlugin.YOUTUBE_FIRST_PAGE_CACHE);
    }
}

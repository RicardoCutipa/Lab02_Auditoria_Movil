package o;

import android.net.Uri;
import com.wandoujia.mtdownload.dashmpd.download.DashMpdException;
import java.util.List;
/* loaded from: classes4.dex */
public final class vb1 {
    public static final vb1 a = new vb1();

    public final void a(ob1 ob1Var) {
        yb1 a2;
        List b;
        if (ob1Var != null && (a2 = ob1Var.a()) != null && (b = a2.b()) != null && (!b.isEmpty())) {
            return;
        }
        throw new DashMpdException(4, "dashManifestWrapper download segmentUrls is empty");
    }

    public final void b(op7 op7Var) {
        cr3.f(op7Var, "streamKey");
        if (op7Var.b() != -1 && op7Var.a() != -1 && op7Var.c() != -1) {
            return;
        }
        throw new DashMpdException(3, "streamKey parse invalid; periodIndex = " + op7Var.b() + "groupIndex = " + op7Var.a() + "trackIndex = " + op7Var.c());
    }

    public final op7 c(String str) {
        int i;
        int i2;
        Integer m;
        Integer m2;
        Integer m3;
        cr3.f(str, "url");
        Uri parse = Uri.parse(str);
        cr3.e(parse, "parse(this)");
        String queryParameter = parse.getQueryParameter("steam_key_period_index");
        int i3 = -1;
        if (queryParameter != null && (m3 = vq7.m(queryParameter)) != null) {
            i = m3.intValue();
        } else {
            i = -1;
        }
        String queryParameter2 = parse.getQueryParameter("steam_key_group_index");
        if (queryParameter2 != null && (m2 = vq7.m(queryParameter2)) != null) {
            i2 = m2.intValue();
        } else {
            i2 = -1;
        }
        String queryParameter3 = parse.getQueryParameter("steam_key_track_index");
        if (queryParameter3 != null && (m = vq7.m(queryParameter3)) != null) {
            i3 = m.intValue();
        }
        return new op7(i, i2, i3);
    }
}

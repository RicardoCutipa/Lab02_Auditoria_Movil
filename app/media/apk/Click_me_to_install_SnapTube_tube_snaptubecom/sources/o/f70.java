package o;

import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.util.ProductionEnv;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes3.dex */
public abstract class f70 {
    public static final a i = new a(null);
    public static final Set j = new LinkedHashSet();
    public final j24 a;
    public final List b;
    public final String c;
    public final VideoInfo d;
    public final Format e;
    public final Bundle f;
    public final boolean g;
    public boolean h;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(String str) {
            cr3.f(str, "from");
            f70.j.add(str);
        }

        public final void b(String str) {
            cr3.f(str, "from");
            f70.j.remove(str);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public f70(j24 j24Var, List list, String str, VideoInfo videoInfo, Format format, Bundle bundle, boolean z) {
        cr3.f(list, "sources");
        this.a = j24Var;
        this.b = list;
        this.c = str;
        this.d = videoInfo;
        this.e = format;
        this.f = bundle;
        this.g = z;
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.errorLog("StartDownload", "StartDownloadEvent - need set from!");
        }
        if (!CollectionsKt___CollectionsKt.P(j, str)) {
            c(j24Var);
        }
    }

    public static final void b(String str) {
        i.a(str);
    }

    public static final void i(String str) {
        i.b(str);
    }

    public final void c(j24 j24Var) {
        if (!this.h && this.g) {
            this.h = true;
            j(j24Var);
        }
    }

    public final Format d() {
        return this.e;
    }

    public final String e() {
        return this.c;
    }

    public final Bundle f() {
        return this.f;
    }

    public final List g() {
        return this.b;
    }

    public final VideoInfo h() {
        return this.d;
    }

    public abstract void j(j24 j24Var);
}

package o;

import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public abstract class j {
    public static final void a(hb4 hb4Var, String str, Throwable th) {
        cr3.f(hb4Var, "<this>");
        cr3.f(str, Format.Fields.TAG);
        cr3.f(th, "throwable");
        if (hb4Var.b() <= 6) {
            hb4Var.a(str, 6, null, th);
        }
    }
}

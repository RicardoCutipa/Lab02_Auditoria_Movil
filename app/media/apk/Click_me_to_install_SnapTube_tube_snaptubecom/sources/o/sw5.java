package o;

import android.app.Application;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class sw5 implements t83 {
    public yx5 a;
    public Application b;
    public boolean c = true;
    public int d = 0;

    public Application a() {
        return this.b;
    }

    public String b() {
        return getClass().getName();
    }

    public void c(Application application, yx5 yx5Var) {
        if (this.b == null && this.a == null) {
            this.d = 1;
            this.b = application;
            this.a = yx5Var;
            yx5Var.c(this);
            ProcessUILifecycleOwner.y.e(this);
            return;
        }
        throw new RuntimeException("plugin duplicate init, application or plugin listener is not null");
    }

    public boolean d() {
        if (this.d == 8) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.d == 2) {
            return true;
        }
        return false;
    }

    public void f(mr3 mr3Var) {
        if (mr3Var.b() == null) {
            mr3Var.f(b());
        }
        mr3Var.e(this);
        JSONObject a = mr3Var.a();
        try {
            if (mr3Var.b() != null) {
                a.put(Format.Fields.TAG, mr3Var.b());
            }
            if (mr3Var.c() != 0) {
                a.put("type", mr3Var.c());
            }
            a.put("process", ij4.b(this.b));
            a.put(SiteExtractLog.INFO_TIME, System.currentTimeMillis());
        } catch (JSONException e) {
            hj4.b("Matrix.Plugin", "json error", e);
        }
        this.a.b(mr3Var);
    }

    public void g() {
        if (!d()) {
            if (!e()) {
                this.d = 2;
                yx5 yx5Var = this.a;
                if (yx5Var != null) {
                    yx5Var.a(this);
                    return;
                }
                throw new RuntimeException("plugin start, plugin listener is null");
            }
            throw new RuntimeException("plugin start, but plugin has been already started");
        }
        throw new RuntimeException("plugin start, but plugin has been already destroyed");
    }
}

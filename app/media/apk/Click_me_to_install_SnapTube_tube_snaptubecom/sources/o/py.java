package o;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;
/* loaded from: classes2.dex */
public final class py extends n71 {
    public final CrashlyticsReport a;
    public final String b;
    public final File c;

    public py(CrashlyticsReport crashlyticsReport, String str, File file) {
        if (crashlyticsReport != null) {
            this.a = crashlyticsReport;
            if (str != null) {
                this.b = str;
                if (file != null) {
                    this.c = file;
                    return;
                }
                throw new NullPointerException("Null reportFile");
            }
            throw new NullPointerException("Null sessionId");
        }
        throw new NullPointerException("Null report");
    }

    @Override // o.n71
    public CrashlyticsReport b() {
        return this.a;
    }

    @Override // o.n71
    public File c() {
        return this.c;
    }

    @Override // o.n71
    public String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n71)) {
            return false;
        }
        n71 n71Var = (n71) obj;
        if (this.a.equals(n71Var.b()) && this.b.equals(n71Var.d()) && this.c.equals(n71Var.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}

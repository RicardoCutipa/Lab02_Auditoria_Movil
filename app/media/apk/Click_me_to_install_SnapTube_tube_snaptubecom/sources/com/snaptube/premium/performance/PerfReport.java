package com.snaptube.premium.performance;

import android.util.Log;
import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import o.cr3;
import o.nv3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class PerfReport {
    public static final PerfReport a = new PerfReport();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/performance/PerfReport$LogcatBuilder;", "Lcom/snaptube/premium/performance/PerfReport$a;", "", "name", "<init>", "(Ljava/lang/String;)V", "value", "(Ljava/lang/String;)Lcom/snaptube/premium/performance/PerfReport$a;", "key", "", "a", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/snaptube/premium/performance/PerfReport$a;", Format.Fields.TAG, "log", "Lo/nv3;", "Lo/nv3;", "data", "b", "child", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class LogcatBuilder implements a {
        public final nv3 a;
        public final nv3 b;

        public LogcatBuilder(String str) {
            cr3.f(str, "name");
            nv3 nv3Var = new nv3();
            this.a = nv3Var;
            this.b = new nv3();
            nv3Var.t("name", str);
        }

        @Override // com.snaptube.premium.performance.PerfReport.a
        public a a(String str, Object obj) {
            cr3.f(str, "key");
            cr3.f(obj, "value");
            this.b.t(str, obj.toString());
            return this;
        }

        @Override // com.snaptube.premium.performance.PerfReport.a
        @Keep
        @NotNull
        public a log(@NotNull String str) {
            cr3.f(str, Format.Fields.TAG);
            if (this.b.size() > 0) {
                this.a.p("child", this.b);
            }
            Log.d(str, String.valueOf(this.a));
            return this;
        }

        @Override // com.snaptube.premium.performance.PerfReport.a
        public a value(String str) {
            cr3.f(str, "value");
            this.a.t("value", str);
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public interface a {
        a a(String str, Object obj);

        a log(String str);

        a value(String str);
    }

    public static final a a(String str) {
        cr3.f(str, "name");
        return new LogcatBuilder(str);
    }
}

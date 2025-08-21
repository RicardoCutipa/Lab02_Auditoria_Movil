package com.snaptube.base;

import android.app.Application;
import android.content.Context;
import com.dywx.dyframework.base.DyApplication;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Locale;
import kotlin.Metadata;
import o.a84;
import o.cr3;
import o.nf1;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/snaptube/base/BaseApplication;", "Lcom/dywx/dyframework/base/DyApplication;", "<init>", "()V", "Landroid/content/Context;", "base", "Lo/dd8;", "attachBaseContext", "(Landroid/content/Context;)V", "Ljava/util/Locale;", "getCurrentLocale", "()Ljava/util/Locale;", "e", "a", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public abstract class BaseApplication extends DyApplication {
    public static final a e = new a(null);
    public static Application f;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final Application a() {
            Application application = BaseApplication.f;
            if (application != null) {
                return application;
            }
            cr3.w(MimeTypes.BASE_TYPE_APPLICATION);
            return null;
        }

        public final void b(Application application) {
            cr3.f(application, "<set-?>");
            BaseApplication.f = application;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final Application d() {
        return e.a();
    }

    @Override // com.dywx.dyframework.base.DyApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        cr3.f(context, "base");
        super.attachBaseContext(context);
        e.b(this);
    }

    @Override // o.qb3
    public Locale getCurrentLocale() {
        return a84.a();
    }
}

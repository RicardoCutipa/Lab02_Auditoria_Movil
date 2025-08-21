package com.snaptube.premium.uninstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.wandoujia.base.config.GlobalConfig;
import o.as;
import o.cr3;
import o.cs;
import o.dd8;
import o.nf1;
import o.tu2;
import o.w83;
import o.xy2;
/* loaded from: classes4.dex */
public final class AppUninstallSurvey implements w83 {
    public static final a c = new a(null);
    public final Context a;
    public final as b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public AppUninstallSurvey(Context context) {
        cr3.f(context, "context");
        this.a = context;
        this.b = new as(context);
    }

    @Override // o.w83
    public void a(Context context, final String str) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        as asVar = this.b;
        String languageCode = GlobalConfig.getLanguageCode();
        cr3.e(languageCode, "getLanguageCode()");
        SurveyConfigItem c2 = asVar.c(str, languageCode);
        if (c2 != null && c2.isValid() && this.b.d()) {
            d(c2, str, new tu2() { // from class: com.snaptube.premium.uninstall.AppUninstallSurvey$onAppUninstalled$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m197invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m197invoke() {
                    as asVar2;
                    asVar2 = AppUninstallSurvey.this.b;
                    asVar2.f();
                    cs.a.b(str);
                }
            });
        }
        NotificationToolBarHelper.a.d0(context, str);
    }

    @Override // o.w83
    public void b(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
    }

    public final void d(SurveyConfigItem surveyConfigItem, String str, tu2 tu2Var) {
        Intent intent;
        try {
            intent = Intent.parseUri(surveyConfigItem.getUri(), 0);
            xy2.a(this.a, intent);
        } catch (Exception unused) {
            intent = null;
        }
        if (intent == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("uri", intent.toUri(0));
        bundle.putString("uninstall_package", str);
        AppUninstallSurveyNotify.a.a(this.a, bundle, surveyConfigItem.getTitle(), surveyConfigItem.getDescribe(), surveyConfigItem.getImage(), tu2Var);
    }
}

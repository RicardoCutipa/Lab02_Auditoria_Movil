package com.snaptube.premium.activity;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.ExistingWorkPolicy;
import androidx.work.b;
import androidx.work.c;
import com.snaptube.worker.BackgroundServicesWorker;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.a59;
import o.cr3;
import o.dd8;
import o.nf1;
import o.yn5;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/snaptube/premium/activity/ServiceDeliverActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "q0", "(Landroid/content/Intent;)V", "a", "base_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nServiceDeliverActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceDeliverActivity.kt\ncom/snaptube/premium/activity/ServiceDeliverActivity\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,78:1\n29#2:79\n*S KotlinDebug\n*F\n+ 1 ServiceDeliverActivity.kt\ncom/snaptube/premium/activity/ServiceDeliverActivity\n*L\n42#1:79\n*E\n"})
/* loaded from: classes3.dex */
public final class ServiceDeliverActivity extends AppCompatActivity {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ PendingIntent d(a aVar, Context context, Intent intent, int i, Bundle bundle, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            if ((i2 & 8) != 0) {
                bundle = null;
            }
            return aVar.c(context, intent, i, bundle);
        }

        public final PendingIntent a(Context context, Intent intent) {
            cr3.f(context, "context");
            cr3.f(intent, "serviceIntent");
            return d(this, context, intent, 0, null, 12, null);
        }

        public final PendingIntent b(Context context, Intent intent, int i) {
            cr3.f(context, "context");
            cr3.f(intent, "serviceIntent");
            return d(this, context, intent, i, null, 8, null);
        }

        public final PendingIntent c(Context context, Intent intent, int i, Bundle bundle) {
            cr3.f(context, "context");
            cr3.f(intent, "serviceIntent");
            Intent intent2 = new Intent(context, ServiceDeliverActivity.class);
            intent2.setData(intent.getData());
            intent2.putExtra("service_pending_intent", intent);
            if (bundle != null) {
                intent2.putExtras(bundle);
            }
            return yn5.d(context, i, intent2, 134217728);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final PendingIntent o0(Context context, Intent intent) {
        return a.a(context, intent);
    }

    public static final PendingIntent p0(Context context, Intent intent, int i) {
        return a.b(context, intent, i);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent;
        super.onCreate(bundle);
        Intent intent2 = getIntent();
        if (intent2 != null && (intent = (Intent) intent2.getParcelableExtra("service_pending_intent")) != null) {
            try {
                startService(intent);
            } catch (IllegalStateException unused) {
                q0(intent);
                dd8 dd8Var = dd8.a;
            }
        }
        finish();
    }

    public final void q0(Intent intent) {
        androidx.work.b a2 = new b.a().e("service_pending_intent", intent.toUri(1)).a();
        cr3.e(a2, "Builder()\n      .putStri…T_SCHEME))\n      .build()");
        androidx.work.e b = ((c.a) new c.a(BackgroundServicesWorker.class).f(a2)).b();
        cr3.e(b, "OneTimeWorkRequestBuilde…ta(data)\n        .build()");
        a59.h(GlobalConfig.getAppContext()).f("uniquer_service", ExistingWorkPolicy.REPLACE, (androidx.work.c) b);
    }
}

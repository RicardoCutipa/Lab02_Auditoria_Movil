package com.snaptube.premium.activity;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.yn5;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/snaptube/premium/activity/BroadcastDeliverActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "a", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class BroadcastDeliverActivity extends AppCompatActivity {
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
            cr3.f(intent, "broadcastIntent");
            return d(this, context, intent, 0, null, 12, null);
        }

        public final PendingIntent b(Context context, Intent intent, int i) {
            cr3.f(context, "context");
            cr3.f(intent, "broadcastIntent");
            return d(this, context, intent, i, null, 8, null);
        }

        public final PendingIntent c(Context context, Intent intent, int i, Bundle bundle) {
            cr3.f(context, "context");
            cr3.f(intent, "broadcastIntent");
            Intent intent2 = new Intent(context, BroadcastDeliverActivity.class);
            intent2.setData(intent.getData());
            intent2.putExtra("broadcast_pending_intent", intent);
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

    public static final PendingIntent q0(Context context, Intent intent, int i, Bundle bundle) {
        return a.c(context, intent, i, bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent;
        super.onCreate(bundle);
        try {
            Intent intent2 = getIntent();
            if (intent2 != null && (intent = (Intent) intent2.getParcelableExtra("broadcast_pending_intent")) != null) {
                setIntent(intent);
                sendBroadcast(intent);
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("IllegalArgumentException", e);
        }
        finish();
    }
}

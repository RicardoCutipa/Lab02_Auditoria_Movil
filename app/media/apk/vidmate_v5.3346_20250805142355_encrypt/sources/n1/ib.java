package n1;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class ib extends jb.a {
    public final /* synthetic */ Context e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Bundle f2883f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ jb f2884g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(jb jbVar, Context context, Bundle bundle) {
        super(true);
        this.f2884g = jbVar;
        this.e = context;
        this.f2883f = bundle;
    }

    @Override // n1.jb.a
    public final void a() {
        boolean z5;
        p7 p7Var;
        boolean z6;
        boolean z7;
        int i6;
        boolean z8;
        DynamiteModule.b bVar;
        try {
            this.f2884g.f2901b = new ArrayList();
            jb.e(this.e);
            if (!jb.f2897h.booleanValue()) {
                z5 = false;
            } else {
                z5 = true;
            }
            jb jbVar = this.f2884g;
            Context context = this.e;
            jbVar.getClass();
            try {
                if (z5) {
                    bVar = DynamiteModule.f438k;
                } else {
                    bVar = DynamiteModule.f436i;
                }
                p7Var = sa.asInterface(DynamiteModule.c(context, bVar, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule.a e) {
                jbVar.b(e, true, false);
                p7Var = null;
            }
            jbVar.e = p7Var;
            if (this.f2884g.e == null) {
                Log.w("FA", "Failed to connect to measurement client.");
                return;
            }
            int a6 = DynamiteModule.a(this.e, ModuleDescriptor.MODULE_ID);
            int d2 = DynamiteModule.d(this.e, ModuleDescriptor.MODULE_ID, false);
            if (z5) {
                i6 = Math.max(a6, d2);
                if (d2 < a6) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z7 = z8;
            } else {
                if (a6 > 0) {
                    d2 = a6;
                }
                if (a6 > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6;
                i6 = d2;
            }
            this.f2884g.e.initialize(new h1.b(this.e), new hb(26001L, i6, z7, null, null, null, this.f2883f), this.f2904a);
        } catch (Exception e6) {
            this.f2884g.b(e6, true, false);
        }
    }
}

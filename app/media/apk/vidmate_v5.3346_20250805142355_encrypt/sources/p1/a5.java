package p1;

import android.content.Context;
import android.os.Bundle;
import n1.hb;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class a5 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3431a;

    /* renamed from: b  reason: collision with root package name */
    public String f3432b;

    /* renamed from: c  reason: collision with root package name */
    public String f3433c;

    /* renamed from: d  reason: collision with root package name */
    public String f3434d;
    public Boolean e;

    /* renamed from: f  reason: collision with root package name */
    public long f3435f;

    /* renamed from: g  reason: collision with root package name */
    public hb f3436g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3437h;

    /* renamed from: i  reason: collision with root package name */
    public Long f3438i;

    public a5(Context context, hb hbVar, Long l6) {
        this.f3437h = true;
        a1.n.g(context);
        Context applicationContext = context.getApplicationContext();
        a1.n.g(applicationContext);
        this.f3431a = applicationContext;
        this.f3438i = l6;
        if (hbVar != null) {
            this.f3436g = hbVar;
            this.f3432b = hbVar.f2864f;
            this.f3433c = hbVar.e;
            this.f3434d = hbVar.f2863d;
            this.f3437h = hbVar.f2862c;
            this.f3435f = hbVar.f2861b;
            Bundle bundle = hbVar.f2865g;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}

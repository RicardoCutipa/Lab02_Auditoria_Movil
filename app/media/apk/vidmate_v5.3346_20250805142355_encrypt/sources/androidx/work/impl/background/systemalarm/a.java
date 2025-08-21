package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import x.h;
/* compiled from: CommandHandler.java */
/* loaded from: classes.dex */
public final class a implements y.a {

    /* renamed from: d  reason: collision with root package name */
    public static final String f252d = h.b("CommandHandler");

    /* renamed from: a  reason: collision with root package name */
    public final Context f253a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f254b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final Object f255c = new Object();

    public a(Context context) {
        this.f253a = context;
    }

    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // y.a
    public final void a(String str, boolean z5) {
        synchronized (this.f255c) {
            y.a aVar = (y.a) this.f254b.remove(str);
            if (aVar != null) {
                aVar.a(str, z5);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(int r10, android.content.Intent r11, androidx.work.impl.background.systemalarm.d r12) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.background.systemalarm.a.d(int, android.content.Intent, androidx.work.impl.background.systemalarm.d):void");
    }
}

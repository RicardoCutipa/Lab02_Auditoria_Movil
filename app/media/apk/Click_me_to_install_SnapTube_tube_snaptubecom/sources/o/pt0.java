package o;

import android.content.Context;
import com.snaptube.premium.ClipMonitor.ClipMonitorService;
import com.wandoujia.base.services.AlarmService;
/* loaded from: classes3.dex */
public class pt0 implements AlarmService.g {
    @Override // com.wandoujia.base.services.AlarmService.g
    public void a(Context context, AlarmService.d dVar) {
        ClipMonitorService.j(context);
        dVar.onCompleted();
    }
}

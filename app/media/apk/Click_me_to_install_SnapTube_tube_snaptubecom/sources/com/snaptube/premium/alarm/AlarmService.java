package com.snaptube.premium.alarm;

import com.snaptube.media.a;
import com.snaptube.premium.ClipMonitor.ClipMonitorService;
import java.util.ArrayList;
import java.util.List;
import o.xx5;
/* loaded from: classes3.dex */
public class AlarmService extends com.wandoujia.base.services.AlarmService {
    @Override // com.wandoujia.base.services.AlarmService
    public List l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(xx5.b());
        arrayList.add(ClipMonitorService.e());
        arrayList.add(a.b());
        arrayList.add(com.snaptube.player_guide.apkFileManager.a.b());
        return arrayList;
    }
}

package com.snaptube.player_guide.apkFileManager;

import android.content.Context;
import com.wandoujia.base.services.AlarmService;
/* loaded from: classes3.dex */
public class a implements AlarmService.g {
    public static a a = new a();

    public static a b() {
        return a;
    }

    @Override // com.wandoujia.base.services.AlarmService.g
    public void a(Context context, AlarmService.d dVar) {
        ApkManager.b.a().i();
    }
}

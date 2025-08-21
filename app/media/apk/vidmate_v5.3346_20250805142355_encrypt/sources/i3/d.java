package i3;

import com.nemo.vidmate.common.update.core.CheckParams;
import com.tencent.shadow.core.common.Logger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import r4.k;
/* compiled from: LocalAnalyticsSampleHost.kt */
/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: a  reason: collision with root package name */
    public final l1.d f1909a = new l1.d(3);

    @Override // v2.c
    public final Map<String, List<w2.a>> b() {
        this.f1909a.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pluginInit", u1.a.t(new h3.a("pluginInit", k.T(new q4.d("what", new String[]{"begin", "loaded", "inited"})), 48)));
        linkedHashMap.put("pluginRun", u1.a.t(new h3.a("pluginRun", k.T(new q4.d("what", new String[]{"beginPrepare", "finishPrepare"})), 48)));
        linkedHashMap.put("pluginUpdate", u1.a.t(new h3.a("pluginUpdate", k.T(new q4.d("what", new String[]{CheckParams.TRIGGER_START, "dlBegin", "dlSucess", "dlError", "success", "failed"})), 48)));
        linkedHashMap.put("pluginInstall", u1.a.t(new h3.a("pluginInstall", k.T(new q4.d("what", new String[]{CheckParams.TRIGGER_START, "success"})), 48)));
        linkedHashMap.put(Logger.STAT_OPEN_APP, u1.a.t(new h3.a(Logger.STAT_OPEN_APP, null, 56)));
        return linkedHashMap;
    }

    @Override // v2.c
    public final String name() {
        return "LocalAnalyticsSampleHost";
    }
}

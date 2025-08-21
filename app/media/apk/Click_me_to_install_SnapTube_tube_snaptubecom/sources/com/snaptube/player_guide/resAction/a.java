package com.snaptube.player_guide.resAction;

import android.content.Context;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.strategy.model.AppRes;
import java.util.Map;
import o.cr3;
import o.hr;
import o.m03;
import o.nf1;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class a extends d {
    public static final C0383a k = new C0383a(null);
    public final AppRes i;
    public final boolean j;

    /* renamed from: com.snaptube.player_guide.resAction.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0383a {
        public C0383a() {
        }

        public /* synthetic */ C0383a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        cr3.f(context, "context");
        s();
        return new ApkResAction(this.i, h(), this.j).l(context);
    }

    public final void s() {
        JSONObject jSONObject;
        JSONObject i = m03.b0().c().i("apk_common_config");
        Long l = null;
        if (i != null) {
            jSONObject = i.optJSONObject(this.i.getBaseInfo().a);
        } else {
            jSONObject = null;
        }
        t(jSONObject);
        if (jSONObject != null) {
            l = Long.valueOf(jSONObject.optLong(IPlayerGuideConfig.Key.APP_VERSION_CODE.getName()));
        }
        if (l != null) {
            this.i.getGuideTask().f = l;
        }
    }

    public final void t(JSONObject jSONObject) {
        String str;
        String str2 = null;
        if (jSONObject != null) {
            str = jSONObject.optString(IPlayerGuideConfig.Key.DOWNLOAD_URL.getName());
        } else {
            str = null;
        }
        if (jSONObject != null) {
            str2 = jSONObject.optString(IPlayerGuideConfig.Key.DOWNLOAD_URL_ARM64.getName());
        }
        String c = hr.a.c(str, str2);
        if (c != null && c.length() > 0) {
            this.i.getGuideTask().b = c;
        }
    }
}

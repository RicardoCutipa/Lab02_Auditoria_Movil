package com.mbridge.msdk.newreward.function.g;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.newreward.function.c.e;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeOffsetManager;
import java.util.Map;
/* loaded from: classes3.dex */
public class b {
    private static volatile b a;

    /* renamed from: com.mbridge.msdk.newreward.function.g.b$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            a = iArr;
            try {
                iArr[e.REQ_SETTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.REQ_CAMPAIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private b() {
    }

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a = new b();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public final <T extends a> a a(Object obj, e eVar) {
        int i = AnonymousClass1.a[eVar.ordinal()];
        if (i == 1) {
            c cVar = new c();
            com.mbridge.msdk.newreward.function.c.b bVar = (com.mbridge.msdk.newreward.function.c.b) obj;
            if (bVar.b() instanceof Map) {
                Map map = (Map) bVar.b();
                cVar.a(((Integer) map.get("mb_ad_type")).intValue());
                cVar.a((String) map.get("mb_ad_unit_id"));
                return cVar;
            }
            return cVar;
        } else if (i != 2) {
            return null;
        } else {
            Map map2 = (Map) obj;
            com.mbridge.msdk.newreward.a.e eVar2 = (com.mbridge.msdk.newreward.a.e) map2.get("adapter_model");
            MBridgeOffsetManager mBridgeOffsetManager = (MBridgeOffsetManager) ((com.mbridge.msdk.newreward.function.c.c) map2.get("command_manager")).a((Object) null, e.CREATE_OFFSET);
            if (mBridgeOffsetManager == null) {
                eVar2.a(0);
            } else {
                eVar2.a(mBridgeOffsetManager.getOffset());
            }
            d dVar = new d(eVar2.n(), eVar2.u(), eVar2.y(), !TextUtils.isEmpty(eVar2.A()), eVar2.A());
            dVar.a(eVar2.C());
            dVar.e(eVar2.x());
            dVar.c(eVar2.D());
            dVar.b(eVar2.E());
            dVar.a(eVar2.c());
            if (com.mbridge.msdk.f.b.a()) {
                eVar2.y();
                com.mbridge.msdk.foundation.controller.c.m().c();
                TextUtils.isEmpty("");
                dVar.c("");
            }
            String a2 = ai.a(com.mbridge.msdk.foundation.controller.c.m().c(), eVar2.y());
            if (TextUtils.isEmpty(a2)) {
                a2 = "";
            }
            dVar.a(a2);
            dVar.b("");
            dVar.d(TextUtils.isEmpty(MBridgeGlobalCommon.SESSION_ID) ? "" : MBridgeGlobalCommon.SESSION_ID);
            return dVar;
        }
    }
}

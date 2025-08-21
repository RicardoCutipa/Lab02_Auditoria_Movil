package com.mbridge.msdk.newreward.function.c.b.b;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class b {
    private com.mbridge.msdk.newreward.function.c.a.a a;
    private volatile boolean b = false;
    private int c = 0;
    private long d = 0;

    /* renamed from: com.mbridge.msdk.newreward.function.c.b.b.b$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mbridge.msdk.newreward.function.c.e.values().length];
            a = iArr;
            try {
                iArr[com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(com.mbridge.msdk.newreward.function.c.a.a aVar) {
        this.a = aVar;
    }

    public final boolean a() {
        return this.b;
    }

    public final void a(final e eVar, final com.mbridge.msdk.newreward.a.b.b bVar) {
        a(com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_START, eVar, null, false);
        if (eVar == null) {
            return;
        }
        com.mbridge.msdk.newreward.function.c.b bVar2 = new com.mbridge.msdk.newreward.function.c.b();
        bVar2.a(com.mbridge.msdk.newreward.function.c.e.REQ_CAMPAIGN);
        HashMap hashMap = new HashMap();
        com.mbridge.msdk.newreward.a.e b = eVar.b();
        hashMap.put("adapter_model", b);
        hashMap.put("command_manager", eVar.d());
        bVar2.a(hashMap);
        b.a();
        this.a.a(bVar2, new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.function.c.b.b.b.1
            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(Object obj) {
                b.this.a(com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END, eVar, "", true);
                bVar.a(obj);
            }

            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(com.mbridge.msdk.foundation.c.b bVar3) {
                b.this.a(com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END, eVar, bVar3 != null ? bVar3.b() : "", false);
                b.this.b = true;
                bVar.a(bVar3);
            }
        });
    }

    public final boolean a(e eVar) {
        if (af.a().a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY, MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY_CAMPAIGN_RETRY_TIMEOUT, 0) == 1) {
            int i = this.c + 1;
            this.c = i;
            return i == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.newreward.function.c.e eVar, e eVar2, String str, boolean z) {
        if (eVar2 == null) {
            return;
        }
        if (this.d == 0) {
            this.d = System.currentTimeMillis();
        }
        com.mbridge.msdk.newreward.function.c.c d = eVar2.d();
        com.mbridge.msdk.newreward.a.e b = eVar2.b();
        if (d == null || b == null) {
            return;
        }
        try {
            Map a = d.a("retry_count", 1, "type", 2);
            int i = AnonymousClass2.a[eVar.ordinal()];
            if (i == 1) {
                d.a(b, com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_START, a);
            } else if (i != 2) {
            } else {
                a.put(IntentUtil.DURATION, Long.valueOf(System.currentTimeMillis() - this.d));
                if (!z) {
                    a.put("reason", str);
                }
                a.put(DbParams.KEY_CHANNEL_RESULT, Integer.valueOf(z ? 1 : 2));
                d.a(b, com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END, a);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }
}

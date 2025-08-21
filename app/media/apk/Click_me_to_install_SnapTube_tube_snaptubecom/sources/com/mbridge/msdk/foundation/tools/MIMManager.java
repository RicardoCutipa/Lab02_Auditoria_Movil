package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes3.dex */
public final class MIMManager {
    private static volatile String a;
    private final AtomicBoolean b;
    private int c;
    private CopyOnWriteArrayList<CampaignEx> d;
    private Context e;
    private volatile Boolean f;
    private CampaignEx g;
    private volatile b h;
    private volatile MiOverseaMiniCardBroadcasterReceiver i;

    /* loaded from: classes3.dex */
    public static class MiOverseaMiniCardBroadcasterReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i;
            if (x.a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN=").equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra("packageName");
                int intExtra = intent.getIntExtra("errorCode", 0);
                if (intExtra < 0) {
                    i = intent.getIntExtra("reason", 0);
                } else {
                    i = -1;
                }
                ad.b("MIMManager", stringExtra + " " + intExtra + " " + i);
                if (intExtra == 1 || intExtra == 2 || intExtra == 3 || intExtra == 4 || intExtra == 7) {
                    try {
                        com.mbridge.msdk.foundation.same.report.d.b bVar = new com.mbridge.msdk.foundation.same.report.d.b();
                        com.mbridge.msdk.foundation.same.report.d.d dVar = new com.mbridge.msdk.foundation.same.report.d.d();
                        dVar.a("key", URLEncoder.encode("m_mini_card", "utf-8"));
                        CampaignEx a = a.a.a(stringExtra);
                        if (a != null) {
                            dVar.a("rid", a.getRequestId());
                            dVar.a("rid_n", a.getRequestIdNotice());
                            dVar.a("unit_id", a.getCampaignUnitId());
                            dVar.a("u_stid", com.mbridge.msdk.foundation.controller.a.b.get(a.getCampaignUnitId()));
                            bVar.a(a);
                        }
                        dVar.a(NotificationCompat.CATEGORY_EVENT, String.valueOf(intExtra));
                        dVar.a("pkg_name", stringExtra);
                        if (i != -1) {
                            dVar.a("reasonCode", String.valueOf(i));
                        }
                        bVar.a("m_mini_card", dVar);
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("m_mini_card", bVar);
                    } catch (Exception e) {
                        ad.b("MIMManager", e.getMessage());
                    }
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        private static final MIMManager a = new MIMManager();
    }

    /* loaded from: classes3.dex */
    public static class b extends BroadcastReceiver {
        private b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:89:0x0086 A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:64:0x0033, B:67:0x003a, B:69:0x004b, B:72:0x0052, B:75:0x005d, B:89:0x0086, B:90:0x008d, B:82:0x006f, B:86:0x0078, B:87:0x007e), top: B:95:0x0033 }] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onReceive(final android.content.Context r9, android.content.Intent r10) {
            /*
                r8 = this;
                java.lang.String r0 = r10.getAction()
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 == 0) goto Lb
                return
            Lb:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.x.a(r1)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L19
                goto Lb4
            L19:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.x.a(r1)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L27
                goto Lb4
            L27:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.x.a(r1)
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto Lb4
                android.os.Bundle r10 = r10.getExtras()     // Catch: java.lang.Exception -> L76
                if (r10 != 0) goto L3a
                return
            L3a:
                java.lang.String r0 = "statusCode"
                r1 = -1
                int r7 = r10.getInt(r0, r1)     // Catch: java.lang.Exception -> L76
                java.lang.String r0 = "packageName"
                java.lang.String r2 = ""
                java.lang.String r10 = r10.getString(r0, r2)     // Catch: java.lang.Exception -> L76
                if (r7 == r1) goto Laa
                boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Exception -> L76
                if (r0 == 0) goto L52
                goto Laa
            L52:
                com.mbridge.msdk.foundation.tools.MIMManager r0 = com.mbridge.msdk.foundation.tools.MIMManager.a.a()     // Catch: java.lang.Exception -> L76
                com.mbridge.msdk.foundation.entity.CampaignEx r10 = com.mbridge.msdk.foundation.tools.MIMManager.a(r0, r10)     // Catch: java.lang.Exception -> L76
                if (r10 != 0) goto L5d
                return
            L5d:
                com.mbridge.msdk.foundation.tools.MIMManager r0 = com.mbridge.msdk.foundation.tools.MIMManager.a.a()     // Catch: java.lang.Exception -> L76
                r1 = 3001(0xbb9, float:4.205E-42)
                if (r7 == r1) goto L7e
                r1 = 3002(0xbba, float:4.207E-42)
                if (r7 == r1) goto L78
                r1 = 3008(0xbc0, float:4.215E-42)
                if (r7 == r1) goto L6f
                r10 = 0
                goto L84
            L6f:
                com.mbridge.msdk.foundation.tools.MIMManager$4 r1 = new com.mbridge.msdk.foundation.tools.MIMManager$4     // Catch: java.lang.Exception -> L76
                r1.<init>()     // Catch: java.lang.Exception -> L76
            L74:
                r10 = r1
                goto L84
            L76:
                r9 = move-exception
                goto Lab
            L78:
                com.mbridge.msdk.foundation.tools.MIMManager$3 r1 = new com.mbridge.msdk.foundation.tools.MIMManager$3     // Catch: java.lang.Exception -> L76
                r1.<init>()     // Catch: java.lang.Exception -> L76
                goto L74
            L7e:
                com.mbridge.msdk.foundation.tools.MIMManager$2 r1 = new com.mbridge.msdk.foundation.tools.MIMManager$2     // Catch: java.lang.Exception -> L76
                r1.<init>()     // Catch: java.lang.Exception -> L76
                goto L74
            L84:
                if (r10 == 0) goto L8d
                java.util.concurrent.ThreadPoolExecutor r0 = com.mbridge.msdk.foundation.same.f.b.b()     // Catch: java.lang.Exception -> L76
                r0.execute(r10)     // Catch: java.lang.Exception -> L76
            L8d:
                com.mbridge.msdk.foundation.tools.MIMManager r3 = com.mbridge.msdk.foundation.tools.MIMManager.a.a()     // Catch: java.lang.Exception -> L76
                java.lang.String r5 = "dm_page_status"
                com.mbridge.msdk.foundation.tools.MIMManager r10 = com.mbridge.msdk.foundation.tools.MIMManager.a.a()     // Catch: java.lang.Exception -> L76
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = r10.b()     // Catch: java.lang.Exception -> L76
                java.util.concurrent.ThreadPoolExecutor r10 = com.mbridge.msdk.foundation.same.f.b.b()     // Catch: java.lang.Exception -> L76
                com.mbridge.msdk.foundation.tools.MIMManager$5 r0 = new com.mbridge.msdk.foundation.tools.MIMManager$5     // Catch: java.lang.Exception -> L76
                r2 = r0
                r4 = r9
                r2.<init>()     // Catch: java.lang.Exception -> L76
                r10.execute(r0)     // Catch: java.lang.Exception -> L76
                goto Lb4
            Laa:
                return
            Lab:
                java.lang.String r10 = "MIMManager"
                java.lang.String r9 = r9.getMessage()
                com.mbridge.msdk.foundation.tools.ad.b(r10, r9)
            Lb4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.MIMManager.b.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    public Boolean g() {
        Cursor cursor;
        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
        Boolean bool = null;
        if (c != null) {
            try {
                if (c.getContentResolver() != null) {
                    try {
                        cursor = c.getContentResolver().query(Uri.parse(x.a("DFK/J75/JaEXWFfXYZP9LkcXYk3/YkcBLF5TWgSBYbHuH75BW3xuhr5UJj2tLkeNhrKFLkxQhl==")), null, null, null, null);
                    } catch (Exception unused) {
                        cursor = null;
                    }
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                String string = cursor.getString(cursor.getColumnIndex("support"));
                                if (!TextUtils.isEmpty(string)) {
                                    if (!string.equalsIgnoreCase("null")) {
                                        if (!string.equalsIgnoreCase("false")) {
                                            if (string.equalsIgnoreCase("true")) {
                                            }
                                        }
                                        bool = Boolean.valueOf(Boolean.parseBoolean(string));
                                    }
                                }
                            } catch (Exception e) {
                                ad.a("MIMManager", e.getMessage());
                            }
                            try {
                                a = cursor.getString(cursor.getColumnIndex("detailStyle"));
                            } catch (Exception e2) {
                                ad.a("MIMManager", e2.getMessage());
                            }
                        }
                        try {
                            cursor.close();
                        } catch (Exception e3) {
                            ad.a("MIMManager", e3.getMessage());
                        }
                    }
                }
            } catch (Exception e4) {
                ad.b("MIMManager", e4.getMessage());
            }
        }
        return bool;
    }

    public final void f() {
        int i = this.c - 1;
        this.c = i;
        if (i <= 0) {
            Context context = this.e;
            if (context != null) {
                try {
                    try {
                        if (this.h != null) {
                            context.unregisterReceiver(this.h);
                        }
                        if (this.i != null) {
                            context.unregisterReceiver(this.i);
                        }
                    } catch (Exception e) {
                        ad.a("MIMManager", e.getMessage());
                    }
                    this.g = null;
                    this.d.clear();
                    this.d = null;
                    this.h = null;
                    this.e = null;
                } catch (Throwable th) {
                    this.g = null;
                    this.d.clear();
                    this.d = null;
                    this.h = null;
                    this.e = null;
                    throw th;
                }
            }
            try {
                try {
                    if (this.i != null) {
                        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
                        if (c != null) {
                            c.unregisterReceiver(this.i);
                        }
                        this.g = null;
                        this.d.clear();
                        this.d = null;
                        this.i = null;
                    }
                } catch (Exception e2) {
                    ad.a("MIMManager", e2.getMessage());
                }
            } catch (Throwable th2) {
                ad.b("MIMManager", th2.getMessage());
            }
        }
    }

    private MIMManager() {
        this.c = 0;
        this.d = new CopyOnWriteArrayList<>();
        this.b = new AtomicBoolean(false);
    }

    public final CampaignEx b() {
        return this.g;
    }

    public final String c() {
        try {
            return a == null ? "" : String.format("[%s]", a);
        } catch (Exception unused) {
            return "";
        }
    }

    public final Boolean d() {
        return this.f;
    }

    public final void e() {
        this.c++;
    }

    public final void b(CampaignEx campaignEx) {
        try {
            if (this.f == null || campaignEx == null || !this.f.booleanValue()) {
                return;
            }
            this.g = null;
            try {
                this.d.remove(campaignEx);
            } catch (Exception e) {
                ad.a("MIMManager", e.getMessage());
            }
        } catch (Exception e2) {
            ad.b("MIMManager", e2.getMessage());
        }
    }

    public static MIMManager a() {
        return a.a;
    }

    public final void a(CampaignEx campaignEx) {
        try {
            if (this.f != null && campaignEx != null && this.f.booleanValue()) {
                this.g = campaignEx;
                this.d.add(campaignEx);
            }
            if (com.mbridge.msdk.f.b.b() && campaignEx != null && campaignEx.getDeepLinkURL().startsWith("mimarket")) {
                if (this.i == null) {
                    try {
                        if (this.i == null) {
                            this.i = new MiOverseaMiniCardBroadcasterReceiver();
                        }
                        IntentFilter intentFilter = new IntentFilter(x.a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN="));
                        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
                        if (c != null) {
                            c.registerReceiver(this.i, intentFilter);
                        }
                    } catch (Exception e) {
                        ad.a("MIMManager", e.getMessage());
                    }
                }
                this.g = campaignEx;
                this.d.add(campaignEx);
            }
        } catch (Exception e2) {
            ad.b("MIMManager", e2.getMessage());
        }
    }

    public CampaignEx a(String str) {
        try {
            CampaignEx campaignEx = this.g;
            if (campaignEx != null && TextUtils.equals(campaignEx.getPackageName(), str)) {
                return this.g;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.d;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return null;
            }
            Iterator<CampaignEx> it2 = this.d.iterator();
            while (it2.hasNext()) {
                CampaignEx next = it2.next();
                if (next != null && TextUtils.equals(next.getPackageName(), str)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e) {
            ad.b("MIMManager", e.getMessage());
            return null;
        }
    }

    public final void a(final Context context) {
        this.e = context;
        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.MIMManager.1
            {
                MIMManager.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (MIMManager.this.b.compareAndSet(false, true)) {
                    try {
                        MIMManager mIMManager = MIMManager.this;
                        mIMManager.f = mIMManager.g();
                    } catch (Exception e) {
                        ad.a("MIMManager", e.getMessage());
                    }
                    if (MIMManager.this.f != null && MIMManager.this.f.booleanValue() && context != null) {
                        try {
                            MIMManager.this.h = new b();
                            IntentFilter intentFilter = new IntentFilter();
                            intentFilter.addAction(x.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="));
                            intentFilter.addAction(x.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="));
                            intentFilter.addAction(x.a("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"));
                            context.registerReceiver(MIMManager.this.h, intentFilter);
                        } catch (Exception e2) {
                            ad.a("MIMManager", e2.getMessage());
                        }
                    }
                }
            }
        });
    }
}

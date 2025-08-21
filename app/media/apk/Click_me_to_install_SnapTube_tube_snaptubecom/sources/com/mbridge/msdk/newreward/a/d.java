package com.mbridge.msdk.newreward.a;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
/* loaded from: classes3.dex */
public final class d implements c {
    private Deque<e> a;
    private RewardVideoListener c;
    private com.mbridge.msdk.newreward.function.f.e d;
    private com.mbridge.msdk.newreward.function.c.c e;
    private MBridgeIds f;
    private Map g;
    private com.mbridge.msdk.newreward.b.b h;
    private final Object b = new Object();
    private int i = 1;
    private int j = 1;

    public d() {
        if (this.a == null) {
            this.a = new ConcurrentLinkedDeque();
        }
    }

    @Override // com.mbridge.msdk.newreward.a.c
    public final boolean d() {
        for (e eVar : this.a) {
            if (eVar.v().c()) {
                return true;
            }
        }
        return false;
    }

    public final void b(Object obj) {
        for (com.mbridge.msdk.newreward.function.d.a.b bVar : (List) obj) {
            e eVar = new e(false, ((Integer) this.g.get("mb_ad_type")).intValue(), bVar.f(), bVar.c(), bVar.g());
            com.mbridge.msdk.newreward.function.f.a aVar = new com.mbridge.msdk.newreward.function.f.a();
            aVar.a(bVar);
            eVar.a(aVar);
            eVar.a(this.d);
            eVar.b(2);
            eVar.a = new f(this.e);
            eVar.a(this.c);
            this.a.add(eVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mbridge.msdk.newreward.a.c
    public final void c() {
        e peek;
        Deque<e> deque;
        synchronized (this.b) {
            try {
                if (this.a.size() == 0) {
                    this.h.a(com.mbridge.msdk.newreward.function.h.b.a(""));
                    this.e.a(this.h, com.mbridge.msdk.newreward.function.c.e.REPORT_SHOW_START, (Object) null);
                    this.c.onShowFail(this.f, "no adapter_model");
                    a("no adapter_model");
                    return;
                }
                while (a(2) > this.i) {
                    this.a.pollFirst();
                }
                ConcurrentLinkedDeque concurrentLinkedDeque = new ConcurrentLinkedDeque();
                int i = 0;
                while (true) {
                    if (this.a.size() == 0) {
                        break;
                    }
                    try {
                        peek = this.a.peek();
                        i++;
                    } catch (Exception e) {
                        if (this.a.size() == 1) {
                            this.h.a(com.mbridge.msdk.newreward.function.h.b.a(""));
                            this.c.onShowFail(this.f, e.getMessage());
                            a(e.getMessage());
                            break;
                        }
                    }
                    if (peek.v().c()) {
                        if (i != 1 && (deque = this.a) != null && deque.peek() != null) {
                            com.mbridge.msdk.newreward.function.c.c cVar = this.e;
                            cVar.c(cVar.a("adapter_model", peek, "queue_first_adapter_model", this.a.peek()), com.mbridge.msdk.newreward.function.c.e.UPDATE_CAM_TOKEN_RULE);
                        }
                        peek.a.b(peek);
                        this.h.a(peek);
                        this.a.poll();
                        break;
                    } else if (peek.q() == 2 && !peek.v().c()) {
                        if (this.a.size() == 1) {
                            this.h.a(peek);
                            this.c.onShowFail(this.f, "no isReadyCampaign");
                            a("no isReadyCampaign");
                        }
                        this.a.poll();
                    } else {
                        if (this.a.size() == 1) {
                            this.h.a(peek);
                            this.c.onShowFail(this.f, "all campaign is loading");
                            a("all campaign is loading");
                        }
                        concurrentLinkedDeque.push(this.a.poll());
                    }
                }
                while (concurrentLinkedDeque.size() != 0) {
                    this.a.push(concurrentLinkedDeque.poll());
                }
                com.mbridge.msdk.newreward.b.b bVar = this.h;
                if (bVar != null) {
                    if (bVar.a() != null) {
                        this.e.a(this.h.a(), com.mbridge.msdk.newreward.function.c.e.REPORT_SHOW_START, (Object) null);
                    } else {
                        this.e.a(this.h, com.mbridge.msdk.newreward.function.c.e.REPORT_SHOW_START, (Object) null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.a.c
    public final void a(Object obj) {
        this.c = (RewardVideoListener) obj;
    }

    @Override // com.mbridge.msdk.newreward.a.c
    public final void a(Object... objArr) {
        com.mbridge.msdk.newreward.function.c.c cVar = (com.mbridge.msdk.newreward.function.c.c) objArr[0];
        this.e = cVar;
        com.mbridge.msdk.newreward.b.b bVar = (com.mbridge.msdk.newreward.b.b) objArr[1];
        this.h = bVar;
        final Map a = cVar.a("mb_ad_type", Integer.valueOf(bVar.e()), "mb_ad_is_header_bidding", Boolean.valueOf(this.h.f()), "mb_ad_pid", this.h.d(), "mb_ad_unit_id", this.h.c());
        this.f = (MBridgeIds) this.e.a(a, com.mbridge.msdk.newreward.function.c.e.CREATE_BIDS);
        com.mbridge.msdk.newreward.function.c.c cVar2 = this.e;
        cVar2.c(cVar2.a("mb_ad_unit_id", this.h.c(), "command_type", com.mbridge.msdk.newreward.function.c.e.UNIT_INIT), new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.a.d.1
            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(com.mbridge.msdk.foundation.c.b bVar2) {
            }

            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(Object obj) {
            }
        });
        com.mbridge.msdk.newreward.function.e.c.a().b().a(this.h.e(), this.h.d(), this.h.c());
        this.e.a((Object) a, com.mbridge.msdk.newreward.function.c.e.REQ_SETTING, new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.a.d.2
            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(com.mbridge.msdk.foundation.c.b bVar2) {
            }

            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(Object obj) {
                d.this.d = (com.mbridge.msdk.newreward.function.f.e) obj;
                d.this.g = a;
                if (d.this.h != null) {
                    d.this.h.a(d.this.d);
                }
                ((MBridgeDailyPlayModel) d.this.e.a(a, com.mbridge.msdk.newreward.function.c.e.CREATE_DAILY)).setMaxPlayCount(d.this.d.b() == null ? 0 : d.this.d.b().d());
            }
        });
        Map map = this.g;
        map.put("command_type", com.mbridge.msdk.newreward.function.c.e.RESTORE_DB);
        this.e.c(map, new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.a.d.3
            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(com.mbridge.msdk.foundation.c.b bVar2) {
            }

            @Override // com.mbridge.msdk.newreward.a.b.b
            public final void a(Object obj) {
                d.this.b(obj);
            }
        });
        com.mbridge.msdk.newreward.function.c.c cVar3 = this.e;
        cVar3.e(cVar3.a("controller_model", this.h, "command_manager", cVar3, "adapter_manager", this));
        int a2 = af.a().a(MBridgeCommon.SharedPreference.KEY_LOADING_CAPACITY, 1);
        this.j = a2;
        if (a2 <= 0) {
            this.j = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062 A[Catch: Exception -> 0x0037, TRY_LEAVE, TryCatch #1 {Exception -> 0x0037, blocks: (B:3:0x0006, B:5:0x000a, B:7:0x0010, B:9:0x0022, B:11:0x002a, B:15:0x003d, B:17:0x0062), top: B:39:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac A[Catch: Exception -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:19:0x0068, B:21:0x0084, B:28:0x009b, B:31:0x00ac), top: B:37:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(com.mbridge.msdk.newreward.a.e r10) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = "error_code"
            java.lang.String r3 = "msg"
            java.util.Deque<com.mbridge.msdk.newreward.a.e> r4 = r9.a     // Catch: java.lang.Exception -> L37
            if (r4 == 0) goto L3b
            java.lang.Object r4 = r4.peek()     // Catch: java.lang.Exception -> L37
            if (r4 == 0) goto L3b
            java.util.Deque<com.mbridge.msdk.newreward.a.e> r4 = r9.a     // Catch: java.lang.Exception -> L37
            java.lang.Object r4 = r4.peek()     // Catch: java.lang.Exception -> L37
            com.mbridge.msdk.newreward.a.e r4 = (com.mbridge.msdk.newreward.a.e) r4     // Catch: java.lang.Exception -> L37
            java.lang.String r4 = r4.o()     // Catch: java.lang.Exception -> L37
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L37
            if (r5 != 0) goto L3b
            java.lang.String r5 = "-1"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Exception -> L37
            if (r4 == 0) goto L3b
            java.util.Deque<com.mbridge.msdk.newreward.a.e> r4 = r9.a     // Catch: java.lang.Exception -> L37
            java.lang.Object r4 = r4.peek()     // Catch: java.lang.Exception -> L37
            com.mbridge.msdk.newreward.a.e r4 = (com.mbridge.msdk.newreward.a.e) r4     // Catch: java.lang.Exception -> L37
            long r4 = r4.m()     // Catch: java.lang.Exception -> L37
            goto L3d
        L37:
            r10 = move-exception
            r0 = 0
            goto Lb8
        L3b:
            r4 = 0
        L3d:
            com.mbridge.msdk.newreward.function.c.c r6 = r9.e     // Catch: java.lang.Exception -> L37
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> L37
            r5 = 4
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L37
            java.lang.String r7 = "adapter_model"
            r5[r1] = r7     // Catch: java.lang.Exception -> L37
            r5[r0] = r10     // Catch: java.lang.Exception -> L37
            java.lang.String r7 = "last_response_empty_time"
            r8 = 2
            r5[r8] = r7     // Catch: java.lang.Exception -> L37
            r7 = 3
            r5[r7] = r4     // Catch: java.lang.Exception -> L37
            java.util.Map r4 = r6.a(r5)     // Catch: java.lang.Exception -> L37
            com.mbridge.msdk.newreward.function.c.e r5 = com.mbridge.msdk.newreward.function.c.e.CHECK_IS_REQUEST_CONTROL     // Catch: java.lang.Exception -> L37
            java.lang.Object r4 = r6.b(r4, r5)     // Catch: java.lang.Exception -> L37
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Exception -> L37
            if (r4 == 0) goto La9
            int r5 = r4.size()     // Catch: java.lang.Exception -> L37
            if (r5 <= 0) goto La9
            com.mbridge.msdk.newout.RewardVideoListener r5 = r9.c     // Catch: java.lang.Exception -> L8f
            com.mbridge.msdk.out.MBridgeIds r6 = new com.mbridge.msdk.out.MBridgeIds     // Catch: java.lang.Exception -> L8f
            r6.<init>()     // Catch: java.lang.Exception -> L8f
            java.lang.Object r7 = r4.get(r3)     // Catch: java.lang.Exception -> L8f
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L8f
            r5.onVideoLoadFail(r6, r7)     // Catch: java.lang.Exception -> L8f
            java.lang.Object r5 = r4.get(r2)     // Catch: java.lang.Exception -> L8f
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Exception -> L8f
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L8f
            if (r5 != 0) goto L91
            java.lang.Object r1 = r4.get(r2)     // Catch: java.lang.Exception -> L8f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8f
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Exception -> L8f
            goto L91
        L8f:
            r10 = move-exception
            goto Lb8
        L91:
            r2 = -1
            if (r1 != r2) goto L98
            r2 = 880018(0xd6d92, float:1.233168E-39)
            goto L9b
        L98:
            r2 = 880002(0xd6d82, float:1.233145E-39)
        L9b:
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L8f
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L8f
            com.mbridge.msdk.foundation.c.b r1 = com.mbridge.msdk.foundation.c.a.a(r1, r2, r3)     // Catch: java.lang.Exception -> L8f
            r9.a(r10, r1)     // Catch: java.lang.Exception -> L8f
            goto Laa
        La9:
            r0 = 0
        Laa:
            if (r0 == 0) goto Lbf
            com.mbridge.msdk.foundation.same.report.d.c r1 = com.mbridge.msdk.foundation.same.report.d.c.a()     // Catch: java.lang.Exception -> L8f
            java.lang.String r10 = r10.x()     // Catch: java.lang.Exception -> L8f
            r1.c(r10)     // Catch: java.lang.Exception -> L8f
            goto Lbf
        Lb8:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto Lbf
            r10.printStackTrace()
        Lbf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.newreward.a.d.b(com.mbridge.msdk.newreward.a.e):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x018a A[Catch: all -> 0x005a, TryCatch #3 {Exception -> 0x023e, blocks: (B:14:0x004f, B:15:0x0051, B:16:0x0052, B:18:0x0058, B:22:0x005d, B:61:0x01a8, B:62:0x01ae, B:64:0x01b4, B:66:0x01c4, B:68:0x01ca, B:70:0x01db, B:72:0x01f5, B:74:0x01fb, B:75:0x01ff, B:77:0x0205, B:83:0x021b, B:85:0x0223, B:86:0x0229, B:87:0x023a, B:80:0x0214, B:82:0x0218, B:25:0x0065, B:27:0x006f, B:29:0x0079, B:31:0x00b2, B:33:0x00ea, B:35:0x00f2, B:58:0x0184, B:60:0x018a, B:36:0x00ff, B:38:0x011d, B:41:0x0127, B:43:0x0131, B:45:0x013b, B:47:0x0141, B:49:0x014b, B:50:0x015b, B:51:0x0161, B:53:0x0167, B:55:0x0177, B:57:0x017d), top: B:97:0x004f }] */
    @Override // com.mbridge.msdk.newreward.a.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.mbridge.msdk.newreward.a.e r18, com.mbridge.msdk.newreward.a.b r19) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.newreward.a.d.a(com.mbridge.msdk.newreward.a.e, com.mbridge.msdk.newreward.a.b):void");
    }

    @Override // com.mbridge.msdk.newreward.a.c
    public final e b() {
        e peek;
        Deque<e> deque = this.a;
        if (deque == null || deque.size() == 0 || (peek = this.a.peek()) == null) {
            return null;
        }
        return peek;
    }

    private void a(e eVar, com.mbridge.msdk.newreward.function.c.e eVar2) {
        if (eVar == null) {
            return;
        }
        List<CampaignEx> a = eVar.v() != null ? eVar.v().a() : null;
        try {
            com.mbridge.msdk.newreward.function.c.c cVar = this.e;
            cVar.a(eVar, eVar2, cVar.a("metrics_data", a, "auto_load", Integer.valueOf(eVar.z() ? 2 : 1), "cache", 1));
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    private void a(e eVar, com.mbridge.msdk.foundation.c.b bVar) {
        eVar.b(2);
        eVar.c(true);
        com.mbridge.msdk.newreward.function.c.c cVar = this.e;
        cVar.a(eVar, com.mbridge.msdk.newreward.function.c.e.REPORT_LOAD_FAILED, cVar.a("metrics_data", bVar));
    }

    private int a(int i) {
        int i2 = 0;
        if (this.a.size() == 0) {
            return 0;
        }
        for (e eVar : this.a) {
            if (i != 1) {
                if (i == 2 && eVar.v().c()) {
                    i2++;
                }
            } else if (eVar.q() == 1) {
                i2++;
            }
        }
        return i2;
    }

    private void a(String str) {
        com.mbridge.msdk.newreward.b.b bVar = this.h;
        if (bVar == null) {
            return;
        }
        com.mbridge.msdk.newreward.function.c.c cVar = this.e;
        cVar.a(bVar, com.mbridge.msdk.newreward.function.c.e.REPORT_SHOW_FAIL, cVar.a("reason", str));
    }

    @Override // com.mbridge.msdk.newreward.a.c
    public final List<e> a() {
        ArrayList arrayList = new ArrayList();
        Deque<e> deque = this.a;
        if (deque != null && deque.size() != 0) {
            for (e eVar : this.a) {
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }

    public final void a(e eVar) {
        Deque<e> deque;
        if (eVar == null || (deque = this.a) == null) {
            return;
        }
        deque.addFirst(eVar);
    }
}

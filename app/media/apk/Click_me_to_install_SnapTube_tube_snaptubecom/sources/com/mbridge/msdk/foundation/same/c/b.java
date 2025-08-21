package com.mbridge.msdk.foundation.same.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.c.d;
import com.mbridge.msdk.foundation.same.c.e;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ah;
import com.mbridge.msdk.foundation.tools.ai;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public final class b {
    private static b a;
    private com.mbridge.msdk.foundation.same.a.c<String, Bitmap> c;
    private com.mbridge.msdk.foundation.same.e.b e;
    private LinkedHashMap<String, List<c>> b = new LinkedHashMap<>();
    private Handler d = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.foundation.same.c.b.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 1) {
                    String string = message.getData().getString("message_key");
                    Bitmap a2 = a.a(message.getData().getString("message_bitmap"));
                    b.this.a(string, a2);
                    LinkedList linkedList = (LinkedList) b.this.b.get(string);
                    if (linkedList != null) {
                        Iterator it2 = linkedList.iterator();
                        while (it2.hasNext()) {
                            c cVar = (c) it2.next();
                            if (cVar != null) {
                                cVar.onSuccessLoad(a2, string);
                            }
                        }
                    }
                    b.this.b.remove(string);
                } else if (i == 2) {
                    String string2 = message.getData().getString("message_key");
                    String string3 = message.getData().getString("message_message");
                    LinkedList linkedList2 = (LinkedList) b.this.b.get(string2);
                    if (linkedList2 != null) {
                        Iterator it3 = linkedList2.iterator();
                        while (it3.hasNext()) {
                            c cVar2 = (c) it3.next();
                            if (cVar2 != null) {
                                cVar2.onFailedLoad(string3, string2);
                            }
                        }
                    }
                    b.this.b.remove(string2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    private b(Context context) {
        int i;
        this.e = new com.mbridge.msdk.foundation.same.e.b(context);
        com.mbridge.msdk.c.g a2 = com.mbridge.msdk.c.h.a().a(com.mbridge.msdk.foundation.controller.c.m().k());
        if (a2 != null) {
            i = a2.Q();
        } else {
            i = 10;
        }
        this.c = new com.mbridge.msdk.foundation.same.a.a(((int) Runtime.getRuntime().maxMemory()) / (i > 0 ? i : 10));
    }

    private Bitmap d(String str) {
        return this.c.b(str);
    }

    public final boolean c(String str) {
        if (ai.k(str)) {
            return false;
        }
        if (g.c()) {
            return d.a.a().b(str);
        }
        File file = new File(ah.a(str));
        if (d(str) != null) {
            return true;
        }
        return file.exists() && file.isFile() && file.length() > 1;
    }

    public static b a(Context context) {
        if (a == null) {
            a = new b(context);
        }
        return a;
    }

    public final Bitmap b(String str) {
        Bitmap a2;
        if (ai.k(str)) {
            return null;
        }
        if (g.c()) {
            return d.a.a().a(str);
        }
        String a3 = ah.a(str);
        File file = new File(a3);
        if (d(str) != null) {
            return d(str);
        }
        if (!file.exists() || (a2 = a.a(a3)) == null) {
            return null;
        }
        a(str, a2);
        return a2;
    }

    public final void a(String str, Bitmap bitmap) {
        if (d(str) != null || bitmap == null) {
            return;
        }
        this.c.a(str, bitmap);
    }

    private void a(String str, String str2, String str3, boolean z, boolean z2, c cVar) {
        if (!this.b.containsKey(str2)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(cVar);
            this.b.put(str2, linkedList);
            e.a aVar = new e.a() { // from class: com.mbridge.msdk.foundation.same.c.b.6
                @Override // com.mbridge.msdk.foundation.same.c.e.a
                public final void a(String str4, String str5) {
                    Message obtainMessage = b.this.d.obtainMessage();
                    obtainMessage.what = 1;
                    Bundle bundle = new Bundle();
                    bundle.putString("message_key", str4);
                    bundle.putString("message_bitmap", str5);
                    obtainMessage.setData(bundle);
                    b.this.d.sendMessage(obtainMessage);
                }

                @Override // com.mbridge.msdk.foundation.same.c.e.a
                public final void b(String str4, String str5) {
                    Message obtainMessage = b.this.d.obtainMessage();
                    obtainMessage.what = 2;
                    Bundle bundle = new Bundle();
                    bundle.putString("message_key", str4);
                    bundle.putString("message_message", str5);
                    obtainMessage.setData(bundle);
                    b.this.d.sendMessage(obtainMessage);
                }
            };
            e eVar = new e(str, str2, str3);
            eVar.a(z);
            eVar.a(aVar);
            this.e.a(eVar);
            return;
        }
        LinkedList linkedList2 = (LinkedList) this.b.get(str2);
        if (linkedList2 == null || linkedList2.contains(cVar)) {
            return;
        }
        linkedList2.add(cVar);
    }

    public final void c() {
        if (g.c()) {
            return;
        }
        this.c.b();
        LinkedHashMap<String, List<c>> linkedHashMap = this.b;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    public final void b() {
        com.mbridge.msdk.foundation.same.a.c<String, Bitmap> cVar;
        if (g.c() || (cVar = this.c) == null) {
            return;
        }
        cVar.b();
    }

    public static void a() {
        if (g.c()) {
            return;
        }
        a.b();
    }

    public final void a(String str) {
        if (g.c()) {
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.a.c<String, Bitmap> cVar = this.c;
            if (cVar == null || !cVar.a().contains(str)) {
                return;
            }
            this.c.a(str);
        } catch (Throwable th) {
            ad.b("ImageLoader", th.getMessage());
        }
    }

    public final void a(final String str, final c cVar) {
        if (g.c()) {
            d.a.a().a(str, null, cVar);
            return;
        }
        final String a2 = ah.a(str);
        if (g.b()) {
            if (ai.k(str) || ai.k(str) || ai.k(a2)) {
                return;
            }
            if (g.c()) {
                d.a.a().a(str, null, cVar);
                return;
            }
            g.a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (new File(a2).exists()) {
                        Bitmap a3 = a.a(a2);
                        if (a3 != null && !a3.isRecycled()) {
                            h hVar = r3;
                            if (hVar != null) {
                                try {
                                    Bitmap a4 = hVar.a(a3);
                                    if (a4 != null) {
                                        b.a(b.this, str, a4, cVar);
                                    } else {
                                        b.a(b.this, str, "image transform failed", cVar);
                                    }
                                    return;
                                } catch (Exception unused) {
                                    b.a(b.this, str, "image transform failed", cVar);
                                    return;
                                }
                            }
                            b.a(b.this, str, a3, cVar);
                            return;
                        }
                        b.a(b.this, str, str, a2, true, r7, cVar, r3);
                        return;
                    }
                    b.a(b.this, str, str, a2, false, r7, cVar, r3);
                }
            });
        } else if (ai.k(str) || ai.k(str) || ai.k(a2)) {
        } else {
            if (g.c()) {
                d.a.a().a(str, null, cVar);
                return;
            }
            File file = new File(a2);
            Bitmap d = d(str);
            if (d != null && !d.isRecycled()) {
                cVar.onSuccessLoad(d, str);
            } else if (file.exists()) {
                Bitmap a3 = a.a(a2);
                if (a3 != null && !a3.isRecycled()) {
                    a(str, a3);
                    cVar.onSuccessLoad(a3, str);
                    return;
                }
                a(str, str, a2, true, false, cVar);
            } else {
                a(str, str, a2, false, false, cVar);
            }
        }
    }

    public static /* synthetic */ void a(b bVar, final String str, final Bitmap bitmap, final c cVar) {
        if (MBridgeConstans.DEBUG) {
            ad.a("ImageLoader", "handler image load success event");
        }
        if (cVar == null) {
            return;
        }
        bVar.d.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.3
            @Override // java.lang.Runnable
            public final void run() {
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onSuccessLoad(bitmap, str);
                    try {
                        LinkedList linkedList = (LinkedList) b.this.b.get(str);
                        if (linkedList != null) {
                            linkedList.remove(cVar);
                            Iterator it2 = linkedList.iterator();
                            while (it2.hasNext()) {
                                c cVar3 = (c) it2.next();
                                if (cVar3 != null) {
                                    cVar3.onSuccessLoad(bitmap, str);
                                }
                            }
                        }
                        b.this.b.remove(str);
                    } catch (Throwable th) {
                        ad.b("ImageLoader", th.getMessage());
                    }
                }
            }
        });
    }

    public static /* synthetic */ void a(b bVar, final String str, final String str2, final c cVar) {
        if (MBridgeConstans.DEBUG) {
            ad.a("ImageLoader", "handler image load failed event");
        }
        if (cVar == null) {
            return;
        }
        bVar.d.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.b.4
            @Override // java.lang.Runnable
            public final void run() {
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onFailedLoad(str2, str);
                    try {
                        LinkedList linkedList = (LinkedList) b.this.b.get(str);
                        if (linkedList != null) {
                            linkedList.remove(cVar);
                            Iterator it2 = linkedList.iterator();
                            while (it2.hasNext()) {
                                c cVar3 = (c) it2.next();
                                if (cVar3 != null) {
                                    cVar3.onFailedLoad(str2, str);
                                }
                            }
                        }
                        b.this.b.remove(str);
                    } catch (Throwable th) {
                        ad.b("ImageLoader", th.getMessage());
                    }
                }
            }
        });
    }

    public static /* synthetic */ void a(b bVar, final String str, String str2, String str3, boolean z, boolean z2, final c cVar, final h hVar) {
        if (!bVar.b.containsKey(str2)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(cVar);
            bVar.b.put(str2, linkedList);
            e.a aVar = new e.a() { // from class: com.mbridge.msdk.foundation.same.c.b.5
                @Override // com.mbridge.msdk.foundation.same.c.e.a
                public final void a(String str4, String str5) {
                    Bitmap a2 = a.a(str5);
                    if (a2 != null && !a2.isRecycled()) {
                        h hVar2 = hVar;
                        if (hVar2 != null) {
                            try {
                                Bitmap a3 = hVar2.a(a2);
                                if (a3 != null) {
                                    b.a(b.this, str, a3, cVar);
                                } else {
                                    b.a(b.this, str, "bitmap transform failed", cVar);
                                }
                                return;
                            } catch (Exception unused) {
                                b.a(b.this, str, "bitmap transform failed", cVar);
                                return;
                            }
                        }
                        b.a(b.this, str, a2, cVar);
                        return;
                    }
                    b.a(b.this, str, "bitmap file not found", cVar);
                }

                @Override // com.mbridge.msdk.foundation.same.c.e.a
                public final void b(String str4, String str5) {
                    b.a(b.this, str, str5, cVar);
                }
            };
            e eVar = new e(str, str2, str3, hVar);
            eVar.a(z);
            eVar.a(aVar);
            com.mbridge.msdk.foundation.same.f.b.d().execute(eVar);
            return;
        }
        LinkedList linkedList2 = (LinkedList) bVar.b.get(str2);
        if (linkedList2 == null || linkedList2.contains(cVar)) {
            return;
        }
        linkedList2.add(cVar);
    }
}

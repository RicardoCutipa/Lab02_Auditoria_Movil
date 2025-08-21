package com.bytedance.sdk.openadsdk.core.seu;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ypP {
    private static String EW;
    private static String NP;

    public static void EW() {
        com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().EW(new com.bytedance.sdk.component.adexpress.EW.EW.NP() { // from class: com.bytedance.sdk.openadsdk.core.seu.ypP.1
            @Override // com.bytedance.sdk.component.adexpress.EW.EW.NP
            public int EW(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.NP
            public Cursor EW(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new com.bytedance.sdk.openadsdk.multipro.aidl.lc(com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.NP
            public int EW(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.NP
            public void EW(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().EW(new com.bytedance.sdk.component.adexpress.EW.EW.lc() { // from class: com.bytedance.sdk.openadsdk.core.seu.ypP.2
            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public int AJB() {
                return com.bytedance.sdk.openadsdk.core.PS.Zd().eZ();
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public int Jjt() {
                return jio.lc(com.bytedance.sdk.openadsdk.core.PS.EW());
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public int Mw() {
                return jio.Zd(com.bytedance.sdk.openadsdk.core.PS.EW());
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public Context NP() {
                return com.bytedance.sdk.openadsdk.core.PS.EW();
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public boolean PS() {
                return com.bytedance.sdk.openadsdk.fg.EW.EW("destroy_render_script", false);
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public ExecutorService Wd() {
                if (MP.YB()) {
                    return MP.seu();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public int YB() {
                return com.bytedance.sdk.openadsdk.core.PS.Zd().FEW();
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public void Zd() {
                MessageQueue queue;
                if ((com.bytedance.sdk.openadsdk.core.PS.Zd().eZ() != 0 && com.bytedance.sdk.openadsdk.core.PS.Zd().Jd() != 0) || (com.bytedance.sdk.openadsdk.core.PS.Zd().FEW() != 0 && com.bytedance.sdk.openadsdk.core.PS.Zd().ltG() != 0)) {
                    com.bytedance.sdk.component.adexpress.oA.oA.EW().EW(com.bytedance.sdk.openadsdk.core.PS.Zd().eZ());
                    com.bytedance.sdk.component.adexpress.oA.oA.EW().NP(com.bytedance.sdk.openadsdk.core.PS.Zd().FEW());
                    final MessageQueue[] messageQueueArr = new MessageQueue[1];
                    if (Build.VERSION.SDK_INT >= 23) {
                        queue = com.bytedance.sdk.openadsdk.core.Wd.lc().getLooper().getQueue();
                        messageQueueArr[0] = queue;
                        EW(queue);
                    } else if (Looper.getMainLooper() == Looper.myLooper()) {
                        MessageQueue myQueue = Looper.myQueue();
                        messageQueueArr[0] = myQueue;
                        EW(myQueue);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.ypP.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                messageQueueArr[0] = Looper.myQueue();
                                EW(messageQueueArr[0]);
                            }
                        });
                    }
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public com.bytedance.sdk.component.oIF.NP.EW bTk() {
                com.bytedance.sdk.component.oIF.NP.EW Zd = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().Zd();
                Zd.EW(8);
                Zd.EW("express_down");
                return Zd;
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public String dZO() {
                return com.bytedance.sdk.openadsdk.core.seu.NP().Zd();
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public ExecutorService dms() {
                if (MP.YB()) {
                    return MP.Zd();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public Handler lc() {
                return com.bytedance.sdk.openadsdk.core.Wd.lc();
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public com.bytedance.sdk.component.adexpress.EW.lc.EW oA() {
                return com.bytedance.sdk.openadsdk.core.PS.lc().EW();
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public com.bytedance.sdk.component.oIF.NP.NP oIF() {
                com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
                lc.EW(8);
                lc.EW("express_get");
                return lc;
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public int seu() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public int ypP() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.EW.EW.lc
            public int EW() {
                if (com.bytedance.sdk.openadsdk.core.PS.Zd() == null) {
                    return 0;
                }
                return com.bytedance.sdk.openadsdk.core.PS.Zd().Zd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void EW(MessageQueue messageQueue) {
                if (messageQueue != null) {
                    messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.seu.ypP.2.2
                        @Override // android.os.MessageQueue.IdleHandler
                        public boolean queueIdle() {
                            if (com.bytedance.sdk.openadsdk.core.PS.Zd().Jd() > 0) {
                                com.bytedance.sdk.openadsdk.core.widget.EW.NP np = new com.bytedance.sdk.openadsdk.core.widget.EW.NP();
                                np.EW(false);
                                np.NP();
                            }
                            if (com.bytedance.sdk.openadsdk.core.PS.Zd().ltG() > 0) {
                                com.bytedance.sdk.openadsdk.core.widget.EW.NP np2 = new com.bytedance.sdk.openadsdk.core.widget.EW.NP();
                                np2.EW(true);
                                np2.NP();
                            }
                            return false;
                        }
                    });
                }
            }
        });
        com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().EW(new com.bytedance.sdk.component.adexpress.EW.EW.Zd() { // from class: com.bytedance.sdk.openadsdk.core.seu.ypP.3
            @Override // com.bytedance.sdk.component.adexpress.EW.EW.Zd
            public void EW(int i) {
                com.bytedance.sdk.openadsdk.Wd.lc.EW().EW(com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().NP(i).bTk(com.bytedance.sdk.openadsdk.core.dZO.EW(i)));
            }
        });
        com.bytedance.sdk.component.seu.EW.EW.EW().EW(new com.bytedance.sdk.component.seu.EW.NP() { // from class: com.bytedance.sdk.openadsdk.core.seu.ypP.4
            @Override // com.bytedance.sdk.component.seu.EW.NP
            public void EW(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.Zd.lc.lc(com.bytedance.sdk.openadsdk.utils.NP.EW(), str, str2, jSONObject);
            }

            @Override // com.bytedance.sdk.component.seu.EW.NP
            public void EW(com.bytedance.sdk.component.seu.NP.EW ew, String str, String str2, JSONObject jSONObject, long j) {
                com.bytedance.sdk.openadsdk.core.model.UtC lc = com.bytedance.sdk.openadsdk.core.model.UtC.lc();
                lc.PS(ew.EW());
                lc.fg(ew.NP());
                lc.UtC(ew.lc());
                com.bytedance.sdk.openadsdk.Zd.lc.NP(lc, str, str2, jSONObject, j);
            }
        });
    }

    @NonNull
    public static String NP() {
        String lc;
        if (EW == null) {
            EW = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.EW.lc.EW NP2 = com.bytedance.sdk.component.adexpress.EW.NP.dZO.NP();
        if (NP2 != null && (lc = NP2.lc()) != null && !lc.equals(EW)) {
            EW = lc;
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_sp", "js_render_ver", lc);
        }
        return EW;
    }

    public static String lc() {
        Map<String, com.bytedance.sdk.component.adexpress.EW.lc.EW> EW2;
        com.bytedance.sdk.component.adexpress.EW.lc.EW ew;
        String lc;
        if (NP == null) {
            NP = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.EW.lc.EW NP2 = com.bytedance.sdk.component.adexpress.EW.NP.dZO.NP();
        if (NP2 != null && (EW2 = NP2.EW()) != null && (ew = EW2.get("v3")) != null && (lc = ew.lc()) != null && !lc.equals(NP)) {
            NP = lc;
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_sp", "js_render_v3_ver", lc);
        }
        return NP;
    }
}

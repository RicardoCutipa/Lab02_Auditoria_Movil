package com.bytedance.sdk.openadsdk.oIF;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.Wd;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.bTk;
import com.bytedance.sdk.component.NP.EW.dms;
import com.bytedance.sdk.component.NP.EW.lc;
import com.bytedance.sdk.component.NP.EW.oA;
import com.bytedance.sdk.component.NP.EW.seu;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class EW implements INetWork {
    protected YB EW;
    protected YB NP;

    public EW() {
        YB.EW ew = new YB.EW();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.EW = ew.EW(10L, timeUnit).NP(10L, timeUnit).lc(10L, timeUnit).EW();
        this.NP = new YB.EW().EW(10L, timeUnit).NP(30L, timeUnit).lc(30L, timeUnit).EW();
    }

    private Map<String, String> EW(bTk btk) {
        if (btk == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < btk.EW(); i++) {
            hashMap.put(btk.EW(i), btk.NP(i));
        }
        return hashMap;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        String str2;
        Jjt NP = this.EW.EW(new dms.EW().EW().NP(str).NP()).NP();
        Map<String, String> EW = EW(NP.oIF());
        if (NP.lc() == 200) {
            str2 = NP.bTk().NP();
        } else {
            str2 = null;
        }
        return new Response(EW, str2, NP.lc(), NP.oA());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        oA.EW ew = new oA.EW();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                ew.EW((String) pair.first, (String) pair.second);
            }
        }
        Jjt NP = this.EW.EW(new dms.EW().NP(str).EW((Wd) ew.EW()).NP()).NP();
        return new Response(EW(NP.oIF()), NP.lc() == 200 ? NP.bTk().NP() : null, NP.lc(), NP.oA());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        BufferedInputStream bufferedInputStream;
        Exception e;
        int lc;
        BufferedInputStream bufferedInputStream2 = null;
        int i = 0;
        try {
            try {
                Jjt NP = this.NP.EW(new dms.EW().EW().NP(str).NP()).NP();
                lc = NP.lc();
                try {
                    bufferedInputStream = new BufferedInputStream(NP.bTk().lc());
                } catch (Exception e2) {
                    bufferedInputStream = null;
                    e = e2;
                }
            } catch (Exception e3) {
                bufferedInputStream = null;
                e = e3;
            }
        } catch (Throwable th) {
            th = th;
            CloseableUtils.close(bufferedInputStream2);
            throw th;
        }
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, 2048);
                    if (read != -1) {
                        bufferOutputStream.write(bArr, 0, read);
                    } else {
                        CloseableUtils.close(bufferedInputStream);
                        return;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                i = lc;
                throw new RuntimeException("downloadFile failed, code: " + i + ", url:" + str + ", caused by:" + e.getMessage(), e);
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream2 = bufferedInputStream;
            CloseableUtils.close(bufferedInputStream2);
            throw th;
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.EW.EW(new dms.EW().EW().NP(str).NP()).EW(new lc() { // from class: com.bytedance.sdk.openadsdk.oIF.EW.1
            @Override // com.bytedance.sdk.component.NP.EW.lc
            public void EW(com.bytedance.sdk.component.NP.EW.NP np, Jjt jjt) throws IOException {
            }

            @Override // com.bytedance.sdk.component.NP.EW.lc
            public void EW(com.bytedance.sdk.component.NP.EW.NP np, IOException iOException) {
            }
        });
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        Jjt NP = this.EW.EW(new dms.EW().NP(str).EW(Wd.EW(seu.EW("application/json; charset=utf-8"), str2)).NP()).NP();
        return new Response(EW(NP.oIF()), NP.lc() == 200 ? NP.bTk().NP() : null, NP.lc(), NP.oA());
    }
}

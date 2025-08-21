package com.mbridge.msdk.foundation.same.net.dns;

import android.text.TextUtils;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.thrid.okhttp.Dns;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes3.dex */
public class MBDns implements Dns {
    private static String TAG = "MBDns";

    @Override // com.mbridge.msdk.thrid.okhttp.Dns
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        String str2 = TAG;
        ad.a(str2, "host:" + str);
        String str3 = TAG;
        ad.a(str3, "host str:" + Arrays.toString(InetAddress.getAllByName(str)));
        try {
            String b = e.a().b(str);
            if (!TextUtils.isEmpty(b)) {
                ArrayList arrayList = new ArrayList(Arrays.asList(InetAddress.getAllByName(b)));
                String str4 = TAG;
                ad.a(str4, "ip:" + b);
                return arrayList;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Dns.SYSTEM.lookup(str);
    }
}

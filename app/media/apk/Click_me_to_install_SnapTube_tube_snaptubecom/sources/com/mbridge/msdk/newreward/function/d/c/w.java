package com.mbridge.msdk.newreward.function.d.c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
/* loaded from: classes3.dex */
public final class w extends q {
    private final com.mbridge.msdk.newreward.function.d.a.b a;
    private final com.mbridge.msdk.newreward.function.d.a.a b;
    private final l c;

    public w(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.a.a aVar, l lVar) {
        this.a = bVar;
        this.b = aVar;
        this.c = lVar;
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.p
    public final void a(int i, x xVar) {
        File file;
        FileOutputStream fileOutputStream;
        CampaignEx g = this.b.g();
        if (TextUtils.isEmpty(g.getMraid())) {
            xVar.b(this.a, this.b, this);
            return;
        }
        String a = com.mbridge.msdk.foundation.same.b.e.a(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_HTML);
        String md5 = SameMD5.getMD5(g.getMraid());
        if (TextUtils.isEmpty(md5)) {
            md5 = String.valueOf(System.currentTimeMillis());
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            file = new File(a, md5.concat(".html"));
            fileOutputStream = new FileOutputStream(file);
        } catch (Exception unused) {
        }
        try {
            fileOutputStream.write(("<script>" + com.mbridge.msdk.c.b.a.a().b() + "</script>" + g.getMraid()).getBytes());
            fileOutputStream.flush();
            g.setMraid(file.getAbsolutePath());
        } catch (Exception unused2) {
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            g.setMraid("");
            xVar.b(this.a, this.b, this);
        }
        xVar.b(this.a, this.b, this);
    }
}

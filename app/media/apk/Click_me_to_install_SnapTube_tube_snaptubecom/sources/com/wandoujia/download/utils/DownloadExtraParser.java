package com.wandoujia.download.utils;

import com.google.gson.reflect.TypeToken;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.HashMap;
import kotlin.b;
import o.cr3;
import o.d03;
import o.i14;
import o.pc8;
import o.tu2;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class DownloadExtraParser {
    public final String a;
    public final i14 b = b.b(new tu2() { // from class: com.wandoujia.download.utils.DownloadExtraParser$extraMap$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final HashMap<String, Object> invoke() {
            String str;
            try {
                str = DownloadExtraParser.this.a;
                return (HashMap) d03.c(str, new TypeToken<HashMap<String, Object>>() { // from class: com.wandoujia.download.utils.DownloadExtraParser$extraMap$2$1$1
                }.getType());
            } catch (Throwable unused) {
                return null;
            }
        }
    });

    public DownloadExtraParser(String str) {
        this.a = str;
    }

    public final HashMap b() {
        return (HashMap) this.b.getValue();
    }

    public final String c(String str) {
        Object obj;
        cr3.f(str, "key");
        HashMap b = b();
        String str2 = null;
        if (b == null || (obj = b.get(str)) == null) {
            return null;
        }
        if (obj instanceof String) {
            str2 = obj;
        }
        return str2;
    }

    public final pc8 d() {
        String c = c("itag");
        String c2 = c("video_playback_config");
        String c3 = c(Format.Fields.LAST_MODIFIED);
        if (c != null && c.length() != 0 && c2 != null && c2.length() != 0 && c3 != null && c3.length() != 0) {
            return new pc8(c, c3, c2);
        }
        return null;
    }
}

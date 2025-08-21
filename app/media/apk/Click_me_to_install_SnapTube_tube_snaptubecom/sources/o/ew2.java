package o;

import android.content.Intent;
import android.net.Uri;
import com.snaptube.downloader.data.DLGuideData;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes3.dex */
public final class ew2 {
    public final DLGuideData a;
    public final String b;
    public final Long c;
    public final int d;
    public final Intent e;

    public ew2(DLGuideData dLGuideData, String str, Long l, int i, Intent intent) {
        cr3.f(dLGuideData, "guideData");
        this.a = dLGuideData;
        this.b = str;
        this.c = l;
        this.d = i;
        this.e = intent;
    }

    public final Uri a() {
        Uri.Builder buildUpon = Uri.parse("market://details").buildUpon();
        buildUpon.appendQueryParameter("id", this.a.getPackageName());
        buildUpon.appendQueryParameter("referrer", c(this.a.getGpReferrer()));
        Uri build = buildUpon.build();
        cr3.e(build, "builder.build()");
        return build;
    }

    public final String b(String str) {
        switch (str.hashCode()) {
            case -47436342:
                if (str.equals("happen_time")) {
                    return String.valueOf(this.c);
                }
                break;
            case 3151786:
                if (str.equals("from")) {
                    return this.b;
                }
                break;
            case 65571485:
                if (str.equals("guide_type")) {
                    return String.valueOf(this.d);
                }
                break;
            case 1583258643:
                if (str.equals("action_data")) {
                    Intent intent = this.e;
                    if (intent != null) {
                        return intent.toUri(1);
                    }
                    return null;
                }
                break;
        }
        return (String) ci6.e(1).get(str);
    }

    public final String c(HashMap hashMap) {
        if (hashMap == null) {
            return null;
        }
        Uri.Builder buildUpon = Uri.parse("t://t").buildUpon();
        Set<Map.Entry> entrySet = hashMap.entrySet();
        cr3.e(entrySet, "original.entries");
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            cr3.e(value, "it.value");
            if (wq7.M((String) value, "{", false, 2, null)) {
                Object value2 = entry.getValue();
                cr3.e(value2, "it.value");
                if (wq7.w((String) value2, "}", false, 2, null)) {
                    buildUpon.appendQueryParameter((String) entry.getKey(), b(((String) entry.getValue()).subSequence(1, ((String) entry.getValue()).length() - 1).toString()));
                }
            }
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return buildUpon.build().getEncodedQuery();
    }

    public /* synthetic */ ew2(DLGuideData dLGuideData, String str, Long l, int i, Intent intent, int i2, nf1 nf1Var) {
        this(dLGuideData, str, l, i, (i2 & 16) != 0 ? null : intent);
    }
}

package o;

import android.text.TextUtils;
import com.google.firebase.abt.AbtException;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ExperimentDescriptionFieldKey;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import o.lg;
/* loaded from: classes2.dex */
public class t1 {
    public static final String[] g = {RemoteConfigConstants$ExperimentDescriptionFieldKey.EXPERIMENT_ID, "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", RemoteConfigConstants$ExperimentDescriptionFieldKey.VARIANT_ID};
    public static final DateFormat h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
    public final String a;
    public final String b;
    public final String c;
    public final Date d;
    public final long e;
    public final long f;

    public t1(String str, String str2, String str3, Date date, long j, long j2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = date;
        this.e = j;
        this.f = j2;
    }

    public static t1 a(Map map) {
        String str;
        e(map);
        try {
            Date parse = h.parse((String) map.get("experimentStartTime"));
            long parseLong = Long.parseLong((String) map.get("triggerTimeoutMillis"));
            long parseLong2 = Long.parseLong((String) map.get("timeToLiveMillis"));
            String str2 = (String) map.get(RemoteConfigConstants$ExperimentDescriptionFieldKey.EXPERIMENT_ID);
            String str3 = (String) map.get(RemoteConfigConstants$ExperimentDescriptionFieldKey.VARIANT_ID);
            if (map.containsKey("triggerEvent")) {
                str = (String) map.get("triggerEvent");
            } else {
                str = "";
            }
            return new t1(str2, str3, str, parse, parseLong, parseLong2);
        } catch (NumberFormatException e) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e);
        } catch (ParseException e2) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e2);
        }
    }

    public static void e(Map map) {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        for (String str : g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
    }

    public String b() {
        return this.a;
    }

    public long c() {
        return this.d.getTime();
    }

    public lg.c d(String str) {
        String str2;
        lg.c cVar = new lg.c();
        cVar.a = str;
        cVar.m = c();
        cVar.b = this.a;
        cVar.c = this.b;
        if (TextUtils.isEmpty(this.c)) {
            str2 = null;
        } else {
            str2 = this.c;
        }
        cVar.d = str2;
        cVar.e = this.e;
        cVar.j = this.f;
        return cVar;
    }
}

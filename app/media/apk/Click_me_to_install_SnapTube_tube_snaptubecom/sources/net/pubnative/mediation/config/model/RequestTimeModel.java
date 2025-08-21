package net.pubnative.mediation.config.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
public class RequestTimeModel {
    private static final int DEFAULT_START_DELAY_MILLIS = 500;
    private static final int DEFAULT_WAIT_DELAY_MILLIS = 2000;
    public static final String DELIMITER = ",";
    private final List<Integer> checkpoints;
    private final List<Integer> startDelays;
    private final List<Integer> waitDelays;

    public RequestTimeModel(String str, String str2, String str3) {
        this.startDelays = splitInteger(str);
        this.waitDelays = splitInteger(str2);
        this.checkpoints = splitInteger(str3);
    }

    private static List<Integer> splitInteger(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(DELIMITER)) {
                try {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str2.trim())));
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }

    public List<Integer> getCheckpoints() {
        return this.checkpoints;
    }

    public int getStartDelayMillis(int i) {
        List<Integer> list = this.startDelays;
        if (list != null && list.size() > i) {
            return this.startDelays.get(i).intValue();
        }
        return i * 500;
    }

    public int getWaitDelayMillis(int i) {
        List<Integer> list = this.waitDelays;
        if (list != null && list.size() > i) {
            return this.waitDelays.get(i).intValue();
        }
        return 2000;
    }
}

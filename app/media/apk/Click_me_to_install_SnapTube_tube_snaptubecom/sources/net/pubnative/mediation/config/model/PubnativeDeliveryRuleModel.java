package net.pubnative.mediation.config.model;

import android.content.Context;
import com.snaptube.util.ProductionEnv;
import java.util.Calendar;
import java.util.List;
import net.pubnative.mediation.config.PubnativeDeliveryManager;
/* loaded from: classes5.dex */
public class PubnativeDeliveryRuleModel {
    private static final String TAG = "PubnativeDeliveryRuleModel";
    public int imp_cap_day;
    public int imp_cap_hour;
    public boolean no_ads;
    public int pacing_cap_hour;
    public int pacing_cap_minute;
    public List<Integer> segment_ids;

    public Calendar getPacingOverdueCalendar() {
        ProductionEnv.v(TAG, "getPacingOverdueCalendar");
        if (isPacingCapActive()) {
            Calendar calendar = Calendar.getInstance();
            int i = this.pacing_cap_minute;
            if (i > 0) {
                calendar.add(12, -i);
                return calendar;
            }
            calendar.add(11, -this.pacing_cap_hour);
            return calendar;
        }
        return null;
    }

    public boolean isDayImpressionCapActive() {
        ProductionEnv.v(TAG, "isDayImpressionCapActive");
        if (this.imp_cap_day > 0) {
            return true;
        }
        return false;
    }

    public boolean isDisabled() {
        ProductionEnv.v(TAG, "isDisabled");
        return this.no_ads;
    }

    public boolean isFrequencyCapReached(Context context, String str) {
        boolean z;
        ProductionEnv.v(TAG, "getPacingOverdueCalendar");
        boolean z2 = true;
        if (isDayImpressionCapActive() && this.imp_cap_day <= PubnativeDeliveryManager.getCurrentDailyCount(context, str)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && isHourImpressionCapActive()) {
            if (this.imp_cap_hour > PubnativeDeliveryManager.getCurrentHourlyCount(context, str)) {
                z2 = false;
            }
            return z2;
        }
        return z;
    }

    public boolean isHourImpressionCapActive() {
        ProductionEnv.v(TAG, "isHourImpressionCapActive");
        if (this.imp_cap_hour > 0) {
            return true;
        }
        return false;
    }

    public boolean isPacingCapActive() {
        ProductionEnv.v(TAG, "isPacingCapActive");
        if (this.pacing_cap_hour <= 0 && this.pacing_cap_minute <= 0) {
            return false;
        }
        return true;
    }
}

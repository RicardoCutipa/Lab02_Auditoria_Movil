package io.intercom.android.sdk.utilities;

import android.content.Context;
import com.snaptube.ad.guardian.GuardianManager;
import io.intercom.android.sdk.R;
/* loaded from: classes5.dex */
public class GroupConversationTextFormatter {
    public static CharSequence groupConversationTitle(String str, int i, Context context) {
        if (i == 1) {
            return Phrase.from(context, R.string.intercom_name_and_1_other).put("name", str).format();
        }
        if (i > 1) {
            return Phrase.from(context, R.string.intercom_name_and_x_others).put("name", str).put(GuardianManager.COUNT, i).format();
        }
        return str;
    }
}

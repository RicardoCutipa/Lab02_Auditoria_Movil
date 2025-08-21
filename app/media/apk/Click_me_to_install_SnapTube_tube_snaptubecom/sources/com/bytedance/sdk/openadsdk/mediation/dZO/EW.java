package com.bytedance.sdk.openadsdk.mediation.dZO;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class EW implements dZO {
    private static final SimpleDateFormat Zd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public static final String lc = UUID.randomUUID().toString();
    public final String EW;
    public final JSONObject NP;

    public EW(String str, JSONObject jSONObject) {
        this.EW = str;
        this.NP = jSONObject;
    }

    public static EW EW(Context context, lc lcVar, JSONObject jSONObject) {
        return new EW(UUID.randomUUID().toString(), NP(context, lcVar, jSONObject));
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x01f1, code lost:
        r4 = new org.json.JSONObject();
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0230 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024d A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0323 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x032d A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x033b A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034f A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0368 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0386 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0390 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03a5 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03b6 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03c1 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03d7 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0482 A[Catch: all -> 0x04b7, TryCatch #2 {all -> 0x04b7, blocks: (B:208:0x0478, B:210:0x0482, B:212:0x0499), top: B:219:0x0478 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0499 A[Catch: all -> 0x04b7, TRY_LEAVE, TryCatch #2 {all -> 0x04b7, blocks: (B:208:0x0478, B:210:0x0482, B:212:0x0499), top: B:219:0x0478 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0208 A[Catch: all -> 0x01ea, TryCatch #3 {all -> 0x01ea, blocks: (B:58:0x0162, B:61:0x0180, B:63:0x0188, B:65:0x0190, B:67:0x0198, B:69:0x01a0, B:71:0x01a8, B:73:0x01b0, B:75:0x01b8, B:77:0x01c0, B:79:0x01c8, B:81:0x01d0, B:83:0x01d8, B:103:0x0245, B:105:0x024d, B:107:0x0255, B:109:0x025d, B:111:0x0267, B:113:0x026f, B:115:0x0279, B:117:0x0283, B:119:0x028d, B:121:0x0295, B:123:0x029d, B:125:0x02a5, B:127:0x02ad, B:129:0x02b5, B:131:0x02bd, B:133:0x02c7, B:135:0x02d1, B:137:0x02db, B:139:0x02e5, B:141:0x02ef, B:143:0x02f9, B:145:0x0303, B:150:0x0314, B:152:0x0323, B:153:0x032d, B:154:0x0333, B:156:0x033b, B:158:0x0345, B:160:0x034f, B:162:0x036a, B:161:0x0368, B:163:0x036d, B:165:0x0386, B:167:0x039d, B:169:0x03a5, B:170:0x03ae, B:172:0x03b6, B:173:0x03bd, B:175:0x03c1, B:177:0x03c7, B:178:0x03d1, B:180:0x03d7, B:183:0x03eb, B:188:0x03fb, B:166:0x0390, B:90:0x01f1, B:93:0x01fc, B:95:0x0208, B:100:0x0225, B:102:0x0230, B:57:0x0159), top: B:221:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject lc(android.content.Context r25, com.bytedance.sdk.openadsdk.mediation.dZO.lc r26, org.json.JSONObject r27) {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.dZO.EW.lc(android.content.Context, com.bytedance.sdk.openadsdk.mediation.dZO.lc, org.json.JSONObject):org.json.JSONObject");
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.dZO
    public long NP() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.NP;
        if (jSONObject2 != null) {
            if (jSONObject2.has(SnapAdConstants.KEY_PARAMS)) {
                jSONObject = this.NP.optJSONObject(SnapAdConstants.KEY_PARAMS);
            } else {
                jSONObject = this.NP;
            }
            if (jSONObject != null) {
                String optString = jSONObject.optString("event_extra");
                if (!TextUtils.isEmpty(optString)) {
                    try {
                        return new JSONObject(optString).optLong("eventIndex");
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return 0L;
    }

    public String toString() {
        return "AdEvent{localId='" + this.EW + "', event=" + this.NP + '}';
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.dZO
    public JSONObject EW(String str) {
        return this.NP;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.dZO
    public long EW() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.NP;
        if (jSONObject2 != null) {
            if (jSONObject2.has(SnapAdConstants.KEY_PARAMS)) {
                jSONObject = this.NP.optJSONObject(SnapAdConstants.KEY_PARAMS);
            } else {
                jSONObject = this.NP;
            }
            if (jSONObject != null) {
                return jSONObject.optLong(CampaignEx.JSON_KEY_TIMESTAMP);
            }
        }
        return 0L;
    }

    public static JSONObject NP(Context context, lc lcVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt(NotificationCompat.CATEGORY_EVENT, lcVar.EW);
            jSONObject2.putOpt(SnapAdConstants.KEY_PARAMS, jSONObject);
            jSONObject2.putOpt("nt", Integer.valueOf(Zd.EW(context)));
            jSONObject2.putOpt("datetime", Zd.format(new Date()));
        } catch (Exception e) {
            try {
                JSONObject optJSONObject = jSONObject2.optJSONObject(SnapAdConstants.KEY_PARAMS);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("event_extra");
                    if (!TextUtils.isEmpty(optString)) {
                        JSONObject jSONObject3 = new JSONObject(optString);
                        jSONObject3.putOpt("v3_err_msg", e.toString());
                        optJSONObject.putOpt("event_extra", jSONObject3.toString());
                    }
                }
                if (lcVar != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.putOpt("v3_eventId", lcVar.Ps.get("event_id"));
                    jSONObject4.putOpt("v3_err_msg", e.toString());
                    fg.EW(jSONObject4);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.dZO
    public boolean lc() {
        HashSet<String> seu;
        if (this.NP == null || (seu = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().seu()) == null) {
            return false;
        }
        String optString = this.NP.optString(NotificationCompat.CATEGORY_EVENT);
        if (TextUtils.isEmpty(optString)) {
            return false;
        }
        return seu.contains(optString);
    }
}

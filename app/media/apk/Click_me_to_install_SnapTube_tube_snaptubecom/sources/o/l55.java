package o;

import com.snaptube.premium.log.NonfatalSampleConfig;
import com.snaptube.premium.log.NonfatalSampleConfigItem;
import com.snaptube.util.ProductionEnv;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.random.Random;
/* loaded from: classes4.dex */
public final class l55 implements ed3 {
    public static final a b = new a(null);
    public final Map a = new LinkedHashMap();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.ed3
    public boolean a(String str) {
        Object obj;
        int i;
        cr3.f(str, "nonFatalKey");
        if (!this.a.containsKey("*") && !this.a.containsKey(str)) {
            return true;
        }
        if (this.a.containsKey(str)) {
            obj = this.a.get(str);
        } else {
            obj = this.a.get("*");
        }
        NonfatalSampleConfigItem nonfatalSampleConfigItem = (NonfatalSampleConfigItem) obj;
        if (nonfatalSampleConfigItem == null) {
            return true;
        }
        Integer samplePercent = nonfatalSampleConfigItem.getSamplePercent();
        if (samplePercent != null) {
            i = samplePercent.intValue();
        } else {
            i = 101;
        }
        if (nonfatalSampleConfigItem.getCanReport() && Random.Default.nextInt(1, 101) <= i) {
            return true;
        }
        return false;
    }

    @Override // o.ed3
    public void b(NonfatalSampleConfig nonfatalSampleConfig) {
        List<NonfatalSampleConfigItem> nonFatalList;
        if (nonfatalSampleConfig != null && (nonFatalList = nonfatalSampleConfig.getNonFatalList()) != null) {
            for (NonfatalSampleConfigItem nonfatalSampleConfigItem : nonFatalList) {
                this.a.put(nonfatalSampleConfigItem.getNonFatalKey(), nonfatalSampleConfigItem);
            }
        }
        ProductionEnv.debugLog("NonFatalSampler", "sample config: " + nonfatalSampleConfig);
    }
}

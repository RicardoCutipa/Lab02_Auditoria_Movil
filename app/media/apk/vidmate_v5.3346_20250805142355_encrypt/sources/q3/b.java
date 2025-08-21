package q3;

import android.content.ComponentName;
import android.content.Context;
import com.tencent.shadow.core.common.BasePluginProcessService;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.IPPSDisconnectedListener;
import com.tencent.shadow.dynamic.host.PluginLoaderImpl;
import com.tencent.shadow.dynamic.host.PluginManagerImpl;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import java.util.HashMap;
/* compiled from: PluginManagerThatUseDynamicLoader.java */
/* loaded from: classes.dex */
public abstract class b extends q3.a implements PluginManagerImpl {
    private static final Logger mLogger = LoggerFactory.getLogger(b.class);
    public IPPSDisconnectedListener mIppsDisconnectedListener;

    /* compiled from: PluginManagerThatUseDynamicLoader.java */
    /* loaded from: classes.dex */
    public class a extends HashMap<String, String> {
        public a(String str) {
            put("result", "1");
            put("partKey", str);
        }
    }

    public b(Context context) {
        super(context);
        this.mIppsDisconnectedListener = null;
    }

    public PluginLoaderImpl getPluginLoaderImpl() {
        return PluginProcessService.getPluginLoaderImpl();
    }

    public final void loadPluginLoader(PluginConfig pluginConfig, String str) {
        if (BasePluginProcessService.getInstance() != null) {
            PluginProcessService pluginProcessService = (PluginProcessService) BasePluginProcessService.getInstance();
            PluginProcessService.loadPluginLoader(pluginConfig, str, this.mHostContext, BasePluginProcessService.getInstance().getPPSOpt());
            LoggerFactory.getLogger(b.class).report(Logger.STAT_LOAD_LOADER, new a(str));
        }
    }

    @Override // q3.a
    public void onPluginServiceConnected(String str) {
    }

    @Override // q3.a
    public void onPluginServiceDisconnected(ComponentName componentName, String str) {
        IPPSDisconnectedListener iPPSDisconnectedListener = this.mIppsDisconnectedListener;
        if (iPPSDisconnectedListener != null) {
            iPPSDisconnectedListener.ppsDisconnected(str);
        }
    }

    @Override // com.tencent.shadow.dynamic.host.PluginManager
    public void registerPpsDisconnected(IPPSDisconnectedListener iPPSDisconnectedListener) {
        this.mIppsDisconnectedListener = iPPSDisconnectedListener;
    }
}

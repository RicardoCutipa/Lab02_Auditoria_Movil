package com.tencent.shadow.core.loader.managers;

import android.content.ComponentName;
import com.tencent.shadow.core.loader.infos.PluginComponentInfo;
import com.tencent.shadow.core.loader.infos.PluginInfo;
import java.util.Map;
import q4.h;
import x4.p;
import y4.f;
import y4.g;
/* compiled from: ComponentManager.kt */
/* loaded from: classes.dex */
public final class ComponentManager$addPluginApkInfo$1 extends g implements p<PluginComponentInfo, ComponentName, h> {
    public final /* synthetic */ PluginInfo $pluginInfo;
    public final /* synthetic */ ComponentManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentManager$addPluginApkInfo$1(ComponentManager componentManager, PluginInfo pluginInfo) {
        super(2);
        this.this$0 = componentManager;
        this.$pluginInfo = pluginInfo;
    }

    @Override // x4.p
    public /* bridge */ /* synthetic */ h invoke(PluginComponentInfo pluginComponentInfo, ComponentName componentName) {
        invoke2(pluginComponentInfo, componentName);
        return h.f4128a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(PluginComponentInfo pluginComponentInfo, ComponentName componentName) {
        Map map;
        Map map2;
        Map map3;
        map = this.this$0.packageNameMap;
        String className = pluginComponentInfo.getClassName();
        if (className != null) {
            map.put(className, this.$pluginInfo.getPackageName());
            map2 = this.this$0.pluginInfoMap;
            if (((PluginInfo) map2.put(componentName, this.$pluginInfo)) == null) {
                map3 = this.this$0.pluginComponentInfoMap;
                map3.put(componentName, pluginComponentInfo);
                return;
            }
            throw new IllegalStateException("重复添加Component：" + componentName);
        }
        f.i();
        throw null;
    }
}

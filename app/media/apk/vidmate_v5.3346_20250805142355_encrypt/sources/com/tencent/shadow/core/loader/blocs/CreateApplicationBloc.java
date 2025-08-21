package com.tencent.shadow.core.loader.blocs;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import com.tencent.shadow.core.loader.exceptions.CreateApplicationException;
import com.tencent.shadow.core.loader.infos.PluginInfo;
import com.tencent.shadow.core.loader.managers.ComponentManager;
import com.tencent.shadow.core.runtime.ShadowAppComponentFactory;
import com.tencent.shadow.core.runtime.ShadowApplication;
/* compiled from: CreateApplicationBloc.kt */
/* loaded from: classes.dex */
public final class CreateApplicationBloc {
    public static final CreateApplicationBloc INSTANCE = new CreateApplicationBloc();

    private CreateApplicationBloc() {
    }

    public final ShadowApplication createShadowApplication(ClassLoader classLoader, PluginInfo pluginInfo, Resources resources, Context context, ComponentManager componentManager, ApplicationInfo applicationInfo, ShadowAppComponentFactory shadowAppComponentFactory) {
        try {
            String applicationClassName = pluginInfo.getApplicationClassName();
            if (applicationClassName == null) {
                applicationClassName = ShadowApplication.class.getName();
            }
            ShadowApplication instantiateApplication = shadowAppComponentFactory.instantiateApplication(classLoader, applicationClassName);
            String partKey = pluginInfo.getPartKey();
            instantiateApplication.setPluginResources(resources);
            instantiateApplication.setPluginClassLoader(classLoader);
            instantiateApplication.setPluginComponentLauncher(componentManager);
            instantiateApplication.setBroadcasts(componentManager.getBroadcastsByPartKey(partKey));
            instantiateApplication.setAppComponentFactory(shadowAppComponentFactory);
            instantiateApplication.setApplicationInfo(applicationInfo);
            instantiateApplication.setBusinessName(pluginInfo.getBusinessName());
            instantiateApplication.setPluginPartKey(partKey);
            instantiateApplication.setHostApplicationContextAsBase(context);
            instantiateApplication.setTheme(applicationInfo.theme);
            return instantiateApplication;
        } catch (Exception e) {
            throw new CreateApplicationException(e);
        }
    }
}

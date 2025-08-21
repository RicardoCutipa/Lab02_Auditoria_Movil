package com.tencent.shadow.dynamic.host;

import android.content.Context;
import com.tencent.shadow.core.common.BasePluginProcessService;
/* loaded from: classes.dex */
public interface LoaderFactory {
    PluginLoaderImpl buildLoader(String str, Context context, BasePluginProcessService.PPSOpt pPSOpt, ClassLoader classLoader);
}

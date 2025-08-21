package com.tencent.shadow.core.runtime;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.shadow.core.runtime.container.PluginContainerActivity;
@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class ShadowFragmentSupport {
    public static ShadowActivity fragmentGetActivity(Fragment fragment) {
        return (ShadowActivity) PluginActivity.get((PluginContainerActivity) fragment.getActivity());
    }

    public static Context fragmentGetContext(Fragment fragment) {
        Context context = fragment.getContext();
        if (context instanceof PluginContainerActivity) {
            return PluginActivity.get((PluginContainerActivity) context);
        }
        return context;
    }

    public static Object fragmentGetHost(Fragment fragment) {
        Object host = fragment.getHost();
        if (host instanceof PluginContainerActivity) {
            return PluginActivity.get((PluginContainerActivity) host);
        }
        return host;
    }

    public static void fragmentStartActivity(Fragment fragment, Intent intent) {
        fragmentStartActivity(fragment, intent, null);
    }

    public static Context toOriginalContext(Context context) {
        return ((PluginActivity) context).hostActivityDelegator.getHostActivity().getImplementActivity();
    }

    public static Context toPluginContext(Context context) {
        return PluginActivity.get((PluginContainerActivity) context);
    }

    @SuppressLint({"NewApi"})
    public static void fragmentStartActivity(Fragment fragment, Intent intent, Bundle bundle) {
        Intent convertPluginActivityIntent = fragmentGetActivity(fragment).mPluginComponentLauncher.convertPluginActivityIntent(intent);
        if (bundle == null) {
            fragment.startActivity(convertPluginActivityIntent);
        } else {
            fragment.startActivity(convertPluginActivityIntent, bundle);
        }
    }
}

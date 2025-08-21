package net.pubnative.mediation.utils;

import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import net.pubnative.mediation.utils.WaterfallPlugin;
import o.a76;
import o.yp4;
@DaggerGenerated
@QualifierMetadata
/* loaded from: classes5.dex */
public final class WaterfallPlugin_MembersInjector implements yp4 {
    private final a76 networkHandlerProvider;
    private final a76 placementHandlerProvider;

    public WaterfallPlugin_MembersInjector(a76 a76Var, a76 a76Var2) {
        this.placementHandlerProvider = a76Var;
        this.networkHandlerProvider = a76Var2;
    }

    public static yp4 create(a76 a76Var, a76 a76Var2) {
        return new WaterfallPlugin_MembersInjector(a76Var, a76Var2);
    }

    @InjectedFieldSignature("net.pubnative.mediation.utils.WaterfallPlugin.networkHandler")
    public static void injectNetworkHandler(WaterfallPlugin waterfallPlugin, WaterfallPlugin.NetworkHandler networkHandler) {
        waterfallPlugin.networkHandler = networkHandler;
    }

    @InjectedFieldSignature("net.pubnative.mediation.utils.WaterfallPlugin.placementHandler")
    public static void injectPlacementHandler(WaterfallPlugin waterfallPlugin, WaterfallPlugin.PlacementHandler placementHandler) {
        waterfallPlugin.placementHandler = placementHandler;
    }

    public void injectMembers(WaterfallPlugin waterfallPlugin) {
        injectPlacementHandler(waterfallPlugin, (WaterfallPlugin.PlacementHandler) this.placementHandlerProvider.get());
        injectNetworkHandler(waterfallPlugin, (WaterfallPlugin.NetworkHandler) this.networkHandlerProvider.get());
    }
}

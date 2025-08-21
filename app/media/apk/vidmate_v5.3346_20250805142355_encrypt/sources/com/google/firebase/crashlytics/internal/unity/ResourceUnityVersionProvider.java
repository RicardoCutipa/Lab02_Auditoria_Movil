package com.google.firebase.crashlytics.internal.unity;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
/* loaded from: classes.dex */
public class ResourceUnityVersionProvider implements UnityVersionProvider {

    /* renamed from: a  reason: collision with root package name */
    public final Context f979a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f980b = false;

    /* renamed from: c  reason: collision with root package name */
    public String f981c;

    public ResourceUnityVersionProvider(Context context) {
        this.f979a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.unity.UnityVersionProvider
    public String getUnityVersion() {
        if (!this.f980b) {
            this.f981c = CommonUtils.resolveUnityEditorVersion(this.f979a);
            this.f980b = true;
        }
        String str = this.f981c;
        if (str != null) {
            return str;
        }
        return null;
    }
}

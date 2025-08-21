package com.tencent.shadow.core.loader.infos;

import android.content.pm.PackageParser;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import y4.e;
/* compiled from: PluginServiceInfo.kt */
/* loaded from: classes.dex */
public final class PluginServiceInfo extends PluginComponentInfo {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final List<PackageParser.ServiceIntentInfo> intents;

    /* compiled from: PluginServiceInfo.kt */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<PluginServiceInfo> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(e eVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PluginServiceInfo createFromParcel(Parcel parcel) {
            return new PluginServiceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PluginServiceInfo[] newArray(int i6) {
            return new PluginServiceInfo[i6];
        }
    }

    public PluginServiceInfo(String str, List<PackageParser.ServiceIntentInfo> list) {
        super(str);
        this.intents = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<PackageParser.ServiceIntentInfo> getIntents() {
        return this.intents;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(getClassName());
        ComponentInfoExtensionKt.writeMyParcelableList(parcel, this.intents, i6);
    }

    public PluginServiceInfo(Parcel parcel) {
        this(parcel.readString(), ComponentInfoExtensionKt.readMyParcelableList(parcel, new ArrayList(), PackageParser.ServiceIntentInfo.class.getClassLoader()));
    }
}

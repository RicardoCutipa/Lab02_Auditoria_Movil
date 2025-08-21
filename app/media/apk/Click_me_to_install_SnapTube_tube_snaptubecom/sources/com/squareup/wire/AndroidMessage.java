package com.squareup.wire;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.lang.reflect.Array;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.bx3;
import o.cr3;
import o.ex3;
import o.nf1;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u0015*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00012\u00020\u0005:\u0002\u0015\u0016B\u001f\b\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/squareup/wire/AndroidMessage;", "Lcom/squareup/wire/Message;", "M", "Lcom/squareup/wire/Message$Builder;", "B", "Landroid/os/Parcelable;", "Lcom/squareup/wire/ProtoAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/squareup/wire/ProtoAdapter;Lokio/ByteString;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lo/dd8;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public abstract class AndroidMessage<M extends Message<M, B>, B extends Message.Builder<M, B>> extends Message<M, B> implements Parcelable {
    public static final Companion Companion = new Companion(null);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0002\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/squareup/wire/AndroidMessage$Companion;", "", "()V", "newCreator", "Landroid/os/Parcelable$Creator;", "E", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lcom/squareup/wire/ProtoAdapter;", "wire-runtime"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final <E> Parcelable.Creator<E> newCreator(@NotNull ProtoAdapter<E> protoAdapter) {
            cr3.f(protoAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
            return new a(protoAdapter);
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator {
        public final ProtoAdapter a;

        public a(ProtoAdapter protoAdapter) {
            cr3.f(protoAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
            this.a = protoAdapter;
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            cr3.f(parcel, MetricTracker.Object.INPUT);
            ProtoAdapter protoAdapter = this.a;
            byte[] createByteArray = parcel.createByteArray();
            cr3.e(createByteArray, "input.createByteArray()");
            return protoAdapter.decode(createByteArray);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            Class cls;
            ex3 type = this.a.getType();
            if (type != null) {
                cls = bx3.b(type);
            } else {
                cls = null;
            }
            Object newInstance = Array.newInstance(cls, i);
            if (newInstance != null) {
                return (Object[]) newInstance;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<M>");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidMessage(@NotNull ProtoAdapter<M> protoAdapter, @NotNull ByteString byteString) {
        super(protoAdapter, byteString);
        cr3.f(protoAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        cr3.f(byteString, "unknownFields");
    }

    @JvmStatic
    @NotNull
    public static final <E> Parcelable.Creator<E> newCreator(@NotNull ProtoAdapter<E> protoAdapter) {
        return Companion.newCreator(protoAdapter);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        cr3.f(parcel, "dest");
        parcel.writeByteArray(encode());
    }
}

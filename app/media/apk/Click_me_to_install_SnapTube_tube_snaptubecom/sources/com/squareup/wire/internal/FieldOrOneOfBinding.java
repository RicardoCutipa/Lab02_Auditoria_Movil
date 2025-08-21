package com.squareup.wire.internal;

import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.extractor.pluginlib.models.Format;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import kotlin.Metadata;
import kotlin.b;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u0003H&¢\u0006\u0004\b\f\u0010\u000eJ!\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00028\u0000H¦\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00028\u0001H&¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0014\u0010(\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010%R\u0014\u0010,\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0014\u00100\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+R\u0018\u00102\u001a\u0006\u0012\u0002\b\u00030\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u001aR\u0018\u00104\u001a\u0006\u0012\u0002\b\u00030\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001a¨\u00065"}, d2 = {"Lcom/squareup/wire/internal/FieldOrOneOfBinding;", "M", "B", "", "<init>", "()V", "Lcom/squareup/wire/Syntax;", "syntax", "", "omitIdentity", "(Lcom/squareup/wire/Syntax;)Z", "builder", "value", "Lo/dd8;", "(Ljava/lang/Object;Ljava/lang/Object;)V", "set", "message", QuickDownloadConfigProvider.METHOD_GET, "(Ljava/lang/Object;)Ljava/lang/Object;", "getFromBuilder", "omitFromJson", "(Lcom/squareup/wire/Syntax;Ljava/lang/Object;)Z", "Lcom/squareup/wire/ProtoAdapter;", "adapter$delegate", "Lo/i14;", "getAdapter", "()Lcom/squareup/wire/ProtoAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "", "getTag", "()I", Format.Fields.TAG, "Lcom/squareup/wire/WireField$Label;", "getLabel", "()Lcom/squareup/wire/WireField$Label;", "label", "getRedacted", "()Z", "redacted", "isMap", "isMessage", "", "getName", "()Ljava/lang/String;", "name", "getDeclaredName", "declaredName", "getWireFieldJsonName", "wireFieldJsonName", "getKeyAdapter", "keyAdapter", "getSingleAdapter", "singleAdapter", "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public abstract class FieldOrOneOfBinding<M, B> {
    @NotNull
    private final i14 adapter$delegate = b.b(new tu2() { // from class: com.squareup.wire.internal.FieldOrOneOfBinding$adapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ProtoAdapter<Object> invoke() {
            ProtoAdapter<?> withLabel$wire_runtime;
            if (FieldOrOneOfBinding.this.isMap()) {
                ProtoAdapter.Companion companion = ProtoAdapter.Companion;
                ProtoAdapter<?> keyAdapter = FieldOrOneOfBinding.this.getKeyAdapter();
                if (keyAdapter != null) {
                    ProtoAdapter<?> singleAdapter = FieldOrOneOfBinding.this.getSingleAdapter();
                    if (singleAdapter != null) {
                        withLabel$wire_runtime = companion.newMapAdapter(keyAdapter, singleAdapter);
                        if (withLabel$wire_runtime == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                }
            } else {
                withLabel$wire_runtime = FieldOrOneOfBinding.this.getSingleAdapter().withLabel$wire_runtime(FieldOrOneOfBinding.this.getLabel());
                if (withLabel$wire_runtime == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                }
            }
            return withLabel$wire_runtime;
        }
    });

    private final boolean omitIdentity(Syntax syntax) {
        if (getLabel() == WireField.Label.OMIT_IDENTITY) {
            return true;
        }
        if (getLabel().isRepeated() && syntax == Syntax.PROTO_3) {
            return true;
        }
        if (isMap() && syntax == Syntax.PROTO_3) {
            return true;
        }
        return false;
    }

    @Nullable
    public abstract Object get(M m);

    @NotNull
    public final ProtoAdapter<Object> getAdapter() {
        return (ProtoAdapter) this.adapter$delegate.getValue();
    }

    @NotNull
    public abstract String getDeclaredName();

    @Nullable
    public abstract Object getFromBuilder(B b);

    @NotNull
    public abstract ProtoAdapter<?> getKeyAdapter();

    @NotNull
    public abstract WireField.Label getLabel();

    @NotNull
    public abstract String getName();

    public abstract boolean getRedacted();

    @NotNull
    public abstract ProtoAdapter<?> getSingleAdapter();

    public abstract int getTag();

    @NotNull
    public abstract String getWireFieldJsonName();

    public abstract boolean isMap();

    public abstract boolean isMessage();

    public final boolean omitFromJson(@NotNull Syntax syntax, @Nullable Object obj) {
        cr3.f(syntax, "syntax");
        if (obj == null) {
            return true;
        }
        if (omitIdentity(syntax) && cr3.a(obj, getAdapter().getIdentity())) {
            return true;
        }
        return false;
    }

    public abstract void set(B b, @Nullable Object obj);

    public abstract void value(B b, @NotNull Object obj);
}

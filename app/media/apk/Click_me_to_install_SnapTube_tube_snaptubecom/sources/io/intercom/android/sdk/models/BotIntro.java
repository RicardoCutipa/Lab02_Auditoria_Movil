package io.intercom.android.sdk.models;

import com.google.gson.annotations.SerializedName;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.models.Participant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import o.cr3;
import o.nf1;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lio/intercom/android/sdk/models/BotIntro;", "", "id", "", "operator", "Lio/intercom/android/sdk/models/Participant$Builder;", "blocks", "", "Lio/intercom/android/sdk/blocks/lib/models/Block$Builder;", "(Ljava/lang/String;Lio/intercom/android/sdk/models/Participant$Builder;Ljava/util/List;)V", "getBlocks", "()Ljava/util/List;", "getId", "()Ljava/lang/String;", "getOperator", "()Lio/intercom/android/sdk/models/Participant$Builder;", "component1", "component2", "component3", "copy", "equals", "", "other", "getBuiltParticipant", "Lio/intercom/android/sdk/models/Participant;", "hashCode", "", "toString", "Companion", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class BotIntro {
    @SerializedName("parts")
    @NotNull
    private final List<List<Block.Builder>> blocks;
    @SerializedName("id")
    @NotNull
    private final String id;
    @SerializedName("operator")
    @NotNull
    private final Participant.Builder operator;
    @NotNull
    public static final Companion Companion = new Companion(null);
    @JvmField
    @NotNull
    public static final BotIntro BOT_INTRO_NULL = new BotIntro("", new Participant.Builder(), vu0.j());

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lio/intercom/android/sdk/models/BotIntro$Companion;", "", "()V", "BOT_INTRO_NULL", "Lio/intercom/android/sdk/models/BotIntro;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public BotIntro() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BotIntro copy$default(BotIntro botIntro, String str, Participant.Builder builder, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = botIntro.id;
        }
        if ((i & 2) != 0) {
            builder = botIntro.operator;
        }
        if ((i & 4) != 0) {
            list = botIntro.blocks;
        }
        return botIntro.copy(str, builder, list);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final Participant.Builder component2() {
        return this.operator;
    }

    @NotNull
    public final List<List<Block.Builder>> component3() {
        return this.blocks;
    }

    @NotNull
    public final BotIntro copy(@NotNull String str, @NotNull Participant.Builder builder, @NotNull List<? extends List<Block.Builder>> list) {
        cr3.f(str, "id");
        cr3.f(builder, "operator");
        cr3.f(list, "blocks");
        return new BotIntro(str, builder, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BotIntro) {
            BotIntro botIntro = (BotIntro) obj;
            return cr3.a(this.id, botIntro.id) && cr3.a(this.operator, botIntro.operator) && cr3.a(this.blocks, botIntro.blocks);
        }
        return false;
    }

    @NotNull
    public final List<List<Block.Builder>> getBlocks() {
        return this.blocks;
    }

    @NotNull
    public final Participant getBuiltParticipant() {
        Participant build = this.operator.build();
        cr3.e(build, "operator.build()");
        return build;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Participant.Builder getOperator() {
        return this.operator;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.operator.hashCode()) * 31) + this.blocks.hashCode();
    }

    @NotNull
    public String toString() {
        return "BotIntro(id=" + this.id + ", operator=" + this.operator + ", blocks=" + this.blocks + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BotIntro(@NotNull String str, @NotNull Participant.Builder builder, @NotNull List<? extends List<Block.Builder>> list) {
        cr3.f(str, "id");
        cr3.f(builder, "operator");
        cr3.f(list, "blocks");
        this.id = str;
        this.operator = builder;
        this.blocks = list;
    }

    public /* synthetic */ BotIntro(String str, Participant.Builder builder, List list, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new Participant.Builder() : builder, (i & 4) != 0 ? vu0.j() : list);
    }
}

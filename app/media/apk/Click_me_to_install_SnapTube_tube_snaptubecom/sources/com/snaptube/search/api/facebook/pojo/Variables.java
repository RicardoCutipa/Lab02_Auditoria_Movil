package com.snaptube.search.api.facebook.pojo;

import androidx.annotation.Keep;
import com.snaptube.ad.guardian.GuardianManager;
import kotlin.Metadata;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/Variables;", "", "<init>", "()V", "", "allow_streaming", "Z", "getAllow_streaming", "()Z", "", GuardianManager.COUNT, "I", "getCount", "()I", "setCount", "(I)V", "Lcom/snaptube/search/api/facebook/pojo/Variables$Args;", "args", "Lcom/snaptube/search/api/facebook/pojo/Variables$Args;", "getArgs", "()Lcom/snaptube/search/api/facebook/pojo/Variables$Args;", "setArgs", "(Lcom/snaptube/search/api/facebook/pojo/Variables$Args;)V", "", "cursor", "Ljava/lang/String;", "getCursor", "()Ljava/lang/String;", "setCursor", "(Ljava/lang/String;)V", "Companion", "Args", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class Variables {
    @NotNull
    public static final a Companion = new a(null);
    private static final int PAGE_COUNT = 5;
    private final boolean allow_streaming;
    @Nullable
    private Args args;
    private int count = 5;
    @Nullable
    private String cursor;

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/Variables$Args;", "", "()V", "callsite", "", "getCallsite", "()Ljava/lang/String;", "setCallsite", "(Ljava/lang/String;)V", "experience", "Lcom/snaptube/search/api/facebook/pojo/Variables$Args$Experience;", "getExperience", "()Lcom/snaptube/search/api/facebook/pojo/Variables$Args$Experience;", "setExperience", "(Lcom/snaptube/search/api/facebook/pojo/Variables$Args$Experience;)V", "text", "getText", "setText", "Experience", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Args {
        @Nullable
        private String callsite;
        @Nullable
        private Experience experience;
        @Nullable
        private String text;

        @Keep
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/Variables$Args$Experience;", "", "()V", "type", "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes4.dex */
        public static final class Experience {
            @Nullable
            private String type;

            @Nullable
            public final String getType() {
                return this.type;
            }

            public final void setType(@Nullable String str) {
                this.type = str;
            }
        }

        @Nullable
        public final String getCallsite() {
            return this.callsite;
        }

        @Nullable
        public final Experience getExperience() {
            return this.experience;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public final void setCallsite(@Nullable String str) {
            this.callsite = str;
        }

        public final void setExperience(@Nullable Experience experience) {
            this.experience = experience;
        }

        public final void setText(@Nullable String str) {
            this.text = str;
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Variables a(String str, String str2) {
            Variables variables = new Variables();
            Args args = new Args();
            args.setCallsite("COMET_GLOBAL_SEARCH");
            args.setText(str);
            Args.Experience experience = new Args.Experience();
            experience.setType("GLOBAL_SEARCH");
            args.setExperience(experience);
            variables.setArgs(args);
            variables.setCursor(str2);
            return variables;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final boolean getAllow_streaming() {
        return this.allow_streaming;
    }

    @Nullable
    public final Args getArgs() {
        return this.args;
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final String getCursor() {
        return this.cursor;
    }

    public final void setArgs(@Nullable Args args) {
        this.args = args;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setCursor(@Nullable String str) {
        this.cursor = str;
    }
}

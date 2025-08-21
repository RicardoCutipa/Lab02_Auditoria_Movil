package com.snappea.hypercontent_parser.impl;

import com.snappea.hypercontent_parser.impl.NormalContent;
import kotlin.b;
import kotlin.jvm.internal.PropertyReference1Impl;
import o.cr3;
import o.i14;
import o.nf1;
import o.rx3;
import o.tu2;
import o.ve6;
import o.y73;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class NormalContent extends y73 {
    public static final a c = new a(null);
    public static final i14 b = b.b(new tu2() { // from class: com.snappea.hypercontent_parser.impl.NormalContent$Companion$parser$2
        @Override // o.tu2
        @NotNull
        public final NormalContent.a.C0362a invoke() {
            return new NormalContent.a.C0362a();
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public static final /* synthetic */ rx3[] a = {ve6.i(new PropertyReference1Impl(ve6.b(a.class), "parser", "getParser()Lcom/snappea/hypercontent_parser/impl/NormalContent$Companion$NormalContentParsable;"))};

        /* renamed from: com.snappea.hypercontent_parser.impl.NormalContent$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0362a {
            public NormalContent a(String str) {
                cr3.g(str, "hyperContentStr");
                return new NormalContent(str);
            }
        }

        public a() {
        }

        public final C0362a a() {
            i14 i14Var = NormalContent.b;
            rx3 rx3Var = a[0];
            return (C0362a) i14Var.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalContent(String str) {
        super(str);
        cr3.g(str, "content");
    }

    public String toString() {
        return "NormalContent(content='" + a() + "')";
    }
}

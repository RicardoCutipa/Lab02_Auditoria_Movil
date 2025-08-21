package com.snappea.hypercontent_parser.impl;

import com.snappea.hypercontent_parser.Util;
import com.snappea.hypercontent_parser.impl.TagContent;
import java.util.Map;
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
public final class TagContent extends y73 {
    public final Map b;
    public static final a d = new a(null);
    public static final i14 c = b.b(new tu2() { // from class: com.snappea.hypercontent_parser.impl.TagContent$Companion$parser$2
        @Override // o.tu2
        @NotNull
        public final TagContent.a.C0363a invoke() {
            return new TagContent.a.C0363a();
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public static final /* synthetic */ rx3[] a = {ve6.i(new PropertyReference1Impl(ve6.b(a.class), "parser", "getParser()Lcom/snappea/hypercontent_parser/impl/TagContent$Companion$TagContentParsable;"))};

        /* renamed from: com.snappea.hypercontent_parser.impl.TagContent$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0363a {
            public TagContent a(String str) {
                cr3.g(str, "hyperContentStr");
                Util util = Util.a;
                Map b = util.b(str);
                if (b != null) {
                    return new TagContent(util.c(str), b);
                }
                return null;
            }
        }

        public a() {
        }

        public final C0363a a() {
            i14 i14Var = TagContent.c;
            rx3 rx3Var = a[0];
            return (C0363a) i14Var.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagContent(String str, Map map) {
        super(str);
        cr3.g(str, "content");
        cr3.g(map, "attrMap");
        this.b = map;
    }

    public String toString() {
        return "TagContent(content=" + a() + ", attrMap=" + this.b + ')';
    }
}

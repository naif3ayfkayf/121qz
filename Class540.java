/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class15;
import manthe.Class228;
import manthe.Class489;
import manthe.Class64;

public class Class540
extends Class489 {
    private final Class64 field_0 = this.b("renderAllFaces", true, Boolean.TYPE);
    public final Class228 field_1 = this.a("renderBlockByRenderType", true, Boolean.TYPE, new Class[]{Class15.field_40, Integer.TYPE, Integer.TYPE, Integer.TYPE});
    public final Class228 field_2 = this.a("renderStandardBlock", true, Boolean.TYPE, new Class[]{Class15.field_40, Integer.TYPE, Integer.TYPE, Integer.TYPE});
    public final Class228 field_3 = this.a("renderStandardBlockWithColorMultiplier", true, Boolean.TYPE, new Class[]{Class15.field_40, Integer.TYPE, Integer.TYPE, Integer.TYPE, Float.TYPE, Float.TYPE, Float.TYPE});
    public final Class228 field_4 = this.a("renderFaceXNeg", true, Void.TYPE, new Class[]{Class15.field_40, Double.TYPE, Double.TYPE, Double.TYPE, Class15.field_267});
    public final Class228 field_5 = this.a("renderFaceXPos", true, Void.TYPE, new Class[]{Class15.field_40, Double.TYPE, Double.TYPE, Double.TYPE, Class15.field_267});
    public final Class228 field_6 = this.a("renderFaceYNeg", true, Void.TYPE, new Class[]{Class15.field_40, Double.TYPE, Double.TYPE, Double.TYPE, Class15.field_267});
    public final Class228 field_7 = this.a("renderFaceYPos", true, Void.TYPE, new Class[]{Class15.field_40, Double.TYPE, Double.TYPE, Double.TYPE, Class15.field_267});
    public final Class228 field_8 = this.a("renderFaceZNeg", true, Void.TYPE, new Class[]{Class15.field_40, Double.TYPE, Double.TYPE, Double.TYPE, Class15.field_267});
    public final Class228 field_9 = this.a("renderFaceZPos", true, Void.TYPE, new Class[]{Class15.field_40, Double.TYPE, Double.TYPE, Double.TYPE, Class15.field_267});

    public Class540() {
        super(Class15.field_266);
    }

    public boolean a(Object object, Object object2, int n, int n6, int n10, float f10, float f11, float f12) {
        return this.field_3.h(object, object2, n, n6, n10, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12));
    }

    public void a(Object object, boolean bl) {
        this.field_0.a(object, bl);
    }
}


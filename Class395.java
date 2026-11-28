/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class281;
import org.lwjgl.opengl.GL11;

public class Class395
extends Class281 {
    public Class395(Object object) {
        super(object);
    }

    public void f() {
        this.a(false);
    }

    public void g() {
        this.a(true);
    }

    public void a(boolean bl) {
        boolean bl2 = Class395.a.M().field_201.a(this.b);
        if (bl != bl2) {
            Class395.a.M().field_201.a(this.b, bl);
            if (bl) {
                GL11.glEnable((int)Class395.a.M().field_201.b(this.b));
            } else {
                GL11.glDisable((int)Class395.a.M().field_201.b(this.b));
            }
        }
    }
}


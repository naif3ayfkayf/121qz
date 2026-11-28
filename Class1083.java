/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1014;
import manthe.Class725;

public class Class1083
extends Class1014 {
    private final boolean field_0;
    private float field_1;
    private boolean field_2;
    private String field_3;
    private float field_4;
    private float field_5;
    private Color field_6 = Color.WHITE;

    public Class1083(String string, float f10, boolean bl) {
        this(string, f10, bl, true);
    }

    public Class1083(String string, float f10, boolean bl, boolean bl2) {
        this.field_3 = string;
        this.field_1 = f10;
        this.field_2 = bl;
        this.b(Color.WHITE);
        this.field_0 = bl2;
    }

    public Class1083(String string, float f10) {
        this(string, f10, false);
    }

    @Override
    public void c(boolean bl) {
        super.c(bl);
        if (this.e()) {
            Class725.a(this.field_0 ? this.f() : this.field_6, (float)this.t() + this.a(), (float)this.k() + this.x(), this.field_3, this.field_1, this.field_2);
        }
    }

    public float a() {
        return this.field_4;
    }

    public void c(float f10) {
        this.field_4 = f10;
    }

    public float x() {
        return this.field_5;
    }

    public void a(float f10) {
        this.field_5 = f10;
    }

    public void d(Color color) {
        this.field_6 = color;
    }

    public void a(String string) {
        this.field_3 = string;
    }

    public void b(float f10) {
        this.field_1 = f10;
    }

    public void d(boolean bl) {
        this.field_2 = bl;
    }
}


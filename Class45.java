/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class1202;
import manthe.Class1216;
import manthe.Class1516;
import manthe.Class52;
import manthe.Class725;
import manthe.Class938;
import manthe.Class956;
import manthe.Class970;
import org.lwjgl.opengl.GL11;

public class Class45
extends Class52 {
    private final long field_0;
    private final long field_1;
    private Class1216 field_2 = new Class1216();

    public Class45(Class956 class956, String string, Class1202 class1202, double d3, double d4, long l) {
        super(class956, string, class1202, d3, d4);
        this.field_0 = l;
        this.field_1 = System.currentTimeMillis() + l;
    }

    @Override
    public void a(double d3, double d4) {
        float f10 = Class1516.ac();
        if (!Class1516.field_2.field_9.u().booleanValue()) {
            f10 = 1.0f;
        }
        boolean bl = GL11.glIsEnabled(3042);
        float f11 = 1.0f / f10;
        GL11.glScalef((float)f10, (float)f10, (float)f10);
        double d5 = this.a() + d3 + 3.0;
        double d6 = this.h() + d4;
        double d7 = this.b();
        Color color = this.k();
        Class970.a(d5, d6, d7, this.e(), new Color(-1879048192, true), true, 3.0f, 1.0f);
        Class725.a(color, (float)d5 - 4.0f, (float)d6 - 6.0f, this.m(), 1.0f, true);
        if (this.j().equals((Object)Class956.ALERT)) {
            Class725.a(color, (float)d5 - 2.0f, (float)d6, "noti_alert_large", 0.65f, false);
        }
        Class938.field_6.a(0.9, true).a(this.i(), d5 + 23.0, d6 + 8.0, this.j().equals((Object)Class956.ALERT) ? new Color(this.j().a()) : this.field_2.field_18);
        this.l().a(d5 + 23.0, d6 + 21.0);
        double d8 = Math.max(Math.min((double)(this.field_1 - System.currentTimeMillis()) / (double)this.field_0, 1.0), 0.0);
        Class970.a(d5 + 1.0, d6 + this.e() - 1.0, d7 * d8 - 1.0, 0.5, new Color(this.j().a()), false, 1.0f, 1.0f);
        if (d8 <= 0.0) {
            this.c();
        }
        GL11.glScalef((float)f11, (float)f11, (float)f11);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            GL11.glEnable(3042);
        }
    }

    @Override
    public void b(double d3, double d4) {
        this.c();
    }

    @Override
    public double b() {
        return Math.max(100.0, super.b()) + 16.0 + 18.0;
    }

    @Override
    public double e() {
        return super.e();
    }

    @Override
    public void c() {
        this.a(5.0);
    }

    @Override
    public boolean g() {
        return this.a() >= 1.0;
    }
}


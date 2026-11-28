/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1020;
import manthe.Class106;
import manthe.Class1114;
import manthe.Class1167;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class205;
import manthe.Class25;
import manthe.Class336;
import manthe.Class363;
import manthe.Class386;
import manthe.Class404;
import manthe.Class773;
import manthe.Class971;
import manthe.Class991;
import org.lwjgl.opengl.GL11;

public class Class1473
extends Class1405 {
    private final List<Class1020> field_0 = new ArrayList<Class1020>();
    private final Class386 field_1;
    private final CopyOnWriteArrayList<Class1167> field_2 = new CopyOnWriteArrayList();
    private final Class137 field_3 = Class137.a((Object)this, "Range", "#", "", 1.0, 50.0, 100.0, 1.0);
    private final Class137 field_4 = Class137.a((Object)this, "-", "-", "-", 5.0, 5.0, 5.0, 1.0);
    private final Class133 field_5 = Class133.a((Object)this, "Only caves", false, "Only looks for ores exposed to air");
    private Class1114 field_6;
    private Class1114 field_7;
    private static boolean field_8;

    public Class1473() {
        super("Search", -16737793, Class106.field_3, "Draws outline around selected blocks\nAdd blocks in Search frame");
        this.field_1 = Class336.r();
        this.a(this.field_3, this.field_5);
        ((Class991)this.field_5.c()).a(new Class25(this));
    }

    public void a(Class1020 class1020) {
        this.field_0.add(class1020);
    }

    public void b(Class1020 class1020) {
        this.field_0.remove(class1020);
        Iterator<Class1167> iterator = this.field_2.iterator();
        while (iterator.hasNext()) {
            Class1167 class1167 = iterator.next();
            if (class1020.g() != class1167.field_3) continue;
            this.field_2.remove(class1167);
        }
        return;
    }

    @Override
    public void a(Class773 class773) {
        Class336.M().a(1.0);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        Class363 class363 = Class336.k();
        double d3 = this.field_1.m();
        double d4 = this.field_1.n();
        double d5 = this.field_1.j();
        Iterator<Class1167> iterator = this.field_2.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                GL11.glDepthMask((boolean)true);
                GL11.glEnable(2929);
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glDisable(3042);
                GL11.glPopMatrix();
                Class336.M().b(1.0);
                return;
            }
            Class1167 class1167 = iterator.next();
            if (!class1167.a() || class1167.field_3 == 0) continue;
            double d6 = Class971.b((Class404)class363, (double)class1167.field_0, (double)class1167.field_1, class1167.field_2);
            if (d6 <= this.field_3.a()) {
                Class205.a(class1167, d3, d4, d5);
                continue;
            }
            if (!(d6 > this.field_3.a() + 10.0)) continue;
            this.field_2.remove(class1167);
        }
    }

    @Override
    public void s() {
        this.field_6 = new Class1114(this.field_2, this.field_0, this.field_3);
        this.field_7 = new Class1114(this.field_2, this.field_0, this.field_4);
        this.field_6.a(this.field_5.u());
        this.field_7.a(this.field_5.u());
        this.field_6.e();
        this.field_7.e();
    }

    @Override
    public void J() {
        this.field_6.f();
        this.field_7.f();
        this.field_2.clear();
    }

    static Class1114 method_0(Class1473 class1473) {
        return class1473.field_6;
    }

    static Class133 method_1(Class1473 class1473) {
        return class1473.field_5;
    }

    static Class1114 method_2(Class1473 class1473) {
        return class1473.field_7;
    }

    public static void e(boolean bl) {
        field_8 = bl;
    }

    public static boolean S() {
        return field_8;
    }

    public static boolean T() {
        boolean bl = Class1473.S();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_3(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class1473.T()) {
            Class1473.e(true);
        }
    }
}


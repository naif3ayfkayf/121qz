/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1405;
import manthe.Class1438;
import manthe.Class192;
import manthe.Class336;
import manthe.Class363;
import manthe.Class464;
import manthe.Class762;

public class Class1410
extends Class1438 {
    private static boolean field_0;

    public Class1410(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void a(Class762 class762) {
        if (class762.c()) {
            Class363 class363 = Class336.k();
            if (class363.e()) {
                return;
            }
            double d3 = 0.163;
            double d4 = Math.cos(Math.toRadians(class363.U() + 90.0f));
            double d5 = Math.sin(Math.toRadians(class363.U() + 90.0f));
            double d6 = (double)class363.bg().j() * d3 * d4 + (double)class363.bg().h() * d3 * d5;
            double d7 = (double)class363.bg().j() * d3 * d5 - (double)class363.bg().h() * d3 * d4;
            if (class363.E() && !class363.aQ()) {
                if (Class192.c() > 13) {
                    class363.bp().a(Class464.a(class363.z() + d6, class363.l(), class363.g() + d7, false));
                    class363.bp().a(Class464.a(class363.z(), class363.l() - 0.4982374987, class363.g(), false));
                } else {
                    class363.bp().a(Class464.a(class363.z() + d6, class363.s().l(), class363.l(), class363.g() + d7, false));
                    class363.bp().a(Class464.a(class363.z(), class363.s().l() - 0.4982374987, class363.l() - 0.4982374987, class363.g(), false));
                }
            }
        }
    }

    public static void e(boolean bl) {
        field_0 = bl;
    }

    public static boolean U() {
        return field_0;
    }

    public static boolean T() {
        boolean bl = Class1410.U();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class1410.U()) {
            Class1410.e(true);
        }
    }
}


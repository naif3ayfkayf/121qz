/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import javassist.CannotCompileException;
import javassist.CtClass;
import javassist.expr.ExprEditor;
import javassist.expr.FieldAccess;
import manthe.Class1149;
import manthe.Class938;

class Class1442
extends ExprEditor {
    final boolean field_0;
    final CtClass field_1;
    final String field_2;
    final Class1149 field_3;

    Class1442(Class1149 class1149, boolean bl, CtClass ctClass, String string) {
        this.field_3 = class1149;
        this.field_0 = bl;
        this.field_1 = ctClass;
        this.field_2 = string;
    }

    @Override
    public void edit(FieldAccess fieldAccess) throws CannotCompileException {
        try {
            if (fieldAccess.s().equals(Class1149.method_1(this.field_3)) && fieldAccess.u().equals("F") && (!this.field_0 || fieldAccess.getField().getDeclaringClass().equals(this.field_1))) {
                String string = "$_ = " + this.field_2 + "#getRotationYaw();";
                fieldAccess.replace(string);
                return;
            }
            if (fieldAccess.s().equals(Class1149.method_2(this.field_3)) && fieldAccess.u().equals("F") && (!this.field_0 || fieldAccess.getField().getDeclaringClass().equals(this.field_1))) {
                String string = "$_ = " + this.field_2 + "#getRotationPitch();";
                fieldAccess.replace(string);
                return;
            }
            if (fieldAccess.s().equals(Class1149.method_3(this.field_3)) && fieldAccess.u().equals("Z") && (!this.field_0 || fieldAccess.getField().getDeclaringClass().equals(this.field_1))) {
                String string = "$_ = " + this.field_2 + "#isOnGround();";
                fieldAccess.replace(string);
                return;
            }
            if (fieldAccess.s().equals(Class1149.method_4(this.field_3)) && fieldAccess.u().equals(Class1149.method_5(this.field_3)) && (!this.field_0 || fieldAccess.getField().getDeclaringClass().equals(Class1149.method_6(this.field_3)))) {
                String string = "$_ = " + this.field_2 + "#getY();";
                fieldAccess.replace(string);
                return;
            }
        }
        catch (Exception exception) {
            Class938.a(exception);
        }
    }
}


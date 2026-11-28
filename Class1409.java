/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class1266;
import manthe.Class1404;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public class Class1409
extends Class1404 {
    public Class1409(int n, String string) {
        super(n);
        this.f = string;
    }

    @Override
    public void a(ClassNode classNode, MethodNode methodNode) {
        this.d = new VarInsnNode(Class1266.b(this.f), this.k);
        this.g.add(this.d);
        this.h = new VarInsnNode(Class1266.d(this.f), this.k);
        this.a.add(this.h);
    }
}


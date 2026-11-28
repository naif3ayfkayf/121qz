/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1266;
import manthe.Class1437;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public class Class1404
extends Class1437 {
    int field_0;

    public Class1404(int n) {
        super("");
        this.field_0 = n;
    }

    @Override
    public void a(ClassNode classNode, MethodNode methodNode) {
        int n = 0;
        Iterator<LocalVariableNode> iterator = methodNode.localVariables.iterator();
        while (iterator.hasNext()) {
            LocalVariableNode localVariableNode = iterator.next();
            if (this.field_0 == n) {
                this.b = localVariableNode;
                this.d = new VarInsnNode(Class1266.b(localVariableNode.desc), localVariableNode.index);
                this.g.add(this.d);
                this.h = new VarInsnNode(Class1266.d(localVariableNode.desc), localVariableNode.index);
                this.a.add(this.h);
                this.f = this.b.desc;
            }
            ++n;
        }
        return;
    }
}


package com.zuq3r.core.revxrsal.commands.node;

import org.jetbrains.annotations.NotNull;
import com.zuq3r.core.revxrsal.commands.command.CommandActor;
import com.zuq3r.core.revxrsal.commands.command.CommandPermission;

public interface RequiresPermission<A extends CommandActor> {
   @NotNull CommandPermission<A> permission();
}

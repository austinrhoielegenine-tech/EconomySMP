package com.revxrsal.commands.node;

import org.jetbrains.annotations.NotNull;
import com.revxrsal.commands.command.CommandActor;
import com.revxrsal.commands.command.CommandPermission;

public interface RequiresPermission<A extends CommandActor> {
   @NotNull CommandPermission<A> permission();
}

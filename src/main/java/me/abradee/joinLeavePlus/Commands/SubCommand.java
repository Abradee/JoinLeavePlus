package me.abradee.joinLeavePlus.Commands;

import org.bukkit.command.CommandSender;

public interface SubCommand {
  String getName();
  
  String getDescription();
  
  String getSyntax();
  
  String getPermission();
  
  void execute(CommandSender paramCommandSender, String[] paramArrayOfString);
}


/* Location:              C:\Users\cptns\Downloads\JoinLeavePlus-1.7.jar!\me\abradee\joinLeavePlus\Commands\SubCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
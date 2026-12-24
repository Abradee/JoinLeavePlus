/*    */ package me.abradee.joinLeavePlus.Commands;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import me.abradee.joinLeavePlus.Commands.SubCommands.ReloadCommand;
/*    */ import me.abradee.joinLeavePlus.GUI.ConfigGui;
/*    */ import me.abradee.joinLeavePlus.JoinLeavePlus;
/*    */ import net.kyori.adventure.text.Component;
/*    */ import net.kyori.adventure.text.format.NamedTextColor;
/*    */ import net.kyori.adventure.text.format.TextColor;
/*    */ import org.bukkit.command.Command;
/*    */ import org.bukkit.command.CommandExecutor;
/*    */ import org.bukkit.command.CommandSender;
/*    */ import org.bukkit.command.TabCompleter;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JoinLeavePlusCommand
/*    */   implements CommandExecutor, TabCompleter
/*    */ {
/* 33 */   private final Map<String, SubCommand> subCommands = new LinkedHashMap<>();
/*    */ 
/*    */   
/*    */   public JoinLeavePlusCommand(JoinLeavePlus plugin, @Nullable ConfigGui configGui) {
/* 37 */     registerSubCommand((SubCommand)new ReloadCommand(plugin));
/*    */   }
/*    */   
/*    */   private void registerSubCommand(SubCommand subCommand) {
/* 41 */     this.subCommands.put(subCommand.getName().toLowerCase(), subCommand);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
/* 48 */     if (args.length == 0) {
/* 49 */       sender.sendMessage((Component)Component.text("--- JoinLeavePlus Commands ---", (TextColor)NamedTextColor.GOLD));
/* 50 */       for (SubCommand sub : this.subCommands.values()) {
/* 51 */         if (sub.getPermission() == null || sender.hasPermission(sub.getPermission())) {
/* 52 */           sender.sendMessage(Component.text(sub.getSyntax() + " ", (TextColor)NamedTextColor.YELLOW)
/* 53 */               .append((Component)Component.text("- " + sub.getDescription(), (TextColor)NamedTextColor.GRAY)));
/*    */         }
/*    */       } 
/* 56 */       return true;
/*    */     } 
/*    */     
/* 59 */     String subCommandName = args[0].toLowerCase();
/* 60 */     SubCommand target = this.subCommands.get(subCommandName);
/*    */     
/* 62 */     if (target != null) {
/* 63 */       target.execute(sender, args);
/*    */     } else {
/* 65 */       sender.sendMessage((Component)Component.text("Unknown subcommand. Use /" + label + " to see available commands.", (TextColor)NamedTextColor.RED));
/*    */     } 
/*    */     
/* 68 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
/* 75 */     if (args.length == 1) {
/* 76 */       List<String> completions = new ArrayList<>();
/* 77 */       String currentInput = args[0].toLowerCase();
/*    */       
/* 79 */       for (SubCommand sub : this.subCommands.values()) {
/* 80 */         if ((sub.getPermission() == null || sender.hasPermission(sub.getPermission())) && 
/* 81 */           sub.getName().toLowerCase().startsWith(currentInput)) {
/* 82 */           completions.add(sub.getName());
/*    */         }
/*    */       } 
/*    */       
/* 86 */       return completions;
/*    */     } 
/*    */     
/* 89 */     return List.of();
/*    */   }
/*    */ }


/* Location:              C:\Users\cptns\Downloads\JoinLeavePlus-1.7.jar!\me\abradee\joinLeavePlus\Commands\JoinLeavePlusCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
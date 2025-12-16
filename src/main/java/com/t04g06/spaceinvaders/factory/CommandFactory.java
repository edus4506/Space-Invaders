package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.command.*;
import com.t04g06.spaceinvaders.command.enemy.MoveLeftCommand;
import com.t04g06.spaceinvaders.command.enemy.MoveRightCommand;
import com.t04g06.spaceinvaders.command.enemy.ShootCommand;
import com.t04g06.spaceinvaders.command.gameflow.ContinueCommand;
import com.t04g06.spaceinvaders.command.gameflow.QuitCommand;
import com.t04g06.spaceinvaders.command.gameflow.RestartCommand;
import com.t04g06.spaceinvaders.command.inbetween.InBetweenOneTwoCommand;
import com.t04g06.spaceinvaders.command.inbetween.InBetweenThreeBossCommand;
import com.t04g06.spaceinvaders.command.inbetween.InBetweenTwoThreeCommand;
import com.t04g06.spaceinvaders.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.command.level.LevelOneCommand;
import com.t04g06.spaceinvaders.command.level.LevelThreeCommand;
import com.t04g06.spaceinvaders.command.level.LevelTwoCommand;
import com.t04g06.spaceinvaders.command.overlay.GameOverCommand;
import com.t04g06.spaceinvaders.command.overlay.GameWinCommand;
import com.t04g06.spaceinvaders.command.overlay.PauseCommand;
import com.t04g06.spaceinvaders.command.shell.MenuCommand;
import com.t04g06.spaceinvaders.command.shell.InstructionsCommand;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.Game;

public final class CommandFactory {

    public static Command moveLeft(LevelSpace space) {
        return new MoveLeftCommand(new ShipController(), space);
    }

    public static Command moveRight(LevelSpace space) {
        return new MoveRightCommand(new ShipController(), space);
    }

    public static Command shoot(LevelSpace space) {
        return new ShootCommand(new ShipController(), space);
    }

    public static Command pausegame(Game game) {
        return new PauseCommand(game);
    }

    public static Command quitgame() {
        return new QuitCommand();
    }

    public static Command menu(Game game) {
        return new MenuCommand(game);
    }

    public static Command restartgame(Game game) {
        return new RestartCommand(game);
    }

    public static Command continuegame(Game game) {
        return new ContinueCommand(game);
    }

    public static Command settigs(Game game) {
        return new InstructionsCommand(game);
    }

    public static Command gameover(Game game) {
        return new GameOverCommand(game);
    }

    public static Command gamewin(Game game) {
        return new GameWinCommand(game);
    }

    public static Command levelone(Game game) {
        return new LevelOneCommand(game);
    }

    public static Command leveltwo(Game game) {
        return new LevelTwoCommand(game);
    }

    public static Command levelthree(Game game) {
        return new LevelThreeCommand(game);
    }

    public static Command levelboss(Game game) {
        return new LevelBossCommand(game);
    }

    public static Command inbetweenonetwo(Game game) {
        return new InBetweenOneTwoCommand(game);
    }

    public static Command inbetweentwothree(Game game) {
        return new InBetweenTwoThreeCommand(game);
    }

    public static Command inbetweenthreeboss(Game game) {
        return new InBetweenThreeBossCommand(game);
    }
}

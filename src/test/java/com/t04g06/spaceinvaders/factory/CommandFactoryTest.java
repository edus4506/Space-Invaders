package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.enemy.MoveLeftCommand;
import com.t04g06.spaceinvaders.controller.command.enemy.MoveRightCommand;
import com.t04g06.spaceinvaders.controller.command.enemy.ShootCommand;
import com.t04g06.spaceinvaders.controller.command.gameflow.ContinueCommand;
import com.t04g06.spaceinvaders.controller.command.gameflow.QuitCommand;
import com.t04g06.spaceinvaders.controller.command.gameflow.RestartCommand;
import com.t04g06.spaceinvaders.controller.command.inbetween.InBetweenOneTwoCommand;
import com.t04g06.spaceinvaders.controller.command.inbetween.InBetweenThreeBossCommand;
import com.t04g06.spaceinvaders.controller.command.inbetween.InBetweenTwoThreeCommand;
import com.t04g06.spaceinvaders.controller.command.level.LevelBossCommand;
import com.t04g06.spaceinvaders.controller.command.level.LevelOneCommand;
import com.t04g06.spaceinvaders.controller.command.level.LevelThreeCommand;
import com.t04g06.spaceinvaders.controller.command.level.LevelTwoCommand;
import com.t04g06.spaceinvaders.controller.command.overlay.GameOverCommand;
import com.t04g06.spaceinvaders.controller.command.overlay.GameWinCommand;
import com.t04g06.spaceinvaders.controller.command.overlay.PauseCommand;
import com.t04g06.spaceinvaders.controller.command.shell.InstructionsCommand;
import com.t04g06.spaceinvaders.controller.command.shell.MenuCommand;
import com.t04g06.spaceinvaders.model.LevelSpace;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommandFactoryTest {

    @Test
    void moveLeft_createsMoveLeftCommand() {
        LevelSpace space = mock(LevelSpace.class);
        Command command = CommandFactory.moveLeft(space);
        assertInstanceOf(MoveLeftCommand.class, command);
    }

    @Test
    void moveRight_createsMoveRightCommand() {
        LevelSpace space = mock(LevelSpace.class);
        Command command = CommandFactory.moveRight(space);
        assertInstanceOf(MoveRightCommand.class, command);
    }

    @Test
    void shoot_createsShootCommand() {
        LevelSpace space = mock(LevelSpace.class);
        Command command = CommandFactory.shoot(space);
        assertInstanceOf(ShootCommand.class, command);
    }

    @Test
    void pausegame_createsPauseCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.pausegame(game);
        assertInstanceOf(PauseCommand.class, command);
    }

    @Test
    void quitgame_createsQuitCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.quitgame(game);
        assertInstanceOf(QuitCommand.class, command);
    }

    @Test
    void menu_createsMenuCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.menu(game);
        assertInstanceOf(MenuCommand.class, command);
    }

    @Test
    void restartgame_createsRestartCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.restartgame(game);
        assertInstanceOf(RestartCommand.class, command);
    }

    @Test
    void continuegame_createsContinueCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.continuegame(game);
        assertInstanceOf(ContinueCommand.class, command);
    }

    @Test
    void settigs_createsInstructionsCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.settigs(game);
        assertInstanceOf(InstructionsCommand.class, command);
    }

    @Test
    void gameover_createsGameOverCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.gameover(game);
        assertInstanceOf(GameOverCommand.class, command);
    }

    @Test
    void gamewin_createsGameWinCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.gamewin(game);
        assertInstanceOf(GameWinCommand.class, command);
    }

    @Test
    void levelone_createsLevelOneCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.levelone(game);
        assertInstanceOf(LevelOneCommand.class, command);
    }

    @Test
    void leveltwo_createsLevelTwoCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.leveltwo(game);
        assertInstanceOf(LevelTwoCommand.class, command);
    }

    @Test
    void levelthree_createsLevelThreeCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.levelthree(game);
        assertInstanceOf(LevelThreeCommand.class, command);
    }

    @Test
    void levelboss_createsLevelBossCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.levelboss(game);
        assertInstanceOf(LevelBossCommand.class, command);
    }

    @Test
    void inbetweenonetwo_createsInBetweenOneTwoCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.inbetweenonetwo(game);
        assertInstanceOf(InBetweenOneTwoCommand.class, command);
    }

    @Test
    void inbetweentwothree_createsInBetweenTwoThreeCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.inbetweentwothree(game);
        assertInstanceOf(InBetweenTwoThreeCommand.class, command);
    }

    @Test
    void inbetweenthreeboss_createsInBetweenThreeBossCommand() {
        Game game = mock(Game.class);
        Command command = CommandFactory.inbetweenthreeboss(game);
        assertInstanceOf(InBetweenThreeBossCommand.class, command);
    }
}

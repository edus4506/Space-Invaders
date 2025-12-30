package com.t04g06.spaceinvaders.model.state.level;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;
import com.t04g06.spaceinvaders.controller.EnemyLineController;
import com.t04g06.spaceinvaders.controller.strategy.movement.ClassicLineMovement;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.model.levels.line.ClassicLineCreator;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import com.t04g06.spaceinvaders.model.levels.wave.EnemyWaveManager;
import com.t04g06.spaceinvaders.model.levels.wave.WaveCompletionHandler;
import com.t04g06.spaceinvaders.model.observer.EnemySlowDownObserver;
import com.t04g06.spaceinvaders.model.observer.ShipDeathObserver;
import com.t04g06.spaceinvaders.model.observer.ShipPowerUpObserver;
import com.t04g06.spaceinvaders.model.state.AbstractLevelState;
import com.t04g06.spaceinvaders.model.state.StateType;
import com.t04g06.spaceinvaders.model.powerups.PowerUpManager;
import com.t04g06.spaceinvaders.view.ScreenViewLevel;

public class LevelOneState extends AbstractLevelState<LevelOneSpace> {

    private final ScreenViewLevel<LevelOneSpace> view;
    private final EnemyWaveManager waveManager;

    public LevelOneState(Game game, ScreenViewLevel<LevelOneSpace> view, PowerUpManager powerUpManager, ScoreManager scoreManager) {

        super(game, new LevelOneSpace(game.getTerminalWidth(), game.getTerminalHeight()), scoreManager);
        this.view = view;

        EnemyLineController enemyController = new EnemyLineController(new ClassicLineMovement());
        ClassicLineCreator lineCreator = new ClassicLineCreator();
        WaveCompletionHandler completionHandler = game1 -> CommandFactory.inbetweenonetwo(game).execute();

        this.waveManager = new EnemyWaveManager(enemyController, completionHandler, lineCreator);
        setupObservers(powerUpManager);
    }

    public LevelOneSpace getLevelOneSpace() {
        return levelSpace;
    }

    @Override
    public void setupObservers(PowerUpManager powerUpManager) {
        levelSpace.getShip().addObserver(new ShipDeathObserver(game));
        powerUpManager.addObserver(new ShipPowerUpObserver(levelSpace.getShip(), levelSpace));
        powerUpManager.addObserver(new EnemySlowDownObserver(levelSpace));
        powerUpManager.replayUnlockedPowerUps();
    }

    @Override
    public void update(TextGraphics graphics) {
        levelSpace.getShip().updateCooldown();
        bulletController.update(levelSpace);
        updateEnemies();
        view.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight(), scoreManager, levelSpace);
    }

    @Override
    protected void updateEnemies() {
        waveManager.update(levelSpace, game);
    }

    @Override
    protected void resetExtraState() {
        waveManager.reset();
    }

    @Override
    public StateType getStateType() {
        return StateType.LEVELONE;
    }
}

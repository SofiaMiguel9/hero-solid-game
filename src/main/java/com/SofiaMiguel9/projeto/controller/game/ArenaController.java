    package com.SofiaMiguel9.projeto.controller.game;

    import com.SofiaMiguel9.projeto.Game;
    import com.SofiaMiguel9.projeto.gui.GUI;
    import com.SofiaMiguel9.projeto.model.GameOver.GameOver;
    import com.SofiaMiguel9.projeto.model.game.arena.Arena;
    import com.SofiaMiguel9.projeto.model.menu.Menu;
    import com.SofiaMiguel9.projeto.state.GameOverState;
    import com.SofiaMiguel9.projeto.state.MenuState;

    import java.io.IOException;
    import java.util.Random;

    public class ArenaController extends GameController {
        private long lastTimerDecrementTime = 0;
        private final PlayerController playerController;
        private long lastSpawnTime = 0; // Track the last spawn time
        private double spawnCooldown = 2000; // Starting cooldown for spawning elements
        private final long timerDecrementInterval = 1000;
        private final double MIN_SPAWN_COOLDOWN = 200; // Minimum spawn cooldown for difficulty cap

        public ArenaController(Arena arena) {
            super(arena);
            this.playerController = new PlayerController(arena);
        }

        @Override
        public void step(Game game, GUI.ACTION action, long time) throws IOException {

            long currentTime = System.currentTimeMillis();

            // Check for game end or player quit
            if (action == GUI.ACTION.QUIT || getModel().getTimer() == 0) {
                game.setState(new GameOverState(new GameOver(getModel().getScore())));
                return;
            }

            // Handle player actions
            playerController.step(game, action, time);

            // Decrease timer at regular intervals
            if (currentTime - lastTimerDecrementTime >= timerDecrementInterval) {
                getModel().decreaseTimer(1);
                lastTimerDecrementTime = currentTime;
            }

            // Dynamically adjust spawn cooldown based on score
            updateSpawnCooldown();

            // Spawn barriers and power-ups at regular intervals
            if (currentTime - lastSpawnTime >= spawnCooldown) {
                spawnRandomFallingElement();
                lastSpawnTime = currentTime;
            }

            // Check for collisions (barriers hitting the player)
            getModel().checkCollisions();

            // Update falling elements (move them and remove offscreen)
            getModel().updateFallingElements();
        }

        // Adjust the spawn cooldown based on the player's score
        private void updateSpawnCooldown() {
            int score = getModel().getScore();

            // Example formula: Reduce spawn cooldown as score increases
            // Starts at 2000ms, decreases linearly but stops at MIN_SPAWN_COOLDOWN
            spawnCooldown = Math.max(MIN_SPAWN_COOLDOWN, 2000 - (score*2));

            System.out.println("Current score: " + score + ", Spawn Cooldown: " + spawnCooldown + "ms"); // Debugging output
        }


        private void spawnRandomFallingElement() {
            Arena arena = getModel();
            Random rand = new Random();
            int spawnChance = rand.nextInt(100); // Generate a random number between 0 and 99


            if (spawnChance < 15) {
                // Spawn a random Power-up
                int powerUpChoice = rand.nextInt(5); // Random number between 0 and 3 to choose the power-up
                switch (powerUpChoice) {
                    case 0:
                    case 1:
                        arena.spawnShieldPowerup();
                        break;
                    case 2:
                    case 3:
                        arena.spawnClockPowerup();
                        break;
                    case 4:
                        arena.spawnStarPowerup();
                        break;
                }
            } else {

                int barrierChoice = rand.nextInt(3); // Random number between 0 and 2 to choose the barrier
                switch (barrierChoice) {
                    case 0:
                        arena.spawnWallBarrier();
                        break;
                    case 1:
                        arena.spawnSpikeBarrier();
                        break;
                    case 2:
                        arena.spawnInvertControllerBarrier();
                        break;
                }
            }
        }

    }

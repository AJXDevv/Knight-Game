KNIGHT ARENA - FINAL GAME
Game Programming 1 / 420-141-VA

Open project.greenfoot using Greenfoot 3.x, compile and run MenuWorld.

WASD or arrows: move. SPACE: attack and deflect magic.

Survive ten waves with five health. Basic and fast enemies appear first.
Mages appear from wave six and fire purple magic shots. Strike the shots
with your sword to send them back. Reflected shots are green.
Each completed wave restores up to three health (maximum five).
Clearing wave five restores all health and doubles sword damage.
The champion has twelve health. The sword has a wider swing, and
slower enemy attacks give beginners more time to react.
Wave ten includes the arena champion and eight other enemies.
Basic and fast enemies award 100 points, mages 200, champion 1000.
Win by defeating every wave. Lose if health reaches zero.
Play Again resets the game.

MageEnemy and BossEnemy extend Enemy. Projectile manages magic shots.
WaveManager controls enemy counts and types.

Manual test checklist: compile; test movement, obstacles, damage,
wave five upgrade, deflection, boss, victory, defeat, and replay.

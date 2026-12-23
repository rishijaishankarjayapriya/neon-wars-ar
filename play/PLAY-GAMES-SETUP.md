# Neon Wars AR — Google Play Games setup (Android)
Web: Play Games has no web sign-in. Web build shows local achievements/best score and queues unlocks/scores (localStorage neonwars_pg_queue). If Android wrapper injects window.PlayGamesBridge {signIn,submitScore,unlockAchievement,showAchievements,showLeaderboard}, queue auto-syncs.
Android (Play Console, rishuapp.official@gmail.com):
1. Neon Wars AR app > Grow users > Play Games Services > Setup and management > Configuration. Create/link game project (Google Cloud).
2. Credentials: Android OAuth client, package com.rishijaishankarjayapriya.neonwarsar + SHA-1 of Play app-signing key (Test and release > App integrity) AND upload key. Consent screen scopes games + games_lite.
3. Achievements create with IDs matching web: first_blood, hunter10, hunter100, hunter1000, score1000, score10000, career10, career25, games10. Leaderboard: best_score (numeric, larger better).
4. Publish Play Games Services (Setup > Publishing), add testers.
5. Android app: add Play Games Services v2 SDK (com.google.android.gms:play-services-games-v2), APP_ID meta-data in manifest, PlayGamesSdk.initialize, automatic sign-in; bridge JS methods to AchievementsClient/LeaderboardsClient. Needs new AAB + Rishi check before Play upload (upload currently cancelled by Rishi).
Note: No Google account needed to play web version; Play Games profile only in Android app.

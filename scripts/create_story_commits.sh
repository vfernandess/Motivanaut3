#!/usr/bin/env bash
# Generate 10 story commits from the fully-implemented untracked codebase.
# Run from the project root:  bash scripts/create_story_commits.sh

set -euo pipefail
cd "$(git rev-parse --show-toplevel)"

# ── Pre-flight: clear stale staged-then-deleted index entry ──────────────────
git reset HEAD app/src/main/res/raw/motivanaut.db 2>/dev/null || true

# ── Story 1 — Project Setup ──────────────────────────────────────────────────
git add \
  .gitignore app/.gitignore \
  build.gradle.kts app/build.gradle.kts \
  gradle/ gradlew gradlew.bat gradle.properties settings.gradle.kts \
  app/proguard-rules.pro \
  app/src/main/AndroidManifest.xml \
  app/src/main/java/com/voidx/motivanaut/MainActivity.kt \
  app/src/main/java/com/voidx/motivanaut/MotivonautApplication.kt \
  app/src/main/res/values/ app/src/main/res/values-night/ \
  app/src/main/res/mipmap-anydpi/ app/src/main/res/mipmap-hdpi/ \
  app/src/main/res/mipmap-mdpi/ app/src/main/res/mipmap-xhdpi/ \
  app/src/main/res/mipmap-xxhdpi/ app/src/main/res/mipmap-xxxhdpi/ \
  app/src/main/res/drawable/ic_launcher_background.xml \
  app/src/main/res/drawable/ic_launcher_foreground.xml \
  app/src/main/res/xml/backup_rules.xml \
  app/src/main/res/xml/data_extraction_rules.xml \
  app/src/androidTest/ \
  app/src/test/java/com/voidx/motivanaut/ExampleUnitTest.kt \
  CLAUDE.md AGENTS.md STORIES.md PLAN.md

git commit -m "feat: Story 1 — project setup: Gradle, Compose, Hilt, NDK scaffold"

# ── Story 2 — FUSE Architecture Base ────────────────────────────────────────
git add app/src/main/java/com/voidx/motivanaut/core/arch/

git commit -m "feat: Story 2 — FUSE MVI base classes (Reducer, Interactor, ViewModel)"

# ── Story 3 — NDK Secrets ───────────────────────────────────────────────────
# secrets.cpp and .env are git-ignored — do NOT add them
git add \
  scripts/generate_secrets.py \
  .env.example \
  app/src/main/cpp/ \
  app/src/main/java/com/voidx/motivanaut/core/Secrets.kt

git commit -m "feat: Story 3 — NDK secrets: CMakeLists, generate_secrets.py, Secrets.kt"

# ── Story 4 — Quote Data Layer (Room DB) ────────────────────────────────────
# DatabaseModule.kt already contains SQLCipher wiring (Story 9).
# RepositoryModule.kt already has all three bindings (Stories 4/5/10) in final state.
git add \
  app/src/main/java/com/voidx/motivanaut/domain/model/Quote.kt \
  app/src/main/java/com/voidx/motivanaut/data/local/ \
  app/src/main/java/com/voidx/motivanaut/domain/repository/QuoteRepository.kt \
  app/src/main/java/com/voidx/motivanaut/data/repository/QuoteRepositoryImpl.kt \
  app/src/main/java/com/voidx/motivanaut/di/DatabaseModule.kt \
  app/src/main/java/com/voidx/motivanaut/di/RepositoryModule.kt \
  app/src/main/java/com/voidx/motivanaut/domain/usecase/GetRandomQuotesUseCase.kt \
  app/src/main/java/com/voidx/motivanaut/domain/usecase/GetQuoteByIdUseCase.kt

git commit -m "feat: Story 4 — Quote data layer: Room DB, DAO, repository, use cases"

# ── Story 5 — Unsplash Image Layer (Ktor) ───────────────────────────────────
git add \
  app/src/main/java/com/voidx/motivanaut/domain/model/UnsplashImage.kt \
  app/src/main/java/com/voidx/motivanaut/data/remote/ \
  app/src/main/java/com/voidx/motivanaut/domain/repository/ImageRepository.kt \
  app/src/main/java/com/voidx/motivanaut/data/repository/ImageRepositoryImpl.kt \
  app/src/main/java/com/voidx/motivanaut/di/NetworkModule.kt \
  app/src/main/java/com/voidx/motivanaut/domain/usecase/GetBackgroundImagesUseCase.kt

git commit -m "feat: Story 5 — Unsplash image layer: Ktor client, API, repository, use case"

# ── Story 6 — Quote Screen (FUSE feature + design system) ───────────────────
git add \
  app/src/main/java/com/voidx/motivanaut/core/designsystem/ \
  app/src/main/java/com/voidx/motivanaut/feature/quote/business/ \
  app/src/main/java/com/voidx/motivanaut/feature/quote/presentation/ \
  app/src/main/java/com/voidx/motivanaut/feature/quote/ui/ \
  app/src/test/java/com/voidx/motivanaut/feature/

git commit -m "feat: Story 6 — Quote screen: FUSE MVI, design system, AnimatedContent fade"

# ── Story 7 — Navigation ─────────────────────────────────────────────────────
git add \
  app/src/main/java/com/voidx/motivanaut/navigation/ \
  app/src/main/java/com/voidx/motivanaut/feature/quote/QuoteNavigation.kt

git commit -m "feat: Story 7 — navigation: Route sealed class, AppNavigation NavHost"

# ── Story 8 — Share Screen ───────────────────────────────────────────────────
git add \
  app/src/main/java/com/voidx/motivanaut/feature/share/ \
  app/src/main/res/xml/file_paths.xml \
  app/src/main/res/drawable/ic_whatsapp.xml \
  app/src/main/res/drawable/ic_instagram.xml \
  app/src/main/res/drawable/ic_tiktok.xml

git commit -m "feat: Story 8 — Share screen: WhatsApp/Instagram/TikTok intent sharing"

# ── Story 9 — SQLCipher Encryption ──────────────────────────────────────────
# SQLCipher wiring lives in DatabaseModule.kt (committed in Story 4).
# Add the pre-populated encrypted DB asset if present.
git add app/src/main/assets/ 2>/dev/null || true
git commit --allow-empty -m "feat: Story 9 — SQLCipher: encrypted DB passphrase from NDK secrets"

# ── Story 10 — Polish & QuoteNormalizer ──────────────────────────────────────
git add \
  app/src/main/java/com/voidx/motivanaut/domain/QuoteNormalizer.kt \
  app/src/main/java/com/voidx/motivanaut/domain/QuoteNormalizerImpl.kt \
  app/src/test/java/com/voidx/motivanaut/domain/

git commit -m "feat: Story 10 — polish: QuoteNormalizer splits author names, ProGuard rules"

echo ""
echo "✅  10 story commits created."
echo ""
git log --oneline

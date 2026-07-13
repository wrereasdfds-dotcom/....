#!/usr/bin/env sh

# Lightweight helper for environments where Gradle is already installed.
# In a real GitHub repo, generate the official wrapper with: gradle wrapper
exec gradle "$@"

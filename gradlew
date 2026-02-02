#!/bin/sh
#
# Gradle start-up script
# Run 'gradle wrapper' with a system Gradle to generate full gradlew if needed.
#
set -e
GRADLE_OPTS="-Dorg.gradle.appname=gradlew"
exec gradle "$@"

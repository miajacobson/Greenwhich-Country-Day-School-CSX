#!/bin/bash
cd "$(dirname "$0")/.."
# runtests.sh - compile the server classes and the JUnit tests, then run the tests.
# usage: ./test/runtests.sh   (run it from the top of the repository)
# Author: Sarah Parigela
JUNIT="$HOME/cs50/shared/junit-platform-console-standalone-6.1.3.jar"
mkdir -p build
javac -sourcepath server -Xlint:all -cp "$JUNIT" -d build server/Point.java server/Player.java server/Grid.java server/Game.java test/*.java || exit 1
java -jar "$JUNIT" execute --class-path build --scan-class-path


#!/bin/bash
# build and run spellscript

ANTLR_JAR="$HOME/.local/lib/antlr-4.13.1-complete.jar"
SRC_DIR="src"

# find java compiler (prefer system PATH)
JAVAC="$(command -v javac 2>/dev/null || true)"
if [ -z "$JAVAC" ]; then
    # try common JDK install locations (ensure it's executable)
    for jdk in /usr/lib/jvm/java-*/bin/javac /usr/java*/bin/javac; do
        if [ -x "$jdk" ]; then
            JAVAC="$jdk"
            break
        fi
    done
fi

if [ -z "$JAVAC" ] || [ ! -x "$JAVAC" ]; then
    echo "error: javac not found. install JDK (not just JRE)"
    exit 1
fi

echo "Using javac: $JAVAC"
echo "Compiling..."

# Detect the installed Java runtime major version and compile for that release so
# the produced class files are runnable by the runtime. Fallback to Java 17.
JAVA_VERSION_STR="$(java -version 2>&1 | head -n 1 | awk -F'"' '{print $2}')"
if [[ "$JAVA_VERSION_STR" =~ ^1\.([0-9]+) ]]; then
    JAVA_RUNTIME_MAJOR="${BASH_REMATCH[1]}"
else
    JAVA_RUNTIME_MAJOR="${JAVA_VERSION_STR%%.*}"
fi
if [ -z "$JAVA_RUNTIME_MAJOR" ]; then
    JAVA_RUNTIME_MAJOR=17
fi

echo "Detected Java runtime major version: $JAVA_RUNTIME_MAJOR"

# Use --release to ensure compatibility with the runtime. If your code uses
# APIs newer than the runtime provides, compilation may fail — in that case you
# should either update the runtime or use a newer Java to run.
"$JAVAC" --release "$JAVA_RUNTIME_MAJOR" -cp "$ANTLR_JAR" "$SRC_DIR"/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful"
    if [ -n "$1" ]; then
        java -cp "$ANTLR_JAR:$SRC_DIR" SpellScript "$1"
    fi
else
    echo "✗ Compilation failed"
    exit 1
fi

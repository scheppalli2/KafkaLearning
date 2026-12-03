#!/usr/bin/env bash
# Source this file to put the local JDK and Maven on PATH:
#   source env.sh

JAVA_HOME_CANDIDATE="${HOME}/.local/jdks/jdk-21.0.13.1+2/Contents/Home"
if [[ -x "${JAVA_HOME_CANDIDATE}/bin/java" ]]; then
  export JAVA_HOME="${JAVA_HOME_CANDIDATE}"
fi

MAVEN_HOME_CANDIDATE="${HOME}/.local/maven/apache-maven-3.9.9"
if [[ -x "${MAVEN_HOME_CANDIDATE}/bin/mvn" ]]; then
  export PATH="${MAVEN_HOME_CANDIDATE}/bin:${PATH}"
fi

if [[ -n "${JAVA_HOME:-}" ]]; then
  export PATH="${JAVA_HOME}/bin:${PATH}"
fi

echo "JAVA_HOME=${JAVA_HOME:-not set}"
command -v java >/dev/null && java -version 2>&1 | head -1
command -v mvn >/dev/null && mvn -version 2>&1 | head -1
